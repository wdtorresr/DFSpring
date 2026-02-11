package com.uisrael.dulceFac.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.dulceFac.dominio.entidades.Cliente;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.ClienteJpa;

@Mapper(componentModel = "spring")
public interface IClienteJpaMapper {
    Cliente toDomain(ClienteJpa entity);
    ClienteJpa toEntity(Cliente domain);
}
