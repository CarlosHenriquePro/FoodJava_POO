package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.CancelamentoNaoPermitidoException;
import br.edu.ifpb.ads.foodjava.exception.StatusInvalidoException;
import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.model.ResumoDiario;
import br.edu.ifpb.ads.foodjava.model.StatusPedido;
import br.edu.ifpb.ads.foodjava.repository.PedidoRepository;

import java.util.ArrayList;
import java.util.List;

public class GerenteController {

    private final PedidoRepository pedidoRepository;

    public GerenteController() {

        this.pedidoRepository = new PedidoRepository();
    }


    public List<Pedido> listarTodosPedidos() {

        return pedidoRepository.listar();
    }


    public List<Pedido> filtrarPorStatus(StatusPedido status) {

        List<Pedido> lista = new ArrayList<>();

        for (Pedido pedido : pedidoRepository.listar()) {

            if (pedido.getStatus() == status) {

                lista.add(pedido);
            }
        }

        return lista;
    }


    public Pedido buscarPedido(String id) {

        return pedidoRepository.buscarPorId(id);
    }


    public void avancarStatus(String id)
            throws StatusInvalidoException {

        Pedido pedido = buscarPedido(id);

        if (pedido == null) {
            return;
        }

        switch (pedido.getStatus()) {

            case AGUARDANDO_CONFIRMACAO:

                pedido.setStatus(
                        StatusPedido.CONFIRMADO);
                break;

            case CONFIRMADO:

                pedido.setStatus(
                        StatusPedido.EM_PREPARO);
                break;

            case EM_PREPARO:

                pedido.setStatus(
                        StatusPedido.SAIU_PARA_ENTREGA);
                break;

            case SAIU_PARA_ENTREGA:

                pedido.setStatus(
                        StatusPedido.ENTREGUE);
                break;

            case ENTREGUE:

                throw new StatusInvalidoException(
                        "Pedido já entregue."
                );

            case CANCELADO:

                throw new StatusInvalidoException(
                        "Pedido cancelado não pode avançar."
                );
        }

        pedidoRepository.atualizar(pedido);
    }


    public void cancelarPedido(String id)
            throws CancelamentoNaoPermitidoException {

        Pedido pedido = buscarPedido(id);

        if (pedido == null) {
            return;
        }

        if (pedido.getStatus()
                != StatusPedido.AGUARDANDO_CONFIRMACAO) {

            throw new CancelamentoNaoPermitidoException(
                    "O pedido não pode mais ser cancelado."
            );
        }

        pedido.setStatus(StatusPedido.CANCELADO);

        pedidoRepository.atualizar(pedido);
    }


    public ResumoDiario gerarResumoDiario() {

        int totalPedidos = 0;

        double faturamento = 0;

        for (Pedido pedido : pedidoRepository.listar()) {

            totalPedidos++;

            if (pedido.getStatus()
                    != StatusPedido.CANCELADO) {

                faturamento +=
                        pedido.getValorTotal();
            }
        }

        return new ResumoDiario(
                totalPedidos,
                faturamento
        );
    }


    public double calcularFaturamento() {

        return gerarResumoDiario()
                .getFaturamento();
    }


    public int totalPedidos() {

        return gerarResumoDiario()
                .getTotalPedidos();
    }
}