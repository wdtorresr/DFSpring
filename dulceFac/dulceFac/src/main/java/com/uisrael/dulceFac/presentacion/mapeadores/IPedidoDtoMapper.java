package com.uisrael.dulceFac.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.dulceFac.dominio.entidades.Pedido;
import com.uisrael.dulceFac.presentacion.dto.request.PedidoRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.PedidoResponseDTO;

@Mapper(componentModel = "spring")
public interface IPedidoDtoMapper {

    Pedido toDomain(PedidoRequestDTO dto);
    PedidoResponseDTO toResponseDto(Pedido pedido);
}
