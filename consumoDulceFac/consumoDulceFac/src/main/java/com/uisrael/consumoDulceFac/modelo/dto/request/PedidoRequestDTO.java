package com.uisrael.consumoDulceFac.modelo.dto.request;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PedidoRequestDTO {
	@NotBlank
	private int idPedido;
	@NotBlank
    public int idCliente;
	@NotBlank
    public String estado;
	@NotBlank
    public double total;
	@NotBlank
    public List<DetallePedidoRequestDTO> detalles;

    
}
