package L2.Q2;

public class Equipamento {

    private int[] valores;

    public Equipamento(int nEquipamentos) {
        this.valores = new int[nEquipamentos];
    }

    public int getNumeroEquipamentos() {return this.valores.length;}
    public int getValor(int nEquipamento) {return this.valores[nEquipamento];}
    public void setValor(int nEquipamento, int valor) {this.valores[nEquipamento] = valor;}

}
