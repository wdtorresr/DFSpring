package com.uisrael.dulceFac.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.dulceFac.dominio.entidades.Entrega;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.EntregaJpa;

@Mapper(componentModel = "spring")
public interface IEntregaJpaMapper {
    Entrega toDomain(EntregaJpa entity);
    EntregaJpa toEntity(Entrega domain);
}
