sueldos =[]
with open("salarios.txt","r") as f:
    lineas= f.readlines()
for l in lineas:
    sueldos.append(l.strip())
for s in sueldos:
    print(s)
capitales = {
    "España": "Madrid",
    "Francia": "París",
    "Italia": "Roma",
    "Alemania": "Berlín",
    "Portugal": "Lisboa"
}
with open ("datos.txt","w") as escribir:
    for p,c in capitales.items():
        escribir.write(f"{p}->{c}\n")

with open("datos.txt", "a") as l:
    l.write("limbert : 603030303 \n")

with open("datos.txt") as leer:
    for l in leer:
        print(l.strip())
