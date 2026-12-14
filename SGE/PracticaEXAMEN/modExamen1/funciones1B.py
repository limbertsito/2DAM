
def binario(funcion):

    def wrapper(*args,**kwargs):
       resultado = funcion(*args,**kwargs)
       resultado_final = f"{resultado:b}"
       return resultado_final
    return wrapper
@binario
def resto(a,b):
     return a%b



