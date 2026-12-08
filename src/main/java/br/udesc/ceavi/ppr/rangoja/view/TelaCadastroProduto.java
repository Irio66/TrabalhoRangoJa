package br.udesc.ceavi.ppr.rangoja.view;

import br.udesc.ceavi.ppr.rangoja.exception.CadastroProdutoException;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.math.BigDecimal;

public class TelaCadastroProduto extends JFrame {
    private JTextField txtNomeProduto;
    private JTextField txtPrecoProduto;
    private JTextField txtDescricaoProduto;
    private JTextField txtCategoria;
    private JTextField txtTempoPreparo;
    private JButton btnAdicionarProduto;
    private JPanel panelTelaCadastroProduto;

    public TelaCadastroProduto(){
        setContentPane(panelTelaCadastroProduto);
        setSize(250,300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    }

    public String getNomeProduto(){
        return txtNomeProduto.getText();
    }

    public BigDecimal getPrecoProduto() throws CadastroProdutoException{
        try {
            BigDecimal precoFormatado = new BigDecimal(txtPrecoProduto.getText().replace(",", "."));
            return precoFormatado;
        }
        catch (NumberFormatException ex){
            throw new CadastroProdutoException("Preço do produto informado é inválido");
        }
    }

    public String getDescricao(){
        return txtDescricaoProduto.getText();
    }

    public String getCategoria(){
        return txtCategoria.getText();
    }

    public Float getTempoPreparo() throws CadastroProdutoException {
        try {
            return Float.parseFloat(txtTempoPreparo.getText());
        }
        catch(NumberFormatException ex){
            throw new CadastroProdutoException("Tempo de preparo informado é inválido");
        }
    }

    public void limparCampos(){
        txtCategoria.setText("");
        txtDescricaoProduto.setText("");
        txtNomeProduto.setText("");
        txtPrecoProduto.setText("");
        txtTempoPreparo.setText("");
    }

    public void adicionarAcaoBtnAdicionarProduto(ActionListener acao){
     btnAdicionarProduto.addActionListener(acao);
    }

    public void apresentarTela(){
        setVisible(true);
    }

    public void apresentarMensagem(String mensagem){
        JOptionPane.showMessageDialog(null,mensagem);
    }
}
