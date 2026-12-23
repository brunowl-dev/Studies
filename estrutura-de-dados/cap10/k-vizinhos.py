# Exercício que eu pensei, avaliar a maior soma de uma lista dos K-vizinhos

def acharSoma(lista, k):
    ## Um ponteiro no começo e um ponteiro em K
    j = k
    maior = 0
    for i in range(len(lista)):
        if j > len(lista):
            break
        else:
            if (maior < sum(lista[i:j])):
                maior = sum(lista[i:j])
        j += 1
    return maior
        


print(acharSoma([15,20,30,55,12], 3))