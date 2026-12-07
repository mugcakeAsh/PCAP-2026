/*
 * Disciplina: 2026-PCAP
 * Projeto: MeuApp v5.0 - Fliperama em Java (Aulas 33 e 34)
 * Autor: Gabriela
 * LIAC: o menu valida cada escolha. Cada jogador liga o apelido
 * ao total de partidas concluídas. O cadastro é recuperado do CSV.
 */
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Fliperama {
    private static final Scanner ENTRADA = new Scanner(System.in);
    private static final Random SORTEIO = new Random();
    private static final String[] JOGADAS = {"PEDRA", "PAPEL", "TESOURA"};
    private static final Path ARQUIVO = Paths.get("jogadores.csv");

    private static final class Jogador {
        String apelido;
        int partidas;

        Jogador(String apelido, int partidas) {
            this.apelido = apelido;
            this.partidas = partidas;
        }
    }

    private static void titulo(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }

    private static String perguntar(String mensagem) {
        System.out.print(mensagem + " ");
        return ENTRADA.hasNextLine() ? ENTRADA.nextLine().trim() : null;
    }

    private static int lerNumero(String mensagem, int minimo, int maximo) {
        String texto;
        while ((texto = perguntar(mensagem)) != null) {
            try {
                int numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException erro) {
                // Uma entrada que não seja número precisa ser digitada de novo.
            }
            System.out.printf("Escolha um número de %d a %d.%n", minimo, maximo);
        }
        return -1;
    }

    private static void mostrarMenu() {
        titulo("FLIPERAMA DA GABRIELA");
        System.out.println("[1] Adivinhe o Número");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[4] Quiz de Informática");
        System.out.println("[5] Alterar apelido");
        System.out.println("[6] Excluir jogador");
        System.out.println("[7] Ranking por partidas");
        System.out.println("[8] Pedra, Papel e Tesoura");
        System.out.println("[0] Salvar e sair");
    }

    private static boolean apelidoValido(String apelido) {
        return apelido != null && !apelido.isEmpty() && !apelido.contains(",");
    }

    private static String lerApelido(String mensagem) {
        String apelido;
        while ((apelido = perguntar(mensagem)) != null) {
            if (apelidoValido(apelido)) {
                return apelido;
            }
            System.out.println("Informe um apelido não vazio e sem vírgula.");
        }
        return null;
    }

    private static int buscar(List<Jogador> cadastro, String apelido) {
        String procurado = apelido.toLowerCase(Locale.ROOT);
        for (int i = 0; i < cadastro.size(); i++) {
            String registrado = cadastro.get(i).apelido.toLowerCase(Locale.ROOT);
            if (registrado.equals(procurado)) {
                return i;
            }
        }
        return -1;
    }

    private static boolean cadastrar(List<Jogador> cadastro) {
        titulo("CADASTRO");
        String apelido = lerApelido("Apelido:");
        if (apelido == null) {
            return false;
        }
        if (buscar(cadastro, apelido) != -1) {
            System.out.println("Esse apelido já está no cadastro.");
            return false;
        }
        cadastro.add(new Jogador(apelido, 0));
        System.out.println("Cadastro incluído: " + apelido + ".");
        return true;
    }

    private static void listar(List<Jogador> cadastro) {
        titulo("JOGADORES");
        if (cadastro.isEmpty()) {
            System.out.println("O cadastro está vazio.");
        }
        for (Jogador jogador : cadastro) {
            System.out.printf("%s - %d partida(s)%n", jogador.apelido, jogador.partidas);
        }
    }

    private static int escolherJogador(List<Jogador> cadastro, String mensagem) {
        String apelido = lerApelido(mensagem);
        if (apelido == null) {
            return -1;
        }

        int posicao = buscar(cadastro, apelido);
        if (posicao == -1) {
            System.out.println("Apelido não cadastrado.");
        }
        return posicao;
    }

    private static boolean alterar(List<Jogador> cadastro) {
        titulo("ALTERAR APELIDO");
        int posicao = escolherJogador(cadastro, "Apelido atual:");
        if (posicao == -1) {
            return false;
        }

        String novo = lerApelido("Apelido novo:");
        if (novo == null) {
            return false;
        }
        int duplicado = buscar(cadastro, novo);
        if (duplicado != -1 && duplicado != posicao) {
            System.out.println("Esse apelido já está no cadastro.");
            return false;
        }

        cadastro.get(posicao).apelido = novo;
        System.out.println("Novo apelido: " + novo + ".");
        return true;
    }

    private static boolean excluir(List<Jogador> cadastro) {
        titulo("EXCLUIR JOGADOR");
        int posicao = escolherJogador(cadastro, "Apelido a excluir:");
        if (posicao == -1) {
            return false;
        }

        String apelido = cadastro.get(posicao).apelido;
        int confirma = lerNumero("Remover " + apelido + "? [1] Sim [0] Não:", 0, 1);
        if (confirma != 1) {
            System.out.println("Exclusão cancelada.");
            return false;
        }

        cadastro.remove(posicao);
        System.out.println("Cadastro removido: " + apelido + ".");
        return true;
    }

    private static void mostrarRanking(List<Jogador> cadastro) {
        titulo("RANKING POR PARTIDAS");
        List<Jogador> ranking = new ArrayList<>(cadastro);
        ranking.sort(Comparator.comparingInt((Jogador jogador) -> jogador.partidas).reversed()
                .thenComparing(jogador -> jogador.apelido, String.CASE_INSENSITIVE_ORDER));
        if (ranking.isEmpty()) {
            System.out.println("O cadastro está vazio.");
        }
        for (int i = 0; i < ranking.size(); i++) {
            Jogador jogador = ranking.get(i);
            System.out.printf("%d. %s - %d partida(s)%n", i + 1, jogador.apelido, jogador.partidas);
        }
    }

    private static void contarPartida(Jogador jogador) {
        if (jogador.partidas < Integer.MAX_VALUE) {
            jogador.partidas++;
        }
    }

    private static boolean jogarAdivinhe(List<Jogador> cadastro) {
        titulo("ADIVINHE O NÚMERO");
        int posicao = escolherJogador(cadastro, "Quem vai jogar?");
        if (posicao == -1) {
            return false;
        }

        int segredo = SORTEIO.nextInt(100) + 1;
        int tentativas = 0;
        int palpite;
        while ((palpite = lerNumero("Palpite de 1 a 100:", 1, 100)) != -1) {
            tentativas++;
            if (palpite == segredo) {
                contarPartida(cadastro.get(posicao));
                System.out.printf("Acertou em %d palpite(s)!%n", tentativas);
                return true;
            }
            System.out.println(palpite < segredo ? "Tente um número maior." : "Tente um número menor.");
        }
        return false;
    }

    private static int lerJogada() {
        String texto;
        while ((texto = perguntar("Pedra, papel ou tesoura?")) != null) {
            String escolha = texto.toUpperCase(Locale.ROOT);
            for (int i = 0; i < JOGADAS.length; i++) {
                if (JOGADAS[i].equals(escolha)) {
                    return i;
                }
            }
            System.out.println("Escolha pedra, papel ou tesoura.");
        }
        return -1;
    }

    private static boolean jogarPpt(List<Jogador> cadastro) {
        titulo("PEDRA, PAPEL E TESOURA");
        int posicao = escolherJogador(cadastro, "Quem vai jogar?");
        if (posicao == -1) {
            return false;
        }

        int pontosJogador = 0;
        int pontosComputador = 0;
        for (int rodada = 1; rodada <= 3; rodada++) {
            System.out.println("Rodada " + rodada + " de 3");
            int escolha = lerJogada();
            if (escolha == -1) {
                return false;
            }

            int computador = SORTEIO.nextInt(JOGADAS.length);
            System.out.println("O computador escolheu " + JOGADAS[computador] + ".");
            if (escolha == computador) {
                System.out.println("Empate na rodada.");
            } else if ((escolha + 2) % JOGADAS.length == computador) {
                pontosJogador++;
                System.out.println("Você venceu a rodada.");
            } else {
                pontosComputador++;
                System.out.println("O computador venceu a rodada.");
            }
        }

        contarPartida(cadastro.get(posicao));
        System.out.printf("Placar final: você %d - %d computador.%n", pontosJogador, pontosComputador);
        return true;
    }

    private static boolean jogarQuiz(List<Jogador> cadastro) {
        titulo("QUIZ DE INFORMÁTICA");
        int posicao = escolherJogador(cadastro, "Quem vai jogar?");
        if (posicao == -1) {
            return false;
        }

        // Perguntas do meu jogo autoral em fliperama/meujogo.py.
        String[][] perguntas = {
            {"Qual componente executa as instruções do computador?", "Teclado", "Processador", "Monitor"},
            {"Qual é a extensão de um arquivo Python?", ".jpg", ".py", ".mp3"},
            {"Qual comando mostra uma mensagem na tela?", "print", "input", "randint"}
        };
        int[] respostas = {2, 2, 1};

        int acertos = 0;
        for (int i = 0; i < perguntas.length; i++) {
            String[] pergunta = perguntas[i];
            System.out.printf("Pergunta %d de %d%n%s%n", i + 1, perguntas.length, pergunta[0]);
            for (int alternativa = 1; alternativa < pergunta.length; alternativa++) {
                System.out.printf("[%d] %s%n", alternativa, pergunta[alternativa]);
            }

            int resposta = lerNumero("Resposta:", 1, pergunta.length - 1);
            if (resposta == -1) {
                return false;
            }
            if (resposta == respostas[i]) {
                acertos++;
                System.out.println("Resposta correta!");
            } else {
                System.out.println("Resposta certa: " + pergunta[respostas[i]] + ".");
            }
        }

        contarPartida(cadastro.get(posicao));
        System.out.printf("Total de acertos: %d de %d.%n", acertos, perguntas.length);
        titulo(acertos >= 2 ? "VOCÊ VENCEU O QUIZ!" : "TENTE OUTRA VEZ!");
        return true;
    }

    private static List<Jogador> carregar() throws IOException {
        List<Jogador> cadastro = new ArrayList<>();
        if (Files.notExists(ARQUIVO)) {
            return cadastro;
        }

        try (Scanner arquivo = new Scanner(ARQUIVO.toFile(), "UTF-8")) {
            while (arquivo.hasNextLine()) {
                String[] campos = arquivo.nextLine().split(",", -1);
                if (campos.length != 2) {
                    continue;
                }

                String apelido = campos[0].trim();
                try {
                    int partidas = Integer.parseInt(campos[1].trim());
                    if (apelidoValido(apelido) && partidas >= 0 && buscar(cadastro, apelido) == -1) {
                        cadastro.add(new Jogador(apelido, partidas));
                    }
                } catch (NumberFormatException erro) {
                    // Pula registros incompletos e continua lendo o arquivo.
                }
            }

            IOException falha = arquivo.ioException();
            if (falha != null) {
                throw falha;
            }
        }
        return cadastro;
    }

    private static void salvar(List<Jogador> cadastro) throws IOException {
        Path destino = ARQUIVO.toAbsolutePath();
        Path temporario = Files.createTempFile(destino.getParent(), "jogadores-", ".tmp");
        try {
            try (PrintWriter arquivo = new PrintWriter(temporario.toFile(), "UTF-8")) {
                for (Jogador jogador : cadastro) {
                    arquivo.println(jogador.apelido + "," + jogador.partidas);
                }
                if (arquivo.checkError()) {
                    throw new IOException("Não foi possível gravar " + ARQUIVO + ".");
                }
            }
            Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporario);
        }
    }

    private static boolean executar(int opcao, List<Jogador> cadastro) {
        switch (opcao) {
            case 1:
                return jogarAdivinhe(cadastro);
            case 2:
                return cadastrar(cadastro);
            case 3:
                listar(cadastro);
                return false;
            case 4:
                return jogarQuiz(cadastro);
            case 5:
                return alterar(cadastro);
            case 6:
                return excluir(cadastro);
            case 7:
                mostrarRanking(cadastro);
                return false;
            case 8:
                return jogarPpt(cadastro);
            default:
                return false;
        }
    }

    public static void main(String[] args) throws IOException {
        List<Jogador> cadastro = carregar();
        System.out.printf("Carreguei %d jogador(es) do cadastro.%n", cadastro.size());
        mostrarMenu();
        int opcao = lerNumero("Escolha:", 0, 8);
        while (opcao > 0) {
            if (executar(opcao, cadastro)) {
                salvar(cadastro);
            }
            mostrarMenu();
            opcao = lerNumero("Escolha:", 0, 8);
        }
        salvar(cadastro);
        System.out.println("Até a próxima!");
    }
}
