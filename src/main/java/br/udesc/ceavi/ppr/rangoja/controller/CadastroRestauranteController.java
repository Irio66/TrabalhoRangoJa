package br.udesc.ceavi.ppr.rangoja.controller;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;
import br.udesc.ceavi.ppr.rangoja.repository.RestauranteRepository;
import br.udesc.ceavi.ppr.rangoja.view.TelaCadastroRestaurante;

public class CadastroRestauranteController {
    private TelaCadastroRestaurante view;
    private RestauranteRepository restauranteRespositorio;
    private Restaurante restaurante;

    public CadastroRestauranteController(TelaCadastroRestaurante view,  RestauranteRepository restauranteRespositorio) {
        this.view = view;
        this.restauranteRespositorio = restauranteRespositorio;
        adicionarAcoes();
        view.setVisible(true);

    }

    public void adicionarAcoes(){
        view.adicionarAcaoBtnCadastrarRestaurante(e -> cadastrarRestaurante());


    }

    public void cadastrarRestaurante(){
        try{
            String nome = view.getNomeRestaurante();
            String rua = view.getRua();
            String bairro = view.getBairro();
            int numero = view.getNumero();
            int cnpj = view.getCnpj();

            restaurante = new Restaurante(nome, rua, bairro, numero, cnpj);
            restauranteRespositorio.salvar(restaurante);
            view.limparCampos();
            view.apresentarMensagem("Restaurante cadastrado com sucesso!");



        }catch(CadastroException e){
            view.limparCampos();
            view.apresentarMensagem(e.getMessage());
        }


    }
}
