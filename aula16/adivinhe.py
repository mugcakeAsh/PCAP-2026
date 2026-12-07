# ===========================================================
# Disciplina : Pensamento Computacional, Algoritmos e Programação (PCAP)
# Projeto : Jogo "Adivinhe o Número"
# Arquivo : adivinhe.py
# Autor : Gabriela Mendonça Ravski Lobo
# Data : 25/06/2026
# ============================================================

import random

NIVEIS = [
    ("Fácil", 10, 3),
    ("Médio", 100, 5),
    ("Impossível", 1000, 10),
]


def ler_numero(mensagem, minimo, maximo):
    while True:
        try:
            numero = int(input(mensagem))
        except ValueError:
            print("Digite um número inteiro.")
            continue
        if minimo <= numero <= maximo:
            return numero
        print(f"Use um número de {minimo} a {maximo}.")


def jogar(maximo, chances):
    numero_secreto = random.randint(1, maximo)
    for tentativa in range(1, chances + 1):
        palpite = ler_numero(f"Seu palpite (1 a {maximo}): ", 1, maximo)
        if palpite == numero_secreto:
            print(f"Acertou em {tentativa} tentativa(s)! O número era {numero_secreto}.")
            return True
        if tentativa < chances:
            dica = "maior" if palpite < numero_secreto else "menor"
            print(f"O número é {dica}. Chances restantes: {chances - tentativa}")
    print(f"Fim de jogo! O número era {numero_secreto}.")
    return False


def main():
    vitorias = partidas = 0
    while True:
        print("Escolha o nível de dificuldade:")
        for numero, (nome, maximo, chances) in enumerate(NIVEIS, start=1):
            print(f"{numero} - {nome} (1 a {maximo}, {chances} chances)")
        opcao = ler_numero("Digite 1, 2 ou 3: ", 1, len(NIVEIS))
        nome, maximo, chances = NIVEIS[opcao - 1]
        print("Você escolheu o nível:", nome)
        partidas += 1
        if jogar(maximo, chances):
            vitorias += 1
        if input("Jogar de novo? [s/N] ").strip().lower() != "s":
            break
    print(f"Vitórias: {vitorias} de {partidas} partida(s).")


if __name__ == "__main__":
    main()
