package com.uisrael.dulceFac.dominio.entidades;

import java.util.Date;
import java.util.List;

public class Pedido {

    private int idPedido;
    private Cliente cliente;
    private Date fechaPedido;
    private String estado;     // "PENDIENTE", "EN_RUTA", "ENTREGADO"
    private double total;
    private List<DetallePedido> detalles;

    public Pedido() {}
    
    

    public Pedido(int idPedido, Cliente cliente, Date fechaPedido, String estado, double total,
			List<DetallePedido> detalles) {
		super();
		this.idPedido = idPedido;
		this.cliente = cliente;
		this.fechaPedido = fechaPedido;
		this.estado = estado;
		this.total = total;
		this.detalles = detalles;
	}



	public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Date getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(Date fechaPedido) { this.fechaPedido = fechaPedido; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<DetallePedido> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }
}
