package br.udesc.ceavi.ppr.rangoja.model;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;

public class Restaurante {
    private String nome;
    private String rua;
    private String bairro;
    private int numero;
    private int CNPJ;

    public Restaurante(String nome, String rua, String bairro, int numero, int CNPJ) throws CadastroException {
        this.nome = nome;
        this.rua = rua;
        this.bairro = bairro;
        this.numero = numero;
        this.CNPJ = CNPJ;
        if(nome.isEmpty() || nome.isBlank()) {
            throw new CadastroException("Nenhum nome informado!");
        }
        if(rua.isEmpty() || rua.isBlank()) {
            throw new CadastroException("Nenhuma rua informada!");
        }
        if(bairro.isEmpty() || bairro.isBlank()) {
            throw new CadastroException("Nenhum bairro informado!");
        }
    }

    public String getNome() {
        return nome;
    }

    public String getRua() {
        return rua;
    }

    public String getBairro() {
        return bairro;
    }

    public int getNumero() {
        return numero;
    }

    public int getCNPJ() {
        return CNPJ;
    }
}
