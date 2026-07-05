package br.edu.ifpb.ads.foodjava.repository;

import br.edu.ifpb.ads.foodjava.model.Restaurante;
import br.edu.ifpb.ads.foodjava.util.GsonFactory;
import com.google.gson.Gson;

import java.io.*;

public class RestauranteRepository {

    private static final String ARQUIVO =
            "src/main/resources/data/restaurante.json";

    private final Gson gson =
            GsonFactory.getGson();

    public void salvar(Restaurante restaurante) {

        try (Writer writer =
                     new FileWriter(ARQUIVO)) {

            gson.toJson(restaurante, writer);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public Restaurante carregar() {

        try {

            File arquivo =
                    new File(ARQUIVO);

            if (!arquivo.exists()) {

                return null;
            }

            Reader reader =
                    new FileReader(arquivo);

            return gson.fromJson(
                    reader,
                    Restaurante.class
            );

        } catch (Exception e) {

            return null;
        }
    }
    public boolean restauranteConfigurado() {

        return carregar() != null;
    }
}
