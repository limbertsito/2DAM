
def verdad(parametros):
    flag = True
    for p in parametros:
        if not p:
            flag =False

    return [flag,len(parametros)]

producto =lambda a,b,c: a*b*c
doble = lambda x,y: (x+y)*2