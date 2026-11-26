package L1.Q1;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("3232", "Jão", 7, 4, 8);

        System.out.println("MEDIA: "+a1.media());
        System.out.println("NOTA NECESSÁRIA FINAL: "+ a1.finalNecessaria());
    }
}
