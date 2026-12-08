package br.udesc.ceavi.ppr.rangoja.repository;

import br.udesc.ceavi.ppr.rangoja.model.Restaurante;

import java.util.List;

public interface RestauranteRepository {
    boolean salvar(Restaurante restaurante);
    List<Restaurante> listarRestaurantes();
}
