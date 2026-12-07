// 2137 - A Biblioteca do Senhor Severino
// LIAC: O mapa ordena os codigos como texto e conta os repetidos.
#include <iostream>
#include <map>
#include <string>

int main() {
    for (int tamanho; std::cin >> tamanho && tamanho > 0;) {
        std::map<std::string, int> exemplares;
        for (int posicao = 0; posicao < tamanho; ++posicao) {
            std::string codigo;
            if (!(std::cin >> codigo)) {
                return 0;
            }
            ++exemplares[codigo];
        }
        for (const auto &registro : exemplares) {
            for (int copia = 0; copia < registro.second; ++copia) {
                std::cout << registro.first << '\n';
            }
        }
    }
}
