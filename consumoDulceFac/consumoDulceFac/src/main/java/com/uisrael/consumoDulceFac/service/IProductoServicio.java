package com.uisrael.consumoDulceFac.service;

import java.util.List;
import com.uisrael.consumoDulceFac.modelo.dto.request.ProductoRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.ProductoResponseDTO;

public interface IProductoServicio {
    List<ProductoResponseDTO> listar();
    void crear(ProductoRequestDTO dto);
    void eliminar(int id);
}
