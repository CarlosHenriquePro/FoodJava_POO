package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.exception.DocumentoInvalidoException;
import br.edu.ifpb.ads.foodjava.exception.SenhaInvalidaException;
import br.edu.ifpb.ads.foodjava.exception.UsuarioDuplicadoException;
import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CadastroClienteFXController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtSenha;

    @FXML
    private PasswordField txtConfirmarSenha;

    @FXML
    private TextField txtCpf;

    @FXML
    private TextField txtTelefone;

    @FXML
    private TextField txtEndereco;

    @FXML
    private Label lblMensagem;

    private final CadastroClienteController controller =
            new CadastroClienteController();

    @FXML
    private void cadastrar() {

        lblMensagem.setText("");

        if (txtNome.getText().isBlank()
                || txtEmail.getText().isBlank()
                || txtSenha.getText().isBlank()
                || txtConfirmarSenha.getText().isBlank()
                || txtCpf.getText().isBlank()
                || txtTelefone.getText().isBlank()
                || txtEndereco.getText().isBlank()) {

            lblMensagem.setText("Preencha todos os campos.");
            return;
        }

        if (!txtSenha.getText().equals(txtConfirmarSenha.getText())) {

            lblMensagem.setText("As senhas não coincidem.");
            return;
        }

        Cliente cliente = new Cliente(
                txtNome.getText(),
                txtEmail.getText(),
                txtSenha.getText(),
                txtCpf.getText(),
                txtTelefone.getText(),
                txtEndereco.getText()
        );

        try {

            controller.cadastrar(cliente);

            lblMensagem.setStyle("-fx-text-fill: green;");
            lblMensagem.setText("Cadastro realizado com sucesso!");

        } catch (UsuarioDuplicadoException
                 | DocumentoInvalidoException
                 | SenhaInvalidaException e) {

            lblMensagem.setStyle("-fx-text-fill: red;");
            lblMensagem.setText(e.getMessage());
        }
    }

    @FXML
    private void voltar() {

        SceneManager.abrirLogin();
    }
}