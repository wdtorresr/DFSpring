package com.uisrael.dulceFac.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.dulceFac.infraestructura.persistencia.jpa.ProductoJpa;

public interface IProductoJpaRepositorio extends JpaRepository<ProductoJpa, Integer> { }
