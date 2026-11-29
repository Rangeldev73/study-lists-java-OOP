package L3.Q2;

public class CaminhaoAlfa extends Caminhao {

    private Pluviometro[] carga;
    private int qtdAtual;
    private double pesoAtual;
    private final double PESO_MAXIMO = 5000.0;

    public CaminhaoAlfa(int nEquipamentos) {
        super(nEquipamentos);
        this.carga = new Pluviometro[nEquipamentos];
        this.qtdAtual = 0;
        this.pesoAtual = 0;
    }

    @Override
    public void inserePluviometro(Pluviometro p) {
        if(this.qtdAtual<this.carga.length&&(this.pesoAtual+p.getPeso())<=PESO_MAXIMO) {
            this.carga[this.qtdAtual] = p;
            this.qtdAtual++;
            this.pesoAtual+=p.getPeso();
        }
    }

    @Override
    public int getCapacidadeTotal() {
        int total = 0;
        for(int i=0;i<this.qtdAtual;i++) total+=this.carga[i].getCapacidade();
        return total;
    }

    @Override
    public String getTipoCaminhao() {
        return "Alfa";
    }

    @Override
    public String getListaPluviometros() {
        String lista = "";
        for(int i=0;i<this.qtdAtual;i++) lista+=this.carga[i].getTipo() + " ";
        return lista;
    }

}
