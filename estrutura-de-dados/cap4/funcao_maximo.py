def maximo(lista):
    if lista is None:
        return None
    elif (lista == []):
        return 0
    else:
        maior = lista.pop(0)
        resto = maximo(lista)
        if (maior > resto):
            return maior
        else:
            return resto

print(maximo([10,20,50,30,25]))