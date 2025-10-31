package br.ucb.labbd.biblioteca.services;

import br.ucb.labbd.biblioteca.entities.Autor;
import br.ucb.labbd.biblioteca.repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> findAll() {
        return autorRepository.findAll();
    }

    public List<Autor> findByNome(String nome) {
        return autorRepository.findByNome(nome);
    }
}

/*
 * MVC - Control
 * Implementação da regra de negócio
 */
