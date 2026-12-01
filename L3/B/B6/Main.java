package L3.B.B6;

import L3.B.B5.DespesaDia;
import L3.B.B5.DespesaMes;
import L3.B.B5.DespesasIndividuo;

public class Main {

    public static CorrentistaDespesa[] resolve(CorrentistaDespesa[] todos) {
        int qtd = 0;
        for(CorrentistaDespesa c : todos) {
            if(c.getDespesasPrevistas().totalizaMes(3).getValor() <= c.getSaldo()) {
                qtd++;
            }
        }
        CorrentistaDespesa[] novo = new CorrentistaDespesa[qtd];
        int iFinal = 0;
        for(int i=0;i<todos.length;i++) {
            if(todos[i].getDespesasPrevistas().totalizaMes(3).getValor() <= todos[i].getSaldo()) {
                novo[iFinal] = todos[i];
                iFinal++;
            }
        }
        return novo;
    }

    public static void main(String[] args) {
        DespesaMes[] g1 = { new DespesaDia(5, 3, 200.0f), new DespesaMes(3, 100.0f) }; // Total Março: 300
        DespesaMes[] g2 = { new DespesaMes(3, 500.0f) }; // Total Março: 500
        DespesaMes[] g3 = { new DespesaMes(3, 150.0f), new DespesaMes(4, 900.0f) }; // Total Março: 150 (Abril ignorado)

        CorrentistaDespesa[] todos = {
            new CorrentistaDespesa("111", 400.0f, new DespesasIndividuo("111", g1)), // Entra (300 <= 400)
            new CorrentistaDespesa("222", 300.0f, new DespesasIndividuo("222", g2)), // Não entra (500 > 300)
            new CorrentistaDespesa("333", 150.0f, new DespesasIndividuo("333", g3))  // Entra (150 <= 150)
        };

        CorrentistaDespesa[] aprovados = resolve(todos);
        for(CorrentistaDespesa c : aprovados) {
            System.out.println("CPF: " + c.getCPFCliente() + " | Saldo: " + c.getSaldo());
        }
    }
}
