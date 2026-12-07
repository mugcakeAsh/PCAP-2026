// 1176 - Fibonacci em Vetor
// LIAC: Amplio o vetor so quando o indice pedido ainda nao foi calculado.
#include <iostream>
#include <vector>

int main() {
    std::vector<long long> termos{0, 1};
    int consultas;
    if (!(std::cin >> consultas)) {
        return 0;
    }

    for (int consulta = 0; consulta < consultas; ++consulta) {
        std::size_t indice;
        if (!(std::cin >> indice) || indice > 60) {
            return 0;
        }
        while (termos.size() <= indice) {
            const auto tamanho = termos.size();
            const auto proximo = termos[tamanho - 2] + termos.back();
            termos.push_back(proximo);
        }
        std::cout << "Fib(" << indice << ") = " << termos[indice] << '\n';
    }
}
