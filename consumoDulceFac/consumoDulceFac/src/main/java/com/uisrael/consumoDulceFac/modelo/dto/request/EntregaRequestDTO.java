package com.uisrael.consumoDulceFac.modelo.dto.request;

import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class EntregaRequestDTO {

    @NotBlank
    public int idEntrega;
    @NotBlank
    public int idRuta;
    @NotBlank
    public int idPedido;
    @NotBlank
    public Date horaEntrega;
    @NotBlank
    public String observaciones;
    @NotBlank
    public String evidenciaFoto;
}
