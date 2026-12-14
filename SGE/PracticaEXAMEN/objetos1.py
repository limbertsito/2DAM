from modExamen1.funciones1A import flexible


class transporte():
    bultos = 0
    def __init__(self,emisor,receptor,material,peso):
        self.emisor = emisor
        self.receptor = receptor
        self.material = material
        self.peso = peso
        transporte.bultos += 1


    def resumen(self):
        print(f"{self.emisor=},{self.material=}, {self.peso=}")

    def unir(self):

        flexible(self.emisor, self.receptor)

class carta(transporte):
    def __init__(self, emisor, receptor, material, peso, precio_sellos):
        super().__init__(emisor, receptor, material, peso)
        self.precio_sellos = precio_sellos

    def resumen(self):
        print(f"{self.emisor=}, {self.receptor=}, {self.material=}, {self.peso=}, {self.peso=}, {self.precio_sellos=}")

    def __eq__(self, other):
        return self.emisor == other.emisor
