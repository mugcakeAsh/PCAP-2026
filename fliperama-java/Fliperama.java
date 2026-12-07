/*
 * Disciplina: 2026-PCAP
 * Projeto: MeuApp v5.0 - Fliperama em Java (Aulas 33 e 34)
 * Autor: Gabriela
 * LIAC: o menu valida cada escolha. Cada jogador liga o apelido
 * ao total de partidas concluídas.
 */
import java.util.Scanner;

public class Fliperama {
    private static final Scanner ENTRADA = new Scanner(System.in);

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
        System.out.println("[2] Cadastrar jogador (em preparação)");
        System.out.println("[3] Listar jogadores (em preparação)");
        System.out.println("[4] Quiz de Informática (em preparação)");
        System.out.println("[5] Alterar apelido (em preparação)");
        System.out.println("[6] Excluir jogador (em preparação)");
        System.out.println("[7] Ranking por partidas (em preparação)");
        System.out.println("[8] Pedra, Papel e Tesoura (em preparação)");
        System.out.println("[0] Sair");
    }

    public static void main(String[] args) {
        mostrarMenu();
        int opcao = lerNumero("Escolha:", 0, 8);
        while (opcao > 0) {
            System.out.println("Opção em preparação.");
            mostrarMenu();
            opcao = lerNumero("Escolha:", 0, 8);
        }
        System.out.println("Até a próxima!");
    }
}
