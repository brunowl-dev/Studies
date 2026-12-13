def quicksort(array):
    if len(array) < 2:
        return array
    else:
        pivo = array[0]
        menores = list()
        maiores = list()
        for i in range(1, len(array)):
            if array[i] > pivo:
                maiores.append(array[i])
            else:
                menores.append(array[i])
        return quicksort(menores) + [pivo] + quicksort(maiores)
    
print(quicksort([50,250,20,2,1,0,500]))