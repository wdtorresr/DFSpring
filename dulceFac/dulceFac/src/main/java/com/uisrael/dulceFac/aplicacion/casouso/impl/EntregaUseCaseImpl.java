package com.uisrael.dulceFac.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IEntregaUseCase;
import com.uisrael.dulceFac.dominio.entidades.Entrega;
import com.uisrael.dulceFac.dominio.repositorios.IEntregaRepositorio;

public class EntregaUseCaseImpl implements IEntregaUseCase {

    private final IEntregaRepositorio repositorio;

    public EntregaUseCaseImpl(IEntregaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Entrega crear(Entrega entrega) {
        return repositorio.guardar(entrega);
    }

    @Override
    public Entrega obtenerPorId(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Entrega no encontrada"));
    }

    @Override
    public List<Entrega> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(int id) {
        repositorio.eliminar(id);
    }
}
