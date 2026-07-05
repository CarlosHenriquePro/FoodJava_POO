package br.edu.ifpb.ads.foodjava.controller;

import javafx.scene.control.Alert;
import javafx.scene.shape.Circle;
import br.edu.ifpb.ads.foodjava.exception.CancelamentoNaoPermitidoException;
import br.edu.ifpb.ads.foodjava.exception.StatusInvalidoException;
import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.TableCell;
import br.edu.ifpb.ads.foodjava.model.ItemPedido;
import javafx.beans.property.SimpleStringProperty;
import java.time.LocalDateTime;
import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.effect.DropShadow;
import java.io.File;


public class PainelGerenteFXController implements Initializable {

    @FXML
    private Label lblNomeRestaurante;

    @FXML
    private ImageView imgLogo;

    @FXML
    private TableView<Pedido> tabelaPedidos;

    @FXML
    private TableColumn<Pedido, String> colId;

    @FXML
    private TableColumn<Pedido, String> colCliente;

    @FXML
    private TableColumn<Pedido, LocalDateTime> colData;

    @FXML
    private TableColumn<Pedido, String> colPedidos;

    @FXML
    private TableColumn<Pedido, Object> colStatus;

    @FXML
    private TableColumn<Pedido, Double> colValor;

    @FXML
    private Button btnAtualizar;

    @FXML
    private Button btnCardapio;

    @FXML
    private Button btnConfiguracoes;

    @FXML
    private Button btnLogout;

    @FXML
    private Button btnExcluirPedido;

    @FXML
    private Button btnConfirmar;

    @FXML
    private Button btnAvancarStatus;

    @FXML
    private Button btnCancelarPedido;

    private final PedidoController pedidoController =
            new PedidoController();

    private final RestauranteRepository restauranteRepository =
            new RestauranteRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        aplicarLogoCircular();

        carregarRestaurante();

        configurarTabela();

        carregarPedidos();
    }

    private void configurarTabela() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        colData.setCellValueFactory(
                new PropertyValueFactory<>("dataHora"));

        colData.setCellFactory(col -> new TableCell<Pedido, java.time.LocalDateTime>() {

            @Override
            protected void updateItem(java.time.LocalDateTime data, boolean empty) {

                super.updateItem(data, empty);

                if (empty || data == null) {

                    setText(null);

                } else {

                    java.time.format.DateTimeFormatter formatter =
                            java.time.format.DateTimeFormatter.ofPattern(
                                    "dd/MM/yyyy HH:mm"
                            );

                    setText(data.format(formatter));
                }
            }
        });

        colPedidos.setCellValueFactory(cellData -> {

            Pedido pedido = cellData.getValue();

            StringBuilder descricao = new StringBuilder();

            for (ItemPedido item : pedido.getItens()) {

                if (descricao.length() > 0) {

                    descricao.append(", ");
                }

                descricao.append(item.getQuantidade())
                        .append("x ")
                        .append(item.getProduto().getNome());
            }

            return new SimpleStringProperty(
                    descricao.toString()
            );
        });

        colStatus.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        colValor.setCellValueFactory(
                new PropertyValueFactory<>("valorTotal"));

        colValor.setCellFactory(col -> new TableCell<Pedido, Double>() {

            @Override
            protected void updateItem(Double valor, boolean empty) {

                super.updateItem(valor, empty);

                if (empty || valor == null) {

                    setText(null);

                } else {

                    setText(String.format("%.2f", valor));
                }
            }
        });

        colCliente.setCellValueFactory(cellData ->

                new javafx.beans.property.SimpleStringProperty(

                        cellData.getValue()
                                .getCliente()
                                .getNome()

                ));
    }

    private void carregarPedidos() {

        tabelaPedidos.setItems(

                FXCollections.observableArrayList(

                        pedidoController.listarTodos()

                )
        );
    }

    @FXML
    private void atualizar() {

        carregarPedidos();
    }

    @FXML
    private void confirmarPedido() {

        Pedido pedido =
                tabelaPedidos.getSelectionModel()
                        .getSelectedItem();

        if (pedido == null) {
            return;
        }

        try {

            pedidoController.aceitarPedido(pedido.getId());

            carregarPedidos();

        } catch (StatusInvalidoException e) {

            Alert alerta =
                    new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Operação inválida");

            alerta.setHeaderText(null);

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }

    @FXML
    private void avancarStatus() {

        Pedido pedido =
                tabelaPedidos.getSelectionModel()
                        .getSelectedItem();

        if (pedido == null) {

            return;
        }

        try {

            pedidoController.avancarStatus(
                    pedido.getId()
            );

            carregarPedidos();

        } catch (StatusInvalidoException e) {

            Alert alerta =
                    new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Operação inválida");

            alerta.setHeaderText(null);

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }

    @FXML
    private void cancelarPedido() {

        Pedido pedido =
                tabelaPedidos.getSelectionModel()
                        .getSelectedItem();

        if (pedido == null) {

            return;
        }

        try {

            pedidoController.cancelarPedidoGerente(
                    pedido.getId()
            );

            carregarPedidos();

        } catch (CancelamentoNaoPermitidoException e) {

            Alert alerta =
                    new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Cancelamento não permitido");

            alerta.setHeaderText(null);

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }

    @FXML
    private void abrirCardapio() {

        SceneManager.abrirGerenciamentoCardapio();
    }

    @FXML
    private void abrirConfiguracoes() {

        SceneManager.abrirConfiguracoesRestaurante();
    }

    @FXML
    private void logout() {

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
    @FXML
    private void excluirPedido() {

        Pedido pedido =
                tabelaPedidos.getSelectionModel()
                        .getSelectedItem();

        if (pedido == null) {

            return;
        }

        try {

            pedidoController.excluirPedido(
                    pedido.getId()
            );

            carregarPedidos();

        } catch (Exception e) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Exclusão não permitida");

            alerta.setHeaderText(null);

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }
}