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
#================================================

class vTerrestre(vehiculo):
    def mover(self):
        self.estado = "rodando"

    def enganchar(self, valor):
        self.longitud += valor


class vAereo(vehiculo):
    def __init__(self, nombre, tieneMotor, estado, longitud, precio, altura):
        super().__init__(nombre, tieneMotor, estado, longitud, precio)
        self.altura = altura

    def mover(self):
        self.estado = "volando"
        self.altura = 1000


class vAcuatico(vehiculo):
    def mover(self):
        self.estado = "navegando"
#===================================================
class vHibrido1(vTerrestre, vAcuatico):
    pass


class vHibrido2(vAereo, vAcuatico):
    pass

#===============================================
class reproductor:
    def __init__(self, nombre):
        self.nombre = nombre

    def cantar(self):
        print("Mi carro, me lo robaron…")


class turismo(vTerrestre):
    def __init__(self, nombre, tieneMotor, estado, longitud, precio, radio):
        super().__init__(nombre, tieneMotor, estado, longitud, precio)
        self.radio = radio


terrestre1 = vTerrestre("camion", True, "parado", 10.50, 75000)
aereo1 = vAereo("Boing 747", True, "parado", 65.70, 100000000, 0)
acuatico1 = vAcuatico("barca", False, "parado", 3.90, 400)

aereo1.mover()
#print(f"aereo1 -> Estado: {aereo1.estado}, Altura: {aereo1.altura}")

acuatico1.mover()
#print(f"acuatico1 -> Estado: {acuatico1.estado}")

terrestre1.enganchar(9.15)
#print(f"terrestre1 -> Nueva longitud: {terrestre1.longitud}")

hibrido1 = vHibrido1("anfibio", True, "parado", 8.15, 125000)
hibrido2 = vHibrido2("hidroavion", True, "parado", 15.60, 500000, 0)

hibrido1.mover()
#print(f"hibrido1 -> Estado: {hibrido1.estado}")

hibrido2.mover()
#print(f"hibrido2 -> Estado: {hibrido2.estado}, Altura: {hibrido2.altura}")

reproduce = reproductor("MxOnda")
turismo1 = turismo("Seat Ateca", True, "parado", 4.40, 23000, reproduce)

#turismo1.radio.cantar()