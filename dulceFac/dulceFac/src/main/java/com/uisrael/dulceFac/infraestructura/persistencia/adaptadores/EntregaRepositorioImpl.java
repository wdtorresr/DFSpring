package com.uisrael.dulceFac.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.dulceFac.dominio.entidades.Entrega;
import com.uisrael.dulceFac.dominio.repositorios.IEntregaRepositorio;
import com.uisrael.dulceFac.infraestructura.persistencia.mapeadores.IEntregaJpaMapper;
import com.uisrael.dulceFac.infraestructura.repositorios.IEntregaJpaRepositorio;

public class EntregaRepositorioImpl implements IEntregaRepositorio {

    private final IEntregaJpaRepositorio jpaRepo;
    private final IEntregaJpaMapper mapper;

    public EntregaRepositorioImpl(IEntregaJpaRepositorio jpaRepo, IEntregaJpaMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper = mapper;
    }

    @Override
    public Entrega guardar(Entrega entrega) {
        var entity = mapper.toEntity(entrega);
        var saved = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Entrega> buscarPorId(int id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Entrega> listarTodos() {
        return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepo.deleteById(id);
    }
}
