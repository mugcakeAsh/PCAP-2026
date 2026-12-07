# ==========================
# Arquivo: main.py
# Disciplina: 2026-PCAP
# Aula: 23
# Autor: Gabriela
# Data: 2026.09.02
# Conceitos: modulos, menu, listas, cadastro e persistencia
# ==========================

from telas import titulo, linha
from adivinhe import jogar_adivinhe
from ppt import jogar_ppt
from parimpar import jogar_parimpar
from meujogo import jogar_meujogo
from modulos import ler_opcao, ler_texto
from placar import salvar_placar, carregar_placar
from jogadores import (
    buscar,
    carregar_jogadores,
    menu_jogadores,
    salvar_jogadores
)


NOME_DO_DONO = 'ASH'

OPCOES = ['0', '1', '2', '3', '4', '5']

NOME_DOS_JOGOS = [
    'Adivinhe o numero',
    'Pedra-papel-tesoura',
    'Par ou Impar',
    'Quiz de Informatica'
]

JOGOS = [jogar_adivinhe, jogar_ppt, jogar_parimpar, jogar_meujogo]


def mostrar_menu():
    titulo('FLIPERAMA DO ' + NOME_DO_DONO)
    print('1 - Jogo Adivinhe o Numero')
    print('2 - Jogo Pedra, Papel e Tesoura')
    print('3 - Jogo Par ou Impar')
    print('4 - Quiz de Informatica')
    print('5 - Cadastro de Jogadores')
    print('0 - Sair do Fliperama')
    linha()


def mostrar_placar(vezes_jogados):
    titulo('PLACAR DO FLIPERAMA')

    for indice in range(len(vezes_jogados)):
        print(
            NOME_DOS_JOGOS[indice]
            + ': '
            + str(vezes_jogados[indice])
            + 'x'
        )

    linha()


def main():
    vezes_jogados = carregar_placar()
    cadastro = carregar_jogadores()
    ultima_exclusao = None
    while True:
        mostrar_menu()
        opcao = ler_opcao('Escolha uma opcao', OPCOES)

        if opcao == '0':
            mostrar_placar(vezes_jogados)
            salvar_placar(vezes_jogados)
            salvar_jogadores(cadastro)
            titulo('ATE A PROXIMA!')
            return

        if opcao == '5':
            ultima_exclusao = menu_jogadores(cadastro, ultima_exclusao)
            continue

        posicao_jogo = int(opcao) - 1
        apelido = ler_texto('Quem vai jogar? Digite o apelido').lower()
        posicao_jogador = buscar(cadastro, apelido)
        if posicao_jogador == -1:
            print('Apelido nao cadastrado. O jogo abrira sem contar na ficha.')

        JOGOS[posicao_jogo]()
        vezes_jogados[posicao_jogo] += 1
        if posicao_jogador != -1:
            partidas = int(cadastro[posicao_jogador][2]) + 1
            cadastro[posicao_jogador][2] = str(partidas)
        input('Pressione Enter para voltar ao menu... ')


if __name__ == '__main__':
    main()
