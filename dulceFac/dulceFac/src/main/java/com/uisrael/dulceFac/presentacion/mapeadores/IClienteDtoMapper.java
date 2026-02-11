package com.uisrael.dulceFac.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.dulceFac.dominio.entidades.Cliente;
import com.uisrael.dulceFac.presentacion.dto.request.ClienteRequestDTO;
import com.uisrael.dulceFac.presentacion.dto.response.ClienteResponseDTO;

@Mapper(componentModel = "spring")
public interface IClienteDtoMapper {

    Cliente toDomain(ClienteRequestDTO dto);
    ClienteResponseDTO toResponseDto(Cliente cliente);
}
