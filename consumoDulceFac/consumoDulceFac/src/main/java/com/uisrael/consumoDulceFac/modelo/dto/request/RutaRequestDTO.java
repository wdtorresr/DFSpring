package com.uisrael.consumoDulceFac.modelo.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RutaRequestDTO {
	@NotBlank
	public int idRuta;
	@NotBlank
    public String nombreZona;
	@NotBlank
    public String descripcion;
	@NotBlank
    public String vehiculo;
	@NotBlank
    public String conductor;
	@NotBlank
    public String estado;
}
