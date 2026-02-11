package com.uisrael.dulceFac.dominio.entidades;

public class Ruta {

    private int idRuta;
    private String nombreZona;
    private String descripcion;
    private String vehiculo;
    private String conductor;
    private String estado; // "PLANIFICADA", "EN_CURSO", "FINALIZADA"

    public Ruta() {}
    
    

    public Ruta(int idRuta, String nombreZona, String descripcion, String vehiculo, String conductor, String estado) {
		super();
		this.idRuta = idRuta;
		this.nombreZona = nombreZona;
		this.descripcion = descripcion;
		this.vehiculo = vehiculo;
		this.conductor = conductor;
		this.estado = estado;
	}



	public int getIdRuta() { return idRuta; }
    public void setIdRuta(int idRuta) { this.idRuta = idRuta; }

    public String getNombreZona() { return nombreZona; }
    public void setNombreZona(String nombreZona) { this.nombreZona = nombreZona; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getVehiculo() { return vehiculo; }
    public void setVehiculo(String vehiculo) { this.vehiculo = vehiculo; }

    public String getConductor() { return conductor; }
    public void setConductor(String conductor) { this.conductor = conductor; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
