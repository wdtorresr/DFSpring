package com.uisrael.dulceFac.aplicacion.casouso.entradas;

import java.util.List;
import com.uisrael.dulceFac.dominio.entidades.DetallePedido;

public interface IDetallePedidoUseCase {
    DetallePedido crear(DetallePedido detalle);
    DetallePedido obtenerPorId(int id);
    List<DetallePedido> listar();
    void eliminar(int id);
}
