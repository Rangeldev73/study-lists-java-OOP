package L1.Q3;

import java.util.Scanner;
import L1.Q2.Data;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int numVoo = sc.nextInt();
        int d = sc.nextInt();
        int m = sc.nextInt();
        int a = sc.nextInt();

        Data data1 = new Data(d, m, a);
        Voo voo1 = new Voo(numVoo, data1);

        System.out.println("Voo: " + voo1.getVoo() + " | Data: " + voo1.getData());
        System.out.println("Vagas iniciais: " + voo1.vagas());
        System.out.println("Próxima livre: " + voo1.proximoLivre());

        int cadeira = sc.nextInt();
        System.out.println("Ocupou cadeira " + cadeira + "? " + voo1.ocupa(cadeira));
        System.out.println("Está ocupada? " + voo1.verifica(cadeira));
        System.out.println("Vagas restantes: " + voo1.vagas());
        System.out.println("Próxima livre: " + voo1.proximoLivre());

        Voo vooClone = voo1.clone();
        System.out.println("Vagas no clone: " + vooClone.vagas());
    }
}
