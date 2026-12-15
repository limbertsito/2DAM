
def cubo(funcion):
    def wrapper(*args,**kwars):
        resultado = funcion(*args,**kwars)
        resultado_final= resultado ** 2
        return resultado_final
    return wrapper

@cubo
def mayor(a,b):
    if a > b:
        return a
    elif b>a:
        return b
    elif a==b:
        return a | b
