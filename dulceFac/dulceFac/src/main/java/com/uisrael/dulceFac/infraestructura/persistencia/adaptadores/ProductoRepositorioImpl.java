package com.uisrael.dulceFac.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.dulceFac.dominio.entidades.Producto;
import com.uisrael.dulceFac.dominio.repositorios.IProductoRepositorio;
import com.uisrael.dulceFac.infraestructura.persistencia.mapeadores.IProductoJpaMapper;
import com.uisrael.dulceFac.infraestructura.repositorios.IProductoJpaRepositorio;

public class ProductoRepositorioImpl implements IProductoRepositorio {

    private final IProductoJpaRepositorio jpaRepo;
    private final IProductoJpaMapper mapper;

    public ProductoRepositorioImpl(IProductoJpaRepositorio jpaRepo, IProductoJpaMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper = mapper;
    }

    @Override
    public Producto guardar(Producto producto) {
        var entity = mapper.toEntity(producto);
        var saved = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Producto> buscarPorId(int id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Producto> listarTodos() {
        return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepo.deleteById(id);
    }
}
