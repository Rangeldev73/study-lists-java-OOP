package L1.Q4;

public class Gabarito {
    private char[] respostasCorretas;

    public Gabarito(char[] respostasCorretas) {this.respostasCorretas = respostasCorretas;}

    public char respostaQuestao(int nQ) {
        if(nQ<1||nQ>15) return ' ';
        return Character.toUpperCase(respostasCorretas[nQ-1]);
    }
}
