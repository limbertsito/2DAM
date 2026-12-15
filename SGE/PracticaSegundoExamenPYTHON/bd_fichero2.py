import psycopg2

listaPelis = []
with open("fimes.txt", "r") as leer:
    for filme in leer:
        lista = filme.strip().split(">")
        numero = float(lista[0])
        titulo = str(lista[1])
        duracion = int(lista[2])

        devolver = (numero, titulo, duracion)
        listaPelis.append(devolver)

try:

    conexion = psycopg2.connect(
            user="odoo",
            password="",
            host="localhost",
            port="5432",
            database="dvdrental")

    cursor = conexion.cursor()
    sentencia = "INSERT INTO film (film_id,title,length,language_id) VALUES (%s,%s,%s,%s);"

    for peli in listaPelis:
        print(f"{peli[0]:05.1f} - {peli[1]:^12s} - {peli[2]}")
        datos = (peli[0], peli[1], peli[2], 1)

        cursor.execute(sentencia, datos)

    conexion.commit()

except Exception:
    print("Error al trabajr con la base de datos.")
    conexion.rollback()
finally:
    """Cerramos la conexion"""
    if cursor:
        cursor.close()
    if conexion:
        conexion.close()
