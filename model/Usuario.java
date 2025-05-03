package model;


public abstract class Usuario {
    private String nome;
    private String email;
    private int idade;
    private String sexo;
    private String dataNascimento;
    private String cpf;
    private String telefone;  
    
    public Usuario(String nome, String email, int idade, String sexo, String dataNascimento, String cpf, String telefone) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.telefone = telefone;  
    }

    
    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public int getIdade() {
        return idade;
    }

    public String getSexo() {
        return sexo;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;  // Getter para o telefone
    }

    // Métodos Setters (modificadores) para alterar as informações do usuário
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;  // Setter para o telefone
    }

    // Método abstrato que será implementado nas classes filhas (como Passageiro e MotoTaxista)
    // Ele será responsável por retornar o perfil do usuário
    public abstract String getPerfil();

    // Método toString que exibe as informações básicas do usuário, como nome e CPF
    @Override
    public String toString() {
        return "Nome: " + nome + ", CPF: " + cpf + ", Telefone: " + telefone;  // Incluindo telefone no toString
    }
}
