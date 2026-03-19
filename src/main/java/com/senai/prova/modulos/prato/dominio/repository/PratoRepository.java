package com.senai.prova.modulos.prato.dominio.repository;

import com.senai.prova.modulos.prato.dominio.model.Prato;

import java.util.List;
import java.util.Optional;

public interface PratoRepository {

    public Prato save (Prato prato);
    public List<Prato> findAll ();
    public Optional<Prato> findById (Long id);
    public void deleteById (Long id);
}
