package br.edu.ifpb.ads.foodjava.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.time.LocalDateTime;

public class GsonFactory {

    private static final Gson gson =
            new GsonBuilder()

                    .registerTypeAdapter(
                            LocalDateTime.class,
                            new LocalDateTimeAdapter()
                    )

                    .setPrettyPrinting()

                    .create();

    private GsonFactory() {
    }

    public static Gson getGson() {
        return gson;
    }
}