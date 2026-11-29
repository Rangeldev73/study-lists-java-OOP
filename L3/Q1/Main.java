package L3.Q1;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Repositorio a = new RepositorioVetor();
        Repositorio b = new RepositorioVetor();
        Repositorio c = new RepositorioVetor();
        Repositorio d = new RepositorioVetor();
        Utilitarios u = new Utilitarios();

        System.out.print("Quantidade de pessoas em A: ");
        int n1 = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n1;i++) {
            System.out.print("Pessoa " + i + " (nome): ");
            String nome = sc.nextLine();
            System.out.print("Pessoa " + i + " (cpf): ");
            String cpf = sc.nextLine();
            a.guarda(new PessoaConcreta(nome, cpf));
        }

        u.duplica(a, b);

        System.out.println("\nRepositorio B apos duplica(A, B):");
        Pessoa p = b.primeiro();
        while(p!=null) {
            System.out.println("Nome: " + p.getNome() + " | CPF: " + p.getCPF());
            p = b.proximo();
        }

        System.out.print("\nQuantidade de pessoas em C (para testar diferenca): ");
        int n2 = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n2;i++) {
            System.out.print("Pessoa " + i + " (nome): ");
            String nome = sc.nextLine();
            System.out.print("Pessoa " + i + " (cpf): ");
            String cpf = sc.nextLine();
            c.guarda(new PessoaConcreta(nome, cpf));
        }

        u.diferenca(a, c, d);

        System.out.println("\nRepositorio D apos diferenca(A, C, D):");
        p = d.primeiro();
        while(p!=null) {
            System.out.println("Nome: " + p.getNome() + " | CPF: " + p.getCPF());
            p = d.proximo();
        }

        sc.close();
    }
}
