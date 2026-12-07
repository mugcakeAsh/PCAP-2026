/* Beecrowd 1175 - Troca em Vetor I. Autor: Gabriela. */
#include <stdio.h>

enum { TAMANHO = 20 };

int main(void) {
    int entrada[TAMANHO];
    int invertido[TAMANHO];

    for (int indice = 0; indice < TAMANHO; indice++) {
        if (scanf("%d", &entrada[indice]) != 1) {
            return 0;
        }
    }

    for (int origem = 0; origem < TAMANHO; origem++) {
        int destino = TAMANHO - 1 - origem;
        invertido[destino] = entrada[origem];
    }

    for (int indice = 0; indice < TAMANHO; indice++) {
        printf("N[%d] = %d\n", indice, invertido[indice]);
    }
    return 0;
}
