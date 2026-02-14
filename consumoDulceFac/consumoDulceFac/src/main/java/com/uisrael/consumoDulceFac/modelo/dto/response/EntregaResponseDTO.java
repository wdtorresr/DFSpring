package com.uisrael.consumoDulceFac.modelo.dto.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class EntregaResponseDTO {
    private Integer idEntrega;
    private Integer idRuta;
    private Integer idPedido;
    private LocalDateTime horaEntrega;
    private String observaciones;
    private String evidencia;
}
