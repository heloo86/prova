package com.senai.prova.infraestrutura.prato;

import com.senai.prova.modulos.prato.dominio.model.Prato;
import com.senai.prova.modulos.prato.dominio.repository.PratoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PratoRepositoryAdapter implements PratoRepository {

    private final PratoJpaRepository repository;

    public PratoRepositoryAdapter(PratoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Prato save(Prato prato) {
        return repository.save(prato) ;
    }

    @Override
    public List<Prato> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Prato> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
