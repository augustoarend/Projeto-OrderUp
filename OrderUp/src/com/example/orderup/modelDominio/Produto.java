package com.example.orderup.modelDominio;

import java.io.Serializable;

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

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getDescricao() {
        return Descricao;
    }

    public void setDescricao(String Descricao) {
        this.Descricao = Descricao;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public int getFk_Categoria_idCategoria() {
        return fk_Categoria_idCategoria;
    }

    public void setFk_Categoria_idCategoria(int fk_Categoria_idCategoria) {
        this.fk_Categoria_idCategoria = fk_Categoria_idCategoria;
    }

    public double getValor() {
        return Valor;
    }

    public void setValor(double Valor) {
        this.Valor = Valor;
    }

    public byte[] getImagem() {
        return Imagem;
    }

    public void setImagem(byte[] Imagem) {
        this.Imagem = Imagem;
    }

    public Administrador getAdministrador() {
        return administrador;
    }

    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }

    @Override
    public String toString() {
        return "Produto{" + "Nome=" + Nome + ", Descricao=" + Descricao + ", idProduto=" + idProduto + ", fk_Categoria_idCategoria=" + fk_Categoria_idCategoria + ", Valor=" + Valor + ", Imagem=" + Imagem + ", administrador=" + administrador + '}';
    }

}
