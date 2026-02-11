package com.uisrael.dulceFac.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import com.uisrael.dulceFac.dominio.entidades.DetallePedido;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.DetallePedidoJpa;

@Mapper(componentModel = "spring")
public interface IDetallePedidoJpaMapper {
    DetallePedido toDomain(DetallePedidoJpa entity);
    DetallePedidoJpa toEntity(DetallePedido domain);
}
