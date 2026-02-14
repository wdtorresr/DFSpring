package com.uisrael.consumoDulceFac.service;

import java.util.List;

import com.uisrael.consumoDulceFac.modelo.dto.request.EntregaRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.EntregaResponseDTO;

public interface IEntregaServicio {
    List<EntregaResponseDTO> listar();
    void crear(EntregaRequestDTO dto);
    void eliminar(int id);
}
