from modulo.geometry.dinamic import Dinamic, archivo

dinamic = Dinamic()
dinamic.loadxyz(archivo)

distancia = dinamic.get('-d', [5, 42])
dinamic.print_out()