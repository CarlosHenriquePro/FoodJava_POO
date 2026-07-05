package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.model.Gerente;
import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;

public class ConfiguracaoInicialFXController {

    @FXML
    private TextField txtNomeRestaurante;

    @FXML
    private TextField txtCnpj;

    @FXML
    private TextField txtTelefone;

    @FXML
    private TextField txtEndereco;

    @FXML
    private TextField txtNomeGerente;

    @FXML
    private TextField txtEmailGerente;

    @FXML
    private PasswordField txtSenhaGerente;

    @FXML
    private PasswordField txtConfirmarSenhaGerente;

    @FXML
    private ImageView imgLogo;

    @FXML
    private Label lblMensagem;

    private String caminhoLogo = "";

    private final ConfiguracaoInicialController controller =
            new ConfiguracaoInicialController();

    @FXML
    private void selecionarLogo() {

        FileChooser chooser = new FileChooser();

        chooser.setTitle("Selecionar Logo");

        File arquivo =
                chooser.showOpenDialog(SceneManager.getStage());

        if (arquivo != null) {

            caminhoLogo = arquivo.getAbsolutePath();

            imgLogo.setImage(
                    new Image(arquivo.toURI().toString())
            );
        }
    }

    @FXML
    private void salvar() {

        try {

            if (!txtSenhaGerente.getText()
                    .equals(txtConfirmarSenhaGerente.getText())) {

                lblMensagem.setText("As senhas não coincidem.");

                return;
            }

            Gerente gerente = new Gerente();

            gerente.setNome(txtNomeGerente.getText());
            gerente.setEmail(txtEmailGerente.getText());
            gerente.setSenha(txtSenhaGerente.getText());

            Restaurante restaurante =
                    new Restaurante();

            restaurante.setNomeFantasia(
                    txtNomeRestaurante.getText());

            restaurante.setCnpj(
                    txtCnpj.getText());

            restaurante.setTelefone(
                    txtTelefone.getText());

            restaurante.setEndereco(
                    txtEndereco.getText());

            restaurante.setCaminhoLogo(
                    caminhoLogo);

            restaurante.setGerente(
                    gerente);

            controller.configurar(
                    restaurante);

            lblMensagem.setStyle("-fx-text-fill:green;");
            lblMensagem.setText(
                    "Restaurante configurado com sucesso!");

            SceneManager.abrirLogin();

        } catch (Exception e) {

            lblMensagem.setStyle("-fx-text-fill:red;");
            lblMensagem.setText(e.getMessage());
        }

    }

    @FXML
    private void cancelar() {

        SceneManager.abrirLogin();
    }

}