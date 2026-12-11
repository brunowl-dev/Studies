## Na página 56, ele menciona sobre "desordenar" uma lista ordenada de acordo com o que o usuário quer, e da um exemplo de uma tasklist
## que o usuário vai reorganizar como bem entender, vou tentar aplicar esse codigo usando linkedlists com um código meu aqui

class No():
    def __init__(self, valor):
        self.valor = valor
        self.ponteiro = None

    def proximo(self):
        if self.ponteiro != None:
            return self.ponteiro
        else:
            return None

    def getPonteiro(self):
        return self.ponteiro

    def setPonteiro(self, no):
        self.ponteiro = no

class Lista():
    cabeca = None
    rabo = None

    def __init__(self, valor1, valor2):
        self.cabeca = No(valor1)
        self.rabo = No(valor2)
        self.cabeca.setPonteiro(self.rabo)

    def inserir(self, valor):
        novo = No(valor)
        self.rabo.setPonteiro(novo)
        self.rabo = novo

    def inserirPos(self, valor, pos):
        novo = No(valor)
        i = 0
        item = self.cabeca
        while i < pos:
            item = item.proximo()
            i += 1
        novo.setPonteiro(item.getPonteiro())
        item.setPonteiro(novo)

    def getCabeca(self):
        return self.cabeca

    def getRabo(self):
        return self.rabo

    def listar(self):
        item = self.cabeca
        i = 0
        while item != None:
            print(f"Indice {i} - {item.valor}")
            i += 1
            item = item.proximo()

lista = Lista(10,20)
lista.inserir(30)
lista.inserir(40)
lista.inserir(50)
lista.inserir(60)
lista.inserirPos(35,4)
lista.listar()

