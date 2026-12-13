def mayor(x, y):
    """Retorna el mayor entre los parametros recibidos
        La operación es:
        1. Si el primer parametro es mayor que el segundo devulve la frase el primero es mayor de los dos
        2. Si el segundo lo es, devuelve a la inversa el segundo es más grande entre los dos"""
    if (x > y):
        print(f"El mayor entre {x} y {y} es {x}")
    else:
        print(f"El mayor entre {x} y {y} es {y}")


#mayor(y= 45,x=89)

def area(altura, base=8):
    """Retorna el valor del área de un Triángulo
        La operación es:
        1. Calcula directamente la multiplicacion entre ambos parametros y lo divide entre 2
        Retornando asi el resultado."""
    return (base * altura) / 2


# print(f"El area del triangulo es {area(7,3)}")
#print(f"El area del triangulo es {area(altura=5)}")

def suma(*args):
    total = 0
    for n in args:
        total += n
    return total


valores = (1, 2, 3, 4, 5, 6, 7, 8, 9, 10)


# print(f"{suma(*valores)}")#PAra desempaquetar la tupla añadimos * Delantes

def peque(**kwargs):  ##indicamos que le pasamos un diccionario empaquetado
    habitacion = None
    metros2 = None
    for lugar, metros in kwargs.items():
        if metros2 is None:
            habitacion=lugar
            metros2 = metros
            continue
        if metros < metros2:
            habitacion = lugar
            metros2 = metros

    return print(f"La habitacion mas pequeña es {habitacion} y tiene {metros2} m2")


habitaciones = dict(
    salon=20,
    cocina=18,
    vestibulo=12,
    baño=10,
    dormitorio=22
)

#peque(**habitaciones)


def repetir(texto, num):
    """La función no devolverá nada, pero visualizará el texto tantas veces como indique el entero."""
    print(f"{texto * num}")


#repetir("repito",num=6)

def funcion(fun1, fun2):
    """Recibe dos funciones como parametro y las ejecuta por orden"""
    fun1
    fun2


habitaciones2 = dict(
    salon=50,
    cocina=60,
    vestibulo=70,
    baño=12,
    cuartoLimpieza=10
)
#funcion(mayor(5, 190), peque(**habitaciones2))

#help(area)
#help(mayor)