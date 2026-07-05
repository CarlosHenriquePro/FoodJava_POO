package br.edu.ifpb.ads.foodjava.model;

import java.util.ArrayList;
import java.util.List;

public class ResultadoImportacao {

    private int registrosImportados;
    private List<String> erros;

    public ResultadoImportacao() {

        this.erros = new ArrayList<>();
    }

    public int getRegistrosImportados() {
        return registrosImportados;
    }

    public void setRegistrosImportados(int registrosImportados) {
        this.registrosImportados = registrosImportados;
    }

    public List<String> getErros() {
        return erros;
    }

    public void adicionarErro(String erro) {
        erros.add(erro);
    }
}