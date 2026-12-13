def contaItens(lista):
    if lista is None:
        return None
    elif (lista == []):
        return 0
    else:
        lista.pop(0)
        return contaItens(lista) + 1

print(contaItens([1,2,3,4,5,6]))
