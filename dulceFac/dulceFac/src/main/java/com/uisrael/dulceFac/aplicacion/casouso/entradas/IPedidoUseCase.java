package com.uisrael.dulceFac.aplicacion.casouso.entradas;

import java.util.List;
import com.uisrael.dulceFac.dominio.entidades.Pedido;

public interface IPedidoUseCase {
    Pedido crear(Pedido pedido);
    Pedido obtenerPorId(int id);
    List<Pedido> listar();
    void eliminar(int id);
}
