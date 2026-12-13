import sys
from modulo.geometry.dinamic import Dinamic

def print_help() :
    print('-i. ARCHIVO -d. ATOMOS 1 y 2 -o. SALIDA POR PANTALLA')

if __name__ == "__main__":
    if len(sys.argv) > 1:
        if len(sys.argv) == 7 and sys.argv[1] == '-i':
            archivo = sys.argv[2]
            din = Dinamic()
            din.loadxyz(archivo)
            operacion = sys.argv[3]
            if sys.argv[3] == '-d':
                atomo1 = int(sys.argv[4])
                atomo2 = int(sys.argv[5])
                atomos = [atomo1, atomo2]
                din.get(operacion, atomos)
                if sys.argv[6] == '-o':
                    din.print_out()
                else:
                    print_help()
            else:
                print_help()
        else:
            print_help()
    else:
        print_help()


