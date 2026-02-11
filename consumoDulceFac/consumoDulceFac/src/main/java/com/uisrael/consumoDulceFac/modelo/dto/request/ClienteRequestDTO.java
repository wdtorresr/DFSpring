package com.uisrael.consumoDulceFac.modelo.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {
	@NotBlank
	private int idCliente;
	@NotBlank
    public String nombres;
	@NotBlank
    public String apellidos;
	@NotBlank
    public String identificacion;
	@NotBlank
    public String telefono;
	@NotBlank
    public String correo;
	@NotBlank
    public String direccion;
	@NotBlank
    public String categoria;
	@NotBlank
    public double latitud;
	@NotBlank
    public double longitud;
}
