package com.uisrael.dulceFac.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.dulceFac.aplicacion.casouso.entradas.*;
import com.uisrael.dulceFac.aplicacion.casouso.impl.*;

import com.uisrael.dulceFac.dominio.repositorios.*;

import com.uisrael.dulceFac.infraestructura.persistencia.adaptadores.*;
import com.uisrael.dulceFac.infraestructura.persistencia.mapeadores.*;
import com.uisrael.dulceFac.infraestructura.repositorios.*;

@Configuration
public class ConfigGen {

    @Bean
    IClienteRepositorio clienteRepositorio(IClienteJpaRepositorio jpa, IClienteJpaMapper mapper) {
        return new ClienteRepositorioImpl(jpa, mapper);
    }

    @Bean
    IClienteUseCase clienteUseCase(IClienteRepositorio repo) {
        return new ClienteUseCaseImpl(repo);
    }

    @Bean
    IProductoRepositorio productoRepositorio(IProductoJpaRepositorio jpa, IProductoJpaMapper mapper) {
        return new ProductoRepositorioImpl(jpa, mapper);
    }

    @Bean
    IProductoUseCase productoUseCase(IProductoRepositorio repo) {
        return new ProductoUseCaseImpl(repo);
    }

    @Bean
    IPedidoRepositorio pedidoRepositorio(IPedidoJpaRepositorio jpa, IPedidoJpaMapper mapper) {
        return new PedidoRepositorioImpl(jpa, mapper);
    }

    @Bean
    IPedidoUseCase pedidoUseCase(IPedidoRepositorio repo) {
        return new PedidoUseCaseImpl(repo);
    }

    @Bean
    IDetallePedidoRepositorio detallePedidoRepositorio(IDetallePedidoJpaRepositorio jpa, IDetallePedidoJpaMapper mapper) {
        return new DetallePedidoRepositorioImpl(jpa, mapper);
    }

    @Bean
    IDetallePedidoUseCase detallePedidoUseCase(IDetallePedidoRepositorio repo) {
        return new DetallePedidoUseCaseImpl(repo);
    }

    @Bean
    IRutaRepositorio rutaRepositorio(IRutaJpaRepositorio jpa, IRutaJpaMapper mapper) {
        return new RutaRepositorioImpl(jpa, mapper);
    }

    @Bean
    IRutaUseCase rutaUseCase(IRutaRepositorio repo) {
        return new RutaUseCaseImpl(repo);
    }

    @Bean
    IEntregaRepositorio entregaRepositorio(IEntregaJpaRepositorio jpa, IEntregaJpaMapper mapper) {
        return new EntregaRepositorioImpl(jpa, mapper);
    }

    @Bean
    IEntregaUseCase entregaUseCase(IEntregaRepositorio repo) {
        return new EntregaUseCaseImpl(repo);
    }
}
