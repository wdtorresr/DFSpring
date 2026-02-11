package com.uisrael.dulceFac.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.dulceFac.dominio.entidades.DetallePedido;
import com.uisrael.dulceFac.dominio.repositorios.IDetallePedidoRepositorio;
import com.uisrael.dulceFac.infraestructura.persistencia.mapeadores.IDetallePedidoJpaMapper;
import com.uisrael.dulceFac.infraestructura.repositorios.IDetallePedidoJpaRepositorio;

public class DetallePedidoRepositorioImpl implements IDetallePedidoRepositorio {

    private final IDetallePedidoJpaRepositorio jpaRepo;
    private final IDetallePedidoJpaMapper mapper;

    public DetallePedidoRepositorioImpl(IDetallePedidoJpaRepositorio jpaRepo, IDetallePedidoJpaMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper = mapper;
    }

    @Override
    public DetallePedido guardar(DetallePedido detalle) {
        var entity = mapper.toEntity(detalle);
        var saved = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<DetallePedido> buscarPorId(int id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<DetallePedido> listarTodos() {
        return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepo.deleteById(id);
    }
}
