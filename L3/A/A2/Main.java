package L3.A.A2;

public class Main {

    public static void main(String[] args) {
        ItemOrcamento[] subitens = {
            new ItemOrcamento("Cimento", 150.0f),
            new ItemOrcamento("Areia", 80.0f)
        };
        ItemOrcamento[] itens = {
            new ItemOrcamentoComplexo("Alvenaria", 0.0f, subitens),
            new ItemOrcamento("Tinta", 200.0f)
        };
        ItemOrcamentoComplexo orcamento = new ItemOrcamentoComplexo("Reforma", 0.0f, itens);

        System.out.println("Total: " + orcamento.getValor());

        String[] buscas = {"Tinta", "Alvenaria", "Telhado"};
        for(int i=0;i<buscas.length;i++) {
            ItemOrcamento res = orcamento.encontraItem(buscas[i]);
            System.out.println(buscas[i] + ": " + (res != null ? res.getValor() : "null"));
        }
    }
}
