package com.uisrael.consumoDulceFac.modelo.dto.response;

import java.util.Date;
import java.util.List;

public class PedidoResponseDTO {
    public int idPedido;
    public int idCliente;
    public Date fechaPedido;
    public String estado;
    public double total;
    public List<DetallePedidoResponseDTO> detalles;
	public int getIdPedido() {
		return idPedido;
	}
	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}
	public int getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}
	public Date getFechaPedido() {
		return fechaPedido;
	}
	public void setFechaPedido(Date fechaPedido) {
		this.fechaPedido = fechaPedido;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	public List<DetallePedidoResponseDTO> getDetalles() {
		return detalles;
	}
	public void setDetalles(List<DetallePedidoResponseDTO> detalles) {
		this.detalles = detalles;
	}
    
    


}
