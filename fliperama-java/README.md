# Fliperama da Gabriela em Java

MeuApp v5.0 · PCAP · Aulas 33 e 34

## O que faz

Jogue Adivinhe o Número, Pedra, Papel e Tesoura ou o Quiz de Informática da Atividade 15. Cada jogo pede um apelido cadastrado e soma uma partida quando termina.

## Como rodar

```text
cd fliperama-java
javac -encoding UTF-8 Fliperama.java
java Fliperama
```

Use `1`, `4` e `8` para os jogos, `2` para cadastrar, `3` para listar, `5` para alterar, `6` para excluir, `7` para abrir o ranking e `0` para sair.

Trecho de uma execução de teste do Quiz.

```text
Total de acertos: 3 de 3.

=== VOCÊ VENCEU O QUIZ! ===
```

## Arquivos

`Fliperama.java` contém o menu, o cadastro e os jogos. `jogadores.csv` guarda `apelido,partidas`. O programa informa quantos registros leu e salva após alterações, partidas completas e saída.

## Comparação entre C++ e Java

| Operação | C++ em `fliperama.cpp` | Java em `Fliperama.java` |
| --- | --- | --- |
| Validar número | `std::cin >> numero` (34) | `Integer.parseInt` e intervalo (50–52) |
| Buscar apelido | `std::find` entre `strings` (74–76) | `equals` depois de normalizar (90–98) |
| Alterar o cadastro | Dois `vectors` por referência, dois `push_back` (79 e 89–90) | A referência da lista é passada por valor e `add` inclui um `Jogador` (101 e 111) |
| Abrir sem CSV | `filesystem::exists` (269–272) | `Files.notExists` (311–315) |
| Ler cada linha | `ifstream` e `std::getline` (269 e 276) | `Scanner` e `nextLine().split` (317–319) |
| Gravar o CSV | `std::ofstream` (301–302) | `PrintWriter` (343–350) |

## O que o Java decidiu por mim

O `ArrayList` cresce conforme entram jogadores. A classe `Jogador` reúne os dados que ocupavam o mesmo índice em dois vetores no C++. Uma `IOException` sinaliza uma falha de leitura ou gravação. `throws IOException` permite repassar essa falha a quem chamou o método.

## O que continua comigo

- A regra para comparar apelidos é ignorar maiúsculas antes de usar `.equals()` (90–98).
- A regra para duplicatas é consultar o cadastro antes de incluir ou renomear (107–110 e 151–155).

## Autoavaliação

Meta técnica **A**. Alteração e exclusão confirmada aparecem nas linhas 139–178. O ranking ordena uma cópia nas linhas 180–192. Os três jogos ficam nas linhas 200–309. A persistência, incluindo a contagem inicial, aparece nas linhas 311–359 e 386–399.

## O Fliperama em cinco versões

- v1.0 — O menu reúne os jogos.
- v2.0 — Python organiza os jogos e o cadastro em módulos.
- v3.0 — C guarda o cadastro em vetores fixos e em um CSV.
- v4.0 — C++ usa `vector` para crescer com o cadastro.
- v5.0 — Java reúne apelido e partidas na classe `Jogador`.

O Codex ajudou a implementar a versão Java, testar os fluxos e preparar este README.
