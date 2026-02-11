package com.uisrael.dulceFac.aplicacion.casouso.entradas;

import java.util.List;
import com.uisrael.dulceFac.dominio.entidades.Producto;

public interface IProductoUseCase {
    Producto crear(Producto producto);
    Producto obtenerPorId(int id);
    List<Producto> listar();
    void eliminar(int id);
}
