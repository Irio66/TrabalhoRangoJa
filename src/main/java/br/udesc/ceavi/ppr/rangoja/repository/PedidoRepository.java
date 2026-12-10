/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.repository;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import java.util.List;

/**
 *
 * @author pedro
 */
public interface PedidoRepository {
    boolean salvar(Pedido p)throws CadastroException;
    List<Pedido> buscarTodosPedidos();
    
}
