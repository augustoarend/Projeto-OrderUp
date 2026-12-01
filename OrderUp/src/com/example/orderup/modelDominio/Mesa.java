package com.example.orderup.modelDominio;

import java.io.Serializable;

/**
 * Representa uma mesa do estabelecimento e sua situação de disponibilidade.
 */
public class Mesa implements Serializable{
    private static final long serialVersionUID = 1L;
    private int NumeroMesa, Disponibilidade;
    private Administrador Administrador; // para fazer a fk do adm

    public Mesa() {}
    
    public Mesa(int NumeroMesa, int Disponibilidade) {
        this.NumeroMesa = NumeroMesa;
        this.Disponibilidade = Disponibilidade;
    }
  
    public Mesa(int NumeroMesa, int Disponibilidade, Administrador Administrador) {
        this.NumeroMesa = NumeroMesa;
        this.Disponibilidade = Disponibilidade;
        this.Administrador = Administrador;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getNumeroMesa() {
        return NumeroMesa;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setNumeroMesa(int NumeroMesa) {
        this.NumeroMesa = NumeroMesa;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getDisponibilidade() {
        return Disponibilidade;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setDisponibilidade(int Disponibilidade) {
        this.Disponibilidade = Disponibilidade;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public Administrador getAdministrador() {
        return Administrador;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setAdministrador(Administrador Administrador) {
        this.Administrador = Administrador;
    }

    @Override
    // Retorna uma representação textual dos dados deste objeto.
    public String toString() {
        return "Mesa{" + "NumeroMesa=" + NumeroMesa + ", Disponibilidade=" + Disponibilidade + ", Administrador=" + Administrador + '}';
    }

 
    
}
