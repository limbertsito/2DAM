class vegetal():
    totalV=0
    def __init__(self,nombre,tipo,terrestre,reproduccion):
        self.nombre= nombre
        self.tipo = tipo
        self.terrestre = terrestre
        self.reproduccion = reproduccion
        vegetal.totalV += 1

    def setVegetal(self):
        with open("hoja.txt","w") as escribir:
            escribir.write(f"{self.nombre}-{self.tipo}-{self.terrestre}-{self.reproduccion}")

    def getVegetal(self):
        with open("hoja.txt","r") as leer:
            for l in leer:

                lista= l.strip().split("-")
                nom=lista[0]
                tip=lista[1]
                terr=lista[2]
                repro=lista[3]
        print(f"Las proopiedades son -> nombre:{nom=},tipo:{tip=},terrestre:{terr=},reproduccion: {repro=}")

class arbol(vegetal):
    def __init__(self,nombre,tipo,terrestre,reproduccion,caduca):
        super().__init__(nombre, tipo, terrestre, reproduccion)
        self.caduca = caduca

    def setVegetal(self, caduca):
        super().setVegetal()
        self.caduca=caduca
        with open(f"{self.nombre}.txt","a") as escribir:
            escribir.write(f"-caduca:{caduca}")

    def __eq__(self, other):
        return self.caduca == other.caduca