class vehiculo:
    total = 0 # La varible de clase que llevara el conteo

#El constructor
    def __init__(self,nombre,hasMot,est,long,precio):

        self.nombreOculto= nombre
        self.tieneMotor= hasMot
        self.estado=est
        self.longitud=long
        self.__precio=precio


        vehiculo.total += precio

    @classmethod
    def gastos(cls):
        print(f"El Gasto total en vehiculos es {cls.total} €")

        #Getter y setter de nombreOcuklto
    @property
    def nombre(self):
        return self.nombreOculto

    @nombre.setter
    def nombre(self,nuevo_nombre):
        self.nombreOculto=nuevo_nombre


    def mover(self):
        self.estado="moviendose"

    def  parar(self):
        self.estado="paraadp"

    def peso(self):
        return self.longitud*3

    @staticmethod
    def informar():
        return print(f"“La clase ‘vehiculo’ sirve para crear todo tipo de vehículos")

    def __gt__(self,otro):
      return self.longitud>otro.longitud

v1= vehiculo("coche", True, "parado", 3.79, 19000)
v2 = vehiculo("bicicleta", False, "parado", 1.40, 120)
v3 = vehiculo("barco", True, "parado", 8.55, 67800)
#(v1.nombre)
#print(v2.longitud)
#print(v3.peso())

v1.nombre="turismo"
#print(f"Nuevo nombre de v1: {v1.nombre}")


v3.informar()
v2.gastos()

v1.parar()
#print(f"Estado de v1 tras parar: {v1.estado}")

es_mayor_gt = v1.__gt__(v2)
#print(f"¿Es v1 más largo que v2 (usando __gt__)? {es_mayor_gt}")


es_mayor_operador = v2 > v3
#print(f"¿Es v2 más largo que v3 (usando >)? {es_mayor_operador}")