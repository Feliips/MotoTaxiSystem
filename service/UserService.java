package service;

import model.Passageiro;
import model.MotoTaxista;
import java.util.List;

public class UserService {

    // ==================================================
    // MÉTODO: Lista todos os passageiros cadastrados
    // ==================================================
    public void listarPassageiros(List<Passageiro> passageiros) {
        if (passageiros.isEmpty()) {
            System.out.println("Nenhum passageiro cadastrado.");
        } else {
            for (Passageiro passageiro : passageiros) {
                System.out.println(passageiro.toString()); // Exibe detalhes do passageiro
            }
        }
    }

    // ===========================================================
    // MÉTODO: Lista todos os moto-taxistas cadastrados no sistema
    // ===========================================================
    public void listarMotoTaxistas(List<MotoTaxista> motoTaxistas) {
        if (motoTaxistas.isEmpty()) {
            System.out.println("Nenhum moto-taxista cadastrado.");
        } else {
            for (MotoTaxista motoTaxista : motoTaxistas) {
                System.out.println(motoTaxista.toString()); // Exibe detalhes do moto-taxista
            }
        }
    }

    // ============================================================
// MÉTODO: Lista usuários cujo nome contém a string buscada
// ============================================================
public void buscarUsuariosPorNome(List<Passageiro> passageiros, List<MotoTaxista> motoTaxistas, String nome) {
    boolean encontrou = false;

    for (Passageiro p : passageiros) {
        if (p.getNome().toLowerCase().contains(nome.toLowerCase())) {
            System.out.println("[Passageiro] " + p.toString());
            encontrou = true;
        }
    }

    for (MotoTaxista m : motoTaxistas) {
        if (m.getNome().toLowerCase().contains(nome.toLowerCase())) {
            System.out.println("[Moto-taxista] " + m.toString());
            encontrou = true;
        }
    }

    if (!encontrou) {
        System.out.println("Nenhum usuário encontrado com esse nome.");
    }
}

}
