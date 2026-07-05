package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.DocumentoInvalidoException;
import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;
import br.edu.ifpb.ads.foodjava.util.ValidadorCNPJ;

public class RestauranteController {

    private final RestauranteRepository repository =
            new RestauranteRepository();

    public void salvar(Restaurante restaurante)
            throws DocumentoInvalidoException {

        if (!ValidadorCNPJ.validar(restaurante.getCnpj())) {

            throw new DocumentoInvalidoException(
                    "CNPJ inválido."
            );
        }

        repository.salvar(restaurante);
    }

    public Restaurante carregar() {

        return repository.carregar();
    }

}
