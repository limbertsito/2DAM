class transporte():
    contador = 0
    def __init__(self,vehiculo,ciudad,material,peso):
        self.vehiculo = vehiculo
        self.ciudad = ciudad
        self.material = material
        self.peso = peso
        transporte.contador += 1

    def resumen(self):
        print(f"{self.vehiculo=}, {self.ciudad=},{self.material=},{self.peso=}")

    def juntar(self):
        pass

class paquete(transporte):
    def __init__(self,vehiculo,ciudad,material,peso,precio_portes):
        super().__init__(vehiculo,ciudad,material,peso)
        self.precio_portes = precio_portes

    def resumen(self):
        print(f"{self.vehiculo=}, {self.ciudad=},{self.material=},{self.peso=},{self.precio_portes=}")

    def __gt__(self, other):
        return self.peso > other.peso
