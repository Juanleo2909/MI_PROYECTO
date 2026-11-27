package com.zegel.soporte.service;

import com.zegel.soporte.dto.SolicitudRequestDTO;
import com.zegel.soporte.exception.BusinessException;
import com.zegel.soporte.exception.ResourceNotFoundException;
import com.zegel.soporte.model.EstadoSolicitud;
import com.zegel.soporte.model.Solicitud;
import com.zegel.soporte.model.Tecnico;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class SolicitudServiceImpl implements ISolicitudService {

    private final Map<Long, Solicitud> solicitudes = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong(1);
    private final IClienteService clienteService;
    private final ITecnicoService tecnicoService;

    public SolicitudServiceImpl(IClienteService clienteService, ITecnicoService tecnicoService) {
        this.clienteService = clienteService;
        this.tecnicoService = tecnicoService;
    }

    @Override
    public Solicitud crear(SolicitudRequestDTO dto) {
        // Verifica que el cliente exista antes de registrar la solicitud
        clienteService.obtenerPorId(dto.getClienteId());

        if (dto.getTecnicoId() != null) {
            Tecnico tecnico = tecnicoService.obtenerPorId(dto.getTecnicoId());
            if (!tecnico.isDisponible()) {
                throw new BusinessException("El técnico con ID " + dto.getTecnicoId() + " no está disponible actualmente.");
            }
        }

        Long id = contadorId.getAndIncrement();
        LocalDateTime ahora = LocalDateTime.now();
        EstadoSolicitud estadoInicial = dto.getEstado() != null ? dto.getEstado() : EstadoSolicitud.PENDIENTE;

        Solicitud nueva = new Solicitud(
                id,
                dto.getTitulo(),
                dto.getDescripcion(),
                dto.getPrioridad(),
                estadoInicial,
                dto.getClienteId(),
                dto.getTecnicoId(),
                ahora,
                ahora
        );
        solicitudes.put(id, nueva);
        return nueva;
    }

    @Override
    public List<Solicitud> listarTodas(EstadoSolicitud estado) {
        if (estado == null) {
            return new ArrayList<>(solicitudes.values());
        }
        return solicitudes.values().stream()
                .filter(s -> s.getEstado() == estado)
                .collect(Collectors.toList());
    }

    @Override
    public Solicitud obtenerPorId(Long id) {
        Solicitud solicitud = solicitudes.get(id);
        if (solicitud == null) {
            throw new ResourceNotFoundException("No se encontró la solicitud con ID: " + id);
        }
        return solicitud;
    }

    @Override
    public List<Solicitud> listarPorCliente(Long clienteId) {
        clienteService.obtenerPorId(clienteId);
        return solicitudes.values().stream()
                .filter(s -> s.getClienteId().equals(clienteId))
                .collect(Collectors.toList());
    }

    @Override
    public Solicitud actualizar(Long id, SolicitudRequestDTO dto) {
        Solicitud existente = obtenerPorId(id);
        clienteService.obtenerPorId(dto.getClienteId());

        if (dto.getTecnicoId() != null) {
            tecnicoService.obtenerPorId(dto.getTecnicoId());
        }

        existente.setTitulo(dto.getTitulo());
        existente.setDescripcion(dto.getDescripcion());
        existente.setPrioridad(dto.getPrioridad());
        if (dto.getEstado() != null) {
            existente.setEstado(dto.getEstado());
        }
        existente.setClienteId(dto.getClienteId());
        existente.setTecnicoId(dto.getTecnicoId());
        existente.setFechaActualizacion(LocalDateTime.now());

        return existente;
    }

    @Override
    public Solicitud asignarTecnico(Long solicitudId, Long tecnicoId) {
        Solicitud solicitud = obtenerPorId(solicitudId);
        Tecnico tecnico = tecnicoService.obtenerPorId(tecnicoId);

        if (!tecnico.isDisponible()) {
            throw new BusinessException("El técnico con ID " + tecnicoId + " no está disponible para asignaciones.");
        }

        solicitud.setTecnicoId(tecnicoId);
        if (solicitud.getEstado() == EstadoSolicitud.PENDIENTE) {
            solicitud.setEstado(EstadoSolicitud.EN_PROCESO);
        }
        solicitud.setFechaActualizacion(LocalDateTime.now());
        return solicitud;
    }

    @Override
    public void eliminar(Long id) {
        Solicitud existente = obtenerPorId(id);
        solicitudes.remove(existente.getId());
    }
}