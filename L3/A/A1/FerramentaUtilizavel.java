package L3.A.A1;

import L3.A.Animal;
import L3.A.Ferramentas;

public class FerramentaUtilizavel implements Ferramentas {

    @Override
    public Animal[] filtraEspecie(Animal[] completo, String especieFiltrar) {
        int c=0;
        for(int i=0;i<completo.length;i++) {
            if(completo[i].getNomeEspecie().equals(especieFiltrar)) c++;
        }
        Animal[] resultado = new Animal[c];
        int iResult = 0;
        for(int i = 0;i<completo.length;i++) {
            if(completo[i].getNomeEspecie().equals(especieFiltrar)) {
                resultado[iResult] = completo[i];
                iResult++;
            }
        }
        return resultado;
    }

    @Override
    public String[] classificaEspecies(Animal[] completo) {
        String[] temp = new String[completo.length];
        int qtdUnicas = 0;
        for(int i=0;i<completo.length;i++) {
            String atual = completo[i].getNomeEspecie();
            boolean exists = false;

            for(int j=0;j<qtdUnicas;j++) {
                if(temp[j].equals(atual)) {
                    exists = true;
                    break;
                }
            }

            if(!exists) temp[qtdUnicas++] = atual;
        }
        String[] resultado = new String[qtdUnicas];
        for(int i=0;i<qtdUnicas;i++) resultado[i] = temp[i];
        return resultado;
    }
}
