package com.uisrael.dulceFac.infraestructura.persistencia.jpa;


import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "rutas")
public class RutaJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idRuta;

    private String nombreZona;
    private String descripcion;
    private String vehiculo;
    private String conductor;

    // planificada / en curso / finalizada
    private String estado;
}
