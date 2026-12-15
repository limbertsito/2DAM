import psycopg2

listaPelis= []
with open("fimes.txt","r") as leer:
    for filme in leer:
        lista= filme.strip().split(">")
        numero = lista[0]
        titulo = lista[1]
        duracion = lista[2]
        devolver = (numero,titulo,duracion)
        listaPelis.append(devolver)

for peli in listaPelis:
    print(f"{int(peli[0]):05d} - {peli[1]:^12s} - {peli[2]}")

conexion = psycopg2.connect(user="odoo", password="", host="localhost", port="5432")
cursor = conexion.cursor()
sentencia = "INSERT INTO film (film_id,title,length,language_id) VALUES (%s,%s,%s,%s);"
datos = ()
cursor.execute()