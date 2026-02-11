package com.uisrael.dulceFac.infraestructura.persistencia.jpa;


import java.io.Serializable;
//import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "clientes")
public class ClienteJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCliente;

    private String nombres;
    private String apellidos;
    private String identificacion;
    private String telefono;
    private String correo;
    private String direccion;

    // mayorista / minorista
    private String categoria;

    private double latitud;
    private double longitud;

   
}
