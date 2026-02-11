package com.uisrael.dulceFac.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.dulceFac.dominio.entidades.Producto;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.ProductoJpa;

@Mapper(componentModel = "spring")
public interface IProductoJpaMapper {
    Producto toDomain(ProductoJpa entity);
    ProductoJpa toEntity(Producto domain);
}
