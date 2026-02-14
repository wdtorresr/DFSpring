package com.uisrael.consumoDulceFac.modelo.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RutaRequestDTO {

    

    @NotBlank
    private String nombreZona;

    @NotBlank
    private String descripcion;

    @NotBlank
    private String vehiculo;

    @NotBlank
    private String conductor;

    @NotBlank
    private String estado;
}
