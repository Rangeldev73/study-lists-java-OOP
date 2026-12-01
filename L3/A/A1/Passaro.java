package L3.A.A1;

import L3.A.Animal;

public class Passaro implements Animal {
    private String nome;

    public Passaro(String nome) {
        this.nome = nome;
    }
    @Override
    public String getNomeEspecie() {return "PASSARO";}

    @Override
    public String getNomeAnimal() {return this.nome;}
}
