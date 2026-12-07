/* Beecrowd 1073 - Quadrado de Pares. Autor: Gabriela. */
#include <stdio.h>

int main(void) {
    int limite;

    if (scanf("%d", &limite) != 1) {
        return 0;
    }

    long long quadrado = 4;
    for (long long par = 2; par <= limite; par += 2) {
        printf("%lld^2 = %lld\n", par, quadrado);
        /* Ao avancar de par para par + 2, o quadrado cresce em 4*par + 4. */
        quadrado += 4 * par + 4;
    }
    return 0;
}
