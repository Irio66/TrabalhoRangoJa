/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author pedro
 */
public class Pedido {
    
    private int codigo;
    private static int geradorCodigo=0;
    
    private List<ItemPedido> itens;
    
    public Pedido(){
        this.codigo = ++geradorCodigo;
        itens = new ArrayList<>();
    }

    public int getCodigo() {
        return codigo;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }
 
    
    public void adicionarProduto(Produto p, int quantidade){
        ItemPedido item = new ItemPedido(p, quantidade);
        itens.add(item);
    }
    
    public BigDecimal calcularValor(){
        BigDecimal total = BigDecimal.ZERO;
        for(ItemPedido item: itens)
            total= total.add(item.getTotal());
        return total;
    }
    
    public String getDetalhesPedido(){
        StringBuilder detalhes = new StringBuilder();
        detalhes.append("Pedido cod.: ");
        detalhes.append(this.codigo);
        detalhes.append("\n");
        for(ItemPedido item: itens){
            detalhes.append("\n");
            detalhes.append(item.getQuantidade());
            detalhes.append("x ");
            detalhes.append(item.getProduto().getNome());
            detalhes.append(" - R$");
            detalhes.append(item.getTotal());
        }
        detalhes.append("\n");
        return detalhes.toString();
    }
    
}
