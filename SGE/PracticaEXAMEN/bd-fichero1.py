import psycopg2

conexion = psycopg2.connect(
    dbname="dvdrental",
    user="odoo",
    password="odoo",
    port=5433
)
cursor= conexion.cursor()
cursor.execute("SELECT film_id,title FROM film WHERE length BETWEEN 100 AND 120")
identifica = []
titulo = []
for c in cursor.fetchmany(3):
    identifica.append(c[0])
    titulo.append(c[1])

identifica.reverse()
titulo.reverse()
contador=0
for i,t in (identifica,titulo):
    contador+=1
    print(f"{contador} -> {i},{t}")