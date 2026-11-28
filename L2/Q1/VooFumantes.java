package L2.Q1;

import L1.Q3.Voo;
import L1.Q2.Data;

public class VooFumantes extends Voo{

    private int vagasFumantes;

    public VooFumantes(int numeroVoo, Data data, int vagas, int vagasFumantes) {
        super(numeroVoo, data);
        this.ocupadas = new boolean[vagas];
        this.vagasFumantes = vagasFumantes;
    }

    public int maxVagas() {return this.ocupadas.length;}
    public int cadeirasFumantes() {return this.vagasFumantes;}

    public char tipo(int ncadeira) {
        if(ncadeira>(maxVagas() - this.vagasFumantes)&&ncadeira<=maxVagas()) return 'F';
        return 'N';
    }
}
