/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.dao;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import java.util.ArrayList;
import java.util.List;
import br.udesc.ceavi.ppr.rangoja.repository.PedidoRepository;

/**
 *
 * @author pedro
 */
public class PedidoDAO implements PedidoRepository {
    
    private static List<Pedido> pedidos = new ArrayList();
    
    @Override
    public boolean salvar(Pedido p)throws CadastroException {
        try{
            return pedidos.add(p);
        }catch(NullPointerException ex){
            throw new CadastroException("Não foi possivel salvar o pedido");
        }
        
    }

    @Override
    public List<Pedido> buscarTodosPedidos() {
        return this.pedidos;
    }
    
}
