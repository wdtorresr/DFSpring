package com.uisrael.consumoDulceFac.service;

import java.util.List;
import com.uisrael.consumoDulceFac.modelo.dto.request.DetallePedidoRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.DetallePedidoResponseDTO;

public interface IDetallePedidoServicio {
    List<DetallePedidoResponseDTO> listar();
    void crear(DetallePedidoRequestDTO dto);
    void eliminar(int id);
}
