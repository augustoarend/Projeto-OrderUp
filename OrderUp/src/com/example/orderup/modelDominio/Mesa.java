package com.example.orderup.modelDominio;

import java.io.Serializable;

public class Mesa implements Serializable{
       private static final long serialVersionUID = 1L;
    private int NumeroMesa, Disponibilidade;

    public Mesa(int NumeroMesa, int Disponibilidade) {
        this.NumeroMesa = NumeroMesa;
        this.Disponibilidade = Disponibilidade;
    }

    public int getNumeroMesa() {
        return NumeroMesa;
    }

    public void setNumeroMesa(int NumeroMesa) {
        this.NumeroMesa = NumeroMesa;
    }

    public int getDisponibilidade() {
        return Disponibilidade;
    }

    public void setDisponibilidade(int Disponibilidade) {
        this.Disponibilidade = Disponibilidade;
    }

    @Override
    public String toString() {
        return "mesa{" + "NumeroMesa=" + NumeroMesa + ", Disponibilidade=" + Disponibilidade + '}';
    }
    
    
}
