"""Par ou Ímpar da Aula 18 de PCAP."""

from random import randint


def ler_numero(maximo):
    while True:
        try:
            numero = int(input(f"Seu número (0 a {maximo}): "))
        except ValueError:
            print("Digite um número inteiro.")
            continue
        if 0 <= numero <= maximo:
            return numero
        print("Número fora da faixa.")


def ler_aposta():
    while True:
        aposta = input("Par ou ímpar? ").strip().lower()
        if aposta in ("par", "impar", "ímpar"):
            return aposta == "par"
        print("Digite par ou ímpar.")


def quem_venceu(soma, aposta_par):
    return (soma % 2 == 0) == aposta_par


def jogar_rodada(maximo):
    aposta_par = ler_aposta()
    jogador = ler_numero(maximo)
    computador = randint(0, maximo)
    soma = jogador + computador
    venceu = quem_venceu(soma, aposta_par)
    resultado = "Você ganhou." if venceu else "O computador ganhou."
    print(f"Computador: {computador}. Soma: {soma}. {resultado}")
    return soma % 2 == 0, venceu


def main():
    dificuldade = input("Faixa [1] de 0–5 ou [2] de 0–10? ").strip()
    while dificuldade not in ("1", "2"):
        dificuldade = input("Escolha 1 ou 2: ").strip()
    maximo = 5 if dificuldade == "1" else 10
    resultados = []
    for rodada in range(1, 6):
        print(f"Rodada {rodada} de 5")
        resultados.append(jogar_rodada(maximo))

    pares = sum(par for par, _ in resultados)
    vitorias = sum(venceu for _, venceu in resultados)
    print(f"Pares: {pares}. Ímpares: {len(resultados) - pares}.")
    print(f"Placar: você {vitorias} × {len(resultados) - vitorias} computador.")


if __name__ == "__main__":
    main()
