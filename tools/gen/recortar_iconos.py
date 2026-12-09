"""Recorta los iconos de las hojas del usuario en alta calidad (64x64):
quita el fondo gris de verdad (relleno desde los bordes), limpia el halo gris,
reduce el ruido del JPG y deja colores planos estilo pixel art.
Uso: python3 recortar_iconos.py [id ...]   (sin ids = todos)"""
import json, os, sys
import cv2
import numpy as np
from PIL import Image
from scipy import ndimage

AQUI = os.path.dirname(os.path.abspath(__file__))
H1 = Image.open(os.path.join(AQUI, 'hojas_usuario', 'hoja1.jpg')).convert('RGB')
H2 = Image.open(os.path.join(AQUI, 'hojas_usuario', 'hoja2.webp')).convert('RGB')
FILAS = [92, 202, 313, 508, 618, 813, 1046, 1241, 1352, 1547, 1658, 1944, 2055, 2165]
C1 = json.load(open(os.path.join(AQUI, 'hojas_usuario', 'celdas1.json')))
C2 = json.load(open(os.path.join(AQUI, 'hojas_usuario', 'celdas2.json')))
SALIDA = os.path.join(AQUI, 'iconos_usuario')
TAM = 64
TRABAJO = 256  # tamaño interno para trabajar con subpíxeles


def recorte(i):
    if i in C1:
        fila, k = C1[i]
        y = FILAS[fila]
        x = int(round(42 + 110.3 * k))
        return np.array(H1.crop((x + 5, y + 5, x + 95, y + 95)))
    x0, y0, x1, y1 = C2[i]
    return np.array(H2.crop((x0 + 4, y0 + 4, x1 - 4, y1 - 4)))


def procesar(i):
    c = recorte(i)
    c = cv2.resize(c, (TRABAJO, TRABAJO), interpolation=cv2.INTER_CUBIC)
    c = cv2.fastNlMeansDenoisingColored(c, None, 4, 4, 5, 15)
    cf = c.astype(np.float32)
    borde = np.concatenate([cf[:6].reshape(-1, 3), cf[-6:].reshape(-1, 3), cf[:, :6].reshape(-1, 3), cf[:, -6:].reshape(-1, 3)])
    fondo = np.median(borde, axis=0)
    dist = np.sqrt(((cf - fondo) ** 2).sum(axis=2))
    sat = cf.max(axis=2) - cf.min(axis=2)
    # candidato a fondo: parecido al gris de la casilla y sin color
    cand = (dist < 17) & (sat < 22)
    lab, n = ndimage.label(cand)
    tocan = set(np.unique(np.concatenate([lab[0], lab[-1], lab[:, 0], lab[:, -1]]))) - {0}
    bg = np.isin(lab, list(tocan))
    fg = ~bg
    fg = ndimage.binary_opening(fg, iterations=2)
    lab, n = ndimage.label(fg)
    if n:
        tam = ndimage.sum(fg, lab, range(1, n + 1))
        fg = np.isin(lab, [j + 1 for j, s in enumerate(tam) if s > TRABAJO * TRABAJO * 0.004])
    fg = ndimage.binary_fill_holes(fg)
    fg = ndimage.binary_closing(fg, iterations=2)
    fg = ndimage.binary_fill_holes(fg)
    # quita el halo: el borde (3 px) toma el color del interior más cercano
    nucleo = ndimage.binary_erosion(fg, iterations=3)
    if nucleo.sum() < 20:
        nucleo = fg
    _, idx = ndimage.distance_transform_edt(~nucleo, return_indices=True)
    limpio = c[idx[0], idx[1]]
    fg = ndimage.binary_erosion(fg, iterations=1)
    # a tamaño final
    col = cv2.resize(limpio, (TAM, TAM), interpolation=cv2.INTER_AREA)
    alfa = cv2.resize(fg.astype(np.float32), (TAM, TAM), interpolation=cv2.INTER_AREA) > 0.5
    # retoque: un poco de nitidez y de saturación/contraste
    im = Image.fromarray(col)
    f = cv2.GaussianBlur(np.array(im).astype(np.float32), (0, 0), 1.0)
    nit = np.clip(np.array(im).astype(np.float32) * 1.55 - f * 0.55, 0, 255).astype(np.uint8)
    hsv = cv2.cvtColor(nit, cv2.COLOR_RGB2HSV).astype(np.float32)
    hsv[..., 1] = np.clip(hsv[..., 1] * 1.08, 0, 255)
    nit = cv2.cvtColor(hsv.astype(np.uint8), cv2.COLOR_HSV2RGB)
    # colores planos (paleta pequeña) al estilo pixel art
    q = Image.fromarray(nit).quantize(colors=40, method=Image.Quantize.MEDIANCUT, dither=Image.Dither.NONE).convert('RGB')
    # quita píxeles sueltos del contorno
    alfa = ndimage.binary_opening(alfa, structure=np.ones((2, 2)))
    alfa = ndimage.binary_closing(alfa, structure=np.ones((2, 2)))
    out = np.dstack([np.array(q), (alfa * 255).astype(np.uint8)])
    out[~alfa, :3] = 0
    return Image.fromarray(out, 'RGBA')


if __name__ == '__main__':
    ids = sys.argv[1:] or sorted(list(C1) + list(C2))
    carpeta = os.environ.get('SALIDA', SALIDA)
    os.makedirs(carpeta, exist_ok=True)
    for i in ids:
        procesar(i).save(os.path.join(carpeta, i + '.png'))
    print(len(ids), 'iconos ->', carpeta)
