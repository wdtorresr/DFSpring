package com.uisrael.dulceFac.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.dulceFac.dominio.entidades.DetallePedido;
import com.uisrael.dulceFac.presentacion.dto.request.DetallePedidoRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.DetallePedidoResponseDTO;

@Mapper(componentModel = "spring")
public interface IDetallePedidoDtoMapper {

    DetallePedido toDomain(DetallePedidoRequestDTO dto);
    DetallePedidoResponseDTO toResponseDto(DetallePedido detalle);
}
