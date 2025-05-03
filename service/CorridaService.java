package service;

import model.Corrida;
import java.util.List;

public class CorridaService {

    // ========================================
    // MÉTODO: Lista todas as corridas agendadas
    // ========================================
    public void listarCorridas(List<Corrida> corridas) {
        if (corridas.isEmpty()) {
            System.out.println("Nenhuma corrida agendada.");
        } else {
            for (Corrida corrida : corridas) {
                corrida.exibirDetalhes(); // Mostra as informações da corrida
            }
        }
    }

    // ===================================================
    // MÉTODO: Lista corridas filtrando por uma data específica
    // ===================================================
    public void listarCorridasPorData(List<Corrida> corridas, String data) {
        boolean encontrou = false;

        for (Corrida corrida : corridas) {
            // Verifica se a data está contida na data/hora da corrida
            if (corrida.getDataHora().contains(data)) {
                corrida.exibirDetalhes();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma corrida encontrada para a data: " + data);
        }
    }

    // =====================================================
    // MÉTODO: Lista corridas com base no status de reivindicação
    // =====================================================
    public void listarCorridasPorStatus(List<Corrida> corridas, boolean reivindicada) {
        boolean encontrou = false;

        for (Corrida corrida : corridas) {
            if (corrida.isReivindicada() == reivindicada) {
                corrida.exibirDetalhes();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma corrida com o status especificado.");
        }
    }
}
