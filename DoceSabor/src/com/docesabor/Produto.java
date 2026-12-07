package com.docesabor;

public class Produto {
    private int id;
    private String nome;
    private String descricao;
    private double precoVenda;
    private boolean disponivel;

    public Produto(int id, String nome, String descricao, double precoVenda, boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.precoVenda = precoVenda;
        this.disponivel = disponivel;
    }

    public double calcularSubtotal(int qtd) {
        return this.precoVenda * qtd;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public double getPrecoVenda() { return precoVenda; }
}