package L3.Q2;

public abstract class Caminhao {

    public Caminhao(int nEquipamentos) {}

    public abstract void inserePluviometro(Pluviometro p);
    public abstract int getCapacidadeTotal();
    public abstract String getTipoCaminhao();
    public abstract String getListaPluviometros();
}
