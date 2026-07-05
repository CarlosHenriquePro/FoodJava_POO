package br.edu.ifpb.ads.foodjava.util;

public class ImagemUtil {
    private static final String PLACEHOLDER =
            "/images/placeholder.png";

    public static String obterImagem(
            String caminhoImagem) {

        if (caminhoImagem == null
                || caminhoImagem.isBlank()) {

            return PLACEHOLDER;
        }

        return caminhoImagem;
    }
}
