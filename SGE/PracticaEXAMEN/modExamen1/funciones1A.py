
def flexible(*parametros):

    match parametros:
        case (int(a),int(b)):
            resultado= a*b

        case (int(a),int(b),int(c)):
            resultado = a*b*c
        case (str(a),str(b)):
            resultado = a+ " "+b
        case (str(a),str(b),str(c)):
            resultado = a+" "+b+" "+c
        case _:
            resultado = "Error"


    return (len(parametros),resultado)

potencia = lambda p1,p2: p1**p2
tupla = lambda lista: tuple(lista)




