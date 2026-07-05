package br.edu.ifpb.ads.foodjava.model;

public class ProdutoImportado {

    private String nome;
    private String descricao;
    private Double preco;
    private String categoria;
    private Boolean disponivel;
    private String imagemPath;

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }

    public String getImagemPath() {
        return imagemPath;
    }
}