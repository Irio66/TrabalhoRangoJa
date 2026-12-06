import javax.swing.*;
import java.math.BigDecimal;

public class TelaCadastroProduto {
    private JTextField txtNomeProduto;
    private JTextField txtPrecoProduto;
    private JTextField txtDescricaoProduto;
    private JTextField txtCategoria;
    private JTextField txtTempoPreparo;
    private JButton btnAdicionarProduto;

    public String getNomeProduto(){
        return txtNomeProduto.getText();
    }

    public BigDecimal getPrecoProduto(){
        BigDecimal precoFormatado = new BigDecimal(txtPrecoProduto.getText().replace(",","."));
        return precoFormatado;
    }

    public String getDescricao(){
        return txtDescricaoProduto.getText();
    }

    public String getCategoria(){
        return txtCategoria.getText();
    }

    public Float getTempoPreparo(){
        return Float.parseFloat(txtTempoPreparo.getText());
    }
}
