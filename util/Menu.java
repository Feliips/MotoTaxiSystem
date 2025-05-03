package util;

import java.util.Scanner;
import service.AppService;
import model.Corrida;
import model.MotoTaxista;
import model.Passageiro;

public class Menu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final AppService appService = new AppService();

    public static void exibirMenu() {
        while (true) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Cadastrar Passageiro");
            System.out.println("2 - Cadastrar Moto-taxista");
            System.out.println("3 - Agendar Corrida");
            System.out.println("4 - Reivindicar Corrida");
            System.out.println("5 - Avaliar Corrida");
            System.out.println("6 - Listar Corridas");
            System.out.println("7 - Listar Corridas por Data");
            System.out.println("8 - Listar Corridas por Status");
            System.out.println("9 - Listar Todos os Usuários");
            System.out.println("10 - Buscar Usuário por Nome");
            System.out.println("11 - Listar Usuários por Perfil");
            System.out.println("12 - Editar perfil do Passageiro");
            System.out.println("13 - Editar perfil do Moto-taxista");
            System.out.println("14 - Excluir Corrida (se não reivindicada)");
            System.out.println("15 - Relatório de Corridas de um Moto-taxista");
            System.out.println("16 - Relatório de uma Corrida");
            System.out.println("17 - Relatório de Corridas Não Reivindicadas");
            System.out.println("0 - Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: cadastrarPassageiro(); break;
                case 2: cadastrarMotoTaxista(); break;
                case 3: agendarCorrida(); break;
                case 4: reivindicarCorrida(); break;
                case 5: avaliarCorrida(); break;
                case 6: appService.listarCorridas(); break;
                case 7: listarCorridasPorData(); break;
                case 8: listarCorridasPorStatus(); break;
                case 9: appService.listarTodosUsuarios(); break;
                case 10: buscarUsuarioPorNome(); break;
                case 11: listarUsuariosPorPerfil(); break;
                case 12: editarPassageiro(); break;
                case 13: editarMotoTaxista(); break;
                case 14: excluirCorridaNaoReivindicada(); break;
                case 15: gerarRelatorioMotoTaxista(); break;
                case 16: gerarRelatorioCorrida(); break;
                case 17: appService.gerarRelatorioCorridasNaoReivindicadas(); break;
                case 0: System.out.println("Saindo..."); return;
                default: System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarPassageiro() {
        System.out.print("Nome do passageiro: "); String nome = scanner.nextLine();
        System.out.print("CPF do passageiro: "); String cpf = scanner.nextLine();
        System.out.print("Idade do passageiro: "); int idade = scanner.nextInt(); scanner.nextLine();
        System.out.print("Endereço do passageiro: "); String endereco = scanner.nextLine();
        System.out.print("Telefone do passageiro: "); String telefone = scanner.nextLine();
        System.out.print("Email do passageiro: "); String email = scanner.nextLine();
        System.out.print("Gênero do passageiro: "); String genero = scanner.nextLine();
        System.out.print("Nacionalidade do passageiro: "); String nacionalidade = scanner.nextLine();
        System.out.print("Profissão do passageiro: "); String profissao = scanner.nextLine();

        Passageiro passageiro = new Passageiro(
            nome, cpf, idade, endereco, telefone, email, genero, nacionalidade, profissao
        );
        appService.adicionarPassageiro(passageiro);
        System.out.println("Passageiro cadastrado com sucesso!");
    }

    private static void cadastrarMotoTaxista() {
        System.out.print("Nome do moto-taxista: "); String nome = scanner.nextLine();
        System.out.print("CPF do moto-taxista: "); String cpf = scanner.nextLine();
        System.out.print("Idade do moto-taxista: "); int idade = scanner.nextInt(); scanner.nextLine();
        System.out.print("Endereço do moto-taxista: "); String endereco = scanner.nextLine();
        System.out.print("Telefone do moto-taxista: "); String telefone = scanner.nextLine();
        System.out.print("Email do moto-taxista: "); String email = scanner.nextLine();
        System.out.print("Gênero do moto-taxista: "); String genero = scanner.nextLine();
        System.out.print("Profissão do moto-taxista: "); String profissao = scanner.nextLine();

        MotoTaxista motoTaxista = new MotoTaxista(
            nome, email, idade, genero, /*dataNascimento*/ "01/01/1970", cpf, telefone, endereco, profissao
        );
        appService.adicionarMotoTaxista(motoTaxista);
        System.out.println("Moto-taxista cadastrado com sucesso!");
    }

    private static void agendarCorrida() {
        System.out.print("CPF do passageiro: "); String cpf = scanner.nextLine();
        Passageiro p = appService.buscarPassageiroPorCpf(cpf);
        if (p == null) { System.out.println("Passageiro não encontrado."); return; }
        System.out.print("Ponto de partida: "); String partida = scanner.nextLine();
        System.out.print("Destino: "); String destino = scanner.nextLine();
        System.out.print("Data e Hora (ex: 20/04/2025 14:00): "); String dataHora = scanner.nextLine();
        Corrida corrida = new Corrida(p, partida, destino, dataHora);
        appService.adicionarCorrida(corrida);
        System.out.println("Corrida agendada com sucesso!");
    }

    private static void reivindicarCorrida() {
        System.out.print("CPF do moto-taxista: "); String cpf = scanner.nextLine();
        MotoTaxista m = appService.buscarMotoTaxistaPorCpf(cpf);
        if (m == null) { System.out.println("Moto-taxista não encontrado."); return; }
        appService.listarCorridasPorReivindicacao(false);
        System.out.print("Índice da corrida: "); int i = scanner.nextInt(); scanner.nextLine();
        if (appService.reivindicarCorrida(i, m)) System.out.println("Reivindicada com sucesso!");
        else System.out.println("Falha ao reivindicar.");
    }

    private static void avaliarCorrida() {
        System.out.print("Índice da corrida: "); int i = scanner.nextInt(); scanner.nextLine();
        System.out.print("Nota (1-5): "); double n = scanner.nextDouble(); scanner.nextLine();
        System.out.print("Comentário: "); String c = scanner.nextLine();
        if (appService.avaliarCorrida(i, n, c)) System.out.println("Avaliada com sucesso!");
        else System.out.println("Erro na avaliação.");
    }

    private static void listarCorridasPorData() {
        System.out.print("Data (ex: 20/04/2025): "); String d = scanner.nextLine();
        appService.listarCorridasPorData(d);
    }

    private static void listarCorridasPorStatus() {
        System.out.print("1=Reivindicadas 2=Não: "); int e = scanner.nextInt(); scanner.nextLine();
        appService.listarCorridasPorReivindicacao(e==1);
    }

    private static void buscarUsuarioPorNome() {
        System.out.print("Nome: "); String n = scanner.nextLine();
        appService.buscarUsuariosPorNome(n);
    }

    private static void listarUsuariosPorPerfil() {
        System.out.print("1=Passageiro 2=Moto: "); int t = scanner.nextInt(); scanner.nextLine();
        if (t==1) appService.listarPassageiros(); else appService.listarMotoTaxistas();
    }

    private static void editarPassageiro() {
        System.out.print("CPF do passageiro: "); String cpf = scanner.nextLine();
        Passageiro p = appService.buscarPassageiroPorCpf(cpf);
        if (p==null) { System.out.println("Não encontrado."); return;}        
        System.out.print("Novo nome: "); p.setNome(scanner.nextLine());
        System.out.print("Novo telefone: "); p.setTelefone(scanner.nextLine());
        System.out.print("Novo email: "); p.setEmail(scanner.nextLine());
        System.out.print("Novo endereço: "); p.setEndereco(scanner.nextLine());
        System.out.println("Atualizado!");
    }

    private static void editarMotoTaxista() {
        System.out.print("CPF do moto-taxista: "); String cpf = scanner.nextLine();
        MotoTaxista m = appService.buscarMotoTaxistaPorCpf(cpf);
        if (m==null) { System.out.println("Não encontrado."); return;}        
        System.out.print("Novo nome: "); m.setNome(scanner.nextLine());
        System.out.print("Novo telefone: "); m.setTelefone(scanner.nextLine());
        System.out.print("Novo email: "); m.setEmail(scanner.nextLine());
        System.out.println("Atualizado!");
    }

    private static void excluirCorridaNaoReivindicada() {
        System.out.print("CPF do passageiro: "); String cpf = scanner.nextLine();
        Passageiro p = appService.buscarPassageiroPorCpf(cpf);
        if (p==null) { System.out.println("Não encontrado."); return;}        
        appService.listarCorridasNaoReivindicadasDoPassageiro(p);
        System.out.print("Índice: "); int i = scanner.nextInt(); scanner.nextLine();
        if (appService.excluirCorridaNaoReivindicada(i,p)) System.out.println("Excluído!");
        else System.out.println("Falha ao excluir.");
    }

    private static void gerarRelatorioMotoTaxista() {
        System.out.print("CPF do moto-taxista: "); String cpf = scanner.nextLine();
        appService.gerarRelatorioPorMotoTaxista(cpf);
    }

    private static void gerarRelatorioCorrida() {
        System.out.print("Índice da corrida: "); int i = scanner.nextInt(); scanner.nextLine();
        appService.gerarRelatorioDeCorrida(i);
    }
    
}
