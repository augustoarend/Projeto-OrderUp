package com.example.orderup.modelDominio;

import java.io.Serializable;

public class Categoria implements Serializable{
       private static final long serialVersionUID = 1L;
    private String NomeCategoria;
    private int idCategoria;

    public Categoria(String NomeCategoria) {
        this.NomeCategoria = NomeCategoria;
    }

    public Categoria(String NomeCategoria, int idCategoria) {
        this.NomeCategoria = NomeCategoria;
        this.idCategoria = idCategoria;
    }

    public String getNomeCategoria() {
        return NomeCategoria;
    }

    public void setNomeCategoria(String NomeCategoria) {
        this.NomeCategoria = NomeCategoria;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return "categoria{" + "NomeCategoria=" + NomeCategoria + ", idCategoria=" + idCategoria + '}';
    }
}