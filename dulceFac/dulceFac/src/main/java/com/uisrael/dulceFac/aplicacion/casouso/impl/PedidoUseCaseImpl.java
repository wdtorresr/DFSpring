package com.uisrael.dulceFac.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IPedidoUseCase;
import com.uisrael.dulceFac.dominio.entidades.Pedido;
import com.uisrael.dulceFac.dominio.repositorios.IPedidoRepositorio;

public class PedidoUseCaseImpl implements IPedidoUseCase {

    private final IPedidoRepositorio repositorio;

    public PedidoUseCaseImpl(IPedidoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Pedido crear(Pedido pedido) {
        return repositorio.guardar(pedido);
    }

    @Override
    public Pedido obtenerPorId(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    }

    @Override
    public List<Pedido> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(int id) {
        repositorio.eliminar(id);
    }
}
