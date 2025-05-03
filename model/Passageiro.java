package model;

// A classe Passageiro herda da classe abstrata Usuario
public class Passageiro extends Usuario {
    private String profissao;
    private String endereco;

    public Passageiro(String nome, String cpf, int idade, String endereco, String telefone, String email, String genero, String nacionalidade, String profissao) {
        super(nome, cpf, idade, telefone, email, genero, nacionalidade);
        this.endereco = endereco;
        this.profissao = profissao;
    }

    public String getProfissao() {
        return profissao;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String getPerfil() {
        return "Passageiro";
    }

    @Override
    public String toString() {
        return super.toString() + 
               ", Profissão: " + profissao + 
               ", Endereço: " + endereco;
    }
}
