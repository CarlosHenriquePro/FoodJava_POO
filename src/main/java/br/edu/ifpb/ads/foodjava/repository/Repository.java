package br.edu.ifpb.ads.foodjava.repository;

import java.util.List;

public interface Repository<T> {

    void salvar();

    List<T> listar();
}
