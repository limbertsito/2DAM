import math

def resuelveEcuacion(a, b, c):
    """
    Resuelve ecuaciones de segundo grado (ax^2 + bx + c = 0).
    Maneja excepciones de aserción, tipo e imprevistas.
    """
    try:
        # Aserción inicial: 'a' debe ser menor o igual que 10
        assert a <= 10, "No se pesrmiten valores mayores de 10 para 'a'"

        # Cálculo del discriminante y las raíces
        discriminante = b**2 - 4 * a * c

        if discriminante < 0:
            raise ValueError("El discriminante es negativo,, no hay soluciones reales")

        x1 = (-b + math.sqrt(discriminante)) / (2 * a)
        x2 = (-b - math.sqrt(discriminante)) / (2 * a)

        resultado = (x1, x2)

    except TypeError:
        print("Operación no permitida para ese tipo de datos")
        return -1
    except AssertionError as e:
        print(e)
        return -1
    except Exception:
        print("Ocurrioo algo y no se pudo realizar la operacion")
        return -1
    else:
        print("El programa hsa podido calcular los resultados de la ecuacion")
        return resultado
    finally:
        print("Función resuelveEcuacion finalizada...")




class noEsCadena(Exception):
    def __init__(self, variable):
        self.variable = variable
        super().__init__(f"El dato {variable} no es de tipo cadena")

def compruebaCadenas(lista):
    for elemento in lista:
        if not isinstance(elemento, str):
            raise noEsCadena(elemento)
    print("Todos los elementos de la lista son cadenas de texto.")

cadenas = ["lunes", "martes", "miércoles", 4, "viernes", "sábado", "domingo"]
try:
    compruebaCadenas(cadenas)
except noEsCadena as e:
    print(f"Excepción capturada: {e}")