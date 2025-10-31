package br.ucb.labbd.biblioteca.repositories;

import br.ucb.labbd.biblioteca.entities.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Integer> {
    List<Autor> findByNome(String nome);
}

/*
 * MVC - Model
 * Trabalha com a persistência dos dados
 */
