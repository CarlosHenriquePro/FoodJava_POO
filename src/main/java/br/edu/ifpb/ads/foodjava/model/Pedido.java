package br.edu.ifpb.ads.foodjava.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Pedido {

    private String id;
    private LocalDateTime dataHora;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private double valorTotal;
    private StatusPedido status;

    public Pedido() {

        this.id = UUID.randomUUID().toString();

        this.dataHora = LocalDateTime.now();

        this.itens = new ArrayList<>();

        this.status =
                StatusPedido.AGUARDANDO_CONFIRMACAO;
    }

    public Pedido(Cliente cliente,
                  List<ItemPedido> itens) {

        this();

        this.cliente = cliente;
        this.itens = new ArrayList<>(itens);

        calcularValorTotal();
    }

    public void calcularValorTotal() {

        valorTotal = 0;

        for (ItemPedido item : itens) {

            valorTotal += item.calcularSubtotal();
        }
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = new ArrayList<>(itens);
        calcularValorTotal();
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }
}
