package com.uisrael.dulceFac.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.dulceFac.dominio.entidades.Ruta;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.RutaJpa;

@Mapper(componentModel = "spring")
public interface IRutaJpaMapper {
    Ruta toDomain(RutaJpa entity);
    RutaJpa toEntity(Ruta domain);
}
