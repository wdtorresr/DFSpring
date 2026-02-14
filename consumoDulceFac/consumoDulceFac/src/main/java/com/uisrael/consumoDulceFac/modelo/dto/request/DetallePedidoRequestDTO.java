package com.uisrael.consumoDulceFac.modelo.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class DetallePedidoRequestDTO {

    @NotNull
    @Positive
    private Integer idPedido;

    @NotNull
    @Positive
    private Integer idProducto;

    @NotNull
    @Positive
    private Integer cantidad;

    @NotNull
    @Positive
    private Double precioUnitario;

    @NotNull
    @Positive
    private Double subtotal;
}
