package L1.Q6;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Capacidade v1: ");
        int c1 = sc.nextInt();
        VetorOrdenado v1 = new VetorOrdenado(c1);

        System.out.print("Quantas palavras deseja inserir em v1? ");
        int qty1 = sc.nextInt();

        for(int i=0;i<qty1;i++) v1.insert(sc.next());

        System.out.println("Tamanho v1: " + v1.size());
        for(int i=0;i<v1.size();i++) System.out.println("v1[" + i + "]: " + v1.get(i));

        System.out.println("\nCapacidade v2: ");
        int c2 = sc.nextInt();
        VetorOrdenado v2 = new VetorOrdenado(c2);

        System.out.print("Quantas palavras deseja inserir em v2? ");
        int qty2 = sc.nextInt();

        for(int i=0;i<qty2;i++) v2.insert(sc.next());

        System.out.println("Tamanho v2: " + v2.size());
        for(int i=0;i<v2.size();i++) System.out.println("v2[" + i + "]: " + v2.get(i));

        VetorOrdenado v3 = v1.merge(v2);

        System.out.println("\nTamanho v3 (merge): " + v3.size());
        for(int i=0;i<v3.size();i++) System.out.println("v3[" + i + "]: " + v3.get(i));

        sc.close();
    }
}
