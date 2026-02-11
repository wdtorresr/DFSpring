package com.uisrael.dulceFac.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.dulceFac.dominio.entidades.Producto;
import com.uisrael.dulceFac.presentacion.dto.request.ProductoRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.ProductoResponseDTO;

@Mapper(componentModel = "spring")
public interface IProductoDtoMapper {

    Producto toDomain(ProductoRequestDTO dto);
    ProductoResponseDTO toResponseDto(Producto producto);
}
