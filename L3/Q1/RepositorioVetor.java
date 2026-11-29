package L3.Q1;

public class RepositorioVetor implements Repositorio {

    private Pessoa[] dados;
    private int size;
    private int cursor;

    public RepositorioVetor() {
        this.dados = new Pessoa[10];
        this.size = 0;
        this.cursor = 0;
    }

    @Override
    public void guarda(Pessoa nova) {
        if(this.size==this.dados.length) {
            Pessoa[] novo = new Pessoa[this.dados.length*2];
            for(int i=0;i<this.size;i++) novo[i] = this.dados[i];
            this.dados = novo;
        }
        this.dados[this.size] = nova;
        this.size++;
    }

    @Override
    public Pessoa recupera(String cpf) {
        for(int i=0;i<this.size;i++) {
            if(this.dados[i].getCPF().equals(cpf)) return this.dados[i];
        }
        return null;
    }

    @Override
    public Pessoa primeiro() {
        if(this.size==0) return null;
        this.cursor = 0;
        return this.dados[this.cursor];
    }

    @Override
    public Pessoa proximo() {
        this.cursor++;
        if(this.cursor>=this.size) return null;
        return this.dados[this.cursor];
    }
}
