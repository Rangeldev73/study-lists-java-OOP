package L3.Q1;

public class PessoaConcreta implements Pessoa{

    private String cpf;
    private String nome;

    public PessoaConcreta(String nome, String cpf) {
        this.cpf = cpf;
        this.nome = nome;
    }

    @Override
    public String getCPF() {return this.cpf;}

    @Override
    public String getNome() {return this.nome;}

}
