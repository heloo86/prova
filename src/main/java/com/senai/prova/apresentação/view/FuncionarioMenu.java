package com.senai.prova.apresentação.view;

import com.senai.prova.modulos.funcionario.aplication.view.FuncionarioView;
import com.senai.prova.modulos.funcionario.dominio.model.Funcionario;

import java.util.List;
import java.util.Scanner;

public class FuncionarioMenu implements FuncionarioView {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public String fucionarioMenu(){
        System.out.println("1-Listar \n 2-Contratar \n 3-Demitir \n 4-Editar");
        String escolha = scanner.nextLine();

        return escolha;
    }

    @Override
    public void listarFuncionarios(List<Funcionario> funcionarios){
        for (Funcionario funcionario: funcionarios ){
            System.out.println(funcionario);
        }
    }

    @Override
    public Funcionario contratar (){

        System.out.println("Nome: ");
        String nome = scanner.nextLine();

        System.out.println("Cargo: ");
        String cargo = scanner.nextLine();

        System.out.println("Salario: ");
        Double salario = scanner.nextDouble();

        return new Funcionario(nome, cargo, salario);
    }
}
