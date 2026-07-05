package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.CancelamentoNaoPermitidoException;
import br.edu.ifpb.ads.foodjava.exception.CarrinhoVazioException;
import br.edu.ifpb.ads.foodjava.exception.ExclusaoNaoPermitidaException;
import br.edu.ifpb.ads.foodjava.exception.StatusInvalidoException;
import br.edu.ifpb.ads.foodjava.model.Carrinho;
import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.model.StatusPedido;
import br.edu.ifpb.ads.foodjava.repository.PedidoRepository;

import java.util.List;

public class PedidoController {

    private final PedidoRepository pedidoRepository;

    public PedidoController() {

        this.pedidoRepository = new PedidoRepository();
    }


    public List<Pedido> listarTodos() {

        return pedidoRepository.listar();
    }


    public Pedido buscarPorId(String id) {

        return pedidoRepository.buscarPorId(id);
    }


    public List<Pedido> listarHistorico(Cliente cliente) {

        if (cliente == null) {
            return List.of();
        }

        return pedidoRepository.listarPorCliente(
                cliente.getEmail()
        );
    }


    public int quantidadePedidos() {

        return pedidoRepository.quantidadePedidos();
    }
    public void cancelarPedido(String id)
            throws CancelamentoNaoPermitidoException {

        Pedido pedido =
                buscarPorId(id);

        if (pedido == null) {
            return;
        }

        if (pedido.getStatus()
                != StatusPedido.AGUARDANDO_CONFIRMACAO) {

            throw new CancelamentoNaoPermitidoException(
                    "Só é possível cancelar pedidos aguardando confirmação."
            );
        }

        pedido.setStatus(
                StatusPedido.CANCELADO);

        pedidoRepository.atualizar(pedido);
    }

    public void atualizarPedido(Pedido pedido) {

        if (pedido != null) {

            pedidoRepository.atualizar(pedido);
        }
    }


    public boolean existePedido(String id) {

        return buscarPorId(id) != null;
    }
    public void avancarStatus(String id)



            throws StatusInvalidoException {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return;
        }

        StatusPedido statusAtual =
                pedido.getStatus();

        if (pedido.getStatus() ==
                StatusPedido.AGUARDANDO_CONFIRMACAO) {

            throw new StatusInvalidoException(
                    "Não é possível avançar o status sem antes confirmar o pedido."
            );
        }

        switch (statusAtual) {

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
                        "O pedido já foi entregue."
                );

            case CANCELADO:

                throw new StatusInvalidoException(
                        "Pedidos cancelados não podem mudar de status."
                );
        }

        pedidoRepository.atualizar(pedido);
    }
    public boolean podeCancelar(String id) {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return false;
        }

        return pedido.getStatus()
                == StatusPedido.AGUARDANDO_CONFIRMACAO;
    }
    public boolean pedidoFinalizado(String id) {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return false;
        }

        return pedido.getStatus()
                == StatusPedido.ENTREGUE;
    }
    public boolean pedidoCancelado(String id) {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return false;
        }

        return pedido.getStatus()
                == StatusPedido.CANCELADO;
    }

    public Pedido confirmarPedido(Cliente cliente,
                                  Carrinho carrinho)
            throws CarrinhoVazioException {

        if (cliente == null) {

            throw new IllegalArgumentException(
                    "Cliente não informado."
            );
        }

        if (carrinho == null || carrinho.isVazio()) {

            throw new CarrinhoVazioException();
        }

        Pedido pedido = new Pedido(
                cliente,
                carrinho.getItens()
        );

        pedidoRepository.adicionar(pedido);

        carrinho.limpar();

        return pedido;
    }

    public void aceitarPedido(String id)
            throws StatusInvalidoException {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return;
        }

        if (pedido.getStatus() != StatusPedido.AGUARDANDO_CONFIRMACAO) {

            throw new StatusInvalidoException(
                    "O pedido deve estar aguardando confirmação para ser confirmado."
            );
        }

        pedido.setStatus(StatusPedido.CONFIRMADO);

        pedidoRepository.atualizar(pedido);
    }

    public void excluirPedido(String id)
            throws ExclusaoNaoPermitidaException {

        Pedido pedido =
                pedidoRepository.buscarPorId(id);

        if (pedido == null) {

            return;
        }

        if (pedido.getStatus() != StatusPedido.ENTREGUE &&
                pedido.getStatus() != StatusPedido.CANCELADO) {

            throw new ExclusaoNaoPermitidaException(
                    "Somente pedidos entregues ou cancelados podem ser excluídos."
            );
        }

        pedidoRepository.remover(id);
    }
    public void cancelarPedidoGerente(String id)
            throws CancelamentoNaoPermitidoException {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return;
        }

        if (pedido.getStatus() != StatusPedido.AGUARDANDO_CONFIRMACAO) {

            throw new CancelamentoNaoPermitidoException(
                    "O pedido não pode mais ser cancelado porque já foi confirmado."
            );
        }

        pedido.setStatus(StatusPedido.CANCELADO);

        pedidoRepository.atualizar(pedido);
    }

    public void cancelarPedidoCliente(String id)
            throws CancelamentoNaoPermitidoException {

        Pedido pedido = buscarPorId(id);

        if (pedido == null) {
            return;
        }

        if (pedido.getStatus() != StatusPedido.AGUARDANDO_CONFIRMACAO) {

            throw new CancelamentoNaoPermitidoException(
                    "O pedido não pode mais ser cancelado, pois já foi aceito pelo restaurante."
            );
        }

        pedido.setStatus(StatusPedido.CANCELADO);

        pedidoRepository.atualizar(pedido);
    }

}
