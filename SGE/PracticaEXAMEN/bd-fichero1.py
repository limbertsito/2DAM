import psycopg2

conexion = psycopg2.connect(
    dbname="dvdrental",
    user="odoo",
    password="odoo",
    port=5433
)
cursor = conexion.cursor()
sentencia = "SELECT film_id,title FROM film WHERE length BETWEEN 100 AND 120"
cursor.execute(sentencia)
identifica = []
titulo = []
for c in cursor.fetchmany(3):
    identifica.append(c[0])
    titulo.append(c[1])

identifica.reverse()
titulo.reverse()
contador=0
for i,t in zip(identifica, titulo):
    contador+=1
    print(f"{contador}º -> {i:04d},{t:>20s}")

with open("pelis.txt","a") as pelis:
    for i,t in zip(identifica,titulo):
        pelis.write(f"{i}:{t}\n")

cursor.close()
conexion.close()
