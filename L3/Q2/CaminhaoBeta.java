package L3.Q2;

public class CaminhaoBeta extends Caminhao{

    private Pluviometro[] carga;
    private int qtdAtual;

    public CaminhaoBeta(int nEquipamentos) {
        super(nEquipamentos);
        this.carga = new Pluviometro[nEquipamentos];
        this.qtdAtual=0;
    }

    @Override
    public void inserePluviometro(Pluviometro p) {
        if(this.qtdAtual>=this.carga.length) return;
        for(int i=0;i<this.qtdAtual;i++) {
            if(this.carga[i].getTipo().equals(p.getTipo())) return;
        }
        this.carga[this.qtdAtual] = p;
        this.qtdAtual++;
    }

    @Override
    public int getCapacidadeTotal() {
        int total = 0;
        for(int i=0;i<this.qtdAtual;i++) total+=this.carga[i].getCapacidade();
        return total;
    }

    @Override
    public String getTipoCaminhao() {
        return "Beta";
    }

    @Override
    public String getListaPluviometros() {
        String lista = "";
        for(int i=0;i<this.qtdAtual;i++) lista+=this.carga[i].getTipo() + " ";
        return lista;
    }
}
