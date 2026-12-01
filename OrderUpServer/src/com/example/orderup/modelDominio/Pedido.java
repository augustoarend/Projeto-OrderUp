package com.example.orderup.modelDominio;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Representa um pedido, incluindo status, mesa, garçom responsável, data e valor total.
 */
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
    private int numeroPedido;
    // Construtor completo (com numeroPedido)

    public Pedido(String Status, String fk_Garcom_Cpf, int idPedido, int fk_Mesa_NumeroMesa, double ValorTotal, LocalDate data, int numeroPedido) {
        this.Status = Status;
        this.fk_Garcom_Cpf = fk_Garcom_Cpf;
        this.idPedido = idPedido;
        this.fk_Mesa_NumeroMesa = fk_Mesa_NumeroMesa;
        this.ValorTotal = ValorTotal;
        this.data = data;
        this.numeroPedido = numeroPedido;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getNumeroPedido() {
        return numeroPedido;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getStatus() {
        return Status;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setStatus(String Status) {
        this.Status = Status;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public String getFk_Garcom_Cpf() {
        return fk_Garcom_Cpf;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setFk_Garcom_Cpf(String fk_Garcom_Cpf) {
        this.fk_Garcom_Cpf = fk_Garcom_Cpf;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getIdPedido() {
        return idPedido;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public int getFk_Mesa_NumeroMesa() {
        return fk_Mesa_NumeroMesa;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setFk_Mesa_NumeroMesa(int fk_Mesa_NumeroMesa) {
        this.fk_Mesa_NumeroMesa = fk_Mesa_NumeroMesa;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public double getValorTotal() {
        return ValorTotal;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setValorTotal(double ValorTotal) {
        this.ValorTotal = ValorTotal;
    }

    // Retorna o valor do atributo correspondente deste objeto.
    public LocalDate getData() {
        return data;
    }

    // Atualiza o atributo correspondente deste objeto com o valor recebido.
    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    // Retorna uma representação textual dos dados deste objeto.
    public String toString() {
        return "Pedido{" + "Status=" + Status + ", fk_Garcom_Cpf=" + fk_Garcom_Cpf + ", idPedido=" + idPedido + ", fk_Mesa_NumeroMesa=" + fk_Mesa_NumeroMesa + ", ValorTotal=" + ValorTotal + ", data=" + data + '}';
    }

}
