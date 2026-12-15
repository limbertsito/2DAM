
def cuantos(funcion):
    def wrapper(*args,**kwars):
        resultado  = funcion(*args,**kwars)
        contador=0
        for r in resultado:
            if r != "0":
                contador+=1

        return contador
    return wrapper

@cuantos
def noCeros(texto):
    return texto.lstrip('0')
