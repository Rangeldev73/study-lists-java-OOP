package L1.Q3;

import L1.Q2.Data;
public class Voo {

    private int numeroVoo;
    private Data data;
    protected boolean[] ocupadas = new boolean[100];

    public Voo(int numeroVoo, Data data) {
        this.numeroVoo = numeroVoo;
        this.data = data;
    }

    public int proximoLivre() {
        for(int i=0;i<ocupadas.length;i++)  {
            if(!ocupadas[i]) return i+1;
        }
        return -1;
    }

    public boolean verifica(int c) {
        if(c < 1 || c > ocupadas.length) return false;
        return ocupadas[c-1];
    }

    public boolean ocupa(int c) {
        if(c < 1 || c > ocupadas.length) return false;
        if(ocupadas[c-1]) return false;
        ocupadas[c-1] = true;
        return true;
    }

    public int vagas() {
        int livres = 0;
        for(boolean o : ocupadas) if(!o) livres++;
        return livres;
    }

    public int getVoo() {return this.numeroVoo;}
    public Data getData() {return this.data;}

    @Override
    public Voo clone() {
        Voo copia = new Voo(this.numeroVoo, this.data.clone());
        copia.ocupadas = this.ocupadas.clone();
        return copia;
    }
}
