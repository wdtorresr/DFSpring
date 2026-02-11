package com.uisrael.dulceFac.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IDetallePedidoUseCase;
import com.uisrael.dulceFac.dominio.entidades.DetallePedido;
import com.uisrael.dulceFac.dominio.repositorios.IDetallePedidoRepositorio;

public class DetallePedidoUseCaseImpl implements IDetallePedidoUseCase {

    private final IDetallePedidoRepositorio repositorio;

    public DetallePedidoUseCaseImpl(IDetallePedidoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public DetallePedido crear(DetallePedido detalle) {
        return repositorio.guardar(detalle);
    }

    @Override
    public DetallePedido obtenerPorId(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Detalle de pedido no encontrado"));
    }

    @Override
    public List<DetallePedido> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(int id) {
        repositorio.eliminar(id);
    }
}
