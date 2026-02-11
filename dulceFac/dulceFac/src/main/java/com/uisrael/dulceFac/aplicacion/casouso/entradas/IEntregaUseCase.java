package com.uisrael.dulceFac.aplicacion.casouso.entradas;

import java.util.List;
import com.uisrael.dulceFac.dominio.entidades.Entrega;

public interface IEntregaUseCase {
    Entrega crear(Entrega entrega);
    Entrega obtenerPorId(int id);
    List<Entrega> listar();
    void eliminar(int id);
}
