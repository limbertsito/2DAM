def calcular_area(figura):
    def calcular(base, altura):
        if str(figura).lower() == "triangulo":
            return (base * altura) / 2

        elif str(figura).lower() == "rectangulo":
            return base * altura
        else:
            return "Error: Valor invalido"

    return calcular


caTriagulo = calcular_area("triangulo")
#print(f"El área de la figura geometrica es {caTriagulo(12,7)}")

fResto = lambda l, y: l / y


#print(f"{fResto(414,16)}")

def mayusculas(funcion):
    def wrapper(*args, **kwargs):
        texto = funcion(*args, **kwargs)
        resultado = texto.upper()

        return resultado
    return wrapper


@mayusculas
def concatena(p, p2):
    return p+" "+p2


#print(concatena("Feliz", "Limbert"))


def potencia(base, exponente, limite):
    if base ** exponente > limite:
        return exponente-1
    else:
        return potencia(base, exponente+1, limite)


#print(f"El exponennte sin superar el limite es {potencia(2, 1, 100)}")
#print(f"El exponennte sin superar el limite es {potencia(5,1,1000000)}")


valor = 18


def por5(entero):
    global valor
    valor = entero * 5


print(f"Valor inicial : {valor}")


por5(valor)
print(f"Valor tras ejecutar la funcion x5 : {valor}")
