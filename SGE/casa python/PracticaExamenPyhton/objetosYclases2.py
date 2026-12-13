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


class vAereo(vehiculo):

    def __init__(self,nombre,motor,estado,long,precio,altura):
        super().__init__(nombre,motor,estado,long,precio)
        self.altura = altura
    def mover(self):
        self.estado = "volando"
        self.altura  = 1000


class vTerrestre(vehiculo):
    def mover(self):
        self.estado = "rodando"

    def enganchar(self,ent):
        self.longitud += ent


class vAcuatico(vehiculo):
    def mover(self):
        self.estado = "navegando"

class vHibrido(vTerrestre,vAcuatico):
    pass

class vhibrido2(vAereo,vAcuatico):
    pass
terrestre1 = vTerrestre("camion",True,"parado",10.50,75000)
aereo1 = vAereo("Boeing 747 ",True, "parado",65.70 ,10000000,0)
acuatico1 = vAcuatico ("barca",False,"parado",3.90,400)

aereo1.mover()
print(f"{aereo1.estado} , {aereo1.altura}")
acuatico1.mover()
print(f"{acuatico1.estado}")

hibrido1 = vHibrido("anfibio",True,"parado",8.15,125000)
hibrido2 = vhibrido2("hidroavion",True,"parado",15.60,500000,0)

hibrido1.mover()
print(f"hbridio {hibrido1.estado}")
print(vHibrido.mro())
hibrido2.mover()
print(f" h2 {hibrido2.estado}, {hibrido2.altura}")


class reproductor():
    def __init__(self,nombre):
        self.nombre =nombre
    def cantar(self):
        return print("mi carro me lo robnaron...")


class turismo(vTerrestre):

    def __init__(self,nombre,motor,estado,longitud,precio,radio):
        super().__init__(nombre,motor,estado,longitud,precio)
        self.radio = radio


reproduce = reproductor("Mxonda")
turismo1 = turismo("sseat ATECA",True,"parado",4.40,23000,reproduce)
turismo1.radio.cantar()
