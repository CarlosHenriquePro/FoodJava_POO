package br.edu.ifpb.ads.foodjava.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public final class SceneManager {

    private static Stage stage;

    private static final double LARGURA = 800;
    private static final double ALTURA = 600;

    private SceneManager() {
    }

    public static void inicializar(Stage primaryStage) {

        stage = primaryStage;
    }

    public static void trocarCena(String arquivoFXML) {

        try {

            FXMLLoader loader =
                    new FXMLLoader(SceneManager.class.getResource("/fxml/" + arquivoFXML));

            Parent root = loader.load();

            if (stage.getScene() == null) {

                Scene scene =
                        new Scene(root, LARGURA, ALTURA);

                stage.setScene(scene);

            } else {

                stage.getScene().setRoot(root);
            }

            stage.centerOnScreen();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static Stage getStage() {

        return stage;
    }
    public static void abrirLogin() {

        trocarCena("Login.fxml");
    }

    public static void abrirCadastroCliente() {

        trocarCena("CadastroCliente.fxml");
    }

    public static void abrirPainelCliente() {

        trocarCena("PainelCliente.fxml");
    }

    public static void abrirPainelGerente() {

        trocarCena("PainelGerente.fxml");
    }

    public static void abrirCarrinho() {

        trocarCena("Carrinho.fxml");
    }

    public static void abrirHistorico() {

        trocarCena("Historico.fxml");
    }

    public static void abrirConfiguracaoInicial() {

        trocarCena("ConfiguracaoInicial.fxml");
    }

    public static void abrirGerenciamentoCardapio() {

        trocarCena("GerenciamentoCardapio.fxml");
    }

    public static void abrirConfiguracoesRestaurante() {

        trocarCena("ConfiguracoesRestaurante.fxml");
    }

}