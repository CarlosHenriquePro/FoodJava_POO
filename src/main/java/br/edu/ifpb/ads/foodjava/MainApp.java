package br.edu.ifpb.ads.foodjava;

import br.edu.ifpb.ads.foodjava.view.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;
import br.edu.ifpb.ads.foodjava.repository.RestauranteRepository;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        SceneManager.inicializar(stage);

        stage.setTitle("FoodJava");

        RestauranteRepository repository = new RestauranteRepository();

        if (repository.restauranteConfigurado()) {

            SceneManager.trocarCena("Login.fxml");

        } else {

            SceneManager.trocarCena("ConfiguracaoInicial.fxml");
        }

        stage.show();
    }

    public static void main(String[] args) {

        launch(args);
    }

}