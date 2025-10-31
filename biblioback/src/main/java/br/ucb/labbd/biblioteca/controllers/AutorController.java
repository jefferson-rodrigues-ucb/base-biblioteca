package br.ucb.labbd.biblioteca.controllers;

import br.ucb.labbd.biblioteca.entities.Autor;
import br.ucb.labbd.biblioteca.services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8000", methods = {org.springframework.web.bind.annotation.RequestMethod.GET})
@RequestMapping("api/autor")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @GetMapping
    public List<Autor> getAllAutor() {
        return autorService.findAll();
    }
}

/*
 * API
 */
