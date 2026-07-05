package br.edu.ifpb.ads.foodjava.repository;

import br.edu.ifpb.ads.foodjava.model.Produto;
import br.edu.ifpb.ads.foodjava.util.GsonFactory;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ProdutoRepository
        implements Repository<Produto> {

    private static final String ARQUIVO =
            "src/main/resources/data/cardapio.json";

    private final Gson gson =
            GsonFactory.getGson();

    private List<Produto> produtos;

    public ProdutoRepository() {

        produtos = carregar();
    }

    public void adicionar(Produto produto) {

        produtos.add(produto);

        salvar();
    }

    @Override
    public void salvar() {

        try (Writer writer =
                     new FileWriter(ARQUIVO)) {

            gson.toJson(produtos, writer);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    @Override
    public List<Produto> listar() {

        return produtos;
    }

    private List<Produto> carregar() {

        try {

            File arquivo =
                    new File(ARQUIVO);

            if (!arquivo.exists()) {

                return new ArrayList<>();
            }

            Reader reader =
                    new FileReader(arquivo);

            Type tipo =
                    new TypeToken<List<Produto>>() {}.getType();

            List<Produto> lista =
                    gson.fromJson(reader, tipo);

            return lista != null
                    ? lista
                    : new ArrayList<>();

        } catch (Exception e) {

            return new ArrayList<>();
        }
    }
    public Produto buscarPorNome(String nome) {

        for (Produto produto : produtos) {

            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }

        return null;
    }
    public boolean existeProduto(String nome) {

        return buscarPorNome(nome) != null;
    }
    public void atualizar(Produto produtoAtualizado) {

        for (int i = 0; i < produtos.size(); i++) {

            Produto produto = produtos.get(i);

            if (produto.getNome()
                    .equalsIgnoreCase(
                            produtoAtualizado.getNome())) {

                produtos.set(i, produtoAtualizado);

                salvar();

                return;
            }
        }
    }
    public void remover(String nome) {

        produtos.removeIf(produto ->
                produto.getNome()
                        .equalsIgnoreCase(nome));

        salvar();
    }
    public List<Produto> listarDisponiveis() {

        List<Produto> lista =
                new ArrayList<>();

        for (Produto produto : produtos) {

            if (produto.isDisponivel()) {

                lista.add(produto);
            }
        }

        return lista;
    }
}
