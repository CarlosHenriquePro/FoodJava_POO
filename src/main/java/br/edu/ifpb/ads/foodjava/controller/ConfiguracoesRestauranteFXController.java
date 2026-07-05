package br.edu.ifpb.ads.foodjava.controller;

import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;
import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;

public class ConfiguracoesRestauranteFXController
        implements Initializable {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCnpj;

    @FXML
    private TextField txtTelefone;

    @FXML
    private TextField txtEndereco;

    @FXML
    private TextField txtCategoria;

    @FXML
    private TextField txtLogo;

    @FXML
    private ImageView imgLogo;

    @FXML
    private Button btnSelecionarLogo;

    @FXML
    private Button btnSalvar;

    @FXML
    private Button btnCancelar;

    @FXML
    private Button btnAtualizar;

    private final RestauranteRepository repository =
            new RestauranteRepository();

    private Restaurante restaurante;

    @Override
    public void initialize(URL url,
                           ResourceBundle resourceBundle) {

        carregarDados();
    }

    @FXML
    private void atualizar() {

        carregarDados();
    }

    private void carregarDados() {

        restaurante = repository.carregar();

        if (restaurante == null) {

            restaurante = new Restaurante();

            return;
        }

        txtNome.setText(
                restaurante.getNomeFantasia()
        );

        txtCnpj.setText(
                restaurante.getCnpj()
        );

        txtTelefone.setText(
                restaurante.getTelefone()
        );

        txtEndereco.setText(
                restaurante.getEndereco()
        );

        txtCategoria.setText(
                restaurante.getCategoriaCulinaria()
        );

        txtLogo.setText(
                restaurante.getCaminhoLogo()
        );
        if (restaurante.getCaminhoLogo() != null
                && !restaurante.getCaminhoLogo().isBlank()) {

            File arquivo = new File(
                    restaurante.getCaminhoLogo()
            );

            if (arquivo.exists()) {

                imgLogo.setImage(

                        new Image(
                                arquivo.toURI().toString()
                        )

                );
            }
        }

    }

    @FXML
    private void salvar() {

        if (restaurante == null) {

            restaurante = new Restaurante();
        }

        restaurante.setNomeFantasia(
                txtNome.getText()
        );

        restaurante.setCnpj(
                txtCnpj.getText()
        );

        restaurante.setTelefone(
                txtTelefone.getText()
        );

        restaurante.setEndereco(
                txtEndereco.getText()
        );

        restaurante.setCategoriaCulinaria(
                txtCategoria.getText()
        );

        restaurante.setCaminhoLogo(
                txtLogo.getText()
        );

        repository.salvar(restaurante);

        carregarDados();
    }

    @FXML
    private void cancelar() {

        SceneManager.abrirPainelGerente();
    }
    @FXML
    private void selecionarLogo() {

        FileChooser chooser = new FileChooser();

        chooser.setTitle("Selecionar Logo");

        chooser.getExtensionFilters().add(

                new FileChooser.ExtensionFilter(

                        "Imagens",

                        "*.png",

                        "*.jpg",

                        "*.jpeg"

                )

        );

        File arquivo = chooser.showOpenDialog(null);

        if (arquivo != null) {

            txtLogo.setText(
                    arquivo.getAbsolutePath()
            );

            imgLogo.setImage(

                    new Image(
                            arquivo.toURI().toString()
                    )

            );
        }
    }

}