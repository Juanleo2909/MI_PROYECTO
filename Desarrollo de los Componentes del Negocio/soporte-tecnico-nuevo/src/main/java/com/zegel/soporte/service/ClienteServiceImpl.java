package com.zegel.soporte.service;

import com.zegel.soporte.dto.ClienteRequestDTO;
import com.zegel.soporte.exception.BusinessException;
import com.zegel.soporte.exception.ResourceNotFoundException;
import com.zegel.soporte.model.Cliente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ClienteServiceImpl implements IClienteService {

    private final Map<Long, Cliente> clientes = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong(1);

    @Override
    public Cliente crear(ClienteRequestDTO dto) {
        boolean emailExiste = clientes.values().stream()
                .anyMatch(c -> c.getEmail().equalsIgnoreCase(dto.getEmail()));
        if (emailExiste) {
            throw new BusinessException("Ya existe un cliente registrado con el correo: " + dto.getEmail());
        }

        Long id = contadorId.getAndIncrement();
        Cliente nuevo = new Cliente(id, dto.getNombre(), dto.getEmail(), dto.getTelefono(), dto.getEmpresa());
        clientes.put(id, nuevo);
        return nuevo;
    }

    @Override
    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes.values());
    }

    @Override
    public Cliente obtenerPorId(Long id) {
        Cliente cliente = clientes.get(id);
        if (cliente == null) {
            throw new ResourceNotFoundException("No se encontró el cliente con ID: " + id);
        }
        return cliente;
    }
}