package br.edu.ifpb.ads.foodjava.model;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {

    private List<ItemPedido> itens;

    public Carrinho() {

        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Produto produto,
                              int quantidade) {

        for (ItemPedido item : itens) {

            if (item.getProduto().getNome()
                    .equalsIgnoreCase(produto.getNome())) {

                item.setQuantidade(
                        item.getQuantidade() + quantidade
                );

                return;
            }
        }

        itens.add(
                new ItemPedido(
                        produto,
                        quantidade
                )
        );
    }

    public void diminuirQuantidade(Produto produto) {

        for (int i = 0; i < itens.size(); i++) {

            ItemPedido item = itens.get(i);

            if (item.getProduto().getNome()
                    .equalsIgnoreCase(produto.getNome())) {

                if (item.getQuantidade() > 1) {

                    item.setQuantidade(
                            item.getQuantidade() - 1
                    );

                } else {

                    itens.remove(i);
                }

                return;
            }
        }
    }

    public void removerItem(ItemPedido item) {

        itens.remove(item);
    }

    public double calcularTotal() {

        double total = 0;

        for (ItemPedido item : itens) {

            total += item.calcularSubtotal();
        }

        return total;
    }

    public void limpar() {

        itens.clear();
    }

    public List<ItemPedido> getItens() {
        return new ArrayList<>(itens);
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }

    public boolean isVazio() {
        return itens == null || itens.isEmpty();
    }

}