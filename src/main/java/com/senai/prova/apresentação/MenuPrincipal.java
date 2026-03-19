package com.senai.prova.apresentação;

import com.senai.prova.apresentação.view.FuncionarioMenu;

import java.util.Scanner;

public class MenuPrincipal {

    private final Scanner scanner = new Scanner(System.in);

    private FuncionarioMenu funcionarioMenu;

    public void executar(){
        switch (exibirMenu()){
            case "1" -> funcionarioMenu.fucionarioMenu();
        }
    }

    public String exibirMenu (){
        String escolha;

        System.out.println("\n - TECHFOOD ERP - MENU PRINCIPAL -");
        System.out.println("1 - Gerenciar Funcionários (Ver/Contratar/Demitir/Editar)");
        System.out.println("2 - Pagamentos e Aumento Salarial");
        System.out.println("3 - Gerenciar Cardápio (Ver/Cadastrar/Excluir/Editar)");
        System.out.println("4 - Gerenciar Estoque (Entrada/Visualizar)");
        System.out.println("5 - REALIZAR VENDA (Presencial ou Delivery)");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");

        return escolha = scanner.nextLine();

    }
}
