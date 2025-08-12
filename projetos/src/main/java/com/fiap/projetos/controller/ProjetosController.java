package com.fiap.projetos.controller;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.fiap.projetos.Componente;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/projetos")
public class ProjetosController {

    private static Map<Integer, ProjetoDTO> projetos = new HashMap<>();

    @Autowired
    private Componente componente;

    public ProjetosController() {
        projetos.put(1, new ProjetoDTO(1, "TESTE 1", "XXXX", 900));
        projetos.put(2, new ProjetoDTO(2, "TESTE 2", "XXXX", 800));
    }

    @GetMapping
    public Map<Integer, ProjetoDTO> listar() {
        return projetos;
    }

    @GetMapping("/{id}")
    public ProjetoDTO byId(@PathVariable Integer id) {
        return projetos.get(id);
    }

    @PostMapping
    public ResponseEntity<ProjetoDTO> criar(@RequestBody ProjetoDTO projeto) {
        projeto.setDataCriacao(LocalDate.now());
        projetos.put(projeto.getId(), projeto);
        return new ResponseEntity<ProjetoDTO>(projeto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjetoDTO> alterar(@PathVariable Integer id, @RequestBody ProjetoDTO projeto) {
        if (projetos.get(id) != null) {
            projetos.put(id, projeto);
            return new ResponseEntity<ProjetoDTO>(projeto, HttpStatus.OK);
        }
        return new ResponseEntity<ProjetoDTO>(projeto, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        if (projetos.get(id) != null) {
           projetos.remove(id);
           return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    


}
