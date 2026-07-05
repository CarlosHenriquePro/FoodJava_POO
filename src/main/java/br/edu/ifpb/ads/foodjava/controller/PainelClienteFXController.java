package br.edu.ifpb.ads.foodjava.controller;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.File;
import javafx.scene.effect.DropShadow;
import javafx.scene.shape.Circle;
import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;
import javafx.scene.layout.HBox;
import br.edu.ifpb.ads.foodjava.model.Carrinho;
import br.edu.ifpb.ads.foodjava.model.Categoria;
import br.edu.ifpb.ads.foodjava.model.ItemPedido;
import br.edu.ifpb.ads.foodjava.model.Produto;
import br.edu.ifpb.ads.foodjava.repository.ProdutoRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import br.edu.ifpb.ads.foodjava.exception.CarrinhoVazioException;
import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.event.ActionEvent;
import br.edu.ifpb.ads.foodjava.util.Sessao;

public class PainelClienteFXController implements Initializable {


    @FXML
    private Label lblNomeRestaurante;

    @FXML
    private ImageView imgLogo;

    @FXML
    private TextField txtPesquisar;

    @FXML
    private ComboBox<String> cbCategorias;

    @FXML
    private GridPane gridCardapio;

    @FXML
    private GridPane gridCarrinho;

    @FXML
    private Label lblTotal;

    @FXML
    private Button btnPesquisar;

    @FXML
    private Button btnFinalizarPedido;

    @FXML
    private Button btnLimparCarrinho;

    @FXML
    private Button btnHistorico;

    @FXML
    private Button btnConfiguracoes;

    @FXML
    private Button btnLogout;


    private Cliente clienteLogado;


    private final ProdutoRepository produtoRepository =
            new ProdutoRepository();


    private final PedidoController pedidoController =
            new PedidoController();


    private final Carrinho carrinho =
            new Carrinho();

    private List<Produto> produtos =
            new ArrayList<>();

    private final RestauranteRepository restauranteRepository =
            new RestauranteRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        aplicarLogoCircular();

        carregarRestaurante();

        carregarCategorias();

        carregarCardapio();

        atualizarCarrinho();

        atualizarTotal();

        clienteLogado = Sessao.getClienteLogado();

    }



    private void carregarCardapio() {

        produtos = produtoRepository.listarDisponiveis();

        gridCardapio.getChildren().clear();

        if (produtos.isEmpty()) {

            Label aviso = new Label("Nenhum produto disponível.");

            gridCardapio.add(aviso, 0, 0);

            return;
        }

        int coluna = 0;
        int linha = 0;

        for (Produto produto : produtos) {

            VBox card = criarCardProduto(produto);

            gridCardapio.add(card, coluna, linha);

            coluna++;

            if (coluna == 3) {

                coluna = 0;
                linha++;
            }
        }
    }

    private VBox criarCardProduto(Produto produto) {

        VBox card = new VBox();

        card.setSpacing(8);

        card.setPadding(new Insets(10));

        card.setPrefWidth(220);

        card.setPrefHeight(330);

        card.setStyle(
                "-fx-border-color: lightgray;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-background-color: white;"
        );

        ImageView imagem = new ImageView();

        imagem.setFitWidth(180);

        imagem.setFitHeight(140);

        imagem.setPreserveRatio(true);

        if (produto.getImagemPath() != null &&
                !produto.getImagemPath().isBlank()) {

            File arquivo = new File(produto.getImagemPath());

            if (arquivo.exists()) {

                imagem.setImage(

                        new Image(

                                arquivo.toURI().toString()

                        )

                );
            }
        }

        Label nome = new Label(produto.getNome());

        nome.setStyle(
                "-fx-font-size:17px;" +
                        "-fx-font-weight:bold;"
        );

        Label descricao = new Label(produto.getDescricao());

        descricao.setWrapText(true);

        Label categoria = new Label(
                produto.getCategoria().name()
        );

        Label preco = new Label(
                String.format("R$ %.2f", produto.getPreco())
        );

        preco.setStyle(
                "-fx-text-fill:green;" +
                        "-fx-font-size:16px;" +
                        "-fx-font-weight:bold;"
        );

        Button adicionar = new Button("Adicionar");

        adicionar.setMaxWidth(Double.MAX_VALUE);

        imagem.setStyle(
                "-fx-background-radius:8;"
        );

        adicionar.setOnAction(event -> adicionarProduto(produto));

        card.getChildren().addAll(

                imagem,
                nome,
                descricao,
                categoria,
                preco,
                adicionar
        );

        return card;
    }


    private void carregarCategorias() {

        List<String> categorias =
                new ArrayList<>();

        categorias.add("Todas");

        for (Categoria categoria : Categoria.values()) {

            categorias.add(categoria.name());
        }

        cbCategorias.setItems(
                FXCollections.observableArrayList(categorias)
        );

        cbCategorias.getSelectionModel()
                .selectFirst();
    }


    private void atualizarTotal() {

        lblTotal.setText(
                String.format(
                        "R$ %.2f",
                        carrinho.calcularTotal()
                )
        );
    }

    private void adicionarProduto(Produto produto) {

        carrinho.adicionarItem(produto, 1);

        atualizarCarrinho();

        atualizarTotal();
    }

    private void atualizarCarrinho() {

        gridCarrinho.getChildren().clear();

        int linha = 0;

        for (ItemPedido item : carrinho.getItens()) {

            HBox hBox = new HBox(10);

            Label descricao = new Label(

                    item.getQuantidade()

                            + "x "

                            + item.getProduto().getNome()

                            + " - "

                            + String.format(
                            "R$ %.2f",
                            item.calcularSubtotal()
                    )
            );

            Button btnMenos = new Button("-");

            Button btnMais = new Button("+");

            btnMenos.setOnAction(e -> {

                carrinho.diminuirQuantidade(
                        item.getProduto()
                );

                atualizarCarrinho();

                atualizarTotal();
            });

            btnMais.setOnAction(e -> {

                carrinho.adicionarItem(
                        item.getProduto(),
                        1
                );

                atualizarCarrinho();

                atualizarTotal();
            });

            hBox.getChildren().addAll(
                    descricao,
                    btnMenos,
                    btnMais
            );

            gridCarrinho.add(hBox, 0, linha);

            linha++;
        }
    }

    @FXML
    private void pesquisar(ActionEvent event) {

        String texto = "";

        if (txtPesquisar.getText() != null) {

            texto =
                    txtPesquisar
                            .getText()
                            .trim()
                            .toLowerCase();
        }

        String categoria =
                cbCategorias.getValue();

        gridCardapio.getChildren().clear();

        int coluna = 0;
        int linha = 0;

        for (Produto produto : produtoRepository.listarDisponiveis()) {

            boolean nomeOk =
                    produto.getNome()
                            .toLowerCase()
                            .contains(texto);

            boolean categoriaOk =
                    categoria.equals("Todas")
                            ||
                            produto.getCategoria()
                                    .name()
                                    .equals(categoria);

            if (nomeOk && categoriaOk) {

                VBox card =
                        criarCardProduto(produto);

                gridCardapio.add(card, coluna, linha);

                coluna++;

                if (coluna == 3) {

                    coluna = 0;

                    linha++;
                }
            }
        }

    }
    @FXML
    private void filtrarCategoria(ActionEvent event) {

        pesquisar(event);
    }
    @FXML
    private void limparCarrinho(ActionEvent event) {

        if (!carrinho.isVazio()) {

            carrinho.limpar();

            atualizarCarrinho();

            atualizarTotal();
        }
    }
    @FXML
    private void finalizarPedido(ActionEvent event) {

        try {
            Pedido pedido =
                    pedidoController.confirmarPedido(clienteLogado, carrinho);

            atualizarCarrinho();

            atualizarTotal();

            System.out.println(
                    "Pedido realizado com sucesso!"
            );

            System.out.println(
                    "ID: " + pedido.getId()
            );

        }

        catch (CarrinhoVazioException e) {

            System.out.println(
                    "Carrinho vazio."
            );
        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    private void abrirHistorico(ActionEvent event) {

        SceneManager.abrirHistorico();
    }

    @FXML
    private void abrirConfiguracoes(ActionEvent event) {

        System.out.println(
                "Tela de configurações será implementada."
        );
    }


    @FXML
    private void logout(ActionEvent event) {

        carrinho.limpar();

        atualizarCarrinho();

        atualizarTotal();

        SceneManager.abrirLogin();
    }
    private void carregarRestaurante() {

        Restaurante restaurante =
                restauranteRepository.carregar();

        if (restaurante == null) {

            return;
        }

        lblNomeRestaurante.setText(
                restaurante.getNomeFantasia()
        );

        String caminho =
                restaurante.getCaminhoLogo();

        if (caminho != null && !caminho.isBlank()) {

            File arquivo = new File(caminho);

            if (arquivo.exists()) {

                imgLogo.setImage(

                        new Image(
                                arquivo.toURI().toString()
                        )

                );
            }
        }
    }
    private void aplicarLogoCircular() {

        Circle clip = new Circle();

        clip.setRadius(40);

        clip.setCenterX(40);

        clip.setCenterY(40);

        imgLogo.setClip(clip);

        DropShadow sombra = new DropShadow();

        sombra.setRadius(10);

        imgLogo.setEffect(sombra);
    }

}