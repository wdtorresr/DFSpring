package com.uisrael.consumoDulceFac.service;

import java.util.List;

import com.uisrael.consumoDulceFac.modelo.dto.request.RutaRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.RutaResponseDTO;

public interface IRutaServicio {

    List<RutaResponseDTO> listar();

    void crear(RutaRequestDTO dto);

    void eliminar(int id);
}
