package com.uisrael.consumoDulceFac.modelo.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PedidoRequestDTO {

    @NotNull
    @Positive
    private Integer idCliente;

    @NotBlank
    private String estado;

    private Double total = 0.0;
}
