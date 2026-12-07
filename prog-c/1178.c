/* Beecrowd 1178 - Preenchimento de Vetor III. Autor: Gabriela. */
#include <stdio.h>

enum { TERMOS = 100 };

int main(void) {
    double inicial;
    if (scanf("%lf", &inicial) != 1) {
        return 0;
    }

    double termos[TERMOS];
    double divisor = 1.0;
    for (int indice = 0; indice < TERMOS; indice++) {
        /* Cada posição divide o valor inicial por uma potência de dois. */
        termos[indice] = inicial / divisor;
        printf("N[%d] = %.4f\n", indice, termos[indice]);
        divisor *= 2.0;
    }
    return 0;
}
