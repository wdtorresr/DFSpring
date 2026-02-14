package com.uisrael.consumoDulceFac.service;

import java.util.List;
import com.uisrael.consumoDulceFac.modelo.dto.request.PedidoRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.PedidoResponseDTO;

public interface IPedidoServicio {
    List<PedidoResponseDTO> listar();
    void crear(PedidoRequestDTO dto);
    void eliminar(int id);
}
