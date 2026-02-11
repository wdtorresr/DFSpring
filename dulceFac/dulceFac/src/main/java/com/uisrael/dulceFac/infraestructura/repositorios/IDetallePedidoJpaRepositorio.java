package com.uisrael.dulceFac.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.DetallePedidoJpa;

public interface IDetallePedidoJpaRepositorio extends JpaRepository<DetallePedidoJpa, Integer> { }
