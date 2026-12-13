from Ejer_Python.funciones1 import mayor,suma
from Ejer_Python.funciones2 import calcular_area as c_area, potencia as pot
from Ejer_Python import objetosYclases2

mayor(647,1111)

num =(20,56,15,89)

print(suma(*num))

rect = c_area("rectangulo")
print(f" e el area es {rect(9,6)}")

print(f"potencia : {pot(7,1,5000)}")

DeAgua = objetosYclases2.vAcuatico("kayak",False,"parado",2.90,300)
DeAgua.mover()
print(f"{DeAgua.estado}")
