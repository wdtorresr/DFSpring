package com.uisrael.dulceFac.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.dulceFac.dominio.entidades.Ruta;

public interface IRutaRepositorio {
    Ruta guardar(Ruta ruta);
    Optional<Ruta> buscarPorId(int id);
    List<Ruta> listarTodos();
    void eliminar(int id);
}
