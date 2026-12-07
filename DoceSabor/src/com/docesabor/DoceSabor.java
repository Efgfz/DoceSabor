package com.docesabor;

public class DoceSabor {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DOCESABOR - PROTÓTIPO ===");

        // Testando ingrediente e regra de estoque baixo
        Ingrediente farinha = new Ingrediente(1, "Farinha de Trigo", 3.0, "kg", 5.0);
        System.out.println("Ingrediente: " + farinha.getNome() + " (" + farinha.getQuantidade() + " " + farinha.getUnidadeMedida() + ")");
        
        if (farinha.verificarEstoqueBaixo()) {
            System.out.println("-> ALERTA: Estoque abaixo do mínimo permitido!\n");
        }

        // Testando produto e venda
        Produto bolo = new Produto(10, "Bolo de Chocolate", "Massa fofinha", 45.00, true);
        Venda venda1 = new Venda(1001, "06/12/2026", bolo, 2, "PIX");

        System.out.println(venda1.exibirResumoVenda());
        System.out.println("=====================================");
    }
}