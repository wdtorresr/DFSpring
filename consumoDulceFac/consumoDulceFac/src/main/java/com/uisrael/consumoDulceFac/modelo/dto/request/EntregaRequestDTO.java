package com.uisrael.consumoDulceFac.modelo.dto.request;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class EntregaRequestDTO {

    

    @NotNull @Positive
    private Integer idRuta;

    @NotNull @Positive
    private Integer idPedido;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime horaEntrega;

    private String observaciones;
    private String evidencia;
}
