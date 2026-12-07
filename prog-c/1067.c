/* Beecrowd 1067 - Numeros Impares. Autor: Gabriela. */
#include <stdio.h>

int main(void) {
    int limite;

    if (scanf("%d", &limite) != 1) {
        return 0;
    }

    /* Cada par de numeros contribui com um impar; pode sobrar um no fim. */
    int quantidade = limite / 2 + limite % 2;
    for (int ordem = 0; ordem < quantidade; ordem++) {
        int impar = 2 * ordem + 1;
        printf("%d\n", impar);
    }
    return 0;
}
