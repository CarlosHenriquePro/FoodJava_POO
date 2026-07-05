package br.edu.ifpb.ads.foodjava.model;

import java.util.List;

public class CardapioImportacaoDTO {

    private List<ProdutoImportado> cardapio;

    public List<ProdutoImportado> getCardapio() {
        return cardapio;
    }

    public void setCardapio(List<ProdutoImportado> cardapio) {
        this.cardapio = cardapio;
    }
}