/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.controller;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;
import br.udesc.ceavi.ppr.rangoja.model.ItemPedido;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.Produto;
import br.udesc.ceavi.ppr.rangoja.repository.PedidoRepository;
import br.udesc.ceavi.ppr.rangoja.repository.ProdutoRepository;
import br.udesc.ceavi.ppr.rangoja.view.TelaFazerPedido;

/**
 *
 * @author pedro
 */
public class FazerPedidoController {
    
    private TelaFazerPedido view;
    private Pedido pedido;
    private ProdutoRepository repositorioProduto;
    private PedidoRepository repositorioPedido;
    
    public FazerPedidoController(TelaFazerPedido view,ProdutoRepository repositorioProduto,PedidoRepository repositorioPedido){
        this.view = view;
        this.repositorioPedido = repositorioPedido;
        this.repositorioProduto = repositorioProduto;
        
        view.inicializarProdutos(repositorioProduto.listarProdutos());
        adicionarAcoes();
        view.apresentar();

        
        
    }
    
    public void adicionarAcoes(){
        view.adicionarAcaoBtnAdiconarProduto(e -> adicionarProduto());
        view.adicionarAcaoBtnFinalizarPedido(e -> finalizarPedido());
    }
    
    public void adicionarProduto(){
        if(pedido == null)
            pedido = new Pedido();
        
        try {
            Produto produtoSelecionado = view.getProdutoSelecionado();
            int quantidade = view.getQuantidade();
            pedido.adicionarProduto(produtoSelecionado, quantidade);
            view.setProdutosPedido(pedido.getDetalhesPedido());
            view.setTotal("R$"+pedido.calcularValor());
            
            view.habilitarBtnFinalizarPedido(true);
            view.apresentarMensagem("Produto " + produtoSelecionado.getNome() + " adicionado");
        }
        catch(CadastroException ex){
            view.apresentarMensagem(ex.getMessage());
        }
    }
    
    public void finalizarPedido(){
        try {
                
                repositorioPedido.salvar(pedido);
                view.apresentarMensagem("Pedido " + pedido.getCodigo() + " realizado");

                
                for(Pedido p: repositorioPedido.buscarTodosPedidos())
                    System.out.println(p.getDetalhesPedido());
                                
                pedido = null; 
                view.habilitarBtnFinalizarPedido(false);
                view.limparCampos();
                
            } catch (CadastroException ex) {
                view.apresentarMensagem(ex.getMessage());
            }
        
    }
    
}
