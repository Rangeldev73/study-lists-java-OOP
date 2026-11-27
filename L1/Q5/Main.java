package L1.Q5;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Capacidade v1: ");
        int c = sc.nextInt();
        Vetor v1 = new Vetor(c);

        System.out.print("Quantas palavras deseja inserir? ");
        int qty = sc.nextInt();

        for(int i=1;i<=qty;i++) v1.insert(sc.next());

        System.out.println("Tamanho atual: " + v1.size());

        for(int i=0;i<v1.size();i++) System.out.println("Posição " + i + ": " + v1.get(i));


        sc.close();
    }
}
