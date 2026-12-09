package br.udesc.ceavi.ppr.rangoja.view;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroException;

import javax.swing.*;
import java.awt.event.ActionListener;

public class TelaCadastroRestaurante extends JFrame {
    private JPanel panelTelaCadastroRestaurante;
    private JTextField txtNomeRestaurante;
    private JTextField txtRua;
    private JTextField txtBairro;
    private JTextField txtNumero;
    private JTextField txtCnpj;
    private JButton btnCadastrarRestaurante;

    public void apresentarTela(){
        setVisible(true);
    }

    public void limparCampos(){
        txtNomeRestaurante.setText("");
        txtRua.setText("");
        txtBairro.setText("");
        txtNumero.setText("");
        txtCnpj.setText("");
    }
    public String getNomeRestaurante(){
        return txtNomeRestaurante.getText();
    }
    public String getRua(){
        return txtRua.getText();
    }
    public String getBairro(){
        return txtBairro.getText();
    }
    public int getNumero() throws CadastroException {
        try {
            return Integer.parseInt(txtNumero.getText());
        }catch (NumberFormatException e){
            throw new CadastroException("Número informado é inválidp");
        }
    }

    public int getCnpj() throws CadastroException{
        try {
            return Integer.parseInt(txtCnpj.getText());
        }catch (NumberFormatException e){
            throw new CadastroException("CNPJ informado é inválido");
        }
        }

    public void apresentarMensagem(String mensagem){
        JOptionPane.showMessageDialog(this, mensagem);
    }

    public void adicionarAcaoBtnCadastrarRestaurante(ActionListener acao){
        btnCadastrarRestaurante.addActionListener(acao);

    }



}
