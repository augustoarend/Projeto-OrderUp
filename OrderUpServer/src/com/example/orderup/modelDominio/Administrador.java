package com.example.orderup.modelDominio;

import java.io.Serializable;

public class Administrador implements Serializable {
       private static final long serialVersionUID = 1L;
    private String email, senha;
    private int id;

    // 1. Construtor padrão (vazio)
    public Administrador() {
    }

    // Construtor completo
    public Administrador(String email, String senha, int id) {
        this.email = email;
        this.senha = senha;
        this.id = id;
    }

    // Construtor rápido apenas com ID (muito útil para DAOs)
    public Administrador(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Método compatível com o chamado no GarcomDao
    public void setIdAdm(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Administrador{" + "email=" + email + ", senha=" + senha + ", id=" + id + '}';
    }
}