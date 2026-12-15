# gerar um algoritmo que pesquisa numa rede de grafos por vendedores de manga
# o critério para achar o vendedor de manga é se o último caractere do nome da pessoa é M
from collections import deque

def pesquisaMangueiro(inicio):
    pesquisar = deque()
    pesquisar += inicio
    pesquisados = list()

    while pesquisar:
        pessoa = pesquisar.popleft()
        if pessoa not in pesquisados:
            if pessoa[-1] == 'm':
                return pessoa
            else:
                pesquisar += rede[pessoa]
                pesquisados.append(pessoa)

rede = dict()
rede["cachorro"] = ["gato", "porco", "topeira"]
rede["gato"] = ["elefante", "pato"]
rede["porco"] = ["peixe", "estrela-do-marm"]
rede["topeira"] = []
rede["elefante"] = []
rede["pato"] = []
rede["peixe"] = []
rede["estrela-do-mar"] = []

print(pesquisaMangueiro(rede["cachorro"]))

