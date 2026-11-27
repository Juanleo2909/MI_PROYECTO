package com.zegel.soporte.service;

import com.zegel.soporte.dto.ClienteRequestDTO;
import com.zegel.soporte.model.Cliente;
import java.util.List;

public interface IClienteService {
    Cliente crear(ClienteRequestDTO dto);
    List<Cliente> listarTodos();
    Cliente obtenerPorId(Long id);
}