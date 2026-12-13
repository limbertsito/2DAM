import math


def resuelveEcuacion(a,b,c):

    try:
        assert a <= 10, "a Debe de ser menor que 10"
        x1 = (-b + math.sqrt(b**2 - 4 * a * c)) / (2 * a)
        x2 = (-b - math.sqrt(b**2 - 4 * a * c)) / (2 * a)
        resultado = (x1, x2)
    except AssertionError as e:
        print(e)
        return -1
    except TypeError:
        print("Operacion no permitida para este tipo de datos")
        return -1
    except Exception:
        print("Ocrruio algo y no se pudo rtealizar l aoperacioan")
        return -1
    else:
        print("El program ha podido relaizar todos los resultados")
        return resultado
    finally:
        print("Funcion resulkeve ecuacion finalizada")

print(resuelveEcuacion(1, 4, -5))
print(resuelveEcuacion(1, -8, 16))
print(resuelveEcuacion(12, -4, 0))
print(resuelveEcuacion(5,"7", 9))

class noesCadena(Exception):
    def __init__(self,variable):
        self.variable=variable
        super().__init__(f"El dato {variable} no es de tipo cadena")


def compruebaCadenas(lista):
    for l in lista:
        if not isinstance(l,str):
            raise noesCadena(l)
    print("todos los elementos son cadenas de texto")

lila = ["lunes","martes","miercoles",4,"jeuves","viernes"]

try:
    compruebaCadenas(lila)
except noesCadena as e:
    print(f"Excepcion capturada {e}")