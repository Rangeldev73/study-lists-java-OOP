package L3.B.B5;

public class DespesasIndividuo {

    private DespesaMes[] despesas;
    private String cpf;

    public DespesasIndividuo(String cpf, DespesaMes[] despesas) {
        this.cpf = cpf;
        this.despesas = despesas.clone();
    }

    public String getCPF() {return this.cpf;}

    public DespesaMes totalizaMes(int mes) {
        float soma = 0;
        for(DespesaMes d : this.despesas) {
            if(d.getMes() == mes) {
                soma += d.getValor();
            }
        }
        return new DespesaMes(mes, soma);
    }
}
