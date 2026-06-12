package com.geekstore.backend.model;

import lombok.Data;

@Data // O Lombok cria os Getters e Setters automaticamente para nós!
public class Produto {
    private Long id;
    private String nome;
    private double preco;
    private String imagem;
    private int quantidade;

    // Construtor para facilitar a criação dos produtos na mão por enquanto
    public Produto(Long id, String nome, double preco, String imagem, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.imagem = imagem;
        this.quantidade = quantidade;
    }
}