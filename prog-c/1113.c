/* Beecrowd 1113 - Crescente e Decrescente. Autor: Gabriela. */
#include <stdio.h>

int main(void) {
    int x, y;

    do {
        if (scanf("%d %d", &x, &y) != 2) {
            return 0;
        }

        if (x < y) {
            puts("Crescente");
        } else if (x > y) {
            puts("Decrescente");
        }
    } while (x != y);

    return 0;
}
