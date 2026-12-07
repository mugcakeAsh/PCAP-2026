// 2059 - Impar, Par ou Roubo
// LIAC: Calculo o vencedor normal e uso a tabela de resultados da acusacao.
#include <iostream>

int main() {
    int escolha, primeiro, segundo;
    bool roubo, acusacao;
    if (!(std::cin >> escolha >> primeiro >> segundo >> roubo >> acusacao)) {
        return 0;
    }
    const int paridade = (primeiro + segundo) % 2;
    const int vencedor_normal = paridade == 1 - escolha ? 1 : 2;
    const int vencedores[2][2] = {{vencedor_normal, 1}, {1, 2}};
    std::cout << "Jogador " << vencedores[roubo][acusacao] << " ganha!\n";
}
