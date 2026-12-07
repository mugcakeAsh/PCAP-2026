// 1179 - Preenchimento de Vetor IV
// LIAC: Cada grupo ocupa um vetor de cinco posicoes e tem seu proprio contador.
#include <iostream>
#include <vector>

struct Lote {
    explicit Lote(const char *rotulo) : rotulo(rotulo), dados(5) {}

    void receber(int numero) {
        dados[usados++] = numero;
        if (usados == dados.size()) {
            imprimir();
        }
    }

    void imprimir() {
        for (std::size_t i = 0; i < usados; ++i) {
            std::cout << rotulo << '[' << i << "] = " << dados[i] << '\n';
        }
        usados = 0;
    }

    const char *rotulo;
    std::vector<int> dados;
    std::size_t usados = 0;
};

int main() {
    Lote par("par"), impar("impar");
    for (int entrada = 0; entrada < 15; ++entrada) {
        int numero;
        if (!(std::cin >> numero)) {
            return 0;
        }
        if (numero % 2 == 0) {
            par.receber(numero);
        } else {
            impar.receber(numero);
        }
    }
    impar.imprimir();
    par.imprimir();
}
