package L3.B.B4;

import L3.B.Correntista;
import L3.B.MovimentoConta;
import L3.B.OperacoesBanco;

public class Main {

    public static void resolve(Correntista[] correntistas, MovimentoConta[] movimentos, OperacoesBanco operar) {
        for(MovimentoConta m : movimentos) {
            Correntista c = operar.encontraCorrentista(correntistas, m.getCPFCorrentista());
            if(c != null) {
                c.setSaldo(c.getSaldo() + m.getValorMovimento());
            }
        }
    }

    public static void main(String[] args) {
        Correntista[] correntistas = {
            new Correntista("111", 100.0f),
            new Correntista("222", 250.0f)
        };
        MovimentoConta[] movimentos = {
            new MovimentoContaFuncional("111", 50.0f),
            new MovimentoContaFuncional("111", -30.0f),
            new MovimentoContaFuncional("222", -100.0f),
            new MovimentoContaFuncional("999", 500.0f)
        };
        OperacoesBanco op = new OperacoesBancoFuncional();

        resolve(correntistas, movimentos, op);

        for(Correntista c : correntistas) {
            System.out.println("CPF " + c.getCPFCliente() + ": " + c.getSaldo());
        }
    }
}
