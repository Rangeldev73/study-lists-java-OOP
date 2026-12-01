package L3.B.B5;

public class Main {

    public static void main(String[] args) {
        DespesaMes[] gastos = {
            new DespesaDia(5, 3, 100.0f),
            new DespesaDia(12, 3, 50.0f),
            new DespesaMes(3, 200.0f),
            new DespesaMes(4, 80.0f)
        };
        DespesasIndividuo ind = new DespesasIndividuo("123.456.789-00", gastos);

        DespesaMes totalMarco = ind.totalizaMes(3);
        System.out.println("CPF: " + ind.getCPF() + " | Mês " + totalMarco.getMes() + ": " + totalMarco.getValor());
    }
}
