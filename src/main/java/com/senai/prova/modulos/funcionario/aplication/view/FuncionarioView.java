package com.senai.prova.modulos.funcionario.aplication.view;

import com.senai.prova.modulos.funcionario.dominio.model.Funcionario;

import java.util.List;

public interface FuncionarioView {

    public String fucionarioMenu ();
    public void listarFuncionarios(List<Funcionario> funcionarios);
    public Funcionario contratar ();

}
