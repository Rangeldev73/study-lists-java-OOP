package L2.Q2;

public class EquipamentoCorrigido extends Equipamento {

    private int mCorrente;
    private int[] mesCompra;

    public EquipamentoCorrigido(int nEquipamentos) {
        super(nEquipamentos);
        this.mesCompra = new int[nEquipamentos];
        this.mCorrente = 1;
    }

    public EquipamentoCorrigido(int nEquipamentos, int mCorrente) {
        super(nEquipamentos);
        this.mesCompra = new int[nEquipamentos];
        this.mCorrente = mCorrente;
    }

    public int getMesCompra(int nEquipamento) {return this.mesCompra[nEquipamento];}
    public void setMesCompra(int nEquipamento, int mesCompra) {this.mesCompra[nEquipamento] = mesCompra;}

    public void corrige(int percentual) {
        for(int i=0;i<getNumeroEquipamentos();i++) {
            if(this.mesCompra[i]==mCorrente) {
                int valorAtual = getValor(i);
                int novoValor = valorAtual + (valorAtual * percentual) / 100;
                setValor(i, novoValor);
            }
        }
        if(mCorrente<12) mCorrente++;
        else mCorrente = 1;
    }

    public void substitui(EquipamentoCorrigido outro) {
        if(this.getNumeroEquipamentos()!=outro.getNumeroEquipamentos()) return;
        for(int i=0;i<this.getNumeroEquipamentos();i++) {
            this.setValor(i, outro.getValor(i));
            this.setMesCompra(i, outro.getMesCompra(i));
        }
    }
}
