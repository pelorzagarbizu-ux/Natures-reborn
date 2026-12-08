"""Textura del oficio de aldeano naturalista: sombrero de explorador con cinta verde, chaleco caqui con bolsillos,
correa de los prismáticos y pañuelo. Va encima de la textura del aldeano (capas de sombrero y chaqueta)."""
import os, random
from PIL import Image
R = random.Random(7)
img = Image.new('RGBA', (64, 64), (0, 0, 0, 0))
H = lambda s: tuple(int(s[i:i + 2], 16) for i in (0, 2, 4)) + (255,)
KAKI, KAKI_O, KAKI_C = H('b8a070'), H('8a7450'), H('d0bc8c')
CINTA, CUERO, PANUELO = H('3a6a3a'), H('5a3a1e'), H('c8502a')


def caras(u, v, w, h, d):
    return {'arriba': (u + d, v, w, d), 'abajo': (u + d + w, v, w, d), 'der': (u, v + d, d, h), 'frente': (u + d, v + d, w, h),
            'izq': (u + d + w, v + d, d, h), 'detras': (u + 2 * d + w, v + d, w, h)}


def llenar(r, col, ruido=0.12, filas=None):
    x0, y0, w, h = r
    for x in range(x0, x0 + w):
        for y in range(y0, y0 + (filas if filas else h)):
            c = col
            q = R.random()
            if q < ruido:
                c = KAKI_O if col == KAKI else tuple(max(0, v - 18) for v in col[:3]) + (255,)
            img.putpixel((x, y), c)


# sombrero: capa de sombrero de la cabeza (32,0) 8x10x8 -> copa arriba y la parte alta de los lados
cs = caras(32, 0, 8, 10, 8)
llenar(cs['arriba'], KAKI)
for k in ('der', 'frente', 'izq', 'detras'):
    x0, y0, w, h = cs[k]
    llenar((x0, y0, w, 3), KAKI)
    for x in range(x0, x0 + w):
        img.putpixel((x, y0 + 3), CINTA)       # cinta del sombrero
# ala ancha del sombrero (la usa el sombrero de paja del granjero): 30,47 plano 16x16
for x in range(30 + 1, 30 + 17):
    for y in range(47 + 1, 47 + 17):
        cx, cy = x - 38.5, y - 55.5
        if abs(cx) <= 7.5 and abs(cy) <= 7.5:
            img.putpixel((x, y), KAKI_O if (abs(cx) > 6.5 or abs(cy) > 6.5) else (KAKI if R.random() > 0.1 else KAKI_O))
# chaleco: capa de chaqueta del cuerpo (0,38) 8x20x6
cc = caras(0, 38, 8, 20, 6)
for k in ('der', 'izq', 'detras'):
    llenar(cc[k], KAKI, filas=12)
x0, y0, w, h = cc['frente']
for y in range(y0, y0 + 12):
    for x in range(x0, x0 + w):
        if x in (x0 + 3, x0 + 4):
            continue                                # abierto por delante: se ve la túnica
        img.putpixel((x, y), KAKI if R.random() > 0.1 else KAKI_O)
for bx in (x0, x0 + 5):                             # bolsillos con solapa
    for x in range(bx, bx + 3):
        img.putpixel((x, y0 + 6), KAKI_O)
        img.putpixel((x, y0 + 9), KAKI_O)
    for y in range(y0 + 6, y0 + 10):
        img.putpixel((bx, y), KAKI_O)
        img.putpixel((bx + 2, y), KAKI_O)
    img.putpixel((bx + 1, y0 + 7), KAKI_C)
for k in range(8):                                  # correa de los prismáticos en diagonal
    img.putpixel((x0 + k, y0 + k + 1 if k + 1 < 12 else y0 + 11), CUERO)
img.putpixel((x0 + 6, y0 + 8), H('2a2a2a'))          # prismáticos
img.putpixel((x0 + 7, y0 + 8), H('2a2a2a'))
for x in range(x0 + 2, x0 + 6):                     # pañuelo al cuello
    img.putpixel((x, y0), PANUELO)
img.putpixel((x0 + 3, y0 + 1), PANUELO)
img.putpixel((x0 + 4, y0 + 1), PANUELO)
llenar(cc['arriba'], KAKI)
base = os.path.join(os.path.dirname(os.path.abspath(__file__)), '../../src/main/resources/assets/animales/textures/entity')
img.save(os.path.join(base, 'villager/profession/naturalista.png'))
img.save(os.path.join(base, 'zombie_villager/profession/naturalista.png'))
print('ok')
