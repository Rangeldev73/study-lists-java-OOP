package L1.Q1;

public class Aluno {

    private static final double PESO_PROVA = 2.5;
    private static final double PESO_TRABALHO = 2.0;
    private static final double SOMA_PESOS = (PESO_PROVA * 2) + PESO_TRABALHO;
    private static final double MEDIA_NORMAL = 7.0;
    private static final double MEDIA_FINAL = 5.0;

    private String matricula;
    private String nome;
    private double p1;
    private double p2;
    private double trabalho;

    public Aluno(String matricula, String nome, double p1, double p2, double trabalho) {
        this.matricula = matricula;
        this.nome = nome;
        this.p1 = p1;
        this.p2 = p2;
        this.trabalho = trabalho;
    }

    public double media() {return ((p1*PESO_PROVA)+(p2*PESO_PROVA)+(trabalho*PESO_TRABALHO))/SOMA_PESOS;}
    public double finalNecessaria() {
        double m = media();
        if(m>=MEDIA_NORMAL) return 0;
        return MEDIA_FINAL*2-m;
    }
}
