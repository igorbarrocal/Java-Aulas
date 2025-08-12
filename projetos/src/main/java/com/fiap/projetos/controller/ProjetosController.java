package com.fiap.projetos.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/projetos")
public class ProjetosController {

    private static Map<Integer, Projeto> projetos = new HashMap<>();

    public ProjetosController() {
        projetos.put(1, new Projeto(1, "TESTE 1", "XXXX", 900));
        projetos.put(2, new Projeto(2, "TESTE 2", "XXXX", 800));
    }

    @GetMapping
    public Map<Integer, Projeto> listar() {
        return projetos;
    }

    @GetMapping("/{id}")
    public Projeto byId(@PathVariable Integer id) {
        return projetos.get(id);
    }

    @PostMapping
    public ResponseEntity<Projeto> criar(@RequestBody Projeto projeto) {
        projetos.put(projeto.id, projeto);
        return new ResponseEntity<Projeto>(projeto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Projeto> alterar(@PathVariable Integer id, @RequestBody Projeto projeto) {
        if (projetos.get(id) != null) {
            projetos.put(id, projeto);
            return new ResponseEntity<Projeto>(projeto, HttpStatus.OK);
        }
        return new ResponseEntity<Projeto>(projeto, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        if (projetos.get(id) != null) {
           projetos.remove(id);
           return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    record Projeto(int id, String nome, String responsavel, int horasEstimadas){}
}
