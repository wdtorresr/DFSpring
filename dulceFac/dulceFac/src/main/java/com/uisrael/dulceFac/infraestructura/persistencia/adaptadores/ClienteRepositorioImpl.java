package com.uisrael.dulceFac.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.dulceFac.dominio.entidades.Cliente;
import com.uisrael.dulceFac.dominio.repositorios.IClienteRepositorio;
import com.uisrael.dulceFac.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.dulceFac.infraestructura.repositorios.IClienteJpaRepositorio;

public class ClienteRepositorioImpl implements IClienteRepositorio {

    private final IClienteJpaRepositorio jpaRepo;
    private final IClienteJpaMapper mapper;

    public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepo, IClienteJpaMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper = mapper;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        var entity = mapper.toEntity(cliente);
        var saved = jpaRepo.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Cliente> buscarPorId(int id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Cliente> listarTodos() {
        return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(int id) {
        jpaRepo.deleteById(id);
    }
}
