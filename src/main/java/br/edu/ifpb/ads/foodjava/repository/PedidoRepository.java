package br.edu.ifpb.ads.foodjava.repository;

import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.util.GsonFactory;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepository
        implements Repository<Pedido> {

    private static final String ARQUIVO =
            "src/main/resources/data/pedidos.json";

    private final Gson gson =
            GsonFactory.getGson();

    private List<Pedido> pedidos;

    public PedidoRepository() {

        pedidos = carregar();
    }

    public void adicionar(Pedido pedido) {

        pedidos.add(pedido);

        salvar();
    }

    @Override
    public void salvar() {

        try (Writer writer =
                     new FileWriter(ARQUIVO)) {

            gson.toJson(pedidos, writer);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    @Override
    public List<Pedido> listar() {

        pedidos = carregar();

        return pedidos;
    }

    private List<Pedido> carregar() {

        try {

            File arquivo =
                    new File(ARQUIVO);

            if (!arquivo.exists()) {

                return new ArrayList<>();
            }

            Reader reader =
                    new FileReader(arquivo);

            Type tipo =
                    new TypeToken<List<Pedido>>() {}.getType();

            List<Pedido> lista =
                    gson.fromJson(reader, tipo);

            return lista != null
                    ? lista
                    : new ArrayList<>();

        } catch (Exception e) {

            return new ArrayList<>();
        }
    }
    public Pedido buscarPorId(String id) {

        pedidos = carregar();

        for (Pedido pedido : pedidos) {

            if (pedido.getId().equals(id)) {

                return pedido;
            }
        }

        return null;
    }
    public void atualizar(Pedido pedidoAtualizado) {

        for (int i = 0; i < pedidos.size(); i++) {

            Pedido pedido = pedidos.get(i);

            if (pedido.getId().equals(pedidoAtualizado.getId())) {

                pedidos.set(i, pedidoAtualizado);

                salvar();

                return;
            }
        }
    }
    public List<Pedido> listarPorCliente(String email) {

        pedidos = carregar();

        List<Pedido> lista = new ArrayList<>();

        for (Pedido pedido : pedidos) {

            if (pedido.getCliente() != null &&
                    pedido.getCliente().getEmail()
                            .equalsIgnoreCase(email)) {

                lista.add(pedido);
            }
        }

        return lista;
    }
    public int quantidadePedidos() {

        return pedidos.size();
    }
    public void remover(String id) {

        pedidos.removeIf(pedido ->
                pedido.getId().equals(id));

        salvar();
    }

}
