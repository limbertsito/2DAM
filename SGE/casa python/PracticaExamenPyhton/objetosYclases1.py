class vehiculo:
    total = 0

    def __init__(self, nombre, motor, estado, long, precio):

        self.nombreOculto = nombre
        self.tieneMotor = motor
        self.estado = estado
        self.longitud = long
        self.__precio = precio
        vehiculo.total += precio

    @property
    def nombre(self):
        return self.nombreOculto

    @nombre.setter
    def nombre(self, nuevo_nombre):
        self.nombreOculto = nuevo_nombre

    def mover(self):
        self.estado = "moviendose"

    def parar(self):
        self.estado = "parado"

    def peso(self):
        return self.longitud * 3

    @classmethod
    def gasto(cls):
        return cls.total

    @staticmethod
    def informar():
        return print("La clase ‘vehiculo’ sirve para crear todo tipo de vehículos")

    def __gt__(self, otro):
        return self.longitud > otro.longitud


v1 = vehiculo("coche",True,"parado", 3.79, 19000)
v2 = vehiculo("bicicleta",False,"parado",1.40,120)
v3 = vehiculo("barco",True,"parado",8.55,67800)
print(v1.nombre)
print(v2.longitud)
print(v3.peso())
#print(v1.__precio)
v1.mover()
v2.mover()

print(v2.estado)

v1.nombre = "turismo"
print(v1.nombre)

v3.informar()
print(v2.gasto())

v1.parar()
print(vehiculo.__gt__(v1, v2))
print(v2.longitud > v3.longitud)



