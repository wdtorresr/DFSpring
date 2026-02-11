package com.uisrael.dulceFac.aplicacion.casouso.entradas;

import java.util.List;
import com.uisrael.dulceFac.dominio.entidades.Ruta;

public interface IRutaUseCase {
    Ruta crear(Ruta ruta);
    Ruta obtenerPorId(int id);
    List<Ruta> listar();
    void eliminar(int id);
}
