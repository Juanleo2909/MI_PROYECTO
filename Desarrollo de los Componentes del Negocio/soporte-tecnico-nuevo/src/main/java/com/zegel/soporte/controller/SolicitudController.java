package com.zegel.soporte.controller;

import com.zegel.soporte.dto.SolicitudRequestDTO;
import com.zegel.soporte.model.EstadoSolicitud;
import com.zegel.soporte.model.Solicitud;
import com.zegel.soporte.service.ISolicitudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/solicitudes")
public class SolicitudController {

    private final ISolicitudService solicitudService;

    public SolicitudController(ISolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @PostMapping
    public ResponseEntity<Solicitud> crear(@Valid @RequestBody SolicitudRequestDTO dto) {
        Solicitud creada = solicitudService.crear(dto);
        return new ResponseEntity<>(creada, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Solicitud>> listarTodas(
            @RequestParam(required = false) EstadoSolicitud estado) {
        return ResponseEntity.ok(solicitudService.listarTodas(estado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Solicitud> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(solicitudService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Solicitud> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody SolicitudRequestDTO dto) {
        return ResponseEntity.ok(solicitudService.actualizar(id, dto));
    }

    @PatchMapping("/{solicitudId}/asignar-tecnico/{tecnicoId}")
    public ResponseEntity<Solicitud> asignarTecnico(
            @PathVariable Long solicitudId,
            @PathVariable Long tecnicoId) {
        return ResponseEntity.ok(solicitudService.asignarTecnico(solicitudId, tecnicoId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        solicitudService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}