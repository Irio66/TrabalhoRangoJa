package br.udesc.ceavi.ppr.rangoja.dao;

import br.udesc.ceavi.ppr.rangoja.model.Produto;
import br.udesc.ceavi.ppr.rangoja.repository.ProdutoRepository;

import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO implements ProdutoRepository {
    private static List<Produto> listaProdutos = new ArrayList<Produto>();
    @Override
    public boolean salvar(Produto produto) {

        return listaProdutos.add(produto);
    }

    @Override
    public List<Produto> listarProdutos() {
        return this.listaProdutos;
    }
}
