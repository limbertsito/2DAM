def mezclar(*parametros):
    match parametros:
        case (int(a),str(b)):
            resultado = a*b

        case (str(a),int(b)):
            resultado = a+" "+b

        case _:
            resultado = "error"

    return [len(parametros),resultado]

invertir = lambda lista: lista[::-1]
ordenar = lambda tupla: sorted(tupla)

