package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.CarrinhoVazioException;
import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.repository.PedidoRepository;
import br.edu.ifpb.ads.foodjava.model.Carrinho;
import br.edu.ifpb.ads.foodjava.model.ItemPedido;
import br.edu.ifpb.ads.foodjava.model.Produto;

import java.util.List;

public class CarrinhoController {

    private final PedidoRepository pedidoRepository;

    private final Carrinho carrinho;

    public CarrinhoController() {

        this.carrinho = new Carrinho();
        this.pedidoRepository = new PedidoRepository();
    }

    public void adicionarProduto(Produto produto,int quantidade) {

        if (produto == null) {
            return;
        }

        if (quantidade <= 0) {
            return;
        }

        carrinho.adicionarItem(produto, quantidade);
    }

    public void removerItem(ItemPedido item) {

        carrinho.removerItem(item);
    }

    public void limparCarrinho() {

        carrinho.limpar();
    }

    public double calcularTotal() {

        return carrinho.calcularTotal();
    }

    public List<ItemPedido> listarItens() {

        return carrinho.getItens();
    }

    public boolean estaVazio() {

        return carrinho.getItens().isEmpty();
    }

    public int quantidadeItens() {

        return carrinho.getItens().size();
    }

    public Carrinho getCarrinho() {

        return carrinho;
    }
    public Pedido confirmarPedido(Cliente cliente)
            throws CarrinhoVazioException {

        if (estaVazio()) {

            throw new CarrinhoVazioException(
                    "O carrinho está vazio."
            );
        }

        Pedido pedido = new Pedido(
                cliente,
                listarItens()
        );

        pedidoRepository.adicionar(pedido);

        limparCarrinho();

        return pedido;
    }

}