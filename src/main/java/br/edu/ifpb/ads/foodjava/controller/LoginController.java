package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.model.Cliente;
import br.edu.ifpb.ads.foodjava.model.Gerente;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import br.edu.ifpb.ads.foodjava.util.Sessao;

public class LoginController {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtSenha;

    @FXML
    private Label lblMensagem;

    private final AuthController authController =
            new AuthController();

    @FXML
    private void entrar() {

        String email = txtEmail.getText().trim();
        String senha = txtSenha.getText();

        Object usuario =
                authController.login(email, senha);

        if (usuario == null) {

            lblMensagem.setText("E-mail ou senha inválidos.");

            return;
        }

        if (usuario instanceof Cliente) {

            lblMensagem.setText("Login realizado como Cliente.");

            Sessao.setClienteLogado((Cliente) usuario);

            SceneManager.abrirPainelCliente();

            return;
        }

        if (usuario instanceof Gerente) {

            lblMensagem.setText("Login realizado como Gerente.");

            Sessao.setGerenteLogado((Gerente) usuario);

            SceneManager.abrirPainelGerente();
        }
    }

    @FXML
    private void cadastrar() {

        SceneManager.abrirCadastroCliente();
    }
}