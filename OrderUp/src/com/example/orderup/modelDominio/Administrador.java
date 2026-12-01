package com.example.orderup.modelDominio;

import java.io.Serializable;

/**
 * Representa os dados de um administrador do sistema e pode ser transferido entre cliente e servidor.
 */
public class Administrador implements Serializable {

    private static final long serialVersionUID = 1L;
    private String email, senha;
    private int id;

    public Administrador(String email, String senha, int id) {
        this.email = email;
        this.senha = senha;
        this.id = id;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getEmail() {
        return email;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setEmail(String email) {
        this.email = email;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getSenha() {
        return senha;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setSenha(String senha) {
        this.senha = senha;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getId() {
        return id;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setId(int id) {
        this.id = id;
    }

    @Override
    // Retorna uma representação textual dos dados deste objeto.
    public String toString() {
        return "Administrador{" + "email=" + email + ", senha=" + senha + ", id=" + id + '}';
    }

}
