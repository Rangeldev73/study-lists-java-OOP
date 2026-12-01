package L3.A.A3;

import L3.A.A2.ItemOrcamento;
import L3.A.A2.ItemOrcamentoComplexo;

public class Main {

    public static AnimalOrcamento[] resolve(AnimalOrcamento[] vetor) {
        int qtd = 0;
        for(int i=0;i<vetor.length;i++) {
            if(vetor[i].orcamentoGastosAnimal().encontraItem("vacina W") != null) {
                qtd++;
            }
        }
        AnimalOrcamento[] resposta = new AnimalOrcamento[qtd];
        int j = 0;
        for(int i=0;i<vetor.length;i++) {
            if(vetor[i].orcamentoGastosAnimal().encontraItem("vacina W") != null) {
                resposta[j] = vetor[i];
                j++;
            }
        }
        return resposta;
    }

    public static void main(String[] args) {
        ItemOrcamento[] itensRex = {
            new ItemOrcamento("vacina W", 120.0f),
            new ItemOrcamento("Ração", 80.0f)
        };
        ItemOrcamentoComplexo orcRex = new ItemOrcamentoComplexo("Gastos Rex", 0.0f, itensRex);

        ItemOrcamento[] itensPiu = {
            new ItemOrcamento("Alpiste", 20.0f)
        };
        ItemOrcamentoComplexo orcPiu = new ItemOrcamentoComplexo("Gastos Piu", 0.0f, itensPiu);

        AnimalOrcamento[] animais = {
            new AnimalOrcamentoFuncional("Cachorro", "Rex", orcRex),
            new AnimalOrcamentoFuncional("Passaro", "Piu", orcPiu)
        };

        AnimalOrcamento[] comVacina = resolve(animais);
        for(AnimalOrcamento a : comVacina) {
            System.out.println(a.getNomeAnimal() + " (" + a.getNomeEspecie() + ")");
        }
    }
}
