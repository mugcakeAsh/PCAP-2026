/* Beecrowd 1043 - Triangulo. Autor: Gabriela. */
#include <stdio.h>

int main(void) {
    double a, b, c;

    if (scanf("%lf %lf %lf", &a, &b, &c) != 3) {
        return 0;
    }

    /* O terceiro lado precisa ficar estritamente entre a diferenca e a soma. */
    double diferenca = a > b ? a - b : b - a;
    double soma = a + b;
    if (diferenca < c && c < soma) {
        printf("Perimetro = %.1f\n", soma + c);
    } else {
        printf("Area = %.1f\n", soma * c / 2.0);
    }
    return 0;
}
