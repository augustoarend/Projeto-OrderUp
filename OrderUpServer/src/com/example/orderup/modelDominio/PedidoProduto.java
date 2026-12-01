package com.example.orderup.modelDominio;

import java.io.Serializable;

/**
 * Representa um item dentro de um pedido, com produto, quantidade, preço unitário e observação.
 */
public class PedidoProduto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String Observacao;
    private int fk_Produto_IdProduto, fk_Pedido_IdPedido, Quantidade;
    private double precoUnitario;
    private String nomeProduto;
    
    public PedidoProduto(String Observacao, int fk_Produto_IdProduto, int fk_Pedido_IdPedido, int Quantidade, double precoUnitario) {
        this.Observacao = Observacao;
        this.fk_Produto_IdProduto = fk_Produto_IdProduto;
        this.fk_Pedido_IdPedido = fk_Pedido_IdPedido;
        this.Quantidade = Quantidade;
        this.precoUnitario = precoUnitario;
    }
    
    public PedidoProduto(int fk_Produto_IdProduto, String nomeProduto, double precoUnitario, int Quantidade) {
        this.fk_Produto_IdProduto = fk_Produto_IdProduto;
        this.nomeProduto = nomeProduto;
        this.precoUnitario = precoUnitario;
        this.Quantidade = Quantidade;
        this.Observacao = "";
        this.fk_Pedido_IdPedido = 0;
    }
    
    public PedidoProduto(String Observacao, int fk_Produto_IdProduto, int fk_Pedido_IdPedido, int Quantidade, double precoUnitario, String nomeProduto) {
        this.Observacao = Observacao;
        this.fk_Produto_IdProduto = fk_Produto_IdProduto;
        this.fk_Pedido_IdPedido = fk_Pedido_IdPedido;
        this.Quantidade = Quantidade;
        this.precoUnitario = precoUnitario;
        this.nomeProduto = nomeProduto;
    }

    // metodo para calcular o valor do subtotal do pedido por produto
    // Retorna o valor do atributo correspondente deste objeto.
    public double getSubtotal() {
        return precoUnitario * Quantidade;
    }

    // Getters e Setters
    // Retorna o valor do atributo correspondente deste objeto.
    public String getNomeProduto() {
        return nomeProduto;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getObservacao() {
        return Observacao;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setObservacao(String Observacao) {
        this.Observacao = Observacao;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getFk_Produto_IdProduto() {
        return fk_Produto_IdProduto;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setFk_Produto_IdProduto(int fk_Produto_IdProduto) {
        this.fk_Produto_IdProduto = fk_Produto_IdProduto;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getFk_Pedido_IdPedido() {
        return fk_Pedido_IdPedido;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setFk_Pedido_IdPedido(int fk_Pedido_IdPedido) {
        this.fk_Pedido_IdPedido = fk_Pedido_IdPedido;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getQuantidade() {
        return Quantidade;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setQuantidade(int Quantidade) {
        this.Quantidade = Quantidade;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public double getPrecoUnitario() {
        return precoUnitario;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    @Override
    // Retorna uma representação textual dos dados deste objeto.
    public String toString() {
        return "PedidoProduto{" + "nomeProduto='" + nomeProduto + '\'' + ", Quantidade=" + Quantidade + ", precoUnitario=" + precoUnitario + ", Observacao='" + Observacao + '\'' + '}';
    }
}