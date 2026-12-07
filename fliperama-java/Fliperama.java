/*
 * Disciplina: 2026-PCAP
 * Projeto: MeuApp v5.0 - Fliperama em Java (Aulas 33 e 34)
 * Autor: Gabriela
 * LIAC: o menu valida cada escolha. Cada jogador liga o apelido
 * ao total de partidas concluídas.
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Fliperama {
    private static final Scanner ENTRADA = new Scanner(System.in);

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
        System.out.println("[1] Adivinhe o Número (em preparação)");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[4] Quiz de Informática (em preparação)");
        System.out.println("[5] Alterar apelido");
        System.out.println("[6] Excluir jogador");
        System.out.println("[7] Ranking por partidas");
        System.out.println("[8] Pedra, Papel e Tesoura (em preparação)");
        System.out.println("[0] Sair");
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

    private static boolean executar(int opcao, List<Jogador> cadastro) {
        switch (opcao) {
            case 2:
                return cadastrar(cadastro);
            case 3:
                listar(cadastro);
                return false;
            case 5:
                return alterar(cadastro);
            case 6:
                return excluir(cadastro);
            case 7:
                mostrarRanking(cadastro);
                return false;
            default:
                System.out.println("Opção em preparação.");
                return false;
        }
    }

    public static void main(String[] args) {
        List<Jogador> cadastro = new ArrayList<>();
        mostrarMenu();
        int opcao = lerNumero("Escolha:", 0, 8);
        while (opcao > 0) {
            executar(opcao, cadastro);
            mostrarMenu();
            opcao = lerNumero("Escolha:", 0, 8);
        }
        System.out.println("Até a próxima!");
    }
}
