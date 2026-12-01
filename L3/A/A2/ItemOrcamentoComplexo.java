package L3.A.A2;

public class ItemOrcamentoComplexo extends ItemOrcamento {

    private ItemOrcamento[] vetor;

    public ItemOrcamentoComplexo(String historico, float valor, ItemOrcamento[] vetor) {
        super(historico, valor);
        this.vetor = vetor;
    }

    @Override
    public float getValor() {
        float sum = 0;
        for(ItemOrcamento i : this.vetor) {
            sum+=i.getValor();
        }
        return sum;
    }

    public ItemOrcamento encontraItem(String historico) {
        for(ItemOrcamento i : this.vetor) {
            if(i.getHistorico().equals(historico)) return i;
        }
        return null;
    }
}
