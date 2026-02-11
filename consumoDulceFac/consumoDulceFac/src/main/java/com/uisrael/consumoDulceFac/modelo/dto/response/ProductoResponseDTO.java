package com.uisrael.consumoDulceFac.modelo.dto.response;

public class ProductoResponseDTO {
    public int idProducto;
    public String nombre;
    public String categoria;
    public double precioMayorista;
    public double precioMinorista;
    public int stock;
    public int stockMinimo;
    public boolean activo;
	public int getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public double getPrecioMayorista() {
		return precioMayorista;
	}
	public void setPrecioMayorista(double precioMayorista) {
		this.precioMayorista = precioMayorista;
	}
	public double getPrecioMinorista() {
		return precioMinorista;
	}
	public void setPrecioMinorista(double precioMinorista) {
		this.precioMinorista = precioMinorista;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public int getStockMinimo() {
		return stockMinimo;
	}
	public void setStockMinimo(int stockMinimo) {
		this.stockMinimo = stockMinimo;
	}
	public boolean isActivo() {
		return activo;
	}
	public void setActivo(boolean activo) {
		this.activo = activo;
	}
    
    
}
