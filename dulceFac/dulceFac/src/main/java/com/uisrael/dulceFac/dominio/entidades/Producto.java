package com.uisrael.dulceFac.dominio.entidades;


public class Producto {
    private int idProducto;
    private String nombre;
    private String categoria;
    private double precioMayorista;
    private double precioMinorista;
    private int stock;
    private int stockMinimo;
    private boolean activo;

    public Producto() {}
    
    

    public Producto(int idProducto, String nombre, String categoria, double precioMayorista, double precioMinorista,
			int stock, int stockMinimo, boolean activo) {
		super();
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.categoria = categoria;
		this.precioMayorista = precioMayorista;
		this.precioMinorista = precioMinorista;
		this.stock = stock;
		this.stockMinimo = stockMinimo;
		this.activo = activo;
	}



	public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getPrecioMayorista() { return precioMayorista; }
    public void setPrecioMayorista(double precioMayorista) { this.precioMayorista = precioMayorista; }

    public double getPrecioMinorista() { return precioMinorista; }
    public void setPrecioMinorista(double precioMinorista) { this.precioMinorista = precioMinorista; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
