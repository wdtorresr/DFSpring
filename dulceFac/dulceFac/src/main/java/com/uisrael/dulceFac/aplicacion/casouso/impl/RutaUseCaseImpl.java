package com.uisrael.dulceFac.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.IRutaUseCase;
import com.uisrael.dulceFac.dominio.entidades.Ruta;
import com.uisrael.dulceFac.dominio.repositorios.IRutaRepositorio;

public class RutaUseCaseImpl implements IRutaUseCase {

    private final IRutaRepositorio repositorio;

    public RutaUseCaseImpl(IRutaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Ruta crear(Ruta ruta) {
        return repositorio.guardar(ruta);
    }

    @Override
    public Ruta obtenerPorId(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada"));
    }

    @Override
    public List<Ruta> listar() {
        return repositorio.listarTodos();
    }

    @Override
    public void eliminar(int id) {
        repositorio.eliminar(id);
    }
}
