package L3.B.B4;

import L3.B.MovimentoConta;

public class MovimentoContaFuncional implements MovimentoConta {

    private String cpf;
    private float valor;

    public MovimentoContaFuncional(String cpf, float valor) {
        this.cpf = cpf;
        this.valor = valor;
    }

    @Override
    public String getCPFCorrentista() {return this.cpf;}

    @Override
    public float getValorMovimento() {return this.valor;}
}
