package L2.Q2;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Quantidade de equipamentos em eq1: ");
        int n1 = sc.nextInt();
        EquipamentoCorrigido eq1 = new EquipamentoCorrigido(n1);

        for(int i=0;i<eq1.getNumeroEquipamentos();i++) {
            System.out.print("Equipamento " + i + " (valor e mes de compra): ");
            eq1.setValor(i, sc.nextInt());
            eq1.setMesCompra(i, sc.nextInt());
        }

        System.out.print("Percentual de correcao: ");
        int perc = sc.nextInt();

        eq1.corrige(perc);
        eq1.corrige(perc);

        System.out.println("\neq1 apos correcao de Jan e Fev:");
        for(int i=0;i<eq1.getNumeroEquipamentos();i++) {
            System.out.println("Eq[" + i + "] -> Valor: " + eq1.getValor(i) + " | Mes: " + eq1.getMesCompra(i));
        }

        System.out.print("\nQuantidade de equipamentos em eq2: ");
        int n2 = sc.nextInt();
        EquipamentoCorrigido eq2 = new EquipamentoCorrigido(n2);

        for(int i=0;i<eq2.getNumeroEquipamentos();i++) {
            System.out.print("Equipamento " + i + " (valor e mes de compra): ");
            eq2.setValor(i, sc.nextInt());
            eq2.setMesCompra(i, sc.nextInt());
        }

        eq1.substitui(eq2);

        System.out.println("\neq1 apos substitui(eq2):");
        for(int i=0;i<eq1.getNumeroEquipamentos();i++) {
            System.out.println("Eq[" + i + "] -> Valor: " + eq1.getValor(i) + " | Mes: " + eq1.getMesCompra(i));
        }

        sc.close();
    }
}
