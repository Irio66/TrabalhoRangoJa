package br.udesc.ceavi.ppr.rangoja.controller;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;
import br.udesc.ceavi.ppr.rangoja.model.Produto;
import br.udesc.ceavi.ppr.rangoja.repository.ProdutoRepository;
import br.udesc.ceavi.ppr.rangoja.view.TelaCadastroProduto;

import java.math.BigDecimal;

public class CadastroProdutoController {
    private Produto produto;
    private ProdutoRepository produtoRepositorio;
    private TelaCadastroProduto telaCadastro;

    public CadastroProdutoController(ProdutoRepository produtoRepositorio, TelaCadastroProduto telaCadastro) {
        this.produtoRepositorio = produtoRepositorio;
        this.telaCadastro = telaCadastro;
        adicionarAcoes();
        telaCadastro.setVisible(true);


    }

    public void adicionarAcoes(){
        telaCadastro.adicionarAcaoBtnAdicionarProduto(e -> cadastrarProduto());
    }

    public void cadastrarProduto() {
        try {
            validaNome(telaCadastro.getNomeProduto());
            validaCategoria(telaCadastro.getCategoria());
            validaDescricao(telaCadastro.getDescricao());
            String nome = telaCadastro.getNomeProduto();
            String descricao = telaCadastro.getDescricao();
            BigDecimal preco = telaCadastro.getPrecoProduto();
            float tempoPreparo = telaCadastro.getTempoPreparo();
            String categoria = telaCadastro.getCategoria();


            produto = new Produto(nome, descricao, preco, categoria, tempoPreparo);
            produtoRepositorio.salvar(produto);
            telaCadastro.limparCampos();
            telaCadastro.apresentarMensagem("Produto cadastrado com sucesso!");

        }catch (CadastroException e){
            telaCadastro.limparCampos();
            telaCadastro.apresentarMensagem(e.getMessage());


        }



    }
    public void validaNome(String nome) throws CadastroException{
        if(nome.isEmpty()||nome.isBlank()){
            throw new CadastroException("Nome não foi preenchido!");
        }
  }

    public void validaDescricao(String descricao) throws CadastroException{
        if(descricao.isEmpty()||descricao.isBlank()){
            throw new CadastroException("Descrição não foi preenchida!");
        }
    }

    public void validaCategoria(String categoria) throws CadastroException{
        if(categoria.isEmpty()||categoria.isBlank()){
            throw new CadastroException("Categoria não foi preenchida!");
        }

    }
}
