package com.senai.prova.infraestrutura.funcionario;

import com.senai.prova.modulos.funcionario.dominio.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioJpaRepository extends JpaRepository<Funcionario, Long> {
}
