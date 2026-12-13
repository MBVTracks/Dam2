from PIL import Image

class Ficha:
    def __init__(self, tipo, color, pos):
        self.tipo = tipo
        self.color = color
        self.pos = pos

        nombre_imagen = tipo + color + ".png"
        self.image = Image.open("images/" + nombre_imagen)

    def info(self):
        print(self.color, self.tipo, self.pos)

    def __str__(self):
        return self.tipo + self.color + self.pos