package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.model.Gerente;
import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.repository.ClienteRepository;
import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;
import br.edu.ifpb.ads.foodjava.util.HashUtil;

public class AuthController {

    private final ClienteRepository clienteRepository =
            new ClienteRepository();

    private final RestauranteRepository restauranteRepository =
            new RestauranteRepository();

    public Object login(String email,
                        String senha) {

        Cliente cliente =
                clienteRepository.buscarPorEmail(email);

        String senhaHash =
                HashUtil.gerarHash(senha);

        if (cliente != null &&
                cliente.getSenha().equals(senhaHash)) {

            return cliente;
        }

        Restaurante restaurante =
                restauranteRepository.carregar();

        if (restaurante != null) {

            Gerente gerente =
                    restaurante.getGerente();

            if (gerente.getEmail().equalsIgnoreCase(email)
                    && gerente.getSenha().equals(senhaHash)) {

                return gerente;
            }
        }

        return null;
    }
}
