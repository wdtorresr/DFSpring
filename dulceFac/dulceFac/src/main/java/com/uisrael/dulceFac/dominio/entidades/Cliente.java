package com.uisrael.dulceFac.dominio.entidades;


public class Cliente {
    private int idCliente;
    private String nombres;
    private String apellidos;
    private String identificacion;
    private String telefono;
    private String correo;
    private String direccion;
    private String categoria;
    private double latitud;
    private double longitud;

    public Cliente() {}
    
    

    public Cliente(int idCliente, String nombres, String apellidos, String identificacion, String telefono,
			String correo, String direccion, String categoria, double latitud, double longitud) {
		super();
		this.idCliente = idCliente;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.identificacion = identificacion;
		this.telefono = telefono;
		this.correo = correo;
		this.direccion = direccion;
		this.categoria = categoria;
		this.latitud = latitud;
		this.longitud = longitud;
	}



	public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }
}
