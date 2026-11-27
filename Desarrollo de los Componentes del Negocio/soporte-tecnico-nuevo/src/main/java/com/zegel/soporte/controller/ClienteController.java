package com.zegel.soporte.controller;

import com.zegel.soporte.dto.ClienteRequestDTO;
import com.zegel.soporte.model.Cliente;
import com.zegel.soporte.model.Solicitud;
import com.zegel.soporte.service.IClienteService;
import com.zegel.soporte.service.ISolicitudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final IClienteService clienteService;
    private final ISolicitudService solicitudService;

    public ClienteController(IClienteService clienteService, ISolicitudService solicitudService) {
        this.clienteService = clienteService;
        this.solicitudService = solicitudService;
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody ClienteRequestDTO dto) {
        Cliente creado = clienteService.crear(dto);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listarTodos() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.obtenerPorId(id));
    }

    @GetMapping("/{id}/solicitudes")
    public ResponseEntity<List<Solicitud>> listarSolicitudesDeCliente(@PathVariable Long id) {
        return ResponseEntity.ok(solicitudService.listarPorCliente(id));
    }
}
