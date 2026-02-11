package com.uisrael.dulceFac.infraestructura.persistencia.jpa;


import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "entregas")
public class EntregaJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEntrega;

    @ManyToOne
    @JoinColumn(name = "id_ruta")
    private RutaJpa ruta;

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private PedidoJpa pedido;

    @Temporal(TemporalType.TIMESTAMP)
    private Date horaEntrega;

    private String observaciones;
    private String evidenciaFoto;
}
