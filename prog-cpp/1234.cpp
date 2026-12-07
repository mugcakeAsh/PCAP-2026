// 1234 - Sentenca Dancante
// LIAC: O indice entre as letras define a caixa. Os espacos saem como chegaram.
#include <cctype>
#include <iostream>
#include <string>

int main() {
    for (std::string linha; std::getline(std::cin, linha);) {
        std::size_t posicao_letra = 0;
        for (unsigned char caractere : linha) {
            if (!std::isalpha(caractere)) {
                std::cout.put(static_cast<char>(caractere));
                continue;
            }
            const int letra = posicao_letra % 2 == 0 ? std::toupper(caractere) : std::tolower(caractere);
            std::cout.put(static_cast<char>(letra));
            ++posicao_letra;
        }
        std::cout.put('\n');
    }
}
