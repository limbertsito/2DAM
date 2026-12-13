from Ejer_Python.funciones1 import mayor, suma
from Ejer_Python.funciones2 import calcular_area as c_area, potencia as pot
from Ejer_Python import objetosYclases2

mayor(647, 1111)

num = (20, 56, 15, 89)
print(f"Resultado de la suma empaquetada: {suma(*num)}")

rect = c_area("rectangulo")
print(f"El área del rectángulo (9x6) es: {rect(9, 6)}")

resultado_pot = pot(7, 1, 5000)
print(f"Resultado de la potencia: {resultado_pot}")

DeAgua = objetosYclases2.vAcuatico("kayak", False, "parado", 2.90, 300)

DeAgua.mover()
print(f"Objeto DeAgua -> Nombre: {DeAgua.nombre}, Estado: {DeAgua.estado}")