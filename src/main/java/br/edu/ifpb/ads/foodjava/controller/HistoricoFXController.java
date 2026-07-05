package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.CancelamentoNaoPermitidoException;
import javafx.scene.control.TableCell;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.model.Pedido;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import br.edu.ifpb.ads.foodjava.util.Sessao;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.scene.control.Alert;

public class HistoricoFXController implements Initializable {

    @FXML
    private TableView<Pedido> tabelaPedidos;

    @FXML
    private TableColumn<Pedido, String> colId;

    @FXML
    private TableColumn<Pedido, LocalDateTime> colData;

    @FXML
    private TableColumn<Pedido, Object> colStatus;

    @FXML
    private TableColumn<Pedido, Double> colValor;

    @FXML
    private Button btnAtualizar;

    @FXML
    private Button btnVoltar;

    @FXML
    private Button btnCancelarPedido;

    @FXML
    private Button btnExcluirPedido;

    private final PedidoController pedidoController =
            new PedidoController();

    private Cliente clienteLogado;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        clienteLogado = Sessao.getClienteLogado();

        configurarTabela();

        carregarHistorico();
    }

    private void configurarTabela() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        colData.setCellValueFactory(
                new PropertyValueFactory<>("dataHora"));

        colData.setCellFactory(col -> new TableCell<Pedido, LocalDateTime>() {

            @Override
            protected void updateItem(LocalDateTime data, boolean empty) {

                super.updateItem(data, empty);

                if (empty || data == null) {
                    setText(null);
                } else {

                    java.time.format.DateTimeFormatter formatter =
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

                    setText(data.format(formatter));
                }
            }
        });

        colStatus.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        colValor.setCellValueFactory(
                new PropertyValueFactory<>("valorTotal"));
    }

    private void carregarHistorico() {

        List<Pedido> pedidos =
                pedidoController.listarHistorico(clienteLogado);

        tabelaPedidos.setItems(
                FXCollections.observableArrayList(pedidos)
        );
    }

    @FXML
    private void atualizar() {

        carregarHistorico();
    }

    @FXML
    private void voltar() {

        SceneManager.abrirPainelCliente();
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

            pedidoController.cancelarPedidoCliente(
                    pedido.getId()
            );

            carregarHistorico();

            tabelaPedidos.refresh();

        } catch (CancelamentoNaoPermitidoException e) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Cancelamento não permitido");

            alerta.setHeaderText(null);

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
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

            carregarHistorico();

        } catch (Exception e) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Exclusão não permitida");

            alerta.setHeaderText(null);

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }

}