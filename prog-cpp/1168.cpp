// 1168 - LED
// LIAC: Conto as ocorrencias de cada digito e multiplico pelo seu custo.
#include <array>
#include <iostream>
#include <string>

int main() {
    constexpr std::array<int, 10> segmentos{6, 2, 5, 5, 4, 5, 6, 3, 7, 6};
    int casos;
    if (!(std::cin >> casos)) {
        return 0;
    }

    std::string numero;
    while (casos-- > 0 && std::cin >> numero) {
        std::array<int, 10> frequencia{};
        for (char digito : numero) {
            ++frequencia[digito - '0'];
        }
        int total = 0;
        for (std::size_t digito = 0; digito < segmentos.size(); ++digito) {
            total += frequencia[digito] * segmentos[digito];
        }
        std::cout << total << " leds\n";
    }
}
