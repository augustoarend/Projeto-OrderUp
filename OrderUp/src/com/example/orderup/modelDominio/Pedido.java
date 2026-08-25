package com.example.orderup.modelDominio;

import java.io.Serializable;
import java.time.LocalDate;

public class Pedido implements Serializable {
       private static final long serialVersionUID = 1L;

    private String Status, fk_Garcom_Cpf;
    private int idPedido, fk_Mesa_NumeroMesa;
    private double ValorTotal;
    private LocalDate data;

    public Pedido(String Status, String fk_Garcom_Cpf, int idPedido, int fk_Mesa_NumeroMesa, double ValorTotal, LocalDate data) {
        this.Status = Status;
        this.fk_Garcom_Cpf = fk_Garcom_Cpf;
        this.idPedido = idPedido;
        this.fk_Mesa_NumeroMesa = fk_Mesa_NumeroMesa;
        this.ValorTotal = ValorTotal;
        this.data = data;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public String getFk_Garcom_Cpf() {
        return fk_Garcom_Cpf;
    }

    public void setFk_Garcom_Cpf(String fk_Garcom_Cpf) {
        this.fk_Garcom_Cpf = fk_Garcom_Cpf;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getFk_Mesa_NumeroMesa() {
        return fk_Mesa_NumeroMesa;
    }

    public void setFk_Mesa_NumeroMesa(int fk_Mesa_NumeroMesa) {
        this.fk_Mesa_NumeroMesa = fk_Mesa_NumeroMesa;
    }

    public double getValorTotal() {
        return ValorTotal;
    }

    public void setValorTotal(double ValorTotal) {
        this.ValorTotal = ValorTotal;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Pedido{" + "Status=" + Status + ", fk_Garcom_Cpf=" + fk_Garcom_Cpf + ", idPedido=" + idPedido + ", fk_Mesa_NumeroMesa=" + fk_Mesa_NumeroMesa + ", ValorTotal=" + ValorTotal + ", data=" + data + '}';
    }

}
