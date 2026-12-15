from libreria.libFunA import producto,doble
from libreria import libFunB as libB
def llamaFuncion(primero,/,*,segundo=2):

    try:
        assert segundo != 0,"No puede ser cero"


        match primero:
            case [str(a),str(b)]:
                resultado = doble(a,b)
            case[int(a),int(b),int(c)]:
                resultado = producto(a,b,c)
            case[str(a)]:
                resultado = libB.noCeros(a)
            case _:
                resultado = "Error en el match"

    except TypeError as e:
        print(f"Error por tipo de datos {e}")
        return -1
    except AssertionError as e:
        print(f"Error: {e}")
        return -1
    except Exception as e:
        print(f"Exepcion general: {e}")
        return -1
    else:
        print("Ejecutado sin excepciones")
        return print(f"{resultado}")


llamaFuncion([10,20,30],segundo=0)
llamaFuncion(["003403403"],segundo=1)
llamaFuncion([6,3,5],segundo=8)
llamaFuncion([12,"cinco"],segundo=3)
llamaFuncion(["Arriiba","Abajo"])