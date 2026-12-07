# Fliperama da Gabriela em C

MeuApp v3.0 · PCAP · Aulas 28 e 29

## O que faz

Dois jogos de terminal, Adivinhe o Número e Par ou Ímpar, com cadastro de até 50 jogadores. Só quem tem apelido cadastrado pode jogar.

## Como rodar

```bash
cd fliperama-c
gcc -std=c11 -Wall -Wextra -Wpedantic fliperama.c -o fliperama
./fliperama
```

Escolha `[1]` ou `[4]` para jogar, `[2]` e `[3]` para cadastrar e listar, `[5]` para alterar, `[6]` para excluir com confirmação e `[0]` para sair. Use um apelido sem espaços nem vírgulas, de até 19 caracteres.

## Arquivos

`fliperama.c` contém o menu, os jogos e a leitura do cadastro. `jogadores.csv` guarda apelidos e partidas. O programa informa quantos jogadores carregou e salva após cada alteração ou partida concluída.

## Python × C

| Operação | `../fliperama/jogadores.py` | `fliperama.c` |
|---|---|---|
| Guardar jogador | Linha 41: `append` acrescenta a ficha. | Linhas 111–114: `strcpy` copia o apelido e `qtd` aumenta. |
| Comparar texto | Linha 84: `==` compara os apelidos. | Linha 89: `strcmp` compara o conteúdo dos textos. |
| Excluir | Linha 126: `pop` remove a ficha toda. | Linhas 163–166: apelido e partidas passam à posição anterior. |
| Cadastro cheio | Linha 41: a lista de fichas cresce com `append`. | Linhas 18 e 100: o vetor tem tamanho fixo e o cadastro confere o limite. |
| Arquivo ausente | Linha 161: `exists` detecta a ausência. | Linhas 245–252: `fopen` retorna `NULL` e `ENOENT` indica a ausência. |
| Gravar | Linhas 155–156: `open` e `csv.writer` gravam as fichas. | Linhas 228–242: `fopen` abre e `fprintf` grava as linhas. |

## O que o C me obrigou a decidir

- **Espaço:** `CAPACIDADE` e `TAM_APELIDO`, nas linhas 18–19, reservam as posições. A função recebe o endereço do vetor e altera os mesmos elementos. `qtd` chega como cópia, então o cadastro devolve a nova quantidade.
- **Tipo:** o número de partidas é `int`, na linha 279, e o apelido é um vetor de `char`, na linha 278.
- **Último byte:** `TAM_APELIDO` deixa espaço para o `\0` após 19 caracteres. A cópia é feita após a verificação nas linhas 74–78.

## Autoavaliação

Meta A. A sequência de commits e a avaliação final ainda precisam ser conferidas pelo professor.

| Critério | Evidência |
|---|---|
| 1. Estrutura e Git | Constantes nas linhas 17–22 e compilação local sem avisos. |
| 2. Cadastro | Alteração e exclusão confirmada nas linhas 129–169. |
| 3. Jogos | `jogar_adivinhe` e `jogar_par_impar` contabilizam só a partida terminada, linhas 181–226. |
| 4. Persistência | A leitura é limitada e o menu informa a contagem nas linhas 244–259 e 282–287. O menu salva na linha 314. |
| 5. Documentação | Seis comparações e três decisões acima. |

Trecho de um teste no terminal com cadastro temporário:

```text
Computador: 1 | Soma: 6 (par)
Voce ganhou!
aninha | 1 partidas
caio | 0 partidas
```

O Codex ajudou na revisão do código, nos testes, na comparação das versões e na documentação.
