from modExamen1 import funciones1B as F1B
class noPepe(Exception):
    pass

def insertar(dic,tup=("Ana",30)):
    try:
        if tup[0] == "Pepe":
            raise noPepe()

        dic[tup[0]]=tup[1]

    except noPepe:
        print("Es igual a pepe")
    else:
        print("Ejecucion correcta.")

    return dic
edades={}
while True:
    nombre = input("introduce el nombre")

    if len(nombre.strip()) == 0:
        break
    edad =int(input("introduce la edad"))
    tupla=(nombre,edad)
    insertar(edades,tup=tupla)

for c,v in edades.items():
    print(f"nombre:{c}, edad: {v} años")

print(F1B.resto(46,3))