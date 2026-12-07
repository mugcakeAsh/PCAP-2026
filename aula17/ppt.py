"""Pedra-Papel-Tesoura da Aula 17 de PCAP."""

from random import choice

JOGADAS = ("pedra", "papel", "tesoura")
ABREVIACOES = {"pe": "pedra", "pa": "papel", "te": "tesoura"}
VENCE = {"pedra": "tesoura", "papel": "pedra", "tesoura": "papel"}


def ler_jogada():
    while True:
        texto = input("Pedra, papel ou tesoura? ").strip().lower()
        jogada = ABREVIACOES.get(texto, texto)
        if jogada in JOGADAS:
            return jogada
        print("Use pedra, papel ou tesoura (pe, pa ou te).")


def resultado(jogador, computador):
    if jogador == computador:
        return "empate"
    if VENCE[jogador] == computador:
        return "vitória"
    return "derrota"


def jogar():
    pontos = {"vitória": 0, "derrota": 0, "empate": 0}
    for rodada in range(1, 6):
        jogador = ler_jogada()
        computador = choice(JOGADAS)
        placar = resultado(jogador, computador)
        pontos[placar] += 1
        print(f"Rodada {rodada}: computador escolheu {computador}. Resultado: {placar}.")

    print(f"Placar: você {pontos['vitória']} × {pontos['derrota']} computador.")
    if pontos["vitória"] > pontos["derrota"]:
        return "vitória"
    if pontos["derrota"] > pontos["vitória"]:
        return "derrota"
    return "empate"


def main():
    historico = []
    while True:
        historico.append(jogar())
        print("Resultado da partida:", historico[-1])
        if input("Jogar de novo? [s/N] ").strip().lower() != "s":
            break
    for resultado_partida in ("vitória", "derrota", "empate"):
        print(f"{resultado_partida.capitalize()}: {historico.count(resultado_partida)}")


if __name__ == "__main__":
    main()
