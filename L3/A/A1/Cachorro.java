package L3.A.A1;

import L3.A.Animal;

public class Cachorro implements Animal {

    private String nome;

    public Cachorro(String nome) {
        this.nome = nome;
    }

    @Override
    public String getNomeEspecie() {return "CACHORRO";}

    @Override
    public String getNomeAnimal() {return this.nome;}
}
