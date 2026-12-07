/* Beecrowd 1164 - Numero Perfeito. Autor: Gabriela. */
#include <stdio.h>

static int eh_perfeito(int numero) {
    if (numero <= 1) {
        return 0;
    }

    /* Cada divisor menor que a raiz tem um parceiro maior que a raiz. */
    long long soma = 1;
    for (int divisor = 2; divisor <= numero / divisor; divisor++) {
        if (numero % divisor == 0) {
            int parceiro = numero / divisor;
            soma += divisor;
            if (parceiro != divisor) {
                soma += parceiro;
            }
            if (soma > numero) {
                return 0;
            }
        }
    }
    return soma == numero;
}

int main(void) {
    int casos, numero, i;
    if (scanf("%d", &casos) != 1) {
        return 0;
    }
    for (i = 0; i < casos; i++) {
        if (scanf("%d", &numero) != 1) {
            return 0;
        }
        if (eh_perfeito(numero)) {
            printf("%d eh perfeito\n", numero);
        } else {
            printf("%d nao eh perfeito\n", numero);
        }
    }
    return 0;
}
