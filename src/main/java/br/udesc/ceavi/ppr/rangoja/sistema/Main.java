package br.udesc.ceavi.ppr.rangoja.sistema;

import br.udesc.ceavi.ppr.rangoja.controller.CadastroProdutoController;
import br.udesc.ceavi.ppr.rangoja.controller.FazerPedidoController;
import br.udesc.ceavi.ppr.rangoja.dao.PedidoDAO;
import br.udesc.ceavi.ppr.rangoja.dao.ProdutoDAO;
import br.udesc.ceavi.ppr.rangoja.model.Produto;
import br.udesc.ceavi.ppr.rangoja.repository.PedidoRepository;
import br.udesc.ceavi.ppr.rangoja.repository.ProdutoRepository;
import br.udesc.ceavi.ppr.rangoja.view.TelaCadastroProduto;
import br.udesc.ceavi.ppr.rangoja.view.TelaFazerPedido;

import java.math.BigDecimal;

/**
 * Ponto de entrada do RangoJá.
 * Nas próximas entregas, esta classe vira o roteiro de demonstração
 * (ou o menu de console) que exercita todos os padrões da entrega.
 */
public class Main {

    public static void main(String[] args) {

        /*TelaCadastroProduto telaCadastro = new TelaCadastroProduto();
        ProdutoRepository produtoRepository = new ProdutoDAO();
        CadastroProdutoController produtoController = new CadastroProdutoController(produtoRepository,telaCadastro);*/

        Produto produto1 = new Produto("Macarrão Carbonara","Feito com bacon e ovos",new BigDecimal("50"),"Massas",45);

        TelaFazerPedido telaPedido = new TelaFazerPedido();
        ProdutoRepository repositorioProduto = new ProdutoDAO();
        repositorioProduto.salvar(produto1);
        PedidoRepository repositorioPedido = new PedidoDAO();
        FazerPedidoController controlador = new FazerPedidoController(telaPedido,repositorioProduto,repositorioPedido);



    }
}
