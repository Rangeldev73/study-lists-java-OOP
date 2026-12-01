package L3.B.B4;

import L3.B.Correntista;
import L3.B.OperacoesBanco;

public class OperacoesBancoFuncional implements OperacoesBanco {

    @Override
    public Correntista encontraCorrentista(Correntista todosCorrentistas[], String cpfProcurado) {
        for(Correntista c : todosCorrentistas) {
            if(c.getCPFCliente().equals(cpfProcurado)) return c;
        }
        return null;
    }
}
