# ====================================================================
# Arquivo    : jogadores.py (pasta fliperama)
# Disciplina : Pensamento Computacional, Algoritmos e Programacao
#              (2026-PCAP)
# Aula       : 22 - cadastro de jogadores
# Autor      : Gabriela
# Revisado   : Aula 23 - campos vazios e documentacao
# Conceitos  : registro, lista de listas, CRUD, busca e arquivo CSV
# ====================================================================

import csv
from os.path import exists
from telas import titulo, linha
from modulos import ler_opcao, ler_texto


ARQUIVO = 'jogadores.csv'


def cadastrar(jogadores):
    '''
    Recebe apelido e nome e coloca uma ficha nova na lista.

    A lista recebida e alterada, por isso a funcao nao precisa devolver nada.
    '''
    titulo('CADASTRAR JOGADOR')

    apelido = ler_texto('Apelido sem espacos').lower()
    while any(caractere.isspace() for caractere in apelido) or ',' in apelido:
        print('Use um apelido sem espacos nem virgulas.')
        apelido = ler_texto('Apelido sem espacos').lower()
    posicao = buscar(jogadores, apelido)

    if posicao != -1:
        print('Esse apelido ja pertence a outro jogador.')
        linha()
        return

    nome = ler_texto('Nome completo')
    ficha = [apelido, nome, '0']
    jogadores.append(ficha)

    print(apelido + ' foi cadastrado com sucesso.')
    linha()


def listar(jogadores):
    '''Mostra no maximo dez jogadores, começando por quem mais jogou.'''
    titulo('RANKING DOS JOGADORES')

    if len(jogadores) == 0:
        print('Ainda nao existe nenhum jogador cadastrado.')
    else:
        top_dez = sorted(
            jogadores,
            key=lambda ficha: int(ficha[2]),
            reverse=True
        )[:10]

        for lugar in range(len(top_dez)):
            jogador = top_dez[lugar]
            print(
                str(lugar + 1)
                + ' - '
                + jogador[0]
                + ' | '
                + jogador[1]
                + ' | '
                + jogador[2]
                + ' partida(s)'
            )

    linha()


def buscar(jogadores, apelido):
    '''
    Procura o apelido dentro da lista de jogadores.

    Recebe o cadastro e o apelido em letras minusculas. Devolve a posicao da
    ficha encontrada ou -1 quando o apelido nao existe.
    '''
    for posicao in range(len(jogadores)):
        if jogadores[posicao][0] == apelido:
            return posicao

    return -1


def alterar(jogadores):
    '''Procura um jogador pelo apelido e troca apenas o nome completo.'''
    listar(jogadores)

    apelido = ler_texto('Apelido de quem tera o nome alterado').lower()
    posicao = buscar(jogadores, apelido)

    if posicao == -1:
        print('Esse apelido nao foi encontrado.')
    else:
        print('Nome atual: ' + jogadores[posicao][1])
        novo_nome = ler_texto('Digite o nome novo')
        jogadores[posicao][1] = novo_nome
        print('O nome foi alterado para ' + novo_nome + '.')

    linha()


def excluir(jogadores):
    '''
    Exclui uma ficha confirmada e devolve sua posição e seus dados.
    '''
    listar(jogadores)

    apelido = ler_texto('Apelido que sera excluido').lower()
    posicao = buscar(jogadores, apelido)

    if posicao == -1:
        print('Esse apelido nao foi encontrado.')
    else:
        print('Jogador encontrado: ' + jogadores[posicao][1])
        print('[1] Confirmar exclusao')
        print('[2] Cancelar')
        confirmar = ler_opcao('Escolha', ['1', '2'])

        if confirmar == '1':
            ficha = jogadores.pop(posicao)
            print('Jogador excluido.')
            linha()
            return posicao, ficha
        else:
            print('A exclusao foi cancelada.')

    linha()
    return None


def desfazer_exclusao(jogadores, ultima_exclusao):
    '''Recoloca a ficha da exclusão mais recente se o apelido continuar livre.'''
    if ultima_exclusao is None:
        print('Nenhuma exclusao para desfazer.')
        return None

    posicao, ficha = ultima_exclusao
    if buscar(jogadores, ficha[0]) != -1:
        print('O apelido desta ficha ja esta em uso.')
        return ultima_exclusao

    jogadores.insert(posicao, ficha)
    print('Cadastro de ' + ficha[0] + ' restaurado.')
    return None


def salvar_jogadores(jogadores):
    '''Escreve uma linha no CSV para cada ficha do cadastro.'''
    with open(ARQUIVO, 'w', encoding='utf-8', newline='') as arquivo:
        csv.writer(arquivo, lineterminator='\n').writerows(jogadores)


def carregar_jogadores():
    '''Carrega o CSV ou cria um cadastro vazio quando o arquivo nao existe.'''
    if not exists(ARQUIVO):
        return []

    jogadores = []
    with open(ARQUIVO, 'r', encoding='utf-8', newline='') as arquivo:
        for campos in csv.reader(arquivo):
            if len(campos) == 3 and campos[2].isascii() and campos[2].isdigit():
                jogadores.append(campos)
    return jogadores


def menu_jogadores(jogadores, ultima_exclusao=None):
    '''Mostra o menu do cadastro e mantém a última exclusão da sessão.'''
    while True:
        titulo('AREA DOS JOGADORES')
        print('[1] Cadastrar')
        print('[2] Ver ranking')
        print('[3] Alterar nome')
        print('[4] Excluir cadastro')
        print('[5] Desfazer exclusao')
        print('[0] Voltar ao Fliperama')
        linha()

        escolha = ler_opcao('Escolha', ['0', '1', '2', '3', '4', '5'])

        if escolha == '0':
            return ultima_exclusao
        elif escolha == '1':
            cadastrar(jogadores)
        elif escolha == '2':
            listar(jogadores)
        elif escolha == '3':
            alterar(jogadores)
        elif escolha == '4':
            excluido = excluir(jogadores)
            if excluido is not None:
                ultima_exclusao = excluido
        else:
            ultima_exclusao = desfazer_exclusao(jogadores, ultima_exclusao)
