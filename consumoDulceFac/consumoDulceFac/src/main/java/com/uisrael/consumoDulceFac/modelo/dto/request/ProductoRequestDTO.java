package com.uisrael.consumoDulceFac.modelo.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductoRequestDTO {
	
	@NotBlank
	public int idProducto;
	@NotBlank
    public String nombre;
	@NotBlank
    public String categoria;
	@NotBlank
    public double precioMayorista;
	@NotBlank
    public double precioMinorista;
	@NotBlank
    public int stock;
	@NotBlank
    public int stockMinimo;
	@NotBlank
    public boolean activo;
}
