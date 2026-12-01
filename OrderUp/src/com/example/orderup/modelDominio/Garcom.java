package com.example.orderup.modelDominio;

import java.io.Serializable;


/**
 *
 * @author User
 */
/**
 * Representa os dados de um garçom e sua associação com o administrador responsável.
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

    // Retorna o valor do atributo correspondente deste objeto.
    public String getCpf() {
        return Cpf;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setCpf(String Cpf) {
        this.Cpf = Cpf;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getSenha() {
        return Senha;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setSenha(String Senha) {
        this.Senha = Senha;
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
        return "Garcom{" + "Cpf=" + Cpf + ", Senha=" + Senha + ", Nome=" + Nome + ", administrador=" + administrador + '}';
    }
}