package L3.Q3;

import L3.Q2.*;

public class ControleCaminhao extends Controle {

    public static void selecionaCaminhao() {
        Caminhao melhor = null;

        while(true) {
            System.out.print("Tipo do caminhao (Alfa, Beta ou Fim): ");
            String tipo = leString();
            if(tipo.equalsIgnoreCase("Fim")) break;

            System.out.print("Numero de pluviometros: ");
            int n = leInteiro();

            Caminhao atual;
            if(tipo.equalsIgnoreCase("Alfa")) atual = new CaminhaoAlfa(n);
            else if(tipo.equalsIgnoreCase("Beta")) atual = new CaminhaoBeta(n);
            else continue;

            for(int i=0;i<n;i++) {
                System.out.print("Tipo do pluviometro " + i + ": ");
                atual.inserePluviometro(new Pluviometro(leString()));
            }

            if(melhor==null||atual.getCapacidadeTotal()>melhor.getCapacidadeTotal()) {
                melhor = atual;
            }
        }

        if(melhor!=null) {
            System.out.println("\nCaminhao mais apto:");
            System.out.println("Tipo: " + melhor.getTipoCaminhao());
            System.out.println("Pluviometros: " + melhor.getListaPluviometros());
        }
    }
}
