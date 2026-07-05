package br.edu.ifpb.ads.foodjava.exception;

public class CarrinhoVazioException extends RuntimeException {

    public CarrinhoVazioException() {
        super("Não é possível confirmar pedido: carrinho vazio.");
    }

    public CarrinhoVazioException(String message) {
        super(message);
    }
}



