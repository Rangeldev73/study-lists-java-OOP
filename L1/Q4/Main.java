package L1.Q4;

import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char[] respGabarito = new char[15];
        for(int i = 0; i < 15; i++) {
            respGabarito[i] = sc.next().charAt(0);
        }

        Gabarito gab = new Gabarito(respGabarito);
        Prova p1 = new Prova(gab);
        Prova p2 = new Prova(gab);

        for(int i = 0; i < 15; i++) {
            p1.respostaAluno(sc.next().charAt(0));
        }

        for(int i = 0; i < 15; i++) {
            p2.respostaAluno(sc.next().charAt(0));
        }

        System.out.println("Aluno 1 -> Acertos: " + p1.acertos() + " | Nota: " + p1.nota());
        System.out.println("Aluno 2 -> Acertos: " + p2.acertos() + " | Nota: " + p2.nota());
        System.out.println("Maior nota: " + p1.maior(p2));
    }
}
