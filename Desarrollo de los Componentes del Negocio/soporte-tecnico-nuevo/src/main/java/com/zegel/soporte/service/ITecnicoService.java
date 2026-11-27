package com.zegel.soporte.service;

import com.zegel.soporte.dto.TecnicoRequestDTO;
import com.zegel.soporte.model.Tecnico;
import java.util.List;

public interface ITecnicoService {
    Tecnico crear(TecnicoRequestDTO dto);
    List<Tecnico> listarTodos();
    Tecnico obtenerPorId(Long id);
}