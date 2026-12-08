package br.udesc.ceavi.ppr.rangoja.sistema;

import br.udesc.ceavi.ppr.rangoja.controller.CadastroProdutoController;
import br.udesc.ceavi.ppr.rangoja.dao.ProdutoDAO;
import br.udesc.ceavi.ppr.rangoja.model.Produto;
import br.udesc.ceavi.ppr.rangoja.repository.ProdutoRepository;
import br.udesc.ceavi.ppr.rangoja.view.TelaCadastroProduto;

/**
 * Ponto de entrada do RangoJá.
 * Nas próximas entregas, esta classe vira o roteiro de demonstração
 * (ou o menu de console) que exercita todos os padrões da entrega.
 */
public class Main {

    public static void main(String[] args) {
        TelaCadastroProduto telaCadastro = new TelaCadastroProduto();
        ProdutoRepository produtoRepository = new ProdutoDAO();
        CadastroProdutoController produtoController = new CadastroProdutoController(produtoRepository,telaCadastro);



    }
}
