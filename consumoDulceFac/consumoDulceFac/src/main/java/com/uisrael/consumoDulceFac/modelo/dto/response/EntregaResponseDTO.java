package com.uisrael.consumoDulceFac.modelo.dto.response;

import java.util.Date;

public class EntregaResponseDTO {
    public int idEntrega;
    public int idRuta;
    public int idPedido;
    public Date horaEntrega;
    public String observaciones;
    public String evidenciaFoto;
	public int getIdEntrega() {
		return idEntrega;
	}
	public void setIdEntrega(int idEntrega) {
		this.idEntrega = idEntrega;
	}
	public int getIdRuta() {
		return idRuta;
	}
	public void setIdRuta(int idRuta) {
		this.idRuta = idRuta;
	}
	public int getIdPedido() {
		return idPedido;
	}
	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}
	public Date getHoraEntrega() {
		return horaEntrega;
	}
	public void setHoraEntrega(Date horaEntrega) {
		this.horaEntrega = horaEntrega;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public String getEvidenciaFoto() {
		return evidenciaFoto;
	}
	public void setEvidenciaFoto(String evidenciaFoto) {
		this.evidenciaFoto = evidenciaFoto;
	}
    
    
}
