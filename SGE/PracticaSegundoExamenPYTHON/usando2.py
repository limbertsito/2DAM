from modExamen2.funciones2A import invertir as inv


def guardar(lista,/,*,dic={"juan":180}):
    try:
        assert len(lista)>0,"no puede star vacia la lista"
        for i in range(0, len(lista), 2):
            dic[lista[i]] = lista[i + 1]


    except AssertionError as e:
        print(f"Error {e}")
        return dic
    else:
        print("Ejecucion correcta")
        return dic
alturas= {}
lista1=[]
while True:
    nombre=input("Intropduce un nombnre")
    if len(nombre.strip()) == 0:
        break
    altura=input("introduce yuna altura")
    lista1.append(nombre)
    lista1.append(altura)
guardar(lista1,dic=alturas)

for n,a in alturas.items():
    print(f"nombre:{n},altura:{a}.")

inv(lista1)