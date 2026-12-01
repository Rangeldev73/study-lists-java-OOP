package L3.A.A2;

public class ItemOrcamento {
    private String historico;
    private float valor;

    public ItemOrcamento(String historico, float valor) {
        this.historico = historico;
        this.valor = valor;
    }

    public String getHistorico() {return this.historico;}
    public float getValor() {return this.valor;}

}
