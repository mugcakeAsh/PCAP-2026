jogos = ["Adivinhe o Numero", "Pedra-Papel-Tesoura", "Par ou Impar"]

escolha = input("Escolha o jogo [1-3]: ").strip()
while escolha not in ("1", "2", "3"):
    escolha = input("Tente de novo [1-3]: ").strip()

opcao = int(escolha)
print("O jogo escolhido foi:", jogos[opcao - 1])
