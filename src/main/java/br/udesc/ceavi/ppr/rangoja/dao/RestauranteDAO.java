package br.udesc.ceavi.ppr.rangoja.dao;


import br.udesc.ceavi.ppr.rangoja.model.Restaurante;
import br.udesc.ceavi.ppr.rangoja.repository.RestauranteRepository;

import java.util.ArrayList;
import java.util.List;

public class RestauranteDAO implements RestauranteRepository {

    private static List<Restaurante> restaurantes = new ArrayList<>();
    @Override
    public boolean salvar(Restaurante restaurante) {
        return restaurantes.add(restaurante);
    }

    @Override
    public List<Restaurante> listarRestaurantes() {
        return this.restaurantes;
    }
}
