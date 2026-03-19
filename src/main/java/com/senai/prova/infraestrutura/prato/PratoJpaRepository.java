package com.senai.prova.infraestrutura.prato;

import com.senai.prova.modulos.funcionario.dominio.model.Funcionario;
import com.senai.prova.modulos.prato.dominio.model.Prato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PratoJpaRepository extends JpaRepository<Prato, Long> {
}
