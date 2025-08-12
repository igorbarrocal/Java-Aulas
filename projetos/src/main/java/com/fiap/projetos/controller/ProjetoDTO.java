package com.fiap.projetos.controller;

import java.time.LocalDate;

public class ProjetoDTO {
    private int id;
    private String nome;
    private String responsavel;
    private int horasEstimadas;

    public ProjetoDTO(int id, String nome, String responsavel, int horasEstimadas) {
        this.id = id;
        this.nome = nome;
        this.responsavel = responsavel;
        this.horasEstimadas = horasEstimadas;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setDataCriacao(LocalDate now) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDataCriacao'");
    }

}
