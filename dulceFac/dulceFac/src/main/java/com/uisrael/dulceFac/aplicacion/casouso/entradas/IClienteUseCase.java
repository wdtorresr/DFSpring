package com.uisrael.dulceFac.aplicacion.casouso.entradas;


import java.util.List;
import com.uisrael.dulceFac.dominio.entidades.Cliente;

public interface IClienteUseCase {
    Cliente crear(Cliente cliente);
    Cliente obtenerPorId(int id);
    List<Cliente> listar();
    void eliminar(int id);
}
