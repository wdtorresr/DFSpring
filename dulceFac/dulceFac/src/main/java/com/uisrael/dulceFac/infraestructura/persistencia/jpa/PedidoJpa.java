package com.uisrael.dulceFac.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pedidos")
public class PedidoJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPedido;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private ClienteJpa cliente;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPedido;

    // pendiente / en ruta / entregado
    private String estado;

    private double total;
}
