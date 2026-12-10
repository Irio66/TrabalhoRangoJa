/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.model;

import java.math.BigDecimal;

/**
 *
 * @author pedro
 */
public class ItemPedido {
    
    private Produto produto;
    private int quantidade;
    private BigDecimal valorProduto;
    private BigDecimal total;
    
    public ItemPedido(Produto produto, int quantidade){
        this.produto = produto;
        this.quantidade = quantidade;
        valorProduto = produto.getPreco();
        total = valorProduto.multiply(BigDecimal.valueOf(quantidade));
    }
    
    public BigDecimal getTotal(){
        return total;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }
    
}
