package br.udesc.ceavi.ppr.rangoja.repository;

import br.udesc.ceavi.ppr.rangoja.model.Produto;

import java.util.List;

public interface ProdutoRepository {
    boolean salvar(Produto produto);
    List<Produto> listarProdutos();
}
