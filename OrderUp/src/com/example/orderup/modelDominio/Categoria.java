package com.example.orderup.modelDominio;

import java.io.Serializable;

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

    public Administrador getAdministrador() {
        return administrador;
    }

    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }

    @Override
    public String toString() {
        return "Categoria{" + "NomeCategoria=" + NomeCategoria + ", idCategoria=" + idCategoria + ", administrador=" + administrador + '}';
    }

}
