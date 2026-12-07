# fundamentos da programação
# aluno: gabriela
# data: 28/07/2026

# 1- variaveis e tipos de dados

# int são numeros inteiros, por exemplo
A = int(input("Digite um número: "))
B = int(input("Digite outro número: "))
C = A + B
print("Soma:", C)

# float são númros decimais, usados por exemplo em contas que envolvem dinheiro
altura = float(input("Digite sua altura: "))
print("Altura:", altura)

# string é usado para texto
print(str("Hello World"))

# bool ou booleano é para true e false (verdadeiro ou falso)
estuda = True
print("Estuda:", estuda)

# 2- operadores
# são simbolos que servem pra fazer contas matematicas exemplo: + soma, - subtração, * multiplicação, / divisão, ** potenciação, // divisão inteira, % resto da divisão
print("7 dividido por 2:", 7 / 2)
print("Quociente inteiro:", 7 // 2, "| resto:", 7 % 2)

# 3- entrada
# input lê um texto que a pessoa digitou.
nome = input("Qual é seu nome? ").strip()

# 4- saida
# mostra algo na tela do computador
print("Olá,", nome)

# 5- repetição

# while repete enquanto a condição é verdadeira.
contador = 1
while contador <= 3:
    print("Rodada", contador)
    contador += 1

# for passa pelos itens de uma lista, um de cada vez.
for jogo in ["Adivinhe", "Pedra-Papel-Tesoura", "Par ou Ímpar"]:
    print(jogo)

# 6- condição
# if testa primeiro; elif testa outra opção; else cobre os outros casos.
if C == 10:
    print("A soma foi dez.")
elif C == 20:
    print("A soma foi vinte.")
else:
    print("A soma foi diferente de dez e vinte.")

# 7- sub rotinas
# def dá nome a um bloco de código; return devolve seu resultado.
def dobro(numero):
    return numero * 2


print("O dobro da soma é", dobro(C))
