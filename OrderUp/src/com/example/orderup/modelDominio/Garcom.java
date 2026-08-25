package com.example.orderup.modelDominio;

import java.io.Serializable;


/**
 *
 * @author User
 */
public class Garcom implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String Cpf, Senha, Nome;
    private Administrador administrador; // Associação com o Administrador

    // Construtor vazio (útil para instanciação simples)
    public Garcom() {
    }

    // Construtor antigo mantido para retrocompatibilidade
    public Garcom(String Cpf, String Senha, String Nome) {
        this.Cpf = Cpf;
        this.Senha = Senha;
        this.Nome = Nome;
    }

    // Novo Construtor completo com o Administrador
    public Garcom(String Cpf, String Senha, String Nome, Administrador administrador) {
        this.Cpf = Cpf;
        this.Senha = Senha;
        this.Nome = Nome;
        this.administrador = administrador;
    }

    public String getCpf() {
        return Cpf;
    }

    public void setCpf(String Cpf) {
        this.Cpf = Cpf;
    }

    public String getSenha() {
        return Senha;
    }

    public void setSenha(String Senha) {
        this.Senha = Senha;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public Administrador getAdministrador() {
        return administrador;
    }

    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }

    @Override
    public String toString() {
        return "Garcom{" + "Cpf=" + Cpf + ", Senha=" + Senha + ", Nome=" + Nome + ", administrador=" + administrador + '}';
    }
}