"""Texturas 16x16 de los huevos: silueta de huevo con dos colores y motas."""
import os, random
from PIL import Image

RAIZ = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
FORMA = [
    "......####......",
    ".....######.....",
    "....########....",
    "...##########...",
    "...##########...",
    "..############..",
    "..############..",
    ".##############.",
    ".##############.",
    ".##############.",
    ".##############.",
    ".##############.",
    "..############..",
    "..############..",
    "...##########...",
    ".....######.....",
]

def huevo(nombre, base, sombra, borde, motas, semilla):
    rng = random.Random(semilla)
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    for y, fila in enumerate(FORMA):
        for x, ch in enumerate(fila):
            if ch != "#":
                continue
            vecinos = [(x+dx, y+dy) for dx, dy in ((1,0),(-1,0),(0,1),(0,-1))]
            es_borde = any(not (0 <= a < 16 and 0 <= b < 16) or FORMA[b][a] != "#" for a, b in vecinos)
            c = borde if es_borde else (sombra if x > 9 or y > 11 else base)
            if not es_borde and rng.random() < 0.22:
                c = motas[rng.randrange(len(motas))]
            img.putpixel((x, y), c)
    img.putpixel((5, 3), (255, 255, 255, 200)); img.putpixel((4, 4), (255, 255, 255, 140))
    ruta = os.path.join(RAIZ, f"src/main/resources/assets/animales/textures/item/{nombre}_spawn_egg.png")
    img.save(ruta); print(ruta)

h = lambda s: tuple(int(s[i:i+2], 16) for i in (0, 2, 4)) + (255,)
huevo("erizo", h("6b4c34"), h("4b3424"), h("2a1c13"), [h("eadbbd"), h("c9a47a")], 1)
