package br.edu.ifpb.ads.foodjava.repository;

import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.util.GsonFactory;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository implements Repository<Cliente> {

    private static final String ARQUIVO =
            "src/main/resources/data/clientes.json";

    private final Gson gson =
            GsonFactory.getGson();

    private List<Cliente> clientes;

    public ClienteRepository() {

        clientes = carregar();
    }

    public void adicionar(Cliente cliente) {

        clientes.add(cliente);

        salvar();
    }

    @Override
    public void salvar() {

        try (Writer writer =
                     new FileWriter(ARQUIVO)) {

            gson.toJson(clientes, writer);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    @Override
    public List<Cliente> listar() {

        return clientes;
    }

    private List<Cliente> carregar() {

        try {

            File arquivo =
                    new File(ARQUIVO);

            if (!arquivo.exists()) {

                return new ArrayList<>();
            }

            Reader reader =
                    new FileReader(arquivo);

            Type tipo =
                    new TypeToken<List<Cliente>>() {}.getType();

            List<Cliente> lista =
                    gson.fromJson(reader, tipo);

            return lista != null
                    ? lista
                    : new ArrayList<>();

        } catch (Exception e) {

            return new ArrayList<>();
        }
    }
    public Cliente buscarPorEmail(String email) {

        for (Cliente cliente : clientes) {

            if (cliente.getEmail().equalsIgnoreCase(email)) {
                return cliente;
            }
        }

        return null;
    }

    public boolean existeEmail(String email) {

        return buscarPorEmail(email) != null;
    }

    public boolean existeCpf(String cpf) {

        for (Cliente cliente : clientes) {

            if (cliente.getCpf().equals(cpf)) {
                return true;
            }

        }

        return false;
    }
}
