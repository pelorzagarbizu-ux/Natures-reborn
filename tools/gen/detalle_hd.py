"""Dobla la resolución de las texturas de los animales y les añade detalle fino (bordes de manchas y rayas
suavizados y grano de pelo, pluma o escama). El modelo no cambia: Minecraft reparte la textura en proporción.
Se puede repetir sin miedo: las ya detalladas llevan una marca y se saltan.
Uso: python3 tools/gen/detalle_hd.py"""
import glob
import os
import random
import zlib

from PIL import Image, PngImagePlugin

BASE = os.path.join(os.path.dirname(os.path.abspath(__file__)), '../../src/main/resources/assets/animales/textures/entity')
MARCA = 'detalle_hd'


def _lum(c):
    return (c[0] * 3 + c[1] * 6 + c[2]) / 10


def _dif(a, b):
    return abs(a[0] - b[0]) + abs(a[1] - b[1]) + abs(a[2] - b[2]) + abs(a[3] - b[3])


def detallar(img, semilla):
    img = img.convert('RGBA')
    w, h = img.size
    a = img.load()
    out = Image.new('RGBA', (w * 2, h * 2))
    o = out.load()
    rng = random.Random(semilla)
    for y in range(h):
        for x in range(w):
            p = a[x, y]
            if p[3] == 0:
                for dy in (0, 1):
                    for dx in (0, 1):
                        o[x * 2 + dx, y * 2 + dy] = p
                continue
            arr = a[x, y - 1] if y > 0 else p
            aba = a[x, y + 1] if y < h - 1 else p
            izq = a[x - 1, y] if x > 0 else p
            der = a[x + 1, y] if x < w - 1 else p
            sub = [p, p, p, p]
            # redondeo de diagonales (algoritmo EPX): las manchas y rayas dejan de verse a escalones
            if _dif(izq, arr) < 24 and _dif(izq, aba) > 40 and _dif(arr, der) > 40 and izq[3]:
                sub[0] = izq
            if _dif(arr, der) < 24 and _dif(arr, izq) > 40 and _dif(der, aba) > 40 and der[3]:
                sub[1] = der
            if _dif(aba, izq) < 24 and _dif(aba, der) > 40 and _dif(izq, arr) > 40 and izq[3]:
                sub[2] = izq
            if _dif(der, aba) < 24 and _dif(der, arr) > 40 and _dif(aba, izq) > 40 and der[3]:
                sub[3] = der
            # los ojos, brillos y puntos sueltos se quedan nítidos
            nitido = _lum(p) < 28 or _lum(p) > 242 or min(_dif(p, n) for n in (arr, aba, izq, der)) > 150
            columnas = (rng.uniform(-1, 1), rng.uniform(-1, 1))
            for i, c in enumerate(sub):
                dx, dy = i % 2, i // 2
                f = 0.0
                if not nitido:   # hebras verticales: la punta de arriba más clara que la raíz
                    f = columnas[dx] * 0.055 + (0.022 if dy == 0 else -0.022) + rng.uniform(-0.018, 0.018)
                if f >= 0:
                    rgb = tuple(int(v + (255 - v) * f) for v in c[:3])
                else:
                    rgb = tuple(int(v * (1 + f)) for v in c[:3])
                o[x * 2 + dx, y * 2 + dy] = rgb + (c[3],)
    return out


def main():
    hechas = 0
    animales = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'animales')
    nuevos = {os.path.basename(f)[:-3] for f in glob.glob(os.path.join(animales, '*.py')) if '\nHD = True' in open(f).read()}
    for ruta in sorted(glob.glob(os.path.join(BASE, '*', '*.png'))):
        if os.path.basename(os.path.dirname(ruta)) in ('projectiles', 'equipment') or os.path.basename(os.path.dirname(ruta)) in nuevos:
            continue
        img = Image.open(ruta)
        if img.info.get(MARCA):
            continue
        info = PngImagePlugin.PngInfo()
        info.add_text(MARCA, '1')
        detallar(img, zlib.crc32(os.path.basename(ruta).encode())).save(ruta, pnginfo=info)
        hechas += 1
    print('texturas detalladas:', hechas)


if __name__ == '__main__':
    main()
