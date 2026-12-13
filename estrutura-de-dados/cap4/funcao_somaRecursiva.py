def soma(lista):
    if soma is None:
        return None
    elif (len(lista) == 1):
        return lista[0]
    else:
        numero = lista.pop(0)
        return numero + soma(lista)

print(soma([7,3,4,2,10,5,15]))