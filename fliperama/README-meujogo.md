# Quiz de Informática

Quiz do Fliperama da Gabriela. Rode `python main.py`, escolha `[4]` e responda às três perguntas. Dois acertos dão a vitória.

## Reúso

| Peça | Módulo | Onde | Para quê |
|---|---|---|---|
| `titulo()` | `telas.py` | `meujogo.py`, linhas 40 e 66–68 | Mostra o título e o resultado. |
| `linha()` | `telas.py` | `meujogo.py`, linha 61 | Separa perguntas. |
| `ler_opcao()` | `modulos.py` | `meujogo.py`, linha 53 | Aceita somente 1, 2 e 3. |
| Placar | `placar.py` | `main.py`, linhas 89–90 | Registra o Quiz quando termina. |
| `buscar()` | `jogadores.py` | `main.py`, linhas 85–93 | Conta a partida para o apelido certo. |

## Exemplo de uma partida

```text
Pergunta 3 de 3
Qual comando mostra uma mensagem na tela?
[1] print
[2] input
[3] randint
Resposta: Resposta correta!
Total de acertos: 3 de 3.
VOCE VENCEU O QUIZ!
```
