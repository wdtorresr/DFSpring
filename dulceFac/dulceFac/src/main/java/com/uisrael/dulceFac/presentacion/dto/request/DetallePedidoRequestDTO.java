package com.uisrael.dulceFac.presentacion.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DetallePedidoRequestDTO {
	
	@NotBlank
    public int idPedido;    
	@NotBlank
    public int idProducto;
	@NotBlank
    public int cantidad;
	@NotBlank
    public double precioUnitario;
	@NotBlank
    public double subtotal;
}
