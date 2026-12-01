package L3.A.A1;

import L3.A.Animal;
import L3.A.Ferramentas;

public class Main {

    public static Resultado[] contabilizarEspecies(Animal[] A, Ferramentas f) {
        String[] especies = f.classificaEspecies(A);
        Resultado[] resposta = new Resultado[especies.length];
        for(int i=0;i<especies.length;i++) {
            String atual = especies[i];
            int qtd = f.filtraEspecie(A, atual).length;
            resposta[i] = new Resultado(atual, qtd);
        }
        return resposta;
    }

    public static void main(String[] args) {
        Animal[] animais = {
            new Passaro("Piu"),
            new Cachorro("Rex"),
            new Cachorro("Bob")
        };
        Ferramentas f = new FerramentaUtilizavel();
        Resultado[] result = contabilizarEspecies(animais, f);
        for(Resultado r : result ) {System.out.println(r.getNomeEspecie() + ": " + r.getQuantidade());}
    }
}
