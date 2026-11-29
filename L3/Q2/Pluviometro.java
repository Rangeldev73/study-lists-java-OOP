package L3.Q2;

public class Pluviometro {

    protected String tipo;

    public Pluviometro(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return this.tipo;
    }

    public int getPeso() {
        if(this.tipo.equalsIgnoreCase("A")) return 1500;
        if(this.tipo.equalsIgnoreCase("B")) return 2500;
        if(this.tipo.equalsIgnoreCase("C")) return 3500;
        return 1000;
    }

    public int getCapacidade() {
        if(this.tipo.equalsIgnoreCase("A")) return 500;
        if(this.tipo.equalsIgnoreCase("B")) return 1000;
        if(this.tipo.equalsIgnoreCase("C")) return 2000;
        return 250;
    }
}
