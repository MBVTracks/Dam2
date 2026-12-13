import ficha
from PIL import Image

class Tablero:
    def __init__(self, inicio):
        self.inicio = inicio
        self.fichas = []

        for i in self.inicio:
            partes = i.split("_")
            ficha_tab = ficha.Ficha(partes[0][0], partes[0][1], partes[1])
            self.fichas.append(ficha_tab)

    def pintar_tablero(self):
        tablero = Image.open("images/tablero.png")

        columnas = {
            0: "a",
            1: "b",
            2: "c",
            3: "d",
            4: "e",
            5: "f",
            6: "g",
            7: "h"
        }

        filas = {
            0: 1,
            1: 2,
            2: 3,
            3: 4,
            4: 5,
            5: 6,
            6: 7,
            7: 8
        }

        for i in range(8):
            for j in range(8):
                posicion_actual = columnas[j] + str(filas[i])
                ficha_encontrada = None

                for ficha_tab in self.fichas:
                    if ficha_tab.pos == posicion_actual:
                        ficha_encontrada = ficha_tab

                x = j * 45
                y = i * 45

                if ficha_encontrada is not None:
                    tablero.paste(ficha_encontrada.image, (x, y))

        tablero.show()

    def cambiar_posicion(self, posicion_actual, posicion_nueva):
        for ficha_tab in self.fichas:
            if ficha_tab.pos == posicion_actual:
                ficha_tab.pos = posicion_nueva

    def comer_ficha(self, pos_ficha1, pos_ficha2):
        for ficha_tab in self.fichas:
            if ficha_tab.pos == pos_ficha2:
                self.fichas.remove(ficha_tab)

        self.cambiar_posicion(pos_ficha1, pos_ficha2)

    def colocar_damas(self, num_damas):
        return self.ordenar_damas(0, num_damas)


    def ataque(self, pos_dama, pos_actual):
        columnas = {
            "a" : 0,
            "b" : 1,
            "c" : 2,
            "d" : 3,
            "e" : 4,
            "f" : 5,
            "g" : 6,
            "h" : 7
        }

        #Extraer letra y numero de cada posicion.
        columna_dama = pos_dama[0]
        columna_dama = columnas[columna_dama]
        fila_dama = int(pos_dama[1])

        columna_actual = pos_actual[0]
        columna_actual = columnas[columna_actual]
        fila_actual = int(pos_actual[1])

        dif_fila = abs(fila_dama - fila_actual)
        dif_colum = abs(columna_dama - columna_actual)

        #Comprobar si las filas son iguales.
        #Comprobar si las columnas son iguales.
        #Comprobar si las diagonales son iguales.
        if fila_dama == fila_actual:
            return  True
        if columna_dama == columna_actual:
            return True
        if dif_fila == dif_colum:
            return True
        else:
            return False

    def ordenar_damas(self, fila, num_damas):
        columnas = {
            0: "a",
            1: "b",
            2: "c",
            3: "d",
            4: "e",
            5: "f",
            6: "g",
            7: "h"
        }

        filas = {
            0: 1,
            1: 2,
            2: 3,
            3: 4,
            4: 5,
            5: 6,
            6: 7,
            7: 8
        }

        if fila == num_damas:
            return True

        for columna in range(8):
            atacada = False
            letra_columna = columnas[columna]
            posicion_actual = letra_columna + str(filas[fila])

            for ficha_tab in self.fichas:
                if self.ataque(ficha_tab.pos, posicion_actual):
                    atacada = True

            if not atacada:
                ficha_tab = ficha.Ficha('d', 'b', posicion_actual)
                self.fichas.append(ficha_tab)

                if self.ordenar_damas(fila + 1, num_damas):
                    return True
                else:
                    self.fichas.remove(ficha_tab)

        return False


