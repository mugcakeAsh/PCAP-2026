/*
Disciplina: 2026-PCAP
Projeto : Fliperama em C
Autor : Gabriela
LIAC : O menu cuida do cadastro e abre o Adivinhe ou o Par ou Impar.
Apelidos e partidas ficam em dois vetores com a mesma posicao.
O arquivo guarda as mudancas e volta na proxima abertura.
*/

#include <ctype.h>
#include <errno.h>
#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <time.h>

#define DONO "Gabriela"
#define CAPACIDADE 50
#define TAM_APELIDO 20
#define ARQUIVO "jogadores.csv"
#define MAX_SEGREDO 100
#define MAX_PAR_IMPAR 5

void linha(void) {
    puts("======================================");
}

void titulo(const char texto[]) {
    linha();
    printf(" %s\n",texto);
    linha();
}

int ler_linha(char entrada[], int tamanho) {
    if (fgets(entrada, tamanho, stdin) == NULL) {
        puts("\nEntrada encerrada.");
        exit(EXIT_SUCCESS);
    }
    size_t fim = strcspn(entrada, "\n");
    if (entrada[fim] == '\n') {
        entrada[fim] = '\0';
        return 1;
    }
    int caractere;
    do {
        caractere = getchar();
    } while (caractere != '\n' && caractere != EOF);
    return caractere == EOF && fim < (size_t)tamanho - 1;
}

int ler_numero(const char mensagem[], int minimo, int maximo) {
    char entrada[80], *resto;
    for (;;) {
        printf("%s: ", mensagem);
        if (ler_linha(entrada, sizeof entrada)) {
            long numero = strtol(entrada, &resto, 10);
            if (resto != entrada) {
                while (isspace((unsigned char)*resto)) {
                    resto++;
                }
                if (*resto == '\0' && numero >= minimo && numero <= maximo) {
                    return (int)numero;
                }
            }
        }
        puts("Opcao invalida! Tente novamente.");
    }
}

void ler_texto(const char mensagem[], char destino[]) {
    char entrada[80];
    for (;;) {
        printf("%s: ", mensagem);
        if (ler_linha(entrada, sizeof entrada)
            && entrada[0] != '\0'
            && strlen(entrada) < TAM_APELIDO
            && strpbrk(entrada, " \t\r\v\f,") == NULL) {
            strcpy(destino, entrada);
            return;
        }
        puts("Use um apelido de ate 19 caracteres, sem espacos nem virgula.");
    }
}

int buscar(char apelidos[][TAM_APELIDO], int qtd, const char procurado[]) {
    int i;

    for (i = 0; i < qtd; i++) {
        if (strcmp(apelidos[i], procurado) == 0) {
            return i;
        }
    }
    return -1;
}

int cadastrar(char apelidos[][TAM_APELIDO], int partidas[], int qtd) {
    char novo[TAM_APELIDO];

    titulo("NOVO JOGADOR");
    if (qtd >= CAPACIDADE) {
        printf("Sem espaco no cadastro. O limite foi atingido.\n");
        return qtd;
    }
    ler_texto("Apelido (sem espacos)", novo);

    if (buscar(apelidos, qtd, novo) != -1) {
        printf("Esse apelido ja esta cadastrado. \n");
        return qtd;
    }

    strcpy(apelidos[qtd], novo);
    partidas[qtd] = 0;
    printf("Jogador %s cadastrado. \n", novo);
    return qtd + 1;
}

void listar(char apelidos[][TAM_APELIDO], int partidas[], int qtd) {
    int i;

    titulo("JOGADORES CADASTRADOS");
    if (qtd == 0) {
        printf("Nenhum jogador cadastrado ainda. \n");
    }
    for (i = 0; i < qtd; i++) {
        printf("%s | %d partidas\n", apelidos[i], partidas[i]);
    }
}

int alterar(char apelidos[][TAM_APELIDO], int qtd) {
    char quem[TAM_APELIDO], novo[TAM_APELIDO];

    titulo("ALTERAR APELIDO");
    ler_texto("Apelido atual", quem);
    int posicao = buscar(apelidos, qtd, quem);
    if (posicao == -1) {
        puts("Apelido nao encontrado.");
        return 0;
    }
    ler_texto("Novo apelido", novo);
    if (buscar(apelidos, qtd, novo) != -1) {
        puts("Esse apelido ja esta cadastrado.");
        return 0;
    }
    strcpy(apelidos[posicao], novo);
    puts("Apelido alterado.");
    return 1;
}

int excluir(char apelidos[][TAM_APELIDO], int partidas[], int qtd) {
    char quem[TAM_APELIDO];

    titulo("EXCLUIR JOGADOR");
    ler_texto("Apelido", quem);
    int posicao = buscar(apelidos, qtd, quem);
    if (posicao == -1) {
        puts("Apelido nao encontrado.");
        return qtd;
    }
    if (ler_numero("Confirma a exclusao? [1] Sim [0] Nao", 0, 1) == 0) {
        puts("Exclusao cancelada.");
        return qtd;
    }
    for (int i = posicao; i + 1 < qtd; i++) {
        strcpy(apelidos[i], apelidos[i + 1]);
        partidas[i] = partidas[i + 1];
    }
    puts("Jogador excluido.");
    return qtd - 1;
}

int escolher_jogador(char apelidos[][TAM_APELIDO], int qtd) {
    char quem[TAM_APELIDO];
    ler_texto("Apelido de quem vai jogar", quem);
    int posicao = buscar(apelidos, qtd, quem);
    if (posicao == -1) {
        puts("Primeiro cadastre esse jogador.");
    }
    return posicao;
}

int jogar_adivinhe(char apelidos[][TAM_APELIDO], int partidas[], int qtd) {
    titulo("ADIVINHE O NUMERO");
    int posicao = escolher_jogador(apelidos, qtd);
    if (posicao == -1) {
        return 0;
    }
    int segredo = rand() % MAX_SEGREDO + 1;
    int tentativas = 0;
    int palpite;
    printf("Tente descobrir o numero de 1 a %d.\n", MAX_SEGREDO);
    do {
        palpite = ler_numero("Palpite", 1, MAX_SEGREDO);
        tentativas++;
        if (palpite < segredo) {
            puts("O numero e maior.");
        } else if (palpite > segredo) {
            puts("O numero e menor.");
        }
    } while (palpite != segredo);

    partidas[posicao]++;
    printf("Acertou em %d tentativas, %s!\n", tentativas, apelidos[posicao]);
    return 1;
}

int eh_par(int numero) {
    return numero % 2 == 0;
}

int jogar_par_impar(char apelidos[][TAM_APELIDO], int partidas[], int qtd) {
    titulo("PAR OU IMPAR");
    int posicao = escolher_jogador(apelidos, qtd);
    if (posicao == -1) {
        return 0;
    }

    int aposta_par = ler_numero("Sua aposta [1] Par [0] Impar", 0, 1);
    int seu_numero = ler_numero("Seu numero de 0 a 5", 0, MAX_PAR_IMPAR);
    int numero_maquina = rand() % (MAX_PAR_IMPAR + 1);
    int soma = seu_numero + numero_maquina;
    printf("Computador: %d | Soma: %d (%s)\n", numero_maquina, soma,
           eh_par(soma) ? "par" : "impar");
    puts(aposta_par == eh_par(soma) ? "Voce ganhou!" : "O computador ganhou!");
    partidas[posicao]++;
    return 1;
}

void salvar(char apelidos[][TAM_APELIDO], int partidas[], int qtd) {
    FILE *arquivo = fopen(ARQUIVO, "w");
    int i;
    if (arquivo == NULL) {
        perror("Nao deu para salvar o cadastro");
        exit(EXIT_FAILURE);
    }
    for (i = 0; i < qtd; i++) {
        fprintf(arquivo, "%s,%d\n", apelidos[i], partidas[i]);
    }
    if (fclose(arquivo) != 0) {
        perror("Erro ao salvar o arquivo");
        exit(EXIT_FAILURE);
    }
}

int carregar(char apelidos[][TAM_APELIDO], int partidas[]) {
    FILE *arquivo = fopen(ARQUIVO, "r");
    int qtd = 0;
    if (arquivo == NULL) {
        if (errno != ENOENT) {
            perror("Nao deu para ler o cadastro");
            exit(EXIT_FAILURE);
        }
        return 0;
    }
    while (qtd < CAPACIDADE &&
           fscanf(arquivo, "%19[^,],%d\n", apelidos[qtd], &partidas[qtd]) == 2) {
        qtd = qtd + 1;
    }
    fclose(arquivo);
    return qtd;
}

void mostrar_menu(void) {
    linha();
    printf("      FLIPERAMA DA %s\n", DONO);
    linha();
    printf("[1] Adivinhe o Numero\n");
    printf("[2] Cadastrar Jogador\n");
    printf("[3] Listar Jogadores\n");
    printf("[4] Par ou Impar\n");
    printf("[5] Alterar Apelido\n");
    printf("[6] Excluir Jogador\n");
    printf("[0] Sair\n");
    linha();

}

int main(void) {
    char apelidos[CAPACIDADE][TAM_APELIDO];
    int partidas[CAPACIDADE];
    srand((unsigned int)time(NULL));

    int qtd = carregar(apelidos, partidas);
    if (qtd == 0) {
        puts("Cadastro iniciado vazio.");
    } else {
        printf("Jogadores carregados: %d\n", qtd);
    }
    mostrar_menu();
    int opcao = ler_numero("Sua escolha", 0, 6);
    while (opcao != 0) {
        int mudou = 0;
        int qtd_anterior = qtd;
        switch (opcao) {
            case 1:
                mudou = jogar_adivinhe(apelidos, partidas, qtd);
                break;
            case 2:
                qtd = cadastrar(apelidos, partidas, qtd);
                break;
            case 3:
                listar(apelidos, partidas, qtd);
                break;
            case 4:
                mudou = jogar_par_impar(apelidos, partidas, qtd);
                break;
            case 5:
                mudou = alterar(apelidos, qtd);
                break;
            case 6:
                qtd = excluir(apelidos, partidas, qtd);
                break;
        }
        if (mudou || qtd_anterior != qtd) {
            salvar(apelidos, partidas, qtd);
        }
        mostrar_menu();
        opcao = ler_numero("Sua escolha", 0, 6);
    }
    salvar(apelidos, partidas, qtd);
    titulo("Ate a proxima!");
    return 0;
}
