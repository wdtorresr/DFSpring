package com.uisrael.dulceFac.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "productos")
public class ProductoJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducto;

    private String nombre;
    private String categoria;

    private double precioMayorista;
    private double precioMinorista;

    private int stock;
    private int stockMinimo;

    private boolean activo;
}
