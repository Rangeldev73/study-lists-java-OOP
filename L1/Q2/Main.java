package L1.Q2;
import java.util.Scanner;
public class Main {
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int d = sc.nextInt();
        int m = sc.nextInt();
        int a = sc.nextInt();
        Data data1 = new Data(d, m, a);
        System.out.println(data1.getMesExtenso());
        Data dataclone = data1.clone();
        System.out.println(data1.compara(dataclone));
        System.out.println("DATA: "+data1.toString());
    }
}
