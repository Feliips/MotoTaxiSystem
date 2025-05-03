package service;

import model.Passageiro;
import model.MotoTaxista;
import model.Corrida;

import java.util.List;
import java.util.ArrayList;

public class AppService {
    private final List<Passageiro> passageiros = new ArrayList<>();
    private final List<MotoTaxista> motoTaxistas = new ArrayList<>();
    private final List<Corrida> corridas = new ArrayList<>();
    private final UserService userService = new UserService();
    private final CorridaService corridaService = new CorridaService();

    // ========== Adicionar ==========
    public void adicionarPassageiro(Passageiro passageiro) {
        passageiros.add(passageiro);
    }

    public void adicionarMotoTaxista(MotoTaxista motoTaxista) {
        motoTaxistas.add(motoTaxista);
    }

    public void adicionarCorrida(Corrida corrida) {
        corridas.add(corrida);
    }

    // ========== Buscar por CPF ==========
    public Passageiro buscarPassageiroPorCpf(String cpf) {
        for (Passageiro p : passageiros) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        return null;
    }

    public MotoTaxista buscarMotoTaxistaPorCpf(String cpf) {
        for (MotoTaxista m : motoTaxistas) {
            if (m.getCpf().equals(cpf)) {
                return m;
            }
        }
        return null;
    }

    // ========== Reivindicar Corrida ==========
    public boolean reivindicarCorrida(int indice, MotoTaxista motoTaxista) {
        if (indice >= 0 && indice < corridas.size()) {
            Corrida corrida = corridas.get(indice);
            if (!corrida.isReivindicada()) {
                corrida.setMototaxista(motoTaxista); // Ajustado aqui
                corrida.setReivindicada(true);
                return true;
            }
        }
        return false;
    }

    // ========== Avaliar Corrida ==========
    public boolean avaliarCorrida(int indice, double nota, String comentario) {
        if (indice >= 0 && indice < corridas.size()) {
            Corrida corrida = corridas.get(indice);
            if (corrida.isReivindicada() && !corrida.isAvaliada()) {
                corrida.setNota(nota);
                corrida.setComentario(comentario);
                corrida.setAvaliada(true);
                return true;
            }
        }
        return false;
    }

    // ========== Excluir Corridas ==========
    public boolean excluirCorridaNaoReivindicada(int indice, Passageiro passageiro) {
        if (indice >= 0 && indice < corridas.size()) {
            Corrida c = corridas.get(indice);
            if (!c.isReivindicada() && c.getPassageiro().equals(passageiro)) {
                corridas.remove(indice);
                return true;
            }
        }
        return false;
    }

    // ========== Relatórios ==========
    public void gerarRelatorioPorMotoTaxista(String cpf) {
        MotoTaxista motoTaxista = buscarMotoTaxistaPorCpf(cpf);

        if (motoTaxista == null) {
            System.out.println("Moto-taxista não encontrado.");
            return;
        }

        List<Corrida> realizadas = corridas.stream()
            .filter(c -> c.getMototaxista() != null && c.getMototaxista().getCpf().equals(cpf)) // Ajustado aqui
            .toList();

        if (realizadas.isEmpty()) {
            System.out.println("Nenhuma corrida realizada por esse moto-taxista.");
            return;
        }

        System.out.println("\nCorridas realizadas por " + motoTaxista.getNome() + ":");
        for (Corrida corrida : realizadas) {
            System.out.println(corrida.getResumo());
        }
    }

    public void gerarRelatorioDeCorrida(int indice) {
        if (indice < 0 || indice >= corridas.size()) {
            System.out.println("Índice inválido.");
            return;
        }

        Corrida corrida = corridas.get(indice);

        System.out.println("=== RELATÓRIO DA CORRIDA ===");
        System.out.println("Data: " + corrida.getData());
        System.out.println("Partida: " + corrida.getPartida());
        System.out.println("Destino: " + corrida.getDestino());
        System.out.println("Passageiro: " + corrida.getPassageiro().getNome());

        if (corrida.isReivindicada()) {
            System.out.println("Moto-taxista: " + corrida.getMototaxista().getNome()); // Ajustado aqui
        } else {
            System.out.println("Moto-taxista: Não reivindicada");
        }

        if (corrida.isAvaliada()) {
            System.out.println("Avaliação: " + corrida.getNota());
            System.out.println("Comentário: " + corrida.getComentario());
        } else {
            System.out.println("Avaliação: Não avaliada");
        }
    }

    public void gerarRelatorioCorridasNaoReivindicadas() {
        List<Corrida> naoReivindicadas = corridas.stream()
            .filter(c -> !c.isReivindicada())
            .toList();

        if (naoReivindicadas.isEmpty()) {
            System.out.println("Todas as corridas foram reivindicadas.");
            return;
        }

        System.out.println("=== RELATÓRIO - Corridas Não Reivindicadas ===");
        for (int i = 0; i < naoReivindicadas.size(); i++) {
            System.out.println(i + " - " + naoReivindicadas.get(i).getResumo());
        }
    }

    // ========== Listagens ==========
    public void listarPassageiros() {
        userService.listarPassageiros(passageiros);
    }

    public void listarMotoTaxistas() {
        userService.listarMotoTaxistas(motoTaxistas);
    }

    public void listarCorridas() {
        corridaService.listarCorridas(corridas);
    }

    public void listarCorridasPorData(String data) {
        corridaService.listarCorridasPorData(corridas, data);
    }

    public void listarCorridasPorReivindicacao(boolean reivindicada) {
        corridaService.listarCorridasPorStatus(corridas, reivindicada);
    }

    public void listarCorridasNaoReivindicadasDoPassageiro(Passageiro passageiro) {
        for (int i = 0; i < corridas.size(); i++) {
            Corrida c = corridas.get(i);
            if (!c.isReivindicada() && c.getPassageiro().equals(passageiro)) {
                System.out.println(i + " - " + c.getResumo());
            }
        }
    }

    public void listarTodosUsuarios() {
        System.out.println("\n--- Passageiros ---");
        userService.listarPassageiros(passageiros);
        System.out.println("\n--- Moto-taxistas ---");
        userService.listarMotoTaxistas(motoTaxistas);

        System.out.println("\nTotal de passageiros: " + passageiros.size());
        System.out.println("Total de moto-taxistas: " + motoTaxistas.size());
    }

    public void buscarUsuariosPorNome(String nome) {
        userService.buscarUsuariosPorNome(passageiros, motoTaxistas, nome);
    }
}
