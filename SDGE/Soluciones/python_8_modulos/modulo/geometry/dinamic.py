from modulo.geometry.atom import Atom
from modulo.geometry.step import Step

archivo = r'C:\Users\Miguel\Documents\Programacion\2DAM\SDGE\1raEv\PythonEjercicios\08_Modulos\C60.xyz'

class Dinamic:
    def __init__(self):
        self.step = []
        self.distancias_calculadas = []

    def loadxyz(self, archivo):
        cont = 0
        step = Step()
        with open(archivo,"r") as archivo:
            for i in archivo:
                linea = i
                partes = linea.split()
                if len(partes) == 4:
                    Z = partes[0]
                    r = [float(partes[1]),
                    float(partes[2]),
                    float(partes[3])]

                    atom = Atom(Z, r)
                    step.atom.append(atom)
                    cont += 1
                    if cont == 60:
                        self.step.append(step)
                        step = Step()
                        cont = 0

    def get(self, operacion, atomos):
        self.distancias_calculadas = []

        for pasos in self.step:
            atomo1 = pasos.atom[atomos[0] - 1]
            atomo2 = pasos.atom[atomos[1] - 1]
            distancia = atomo1.calcular_distancia(atomo2)
            self.distancias_calculadas.append(distancia)

        return self.distancias_calculadas

    def print_out(self):
        for i in self.distancias_calculadas:
            print(i)

dinamic = Dinamic()
dinamic.loadxyz(archivo)