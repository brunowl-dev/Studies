# dividir uma fazenda em porções quadradas, todas devem ter o mesmo tamanho e o maior tamanho possível.

## o problema em si poderia ser resolvido fazendo um calculo do MDC (maximo divisor comum), mas é pra usar uma função recursiva

def divideFazenda(comprimento, altura):
    if comprimento > altura:
        maior = comprimento
        menor = altura
    else:
        maior = altura
        menor = comprimento
        
    if maior % menor == 0:
        frase = f"Você dividirá a fazenda em partes iguais de {menor} x {menor}"
        return frase
    else:
        maior -= ((maior // menor) * menor)
        return divideFazenda(maior, menor)

print(divideFazenda(16000,23000))