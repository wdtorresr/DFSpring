package com.uisrael.consumoDulceFac.service;

import java.util.List;
import com.uisrael.consumoDulceFac.modelo.dto.request.ClienteRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.ClienteResponseDTO;

public interface IClienteServicio {
    List<ClienteResponseDTO> listar();
    void crear(ClienteRequestDTO dto);
    void eliminar(int id);
}
