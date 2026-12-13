import psycopg2

# Datos de conexión en una variable (cadena de conexión)
datos_conexion = "dbname=dvdrental user=odoo password=odoo host=localhost port=5433"

conexion = psycopg2.connect(datos_conexion)
cursor = conexion.cursor()

duracionMaxima = int(input("introduce la duracion maxima de la pelicula: "))

cursor.execute(f"SELECT title, special_features, length FROM film WHERE length < {duracionMaxima}")
registro= cursor.fetchone()
if registro:
 registroSeparado =list(registro)
 for r in registroSeparado:
    print(r)
else:
    print("no hay peliculas con esa duracion")

registroTodos = cursor.fetchall()
for r in registroTodos:
    print(r)



sql2="update customer set email = clieente@servidor where customer_id = 654"
cursor.execute(sql2)
conexion.commit()
cursor.close()
conexion.close()