package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.DocumentoInvalidoException;
import br.edu.ifpb.ads.foodjava.exception.SenhaInvalidaException;
import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;
import br.edu.ifpb.ads.foodjava.util.HashUtil;
import br.edu.ifpb.ads.foodjava.util.ValidadorCNPJ;

public class ConfiguracaoInicialController {

    private final RestauranteRepository repository =
            new RestauranteRepository();

    public void configurar(
            Restaurante restaurante)
            throws DocumentoInvalidoException,
            SenhaInvalidaException {

        if (!ValidadorCNPJ.validar(
                restaurante.getCnpj())) {

            throw new DocumentoInvalidoException(
                    "CNPJ inválido."
            );
        }

        String senha = restaurante.getGerente().getSenha();

        validarSenha(senha);

        restaurante.getGerente().setSenha(HashUtil.gerarHash(senha));

        repository.salvar(restaurante);

    }

    private void validarSenha(String senha)
            throws SenhaInvalidaException {

        if (senha.length() < 8) {

            throw new SenhaInvalidaException(
                    "Senha deve possuir pelo menos 8 caracteres."
            );
        }

        if (!senha.matches(".*\\d.*")) {

            throw new SenhaInvalidaException(
                    "Senha deve possuir pelo menos um número."
            );
        }
    }

}
