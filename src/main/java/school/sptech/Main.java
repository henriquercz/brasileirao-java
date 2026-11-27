package school.sptech;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TimeDao dao = new TimeDao();
        Brasileirao brasileirao = new Brasileirao();

        try {
            List<Time> timesSalvos = dao.listar();

            for (Time time : timesSalvos) {
                brasileirao.adicionarTime(time);
            }
        } catch (RuntimeException e) {
            System.out.println("Não foi possível conectar ao banco: " + e.getMessage());
            System.out.println("Verifique se o MySQL está rodando e se o banco brasileirao foi criado.");
            scanner.close();
            return;
        }

        boolean executando = true;

        while (executando) {
            System.out.println();
            System.out.println("===== BRASILEIRÃO =====");
            System.out.println("1 - Cadastrar time");
            System.out.println("2 - Listar times");
            System.out.println("3 - Buscar time");
            System.out.println("4 - Simular rodada");
            System.out.println("5 - Ver classificação");
            System.out.println("0 - Sair");

            int opcao = lerInteiro(scanner, "Escolha uma opção: ");

            if (opcao == 1) {
                cadastrarTime(scanner, dao, brasileirao);
            } else if (opcao == 2) {
                listarTimes(dao);
            } else if (opcao == 3) {
                buscarTimes(scanner, dao);
            } else if (opcao == 4) {
                simularRodada(brasileirao);
            } else if (opcao == 5) {
                mostrarClassificacao(brasileirao);
            } else if (opcao == 0) {
                System.out.println("Até logo!");
                executando = false;
            } else {
                System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }

    private static void cadastrarTime(Scanner scanner, TimeDao dao, Brasileirao brasileirao) {
        System.out.println("Tipo do time:");
        System.out.println("1 - Tradicional");
        System.out.println("2 - Emergente");
        int tipo = lerInteiro(scanner, "Escolha o tipo: ");

        String nome = lerTexto(scanner, "Nome: ");
        String sigla = lerTexto(scanner, "Sigla (3 letras): ");
        String cidade = lerTexto(scanner, "Cidade: ");
        int forca = lerInteiro(scanner, "Força (1 a 100): ");

        try {
            Time time;

            if (tipo == 1) {
                int titulos = lerInteiro(scanner, "Quantidade de títulos: ");
                time = new TimeTradicional(nome, sigla, cidade, forca, titulos);
            } else if (tipo == 2) {
                int anos = lerInteiro(scanner, "Anos na Série A: ");
                time = new TimeEmergente(nome, sigla, cidade, forca, anos);
            } else {
                System.out.println("Tipo inválido.");
                return;
            }

            dao.salvar(time);
            brasileirao.adicionarTime(time);
            System.out.println("Time cadastrado com sucesso.");
        } catch (DadosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Erro ao salvar no banco: " + e.getMessage());
        }
    }

    private static void listarTimes(TimeDao dao) {
        try {
            List<Time> times = dao.listar();

            if (times.isEmpty()) {
                System.out.println("Nenhum time cadastrado.");
                return;
            }

            for (Time time : times) {
                System.out.println(time);
            }
        } catch (RuntimeException e) {
            System.out.println("Erro ao listar times: " + e.getMessage());
        }
    }

    private static void buscarTimes(Scanner scanner, TimeDao dao) {
        String termo = lerTexto(scanner, "Digite o nome ou a sigla: ");

        try {
            List<Time> times = dao.buscar(termo);

            if (times.isEmpty()) {
                System.out.println("Nenhum time encontrado.");
                return;
            }

            for (Time time : times) {
                System.out.println(time);
            }
        } catch (RuntimeException e) {
            System.out.println("Erro ao buscar times: " + e.getMessage());
        }
    }

    private static void simularRodada(Brasileirao brasileirao) {
        if (brasileirao.getTimes().size() < 2) {
            System.out.println("Cadastre pelo menos dois times para simular uma rodada.");
            return;
        }

        List<Partida> partidas = brasileirao.simularRodada();
        System.out.println("Rodada " + brasileirao.getRodadaAtual() + ":");

        for (Partida partida : partidas) {
            System.out.println(partida);
        }
    }

    private static void mostrarClassificacao(Brasileirao brasileirao) {
        List<LinhaTabela> tabela = brasileirao.classificar();

        if (tabela.isEmpty()) {
            System.out.println("Nenhuma partida simulada ainda.");
            return;
        }

        System.out.println("Pos | Time | Pts | J | V | E | D | GP | GC | SG");
        int posicao = 1;

        for (LinhaTabela linha : tabela) {
            System.out.println(posicao + " | " + linha.getTime().getSigla()
                    + " | " + linha.getPontos()
                    + " | " + linha.getJogos()
                    + " | " + linha.getVitorias()
                    + " | " + linha.getEmpates()
                    + " | " + linha.getDerrotas()
                    + " | " + linha.getGolsPro()
                    + " | " + linha.getGolsContra()
                    + " | " + linha.getSaldo());
            posicao++;
        }
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine();

            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static String lerTexto(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();

            if (!texto.isBlank()) {
                return texto;
            }

            System.out.println("O valor não pode ficar vazio.");
        }
    }
}
