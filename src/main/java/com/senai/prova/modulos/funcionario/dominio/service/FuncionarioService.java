package com.senai.prova.modulos.funcionario.dominio.service;

import com.senai.prova.modulos.funcionario.dominio.model.Funcionario;
import com.senai.prova.modulos.funcionario.dominio.repositorio.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    //Interface segregation e Inversão de dependencia
    /*
    * O Service depende da interface Repository, que é implementada apenas no Adapter que serve para orquestrar
    * a lógica complexa do banco de dados. Dessa forma, o service não precisa saber como as operações no banco são feitas
    * se algo mudar lá, aqui não faz diferença, já que o adapter serve como intermediário.
    *
    * Nesse caso a Segregação por Interfaxe foi aplicada para facilitar a Inversão de Dependência
    * */
    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public Funcionario save (Funcionario funcionario){
        return repository.save(funcionario);
    }

    public List<Funcionario> findAll(){
        return repository.findAll();
    }

    public Funcionario findById (Long id){
        return  repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionario não encontrado"));
    }

    public Funcionario update (Funcionario funcionario, Long id){
        Funcionario funcionarioNoSistema = findById(id);

        funcionarioNoSistema.setNome(funcionario.getNome());
        funcionarioNoSistema.setCargo(funcionario.getCargo());
        funcionarioNoSistema.setSalario(funcionario.getSalario());

        return repository.save(funcionarioNoSistema);
    }

    public void deleteById (Long id){
        repository.deleteById(id);
    }
}
