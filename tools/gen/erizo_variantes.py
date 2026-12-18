"""Texturas de las variantes del erizo (salen de erizo.png) y vista previa: python3 tools/gen/erizo_variantes.py"""
import math
import os
import re
import sys

from PIL import Image

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from modelo import RAIZ, Caja, Parte, render  # noqa: E402

DIR = os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/erizo')
OJOS = [(35, 5), (37, 5), (39, 5), (41, 5)]
LENGUA = (54, 46, 10, 4)


def rampa(puntos, t):
    for (a, ca), (b, cb) in zip(puntos, puntos[1:]):
        if t <= b:
            k = max(0.0, (t - a) / (b - a))
            return tuple(int(x + (y - x) * k) for x, y in zip(ca, cb)) + (255,)
    return tuple(puntos[-1][1]) + (255,)


def variante(base, piel, puas, nariz):
    img = base.copy()
    for y in range(img.height):
        for x in range(img.width):
            r, g, b, a = base.getpixel((x, y))
            if a == 0:
                continue
            lum = 0.3 * r + 0.59 * g + 0.11 * b
            if y >= 14:
                img.putpixel((x, y), rampa(puas, lum))
            elif lum > 60:
                img.putpixel((x, y), rampa(piel, lum))
    for y in range(5, 8):          # la trufa
        for x in range(50, 54):
            r, g, b, a = img.getpixel((x, y))
            if a:
                img.putpixel((x, y), nariz)
    return img


def main():
    base = Image.open(os.path.join(DIR, 'erizo.png')).convert('RGBA')
    u, v, w, h = LENGUA
    for y in range(v, v + h):
        for x in range(u, u + w):
            base.putpixel((x, y), (232, 128, 140, 255) if (x + y) % 5 else (214, 104, 122, 255))
    base.save(os.path.join(DIR, 'erizo.png'))

    # pigmeo africano: cara y barriga blancas, antifaz pardo, púas claras con bandas grises
    pigmeo = variante(base,
                      [(60, (170, 150, 134)), (150, (232, 224, 212)), (230, (252, 249, 242))],
                      [(30, (84, 74, 68)), (100, (150, 138, 128)), (170, (226, 220, 210)), (235, (255, 253, 248))],
                      (196, 128, 120, 255))
    for x, y in OJOS:
        for dx, dy in ((-1, 0), (1, 0), (0, -1), (0, 1)):
            p = (x + dx, y + dy)
            if p not in OJOS and pigmeo.getpixel(p)[3]:
                pigmeo.putpixel(p, (150, 118, 98, 255))
    pigmeo.save(os.path.join(DIR, 'erizo_1.png'))

    # oscuro: chocolate, con un cerco claro para que los ojos se vean
    oscuro = variante(base,
                      [(60, (44, 30, 22)), (150, (92, 68, 50)), (230, (150, 122, 96))],
                      [(30, (20, 13, 9)), (100, (56, 38, 26)), (170, (104, 76, 54)), (235, (196, 170, 136))],
                      (24, 16, 14, 255))
    for x, y in OJOS:
        if oscuro.getpixel((x, y - 1))[3]:
            oscuro.putpixel((x, y - 1), (196, 160, 122, 255))
        oscuro.putpixel((x, y + 1), (168, 134, 102, 255))
        for p in ((x - 1, y), (x + 1, y)):
            if p not in OJOS and oscuro.getpixel(p)[3]:
                oscuro.putpixel(p, (150, 116, 88, 255))
    oscuro.save(os.path.join(DIR, 'erizo_2.png'))
    vista([base, pigmeo, oscuro])


def modelo(layer='src/client/java/es/animales/client/model/ErizoLayer.java'):
    """Lee la capa Java (ErizoLayer u otra) para que la vista previa use las mismas cajas que el juego."""
    java = open(os.path.join(RAIZ, layer)).read()
    raiz = Parte('root')
    partes = {'root': raiz}
    patron = r'(?:PartDefinition (\w+) = )?(\w+)\.addOrReplaceChild\("(\w+)", CubeListBuilder\.create\(\)(.*?)PartPose\.offsetAndRotation\(([^)]*)\)'
    for var, padre, nombre, cajas, pose in re.findall(patron, java, re.S):
        n = [float(x.strip().rstrip('F')) for x in pose.split(',')]
        parte = Parte(nombre, n[:3], n[3:])
        for tu, tv, args, inflar in re.findall(r'texOffs\((\d+), (\d+)\)\.addBox\(([^()]*?)(?:, new CubeDeformation\((-?[\d.]+)F\))?\)', cajas):
            a = [float(x.strip().rstrip('F')) for x in args.split(',')]
            c = Caja(a[:3], a[3:], None, inflar=float(inflar or 0))
            c.uv = (int(tu), int(tv))
            parte.cajas.append(c)
        partes['root' if padre == 'root' else padre].hijos.append(parte)
        if var:
            partes[var] = parte
    return raiz


def vista(texturas):
    raiz = modelo()
    out = os.path.join(RAIZ, 'build/preview')
    os.makedirs(out, exist_ok=True)
    hoja = Image.new('RGB', (1800, 800))
    for i, tex in enumerate(texturas):
        hoja.paste(render(raiz, tex, math.radians(-35), math.radians(18), tam=(600, 400), ocultar=('ball', 'lengua')), (i * 600, 0))
        hoja.paste(render(raiz, tex, math.radians(0), math.radians(5), tam=(600, 400), ocultar=('ball', 'lengua')), (i * 600, 400))
    hoja.save(os.path.join(out, 'erizo_variantes.png'))
    bola = ('body', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    render(raiz, texturas[0], math.radians(-35), math.radians(18), tam=(600, 400), ocultar=bola).save(os.path.join(out, 'erizo_dormido.png'))


if __name__ == '__main__':
    main()
