package com.uisrael.dulceFac.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.dulceFac.dominio.entidades.Pedido;
import com.uisrael.dulceFac.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.dulceFac.infraestructura.persistencia.mapeadores.IPedidoJpaMapper;
import com.uisrael.dulceFac.infraestructura.repositorios.IPedidoJpaRepositorio;

public class PedidoRepositorioImpl implements IPedidoRepositorio {

    private final IPedidoJpaRepositorio jpaRepo;
    private final IPedidoJpaMapper mapper;

    public PedidoRepositorioImpl(IPedidoJpaRepositorio jpaRepo, IPedidoJpaMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper = mapper;
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        var entity = mapper.toEntity(pedido);
        var saved = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Pedido> buscarPorId(int id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Pedido> listarTodos() {
        return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepo.deleteById(id);
    }
}
