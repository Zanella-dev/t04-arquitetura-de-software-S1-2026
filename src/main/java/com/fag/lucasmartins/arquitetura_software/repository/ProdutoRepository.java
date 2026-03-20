package com.fag.lucasmartins.arquitetura_software.repository;

public interface ProdutoRepository {

    void salvar(String nome, double preco, double precoFinal, Integer estoque);

}
