package com.example.orderup.modelDominio;

import java.io.Serializable;

public class PedidoProduto implements Serializable{
       private static final long serialVersionUID = 1L;
    private String Observacao;
    private int fk_Produto_IdProduto, fk_Pedido_IdPedido, Quantidade;
    private double precoUnitario;

    public PedidoProduto(String Observacao, int fk_Produto_IdProduto, int fk_Pedido_IdPedido, int Quantidade, double precoUnitario) {
        this.Observacao = Observacao;
        this.fk_Produto_IdProduto = fk_Produto_IdProduto;
        this.fk_Pedido_IdPedido = fk_Pedido_IdPedido;
        this.Quantidade = Quantidade;
        this.precoUnitario = precoUnitario;
    }

    public String getObservacao() {
        return Observacao;
    }

    public void setObservacao(String Observacao) {
        this.Observacao = Observacao;
    }

    public int getFk_Produto_IdProduto() {
        return fk_Produto_IdProduto;
    }

    public void setFk_Produto_IdProduto(int fk_Produto_IdProduto) {
        this.fk_Produto_IdProduto = fk_Produto_IdProduto;
    }

    public int getFk_Pedido_IdPedido() {
        return fk_Pedido_IdPedido;
    }

    public void setFk_Pedido_IdPedido(int fk_Pedido_IdPedido) {
        this.fk_Pedido_IdPedido = fk_Pedido_IdPedido;
    }

    public int getQuantidade() {
        return Quantidade;
    }

    public void setQuantidade(int Quantidade) {
        this.Quantidade = Quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    @Override
    public String toString() {
        return "contem{" + "Observacao=" + Observacao + ", fk_Produto_IdProduto=" + fk_Produto_IdProduto + ", fk_Pedido_IdPedido=" + fk_Pedido_IdPedido + ", Quantidade=" + Quantidade + ", precoUnitario=" + precoUnitario + '}';
    }
    
}
