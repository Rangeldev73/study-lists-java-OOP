package L3.Q2;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Qtd equipamentos para testar nos caminhoes: ");
        int n = sc.nextInt();

        Caminhao alfa = new CaminhaoAlfa(n);
        Caminhao beta = new CaminhaoBeta(n);

        for(int i=0;i<n;i++) {
            System.out.print("Tipo do pluviometro " + i + " (A, B, C): ");
            String tipo = sc.next();
            Pluviometro p = new Pluviometro(tipo);
            System.out.println("-> Peso: " + p.getPeso() + "kg | Capacidade: " + p.getCapacidade() + "ml");

            alfa.inserePluviometro(p);
            beta.inserePluviometro(p);
        }

        System.out.println("\nInsercoes finalizadas com sucesso!");
        sc.close();
    }
}
