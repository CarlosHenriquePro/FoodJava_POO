package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;

public class VerificadorPrimeiraExecucaoController {

    private final RestauranteRepository repository =
            new RestauranteRepository();

    public boolean primeiraExecucao() {

        return !repository
                .restauranteConfigurado();
    }
}