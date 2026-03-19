package com.senai.prova.infraestrutura.funcionario;

import com.senai.prova.modulos.funcionario.dominio.model.Funcionario;
import com.senai.prova.modulos.funcionario.dominio.repositorio.FuncionarioRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class FuncionarioRepositoryAdapter implements FuncionarioRepository {

    // Single Reponsability
    private final FuncionarioJpaRepository repository;

    public FuncionarioRepositoryAdapter(FuncionarioJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Funcionario save(Funcionario funcionario) {
        return repository.save(funcionario) ;
    }

    @Override
    public List<Funcionario> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Funcionario> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
