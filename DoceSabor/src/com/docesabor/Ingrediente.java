package com.docesabor;

public class Ingrediente {
    private int id;
    private String nome;
    private double quantidade;
    private String unidadeMedida;
    private double estoqueMinimo;

    public Ingrediente(int id, String nome, double quantidade, String unidadeMedida, double estoqueMinimo) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.unidadeMedida = unidadeMedida;
        this.estoqueMinimo = estoqueMinimo;
    }

    public boolean verificarEstoqueBaixo() {
        return this.quantidade <= this.estoqueMinimo;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getQuantidade() { return quantidade; }
    public String getUnidadeMedida() { return unidadeMedida; }
    public double getEstoqueMinimo() { return estoqueMinimo; }
}