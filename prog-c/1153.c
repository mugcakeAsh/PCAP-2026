/* Beecrowd 1153 - Fatorial Simples. Autor: Gabriela. */
#include <stdio.h>

static unsigned long long fatorial(int numero) {
    if (numero <= 1) {
        return 1;
    }

    return (unsigned long long)numero * fatorial(numero - 1);
}

int main(void) {
    int numero;
    if (scanf("%d", &numero) == 1) {
        printf("%llu\n", fatorial(numero));
    }
    return 0;
}
