package com.example.orderup.modelDominio;

import java.io.Serializable;

/**
 * Representa uma categoria de produtos cadastrada por um administrador.
 */
public class Categoria implements Serializable {

    private static final long serialVersionUID = 1L;
    private String NomeCategoria;
    private int idCategoria;
    private Administrador administrador;

    public Categoria(String NomeCategoria) {
        this.NomeCategoria = NomeCategoria;
    }

    public Categoria(String NomeCategoria, int idCategoria, Administrador administrador) {
        this.NomeCategoria = NomeCategoria;
        this.idCategoria = idCategoria;
        this.administrador = administrador;
    }

    public Categoria(String NomeCategoria, Administrador administrador) {
        this.NomeCategoria = NomeCategoria;
        this.administrador = administrador;
    }

    public Categoria(String NomeCategoria, int idCategoria) {
        this.NomeCategoria = NomeCategoria;
        this.idCategoria = idCategoria;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getNomeCategoria() {
        return NomeCategoria;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setNomeCategoria(String NomeCategoria) {
        this.NomeCategoria = NomeCategoria;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getIdCategoria() {
        return idCategoria;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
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
        return "Categoria{" + "NomeCategoria=" + NomeCategoria + ", idCategoria=" + idCategoria + ", administrador=" + administrador + '}';
    }

}
