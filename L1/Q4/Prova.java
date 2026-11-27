package L1.Q4;

public class Prova {
    private static final double VALOR_PRIMEIRAS_QUESTOES = 0.5;
    private static final double VALOR_QUESTOES_FINAIS = 1.0;
    private Gabarito gabarito;
    private char[] respostasAluno = new char[15];
    private int questaoAtual;

    public Prova(Gabarito gabarito) {
        this.gabarito = gabarito;
        this.questaoAtual = 0;
    }

    public void respostaAluno(char r) {
        if(questaoAtual<15) {
            respostasAluno[questaoAtual] = Character.toUpperCase(r);
            questaoAtual++;
        }
    }

    public int acertos() {
        int acertos = 0;
        for(int i=0;i<questaoAtual;i++) if(respostasAluno[i]==gabarito.respostaQuestao(i+1)) acertos++;
        return acertos;
    }

    public double nota() {
        double nota=0;
        for(int i=0; i<questaoAtual;i++) {
            if(respostasAluno[i]==gabarito.respostaQuestao(i+1)) nota += (i<10) ? VALOR_PRIMEIRAS_QUESTOES : VALOR_QUESTOES_FINAIS;
        }
        return nota;
    }

    public double maior(Prova outra) {
        if(this.acertos()!=outra.acertos()) return this.acertos()>outra.acertos() ? this.nota() : outra.nota();
        if(this.nota()==outra.nota()) return this.nota();
        return this.nota() > outra.nota() ? this.nota() : outra.nota(); 
    }
}
