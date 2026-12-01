package L3.B.B6;

import L3.B.Correntista;
import L3.B.B5.DespesasIndividuo;

public class CorrentistaDespesa extends Correntista {

    private DespesasIndividuo despesasPrevistas;

    public CorrentistaDespesa(String cpfCliente, float saldo, DespesasIndividuo despesas) {
        super(cpfCliente, saldo);
        this.despesasPrevistas = despesas;
    }

    public DespesasIndividuo getDespesasPrevistas() {return despesasPrevistas;}
}
