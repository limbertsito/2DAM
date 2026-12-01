
while True:
    try:
        num =int(input("Intorduce un  numero entero:  "))
        break
    except ValueError:
        print("ERROR: El numero no es entero")

for i in range(1,11):
    print(f"{i} x {num} = {i*num}")

texto = input("introduce un texto: ")
for _ in range(num): #lo que hace es que se repite la accion x veces , la accion que
                    #queremos que se repita ira dentro del for, no hace falta multiplicarlo
    print(texto)