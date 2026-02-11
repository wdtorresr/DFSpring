package com.uisrael.dulceFac.dominio.entidades;

import java.util.Date;

public class Entrega {

    private int idEntrega;
    private Ruta ruta;
    private Pedido pedido;
    private Date horaEntrega;
    private String observaciones;
    private String evidenciaFoto;

    public Entrega() {}
    
    

    public Entrega(int idEntrega, Ruta ruta, Pedido pedido, Date horaEntrega, String observaciones,
			String evidenciaFoto) {
		super();
		this.idEntrega = idEntrega;
		this.ruta = ruta;
		this.pedido = pedido;
		this.horaEntrega = horaEntrega;
		this.observaciones = observaciones;
		this.evidenciaFoto = evidenciaFoto;
	}



	public int getIdEntrega() { return idEntrega; }
    public void setIdEntrega(int idEntrega) { this.idEntrega = idEntrega; }

    public Ruta getRuta() { return ruta; }
    public void setRuta(Ruta ruta) { this.ruta = ruta; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public Date getHoraEntrega() { return horaEntrega; }
    public void setHoraEntrega(Date horaEntrega) { this.horaEntrega = horaEntrega; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getEvidenciaFoto() { return evidenciaFoto; }
    public void setEvidenciaFoto(String evidenciaFoto) { this.evidenciaFoto = evidenciaFoto; }
}
