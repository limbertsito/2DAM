def mayor(x,y):
    if(x>y):
        print(f"El mayor entre {x} y {y} es {x}")
    else:
        print(f"El mayor entre {x} y {y} es {y}")

#mayor(y= 45,x=89)

def area(altura,base=8):
    return (base*altura)/2

# print(f"El area del triangulo es {area(7,3)}")
#print(f"El area del triangulo es {area(altura=5)}")

def suma(*args):
    total= 0
    for n in args:
        total+=n
    return total
valores=(1,2,3,4,5,6,7,8,9,10)
# print(f"{suma(*valores)}")#PAra desempaquetar la tupla añadimos * Delantes

def peque(**kwargs): ##indicamos que le pasamos un diccionario empaquetado
    menor = -1
    for d in kwargs.values():
        menor = d
        if(menor<d):
            menor = d

    return menor
habitaciones= dict(
    salon=20,
    cocina=18,
    vestibulo=12,
    baño=10,
    dormitorio=22
)
print(f"La habitacion mas pequeña es la de {peque(**habitaciones)}m2")