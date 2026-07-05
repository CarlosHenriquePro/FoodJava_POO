package br.edu.ifpb.ads.foodjava.util;

public class ValidadorCPF {
    public static boolean validar(String cpf) {

        cpf = cpf.replaceAll("[^0-9]", "");

        if (cpf.length() != 11) {
            return false;
        }

        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        try {

            int soma = 0;

            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * (10 - i);
            }

            int resto = soma % 11;

            int digito1 = (resto < 2) ? 0 : 11 - resto;

            soma = 0;

            for (int i = 0; i < 10; i++) {
                soma += (cpf.charAt(i) - '0') * (11 - i);
            }

            resto = soma % 11;

            int digito2 = (resto < 2) ? 0 : 11 - resto;

            return digito1 == (cpf.charAt(9) - '0')
                    && digito2 == (cpf.charAt(10) - '0');

        } catch (Exception e) {
            return false;
        }
    }
}
