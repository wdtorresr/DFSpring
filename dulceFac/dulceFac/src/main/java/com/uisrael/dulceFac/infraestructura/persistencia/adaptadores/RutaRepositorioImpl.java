package com.uisrael.dulceFac.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.dulceFac.dominio.entidades.Ruta;
import com.uisrael.dulceFac.dominio.repositorios.IRutaRepositorio;
import com.uisrael.dulceFac.infraestructura.persistencia.mapeadores.IRutaJpaMapper;
import com.uisrael.dulceFac.infraestructura.repositorios.IRutaJpaRepositorio;

public class RutaRepositorioImpl implements IRutaRepositorio {

    private final IRutaJpaRepositorio jpaRepo;
    private final IRutaJpaMapper mapper;

    public RutaRepositorioImpl(IRutaJpaRepositorio jpaRepo, IRutaJpaMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper = mapper;
    }

    @Override
    public Ruta guardar(Ruta ruta) {
        var entity = mapper.toEntity(ruta);
        var saved = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Ruta> buscarPorId(int id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Ruta> listarTodos() {
        return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepo.deleteById(id);
    }
}
