package model;

public class Corrida {

    private String partida;
    private String destino;
    private String dataHora;
    private boolean reivindicada;
    private boolean avaliada;
    private double nota;
    private String comentario;
    private Passageiro passageiro;
    private MotoTaxista mototaxista;

    // Construtor
    public Corrida(String partida, String destino, String dataHora, Passageiro passageiro, MotoTaxista mototaxista) {
        this.partida = partida;
        this.destino = destino;
        this.dataHora = dataHora;
        this.passageiro = passageiro;
        this.mototaxista = mototaxista;
        this.reivindicada = false;
        this.avaliada = false;
        this.nota = 0.0;
        this.comentario = "";
    }

    // Construtor adicional (caso necessário)
    public Corrida(Passageiro passageiro, String partida, String destino, String dataHora) {
        this.partida = partida;
        this.destino = destino;
        this.dataHora = dataHora;
        this.passageiro = passageiro;
        this.mototaxista = null; // Se o mototaxista não for fornecido, pode ser nulo.
        this.reivindicada = false;
        this.avaliada = false;
        this.nota = 0.0;
        this.comentario = "";
    }

    // Getters e Setters
    public String getPartida() {
        return partida;
    }

    public void setPartida(String partida) {
        this.partida = partida;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public boolean isReivindicada() {
        return reivindicada;
    }

    public void setReivindicada(boolean reivindicada) {
        this.reivindicada = reivindicada;
    }

    public boolean isAvaliada() {
        return avaliada;
    }

    public void setAvaliada(boolean avaliada) {
        this.avaliada = avaliada;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
        this.avaliada = true;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public void setPassageiro(Passageiro passageiro) {
        this.passageiro = passageiro;
    }

    public MotoTaxista getMototaxista() {
        return mototaxista;
    }

    public void setMototaxista(MotoTaxista mototaxista) {
        this.mototaxista = mototaxista;
    }

    // Método auxiliar para obter apenas a data
    public String getData() {
        if (dataHora.contains(" ")) {
            return dataHora.split(" ")[0];
        }
        return dataHora;
    }

    // Método para resumo da corrida (usado em listagens)
    public String getResumo() {
        String status = reivindicada ? "Reivindicada" : "Não Reivindicada";
        return String.format("Data: %s | De: %s -> Para: %s | Passageiro: %s | Status: %s",
                getData(), partida, destino,
                passageiro != null ? passageiro.getNome() : "Desconhecido",
                status);
    }

    // Exibir detalhes completos da corrida
    public void exibirDetalhes() {
        System.out.println("----- Detalhes da Corrida -----");
        System.out.println("Passageiro: " + (passageiro != null ? passageiro.getNome() : "Desconhecido"));
        System.out.println("Mototaxista: " + (mototaxista != null ? mototaxista.getNome() : "Desconhecido"));
        System.out.println("Partida: " + partida);
        System.out.println("Destino: " + destino);
        System.out.println("Data/Hora: " + dataHora);
        System.out.println("Reivindicada: " + (reivindicada ? "Sim" : "Não"));
        System.out.println("Avaliada: " + (avaliada ? "Sim" : "Não"));
        if (avaliada) {
            System.out.println("Nota: " + nota);
            System.out.println("Comentário: " + comentario);
        }
        System.out.println("-------------------------------");
    }
}
