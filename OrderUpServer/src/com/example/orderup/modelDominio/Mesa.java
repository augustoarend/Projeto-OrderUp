package com.example.orderup.modelDominio;

import java.io.Serializable;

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

    public Administrador getAdministrador() {
        return Administrador;
    }

    public void setAdministrador(Administrador Administrador) {
        this.Administrador = Administrador;
    }

    @Override
    public String toString() {
        return "Mesa{" + "NumeroMesa=" + NumeroMesa + ", Disponibilidade=" + Disponibilidade + ", Administrador=" + Administrador + '}';
    }

 
    
}
