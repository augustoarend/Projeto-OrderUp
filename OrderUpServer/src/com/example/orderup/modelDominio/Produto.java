package com.example.orderup.modelDominio;

import java.io.Serializable;

/**
 * Representa um produto do cardápio, incluindo descrição, preço, imagem e categoria.
 */
public class Produto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String Nome, Descricao;
    private int idProduto, fk_Categoria_idCategoria;
    private double Valor;
    private byte[] Imagem;
    private Administrador administrador;

    public Produto(String Nome, String Descricao, int idProduto, int fk_Categoria_idCategoria, double Valor, byte[] Imagem) {
        this.Nome = Nome;
        this.Descricao = Descricao;
        this.idProduto = idProduto;
        this.fk_Categoria_idCategoria = fk_Categoria_idCategoria;
        this.Valor = Valor;
        this.Imagem = Imagem;
    }

    public Produto(String Nome, String Descricao, int idProduto, int fk_Categoria_idCategoria, double Valor, byte[] Imagem, Administrador administrador) {
        this.Nome = Nome;
        this.Descricao = Descricao;
        this.idProduto = idProduto;
        this.fk_Categoria_idCategoria = fk_Categoria_idCategoria;
        this.Valor = Valor;
        this.Imagem = Imagem;
        this.administrador = administrador;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getNome() {
        return Nome;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getDescricao() {
        return Descricao;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setDescricao(String Descricao) {
        this.Descricao = Descricao;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getIdProduto() {
        return idProduto;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getFk_Categoria_idCategoria() {
        return fk_Categoria_idCategoria;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setFk_Categoria_idCategoria(int fk_Categoria_idCategoria) {
        this.fk_Categoria_idCategoria = fk_Categoria_idCategoria;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public double getValor() {
        return Valor;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setValor(double Valor) {
        this.Valor = Valor;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public byte[] getImagem() {
        return Imagem;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setImagem(byte[] Imagem) {
        this.Imagem = Imagem;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public Administrador getAdministrador() {
        return administrador;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }

    @Override
    // Retorna uma representação textual dos dados deste objeto.
    public String toString() {
        return "Produto{" + "Nome=" + Nome + ", Descricao=" + Descricao + ", idProduto=" + idProduto + ", fk_Categoria_idCategoria=" + fk_Categoria_idCategoria + ", Valor=" + Valor + ", Imagem=" + Imagem + ", administrador=" + administrador + '}';
    }

}
