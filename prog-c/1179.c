/* Beecrowd 1179 - Preenchimento de Vetor IV. Autor: Gabriela. */
#include <stdio.h>

enum { CAPACIDADE = 5, TOTAL = 15 };

typedef struct {
    const char *rotulo;
    int valores[CAPACIDADE];
    int usados;
} Lote;

static void imprimir_e_limpar(Lote *lote) {
    for (int indice = 0; indice < lote->usados; indice++) {
        printf("%s[%d] = %d\n", lote->rotulo, indice, lote->valores[indice]);
    }
    lote->usados = 0;
}

static void adicionar(Lote *lote, int valor) {
    lote->valores[lote->usados] = valor;
    lote->usados++;
    if (lote->usados == CAPACIDADE) {
        imprimir_e_limpar(lote);
    }
}

int main(void) {
    Lote pares = {.rotulo = "par"};
    Lote impares = {.rotulo = "impar"};

    for (int lidos = 0; lidos < TOTAL; lidos++) {
        int numero;
        if (scanf("%d", &numero) != 1) {
            return 0;
        }
        Lote *lote = numero % 2 == 0 ? &pares : &impares;
        adicionar(lote, numero);
    }

    imprimir_e_limpar(&impares);
    imprimir_e_limpar(&pares);
    return 0;
}
