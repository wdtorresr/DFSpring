package com.uisrael.dulceFac.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.dulceFac.dominio.entidades.Pedido;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.PedidoJpa;

@Mapper(componentModel = "spring")
public interface IPedidoJpaMapper {
    Pedido toDomain(PedidoJpa entity);
    PedidoJpa toEntity(Pedido domain);
}
