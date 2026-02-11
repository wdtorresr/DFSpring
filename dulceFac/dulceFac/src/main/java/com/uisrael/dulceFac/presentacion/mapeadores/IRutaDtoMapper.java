package com.uisrael.dulceFac.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.dulceFac.dominio.entidades.Ruta;
import com.uisrael.dulceFac.presentacion.dto.request.RutaRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.RutaResponseDTO;

@Mapper(componentModel = "spring")
public interface IRutaDtoMapper {

    Ruta toDomain(RutaRequestDTO dto);
    RutaResponseDTO toResponseDto(Ruta ruta);
}
