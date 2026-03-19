package com.senai.prova.modulos.prato.dominio.service;

import com.senai.prova.modulos.prato.dominio.model.Prato;
import com.senai.prova.modulos.prato.dominio.repository.PratoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PratoService {

    private final PratoRepository repository;

    //Interface segregation e Inversão de dependencia
    /*
    * O Service depende da interface Repository, que é implementada apenas no Adapter que serve para orquestrar
    * a lógica complexa do banco de dados. Dessa forma, o service não precisa saber como as operações no banco são feitas
    * se algo mudar lá, aqui não faz diferença, já que o adapter serve como intermediário.
    *
    * Nesse caso a Segregação por Interfaxe foi aplicada para facilitar a Inversão de Dependência
    * */
    public PratoService(PratoRepository repository) {
        this.repository = repository;
    }

    public Prato save (Prato prato){
        return repository.save(prato);
    }
    
    public List<Prato> findAll(){
        return repository.findAll();
    }
    
    public Prato findById (Long id){
        return  repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prato não encontrado"));
    }
    
    public Prato update (Prato prato, Long id){
        Prato pratoNoSistema = findById(id);
        
        pratoNoSistema.setNome(prato.getNome());
        pratoNoSistema.setPreco(prato.getPreco());
        pratoNoSistema.setQuantidadeEmEstoque(prato.getQuantidadeEmEstoque());
        
        return repository.save(pratoNoSistema);
    }
    
    public void deleteById (Long id){
        repository.deleteById(id);
    }
}
