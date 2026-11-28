package L2.Q1;

import java.util.Scanner;
import L1.Q2.Data;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int numVoo = sc.nextInt();
        int d = sc.nextInt();
        int m = sc.nextInt();
        int a = sc.nextInt();
        int vagas = sc.nextInt();
        int vagasFumantes = sc.nextInt();

        Data data1 = new Data(d, m, a);
        VooFumantes voo1 = new VooFumantes(numVoo, data1, vagas, vagasFumantes);

        System.out.println("Voo: " + voo1.getVoo() + " | Data: " + voo1.getData());
        System.out.println("Máximo de vagas: " + voo1.maxVagas());
        System.out.println("Cadeiras fumantes: " + voo1.cadeirasFumantes());
        System.out.println("Vagas disponíveis: " + voo1.vagas());

        int cadeira = sc.nextInt();
        System.out.println("Tipo da cadeira " + cadeira + ": " + voo1.tipo(cadeira));
        System.out.println("Ocupou cadeira " + cadeira + "? " + voo1.ocupa(cadeira));
        System.out.println("Está ocupada? " + voo1.verifica(cadeira));
        System.out.println("Próxima livre: " + voo1.proximoLivre());
        System.out.println("Vagas restantes: " + voo1.vagas());

        sc.close();
    }
}
