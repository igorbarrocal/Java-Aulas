package com.fiap.projetos.controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/projetos")
public class ProjetosController {

    private static Map<Integer, Projeto> projetos = new HashMap<>();

    // Listar todos os projetos
    @GetMapping
    public Collection<Projeto> listar() {
        return projetos.values();
    }

    // Buscar projeto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Projeto> byId(@PathVariable Integer id) {
        Projeto projeto = projetos.get(id);
        if (projeto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(projeto);
    }

    // Criar novo projeto
    @PostMapping
    public ResponseEntity<Projeto> criar(@RequestBody Projeto projeto) {
        projetos.put(projeto.id(), projeto);
        return ResponseEntity.status(HttpStatus.CREATED).body(projeto);
    }

    // Alterar projeto existente
    @PutMapping("/{id}")
    public ResponseEntity<Projeto> alterar(@PathVariable Integer id, @RequestBody Projeto projeto) {
        if (!projetos.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        // Mantém o mesmo ID e atualiza os demais dados
        Projeto atualizado = new Projeto(id, projeto.nome(), projeto.responsavel(), projeto.horasEstimadas());
        projetos.put(id, atualizado);
        return ResponseEntity.ok(atualizado);
    }

    // Definição do record Projeto
    record Projeto(int id, String nome, String responsavel, int horasEstimadas) {}
}
