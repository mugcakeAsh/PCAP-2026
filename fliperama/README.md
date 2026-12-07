# Fliperama do ASH

Gabriela · PCAP · Aulas 20 a 23

## O que faz

Menu com Adivinhe o Número, Pedra-Papel-Tesoura, Par ou Ímpar e Quiz de Informática. O cadastro inclui, lista, altera, exclui e restaura a última ficha removida na sessão.

## Como executar

```bash
cd fliperama
python main.py
```

Escolha um jogo de `[1]` a `[4]`. O cadastro fica em `[5]` e a opção `[0]` grava o placar e o cadastro.

## Arquivos

`main.py` liga o menu aos jogos. `jogadores.py` cuida do cadastro e `placar.py` conta as partidas. O cadastro é lido de `jogadores.csv` e o placar de `placar.csv`. A regra do Quiz está no [README do jogo](README-meujogo.md).

`ler_texto` fica em `modulos.py` para o menu e o cadastro usarem a mesma validação. Quando `buscar` devolve `-1`, o apelido não foi encontrado. Sem esse teste, Python usaria a última ficha da lista.

## Como foi construído

As Aulas 20 a 23 passaram por menu, placar, cadastro e validação. O cadastro agora usa o módulo `csv`, que mantém nomes com vírgula.

## Exemplo de execução

Trecho de um teste do Quiz com um cadastro temporário:

```text
Total de acertos: 3 de 3.
VOCE VENCEU O QUIZ!
Quiz de Informatica: 2x
```

## Autoavaliação

Meta A.

| Critério | Evidência |
|---|---|
| 1. Estrutura | Cabeçalho e docstrings em `jogadores.py`. |
| 2. Cadastro | CRUD, Top 10 e opção de desfazer em `jogadores.py`, linhas 20–151 e 172–198. |
| 3. Busca | `jogadores.py`, linhas 76–87, e `main.py`, linhas 84–93. |
| 4. Persistência | `jogadores.py`, linhas 153–169. Três apelidos já usados na versão em C foram cadastrados pelo menu e conferidos ao reabrir. |
| 5. Documentação | Seis seções, um exemplo e a explicação do índice `-1`. |
| 6. Jogo próprio | Quiz na opção `[4]`. Tabela de reúso no README do jogo. |

ChatGPT e Codex ajudaram na conferência dos requisitos, no código, nos testes e na documentação.
