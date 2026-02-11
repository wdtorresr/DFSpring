package com.uisrael.dulceFac.infraestructura.persistencia.jpa;


import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "detalle_pedido")
public class DetallePedidoJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDetalle;

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private PedidoJpa pedido;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private ProductoJpa producto;

    private int cantidad;
    private double precioUnitario;
    private double subtotal;
}
