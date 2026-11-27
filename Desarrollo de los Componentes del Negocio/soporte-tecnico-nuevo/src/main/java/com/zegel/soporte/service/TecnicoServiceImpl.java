package com.zegel.soporte.service;

import com.zegel.soporte.dto.TecnicoRequestDTO;
import com.zegel.soporte.exception.BusinessException;
import com.zegel.soporte.exception.ResourceNotFoundException;
import com.zegel.soporte.model.Tecnico;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TecnicoServiceImpl implements ITecnicoService {

    private final Map<Long, Tecnico> tecnicos = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong(1);

    @Override
    public Tecnico crear(TecnicoRequestDTO dto) {
        boolean emailExiste = tecnicos.values().stream()
                .anyMatch(t -> t.getEmail().equalsIgnoreCase(dto.getEmail()));
        if (emailExiste) {
            throw new BusinessException("Ya existe un técnico registrado con el correo: " + dto.getEmail());
        }

        Long id = contadorId.getAndIncrement();
        boolean disponible = dto.getDisponible() != null ? dto.getDisponible() : true;
        Tecnico nuevo = new Tecnico(id, dto.getNombre(), dto.getEmail(), dto.getTelefono(), dto.getEspecialidad(), disponible);
        tecnicos.put(id, nuevo);
        return nuevo;
    }

    @Override
    public List<Tecnico> listarTodos() {
        return new ArrayList<>(tecnicos.values());
    }

    @Override
    public Tecnico obtenerPorId(Long id) {
        Tecnico tecnico = tecnicos.get(id);
        if (tecnico == null) {
            throw new ResourceNotFoundException("No se encontró el técnico con ID: " + id);
        }
        return tecnico;
    }
}