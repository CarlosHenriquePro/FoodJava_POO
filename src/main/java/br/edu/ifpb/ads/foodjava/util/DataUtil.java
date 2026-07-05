package br.edu.ifpb.ads.foodjava.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DataUtil {
    private static final DateTimeFormatter FORMATADOR =
            DateTimeFormatter.ofPattern(
                    "dd/MM/yyyy HH:mm"
            );

    public static String formatar(
            LocalDateTime dataHora) {

        return dataHora.format(
                FORMATADOR
        );
    }
}
