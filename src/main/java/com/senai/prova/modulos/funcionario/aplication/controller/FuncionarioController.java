package com.senai.prova.modulos.funcionario.aplication.controller;

import com.senai.prova.modulos.funcionario.aplication.view.FuncionarioView;
import com.senai.prova.apresentação.view.FuncionarioMenu;
import com.senai.prova.modulos.funcionario.dominio.service.FuncionarioService;


public class FuncionarioController {

    private final FuncionarioView menu;
    private final FuncionarioService service;

    public FuncionarioController(FuncionarioMenu menu, FuncionarioService service) {
        this.menu = menu;
        this.service = service;
    }

    public void funcionarioMenuPrincipal (){
        switch(menu.fucionarioMenu()){
            case "1" -> menu.listarFuncionarios(
                    service.findAll()
            );

            //case "2" ->
        }
    }


}
