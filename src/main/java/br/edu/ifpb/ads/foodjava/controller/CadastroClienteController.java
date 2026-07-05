package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.DocumentoInvalidoException;
import br.edu.ifpb.ads.foodjava.exception.SenhaInvalidaException;
import br.edu.ifpb.ads.foodjava.exception.UsuarioDuplicadoException;
import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.repository.ClienteRepository;
import br.edu.ifpb.ads.foodjava.util.HashUtil;
import br.edu.ifpb.ads.foodjava.util.ValidadorCPF;

public class CadastroClienteController {

    private final ClienteRepository repository =
            new ClienteRepository();

    public void cadastrar(Cliente cliente)
            throws UsuarioDuplicadoException,
            DocumentoInvalidoException,
            SenhaInvalidaException {

        System.out.println(cliente.getCpf());
        System.out.println(ValidadorCPF.validar(cliente.getCpf()));

        if (!ValidadorCPF.validar(cliente.getCpf())) {

            throw new DocumentoInvalidoException(
                    "CPF inválido."
            );
        }

        validarSenha(cliente.getSenha());

        if (repository.existeEmail(
                cliente.getEmail())) {

            throw new UsuarioDuplicadoException(
                    "E-mail já cadastrado."
            );
        }

        if (repository.existeCpf(
                cliente.getCpf())) {

            throw new UsuarioDuplicadoException(
                    "CPF já cadastrado."
            );
        }

        cliente.setSenha(
                HashUtil.gerarHash(
                        cliente.getSenha()
                )
        );

        repository.adicionar(cliente);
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