package model;

import java.util.ArrayList;
import java.util.List;

// A classe MotoTaxista herda da classe abstrata Usuario
public class MotoTaxista extends Usuario {
    private final String endereco;
    private String placa;
    private final List<Integer> avaliacoes = new ArrayList<>();
    private double notaMedia;

    // Construtor atualizado conforme a estrutura do Usuario
    public MotoTaxista(String nome, String cpf, int idade, String telefone, String email, String genero, String nacionalidade, String endereco, String placa) {
        super(nome, cpf, idade, telefone, email, genero, nacionalidade);
        this.endereco = endereco;
        this.placa = placa;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public void adicionarAvaliacao(int nota) {
        if (nota >= 0 && nota <= 5) {
            this.avaliacoes.add(nota);
            calcularMedia();
        }
    }

    private void calcularMedia() {
        int soma = 0;
        for (int nota : avaliacoes) {
            soma += nota;
        }
        this.notaMedia = avaliacoes.isEmpty() ? 0 : (double) soma / avaliacoes.size();
    }

    @Override
    public String getPerfil() {
        return "MotoTaxista";
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Endereço: " + endereco +
               ", Placa: " + placa +
               ", Nota Média: " + String.format("%.2f", notaMedia);
    }
}
