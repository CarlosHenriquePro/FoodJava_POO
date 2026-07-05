package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.ArquivoImportacaoException;
import br.edu.ifpb.ads.foodjava.model.*;
import br.edu.ifpb.ads.foodjava.util.GsonFactory;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import br.edu.ifpb.ads.foodjava.exception.ItemVinculadoException;
import br.edu.ifpb.ads.foodjava.exception.PrecoInvalidoException;
import br.edu.ifpb.ads.foodjava.model.ItemPedido;
import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.model.Produto;
import br.edu.ifpb.ads.foodjava.model.StatusPedido;
import br.edu.ifpb.ads.foodjava.repository.PedidoRepository;
import br.edu.ifpb.ads.foodjava.repository.ProdutoRepository;

import java.util.List;

public class CardapioController {

    private final ProdutoRepository produtoRepository;
    private final PedidoRepository pedidoRepository;

    public CardapioController() {

        this.produtoRepository = new ProdutoRepository();
        this.pedidoRepository = new PedidoRepository();
    }

    public void cadastrarProduto(Produto produto)
            throws PrecoInvalidoException {

        validarPreco(produto);

        produtoRepository.adicionar(produto);
    }

    public void editarProduto(Produto produto)
            throws PrecoInvalidoException {

        validarPreco(produto);

        produtoRepository.atualizar(produto);
    }

    public void excluirProduto(String nomeProduto)
            throws ItemVinculadoException {

        if (produtoEstaVinculado(nomeProduto)) {

            throw new ItemVinculadoException(
                    "Não é possível excluir o produto. " +
                            "Ele está vinculado a pedidos em aberto."
            );
        }

        produtoRepository.remover(nomeProduto);
    }

    public void ativarProduto(String nomeProduto) {

        Produto produto =
                produtoRepository.buscarPorNome(nomeProduto);

        if (produto != null) {

            produto.setDisponivel(true);

            produtoRepository.atualizar(produto);
        }
    }

    public void desativarProduto(String nomeProduto) {

        Produto produto =
                produtoRepository.buscarPorNome(nomeProduto);

        if (produto != null) {

            produto.setDisponivel(false);

            produtoRepository.atualizar(produto);
        }
    }

    public Produto buscarProduto(String nome) {

        return produtoRepository.buscarPorNome(nome);
    }

    public List<Produto> listarProdutos() {

        return produtoRepository.listar();
    }

    public List<Produto> listarProdutosDisponiveis() {

        return produtoRepository.listarDisponiveis();
    }

    private boolean produtoEstaVinculado(
            String nomeProduto) {

        List<Pedido> pedidos =
                pedidoRepository.listar();

        for (Pedido pedido : pedidos) {

            StatusPedido status =
                    pedido.getStatus();

            if (status == StatusPedido.ENTREGUE
                    || status == StatusPedido.CANCELADO) {

                continue;
            }

            for (ItemPedido item :
                    pedido.getItens()) {

                if (item.getProduto()
                        .getNome()
                        .equalsIgnoreCase(nomeProduto)) {

                    return true;
                }
            }
        }

        return false;
    }

    private void validarPreco(Produto produto)
            throws PrecoInvalidoException {

        if (produto.getPreco() <= 0) {

            throw new PrecoInvalidoException(
                    "O preço deve ser maior que zero."
            );
        }
    }
    public ResultadoImportacao importarCardapio(
            String caminhoArquivo)
            throws ArquivoImportacaoException {

        File arquivo =
                new File(caminhoArquivo);

        if (!arquivo.exists()) {

            throw new ArquivoImportacaoException(
                    "Arquivo não encontrado."
            );
        }

        if (arquivo.length() == 0) {

            throw new ArquivoImportacaoException(
                    "Arquivo vazio."
            );
        }

        ResultadoImportacao resultado =
                new ResultadoImportacao();

        try {

            Gson gson =
                    GsonFactory.getGson();

            Reader reader =
                    new FileReader(arquivo);

            CardapioImportacaoDTO dto =
                    gson.fromJson(
                            reader,
                            CardapioImportacaoDTO.class
                    );

            if (dto == null ||
                    dto.getCardapio() == null) {

                throw new ArquivoImportacaoException(
                        "Estrutura JSON inválida."
                );
            }

            int linha = 1;

            for (ProdutoImportado item :
                    dto.getCardapio()) {

                try {

                    validarProdutoImportado(item);

                    Produto produto =
                            converter(item);

                    produtoRepository
                            .adicionar(produto);

                    resultado.setRegistrosImportados(
                            resultado.getRegistrosImportados() + 1
                    );

                } catch (Exception e) {

                    resultado.adicionarErro(
                            "Registro "
                                    + linha
                                    + ": "
                                    + e.getMessage()
                    );
                }

                linha++;
            }

            return resultado;

        } catch (ArquivoImportacaoException e) {

            throw e;

        } catch (Exception e) {

            throw new ArquivoImportacaoException(
                    "Erro ao processar arquivo JSON."
            );
        }
    }
    private void validarProdutoImportado(
            ProdutoImportado item)
            throws Exception {

        if (item.getNome() == null
                || item.getNome().isBlank()) {

            throw new Exception(
                    "Nome obrigatório."
            );
        }

        if (item.getDescricao() == null
                || item.getDescricao().isBlank()) {

            throw new Exception(
                    "Descrição obrigatória."
            );
        }

        if (item.getPreco() == null
                || item.getPreco() <= 0) {

            throw new Exception(
                    "Preço inválido."
            );
        }

        if (item.getCategoria() == null) {

            throw new Exception(
                    "Categoria obrigatória."
            );
        }

        try {

            Categoria.valueOf(
                    item.getCategoria()
            );

        } catch (Exception e) {

            throw new Exception(
                    "Categoria desconhecida."
            );
        }
    }
    private Produto converter(
            ProdutoImportado item) {

        return new Produto(
                item.getNome(),
                item.getDescricao(),
                item.getPreco(),
                Categoria.valueOf(
                        item.getCategoria()
                ),
                item.getDisponivel() != null
                        ? item.getDisponivel()
                        : true,
                item.getImagemPath()
        );
    }
}