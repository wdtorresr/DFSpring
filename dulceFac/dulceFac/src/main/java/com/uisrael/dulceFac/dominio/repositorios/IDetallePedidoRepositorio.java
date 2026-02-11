package com.uisrael.dulceFac.dominio.repositorios;


import java.util.List;
import java.util.Optional;
import com.uisrael.dulceFac.dominio.entidades.DetallePedido;

public interface IDetallePedidoRepositorio {
    DetallePedido guardar(DetallePedido detalle);
    Optional<DetallePedido> buscarPorId(int id);
    List<DetallePedido> listarTodos();
    void eliminar(int id);
}
