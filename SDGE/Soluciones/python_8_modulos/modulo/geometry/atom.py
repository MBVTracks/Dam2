import math

class Atom:
    def __init__(self, Z, r):
        self.Z = Z #Elemento
        self.r = r #Posicion

    def calcular_distancia(self, atomo2):
        d = math.sqrt(
            (self.r[0] - atomo2.r[0])**2 +
            (self.r[1] - atomo2.r[1])**2 +
            (self.r[2] - atomo2.r[2])**2
        )
        return d
