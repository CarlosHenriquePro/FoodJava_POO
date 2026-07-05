package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.model.Categoria;
import br.edu.ifpb.ads.foodjava.model.Produto;
import br.edu.ifpb.ads.foodjava.repository.ProdutoRepository;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableCell;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;

public class GerenciamentoCardapioFXController implements Initializable {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtPreco;

    @FXML
    private ComboBox<Categoria> cbCategoria;

    @FXML
    private TextArea txtDescricao;

    @FXML
    private ImageView imgProduto;

    @FXML
    private CheckBox chkDisponivel;

    @FXML
    private TableView<Produto> tabelaProdutos;

    @FXML
    private TableColumn<Produto, String> colNome;

    @FXML
    private TableColumn<Produto, Categoria> colCategoria;

    @FXML
    private TableColumn<Produto, Double> colPreco;

    @FXML
    private TableColumn<Produto, Boolean> colDisponivel;

    @FXML
    private Button btnSalvar;

    @FXML
    private Button btnEditar;

    @FXML
    private Button btnExcluir;

    @FXML
    private Button btnLimpar;

    @FXML
    private Button btnAtualizar;

    private final ProdutoRepository repository =
            new ProdutoRepository();

    @Override
    public void initialize(URL url,
                           ResourceBundle resourceBundle) {

        cbCategoria.setItems(
                FXCollections.observableArrayList(
                        Categoria.values()
                )
        );

        configurarTabela();

        atualizarTabela();
    }

    private void configurarTabela() {

        colNome.setCellValueFactory(
                new PropertyValueFactory<>("nome"));

        colCategoria.setCellValueFactory(
                new PropertyValueFactory<>("categoria"));

        colPreco.setCellValueFactory(
                new PropertyValueFactory<>("preco"));

        colPreco.setCellFactory(col -> new TableCell<Produto, Double>() {
            @Override
            protected void updateItem(Double preco, boolean empty) {

                super.updateItem(preco, empty);

                if (empty || preco == null) {

                    setText(null);

                } else {

                    setText(String.format("%.2f", preco));
                }
            }
        });

        colDisponivel.setCellValueFactory(
                new PropertyValueFactory<>("disponivel"));
    }

    private void atualizarTabela() {

        tabelaProdutos.getItems().clear();

        tabelaProdutos.setItems(

                FXCollections.observableArrayList(

                        repository.listar()

                )
        );

        tabelaProdutos.refresh();
    }

    @FXML
    private void salvar() {

        try {

            Produto produto = new Produto();

            produto.setNome(
                    txtNome.getText()
            );

            produto.setDescricao(
                    txtDescricao.getText()
            );

            produto.setPreco(
                    Double.parseDouble(
                            txtPreco.getText()
                    )
            );

            produto.setCategoria(
                    cbCategoria.getValue()
            );

            produto.setDisponivel(
                    chkDisponivel.isSelected()
            );

            produto.setImagemPath(
                    caminhoImagem
            );

            repository.adicionar(produto);

            atualizarTabela();

            limparCampos();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    private void editar() {

        Produto selecionado =
                tabelaProdutos.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            return;
        }

        selecionado.setNome(txtNome.getText());
        selecionado.setDescricao(txtDescricao.getText());
        selecionado.setPreco(Double.parseDouble(txtPreco.getText()));
        selecionado.setCategoria(cbCategoria.getValue());
        selecionado.setDisponivel(chkDisponivel.isSelected());
        selecionado.setImagemPath(caminhoImagem);

        repository.salvar();

        atualizarTabela();

        tabelaProdutos.refresh();

        limparCampos();
    }

    @FXML
    private void excluir() {

        Produto produto =
                tabelaProdutos.getSelectionModel()
                        .getSelectedItem();

        if (produto == null) {

            return;
        }

        repository.remover(
                produto.getNome()
        );

        atualizarTabela();

        limparCampos();
    }

    @FXML
    private void atualizar() {

        atualizarTabela();
    }

    @FXML
    private void limparCampos() {

        txtNome.clear();

        txtPreco.clear();

        txtDescricao.clear();

        imgProduto.setImage(null);

        caminhoImagem = null;

        chkDisponivel.setSelected(true);

        cbCategoria.getSelectionModel().clearSelection();
    }

    @FXML
    private void selecionarProduto() {

        Produto produto =
                tabelaProdutos.getSelectionModel()
                        .getSelectedItem();

        if (produto == null) {

            return;
        }

        txtNome.setText(
                produto.getNome()
        );

        txtPreco.setText(
                String.valueOf(
                        produto.getPreco()
                )
        );

        txtDescricao.setText(
                produto.getDescricao()
        );

        caminhoImagem = produto.getImagemPath();

        if (caminhoImagem != null &&
                !caminhoImagem.isBlank()) {

            File arquivo = new File(caminhoImagem);

            if (arquivo.exists()) {

                imgProduto.setImage(

                        new Image(

                                arquivo.toURI().toString()

                        )

                );
            }
        }

        chkDisponivel.setSelected(
                produto.isDisponivel()
        );

        cbCategoria.setValue(
                produto.getCategoria()
        );
    }

    @FXML
    private void voltar() {

        SceneManager.abrirPainelGerente();
    }

    @FXML
    private void logout() {

        SceneManager.abrirLogin();
    }
    private String caminhoImagem;

    @FXML
    private void selecionarImagem() {

        FileChooser chooser = new FileChooser();

        chooser.setTitle("Selecionar imagem");

        chooser.getExtensionFilters().add(

                new FileChooser.ExtensionFilter(

                        "Imagens",

                        "*.png",

                        "*.jpg",

                        "*.jpeg"

                )

        );

        File arquivo = chooser.showOpenDialog(

                btnSalvar.getScene().getWindow()

        );

        if (arquivo != null) {

            caminhoImagem = arquivo.getAbsolutePath();

            imgProduto.setImage(

                    new Image(

                            arquivo.toURI().toString()

                    )

            );
        }
    }

}