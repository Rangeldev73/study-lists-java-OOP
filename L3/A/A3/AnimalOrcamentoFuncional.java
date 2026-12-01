package L3.A.A3;

import L3.A.A2.ItemOrcamentoComplexo;

public class AnimalOrcamentoFuncional implements AnimalOrcamento {

    private String especie;
    private String nome;
    private ItemOrcamentoComplexo orcamento;

    public AnimalOrcamentoFuncional(String especie, String nome,  ItemOrcamentoComplexo orcamento) {
        this.nome  = nome;
        this.especie = especie;
        this.orcamento = orcamento;
    }

    @Override
    public String getNomeEspecie() {return this.especie;}

    @Override
    public String getNomeAnimal() {return this.nome;}

    @Override
    public ItemOrcamentoComplexo orcamentoGastosAnimal() {return this.orcamento;}
}
