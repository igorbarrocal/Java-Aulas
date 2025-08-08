package com.fiap.projetos.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/projetos")
public class ProjetosController {
    public List <Object> listar(){
        return new ArrayList<>();
    }
}
