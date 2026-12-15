import psycopg2

conexion = psycopg2.connect(
    database= "dvdrental",
    user = "odoo",
    password = "odoo",
    port = 5433
)
cursor = conexion.cursor()

sentencia = "SELECT film_id,title FROM film WHERE length BETWEEN 100 AND 120;"
cursor.execute(sentencia)
numero = 5
lista_id=[]
lista_tit=[]
for linea in cursor.fetchmany(numero):
    lista_id.append(linea[0])
    lista_tit.append(linea[1])
identicadores = tuple(lista_id)
titulos = tuple(lista_tit)
identicadores = identicadores[::-1]
titulos = titulos[::-1]

with open("peliculas.txt","a") as escribir:

    for i,t in zip(identicadores,titulos):
        float(i)

        print(f"id:{i:06.2f}, titulo:{t:>20s}\n")
        escribir.write(f"{i}:{t}")
if cursor:
    cursor.close()
if conexion:
    conexion.close()
