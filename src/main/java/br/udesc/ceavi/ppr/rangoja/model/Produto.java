package br.udesc.ceavi.ppr.rangoja.model;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;

import java.math.BigDecimal;

public class Produto {
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private String categoria;
    private float tempoPreparo;

    public Produto (String nome, String descricao, BigDecimal preco,String categoria, float tempoPreparo) throws CadastroException {
        this.categoria = categoria;
        this.descricao = descricao;
        this.preco = preco;
        this.nome = nome;
        this.tempoPreparo = tempoPreparo;
        if(nome.isBlank() || nome.isEmpty()) {
            throw new CadastroException("Nenhum nome informado");
        }
        if(descricao.isBlank() || descricao.isEmpty()){
            throw new CadastroException("Nenhuma descrição informada");
        }
        if(categoria.isBlank() || categoria.isEmpty()){
            throw new CadastroException("Nenhuma categoria informada");
        }
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getTempoPreparo() {
        return tempoPreparo;
    }

    public String getDetalhes() {
        StringBuilder detalhes = new StringBuilder();
        detalhes.append("Nome: " + nome + "\n");
        detalhes.append("Descricao: " + descricao + "\n");
        detalhes.append("Preco: " + preco + "\n");
        detalhes.append("Categoria: " + categoria + "\n");
        detalhes.append("Tempo de preparo: " + tempoPreparo + "\n");
        return detalhes.toString();
    }
}
