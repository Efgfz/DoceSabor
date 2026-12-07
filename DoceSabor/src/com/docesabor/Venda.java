package com.docesabor;

public class Venda {
    private int id;
    private String dataVenda;
    private Produto produto;
    private int quantidadeVendida;
    private double valorTotal;
    private String formaPagamento;

    public Venda(int id, String dataVenda, Produto produto, int quantidadeVendida, String formaPagamento) {
        this.id = id;
        this.dataVenda = dataVenda;
        this.produto = produto;
        this.quantidadeVendida = quantidadeVendida;
        this.formaPagamento = formaPagamento;
        calcularValorTotal();
    }

    public final void calcularValorTotal() {
        if (this.produto != null) {
            this.valorTotal = this.produto.calcularSubtotal(this.quantidadeVendida);
        }
    }

    public String exibirResumoVenda() {
        return "Venda #" + id + " | Data: " + dataVenda +
               "\nProduto: " + produto.getNome() + " (x" + quantidadeVendida + ")" +
               "\nPagamento: " + formaPagamento +
               String.format("\nTotal: R$ %.2f", valorTotal);
    }
}