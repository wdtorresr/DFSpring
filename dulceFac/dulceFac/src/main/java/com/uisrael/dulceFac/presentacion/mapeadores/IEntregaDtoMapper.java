package com.uisrael.dulceFac.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.dulceFac.dominio.entidades.Entrega;
import com.uisrael.dulceFac.presentacion.dto.request.EntregaRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.EntregaResponseDTO;

@Mapper(componentModel = "spring")
public interface IEntregaDtoMapper {

    Entrega toDomain(EntregaRequestDTO dto);
    EntregaResponseDTO toResponseDto(Entrega entrega);
}
