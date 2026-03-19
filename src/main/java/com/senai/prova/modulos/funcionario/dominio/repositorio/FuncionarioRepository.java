package com.senai.prova.modulos.funcionario.dominio.repositorio;

import com.senai.prova.modulos.funcionario.dominio.model.Funcionario;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

//Interface Segregation e Open Closed
public interface FuncionarioRepository {

    public Funcionario save (Funcionario funcionario);
    public List<Funcionario> findAll ();
    public Optional<Funcionario> findById (Long id);
    public void deleteById (Long id);
}
