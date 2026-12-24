"""Taller de los animales esculpidos: cajas con medidas de cuarto de pixel y textura a cuatro texeles por pixel, pintada
por posicion en el animal (el dibujo casa de una pieza a otra), con pelo mechon a mechon y volumen redondeado.

Un material es una funcion m(q) -> (rgb, alfa o None); q trae las coordenadas de cada texel de una cara:
  X, Y, Z   en el animal en reposo (y crece hacia abajo, la cabeza mira a -z)
  x, y, z   en la pieza;  a, b, c  de -1 a 1 dentro de la caja (izq-der, arriba-abajo, delante-detras)
  i, j      texel dentro de la cara;  w, h  tamano de la cara en texeles;  cara, n (normal en el animal)
La orientacion de las caras es la del juego de verdad (lado_a es la de x menor)."""
import math

import numpy as np
from PIL import Image

from modelo import Caja, P, _rot  # noqa: F401  (P se usa desde los animales)

K = 2                     # texeles por pixel


def hx(h):
    return np.array([int(h[i:i + 2], 16) for i in (0, 2, 4)], float)


def mez(a, b, t):
    """Mezcla dos colores (o imagenes) con t de 0 a 1 (numero o matriz)."""
    t = np.asarray(t, float)
    if t.ndim == 2:
        t = t[..., None]
    return a * (1 - t) + b * t


def suave(x, a, b):
    t = np.clip((x - a) / (b - a), 0, 1)
    return t * t * (3 - 2 * t)


def _h(ix, iy, iz, s):
    n = (ix.astype(np.int64) * 374761393 + iy.astype(np.int64) * 668265263 + iz.astype(np.int64) * 2147483647 + s * 1274126177) & 0xffffffff
    n = ((n ^ (n >> 13)) * 1274126177) & 0xffffffff
    n = ((n ^ (n >> 16)) * 2246822519) & 0xffffffff
    return ((n ^ (n >> 13)) & 0xffffff) / float(1 << 24)


def ruido(x, y, z, s=0):
    """Ruido suave de 0 a 1."""
    x, y, z = np.broadcast_arrays(np.asarray(x, float), np.asarray(y, float), np.asarray(z, float))
    a, b, c = np.floor(x), np.floor(y), np.floor(z)
    u, v, w = x - a, y - b, z - c
    u, v, w = (t * t * (3 - 2 * t) for t in (u, v, w))
    r = 0
    for i in (0, 1):
        for j in (0, 1):
            for k in (0, 1):
                r = r + _h(a + i, b + j, c + k, s) * (u if i else 1 - u) * (v if j else 1 - v) * (w if k else 1 - w)
    return r


def celdas(x, y, z, s=0, desorden=0.8):
    """Celdas de Worley: distancia al centro mas cercano, al segundo, y un azar por celda."""
    x, y, z = np.broadcast_arrays(np.asarray(x, float), np.asarray(y, float), np.asarray(z, float))
    a, b, c = np.floor(x), np.floor(y), np.floor(z)
    d1 = np.full(x.shape, 9.0); d2 = d1.copy(); q = np.zeros(x.shape)
    for i in (-1, 0, 1):
        for j in (-1, 0, 1):
            for k in (-1, 0, 1):
                A, B, C_ = a + i, b + j, c + k
                px = A + 0.5 + (_h(A, B, C_, s) - 0.5) * desorden
                py = B + 0.5 + (_h(A, B, C_, s + 1) - 0.5) * desorden
                pz = C_ + 0.5 + (_h(A, B, C_, s + 2) - 0.5) * desorden
                d = np.sqrt((x - px) ** 2 + (y - py) ** 2 + (z - pz) ** 2)
                cerca = d < d1
                d2 = np.where(cerca, d1, np.minimum(d2, d)); q = np.where(cerca, _h(A, B, C_, s + 3), q)
                d1 = np.minimum(d1, d)
    return d1, d2, q


class CajaHD(Caja):
    def __init__(self, origen, tam, mat, inflar=0.0, clave=None, espejo=False):
        super().__init__(origen, (1, 1, 1), None, inflar, clave)
        self.tam = tuple(round(float(t) * K) / float(K) for t in tam)
        self.mat = mat

    def huella(self):
        w, h, d = self.tam
        return max(1, math.ceil(2 * (w + d))), max(1, math.ceil(d + h))


def B(origen, tam, mat, inflar=0.0, **kw):
    return CajaHD(origen, tam, mat, inflar, **kw)


def BC(x, y, z, w, h, d, mat, inflar=0.0, **kw):
    """Caja centrada en x: x es el centro."""
    return CajaHD((x - w / 2.0, y, z), (w, h, d), mat, inflar, **kw)


class Cara:
    pass


NORMAL = {'frente': (0, 0, -1), 'detras': (0, 0, 1), 'lado_a': (-1, 0, 0), 'lado_b': (1, 0, 0), 'arriba': (0, -1, 0), 'abajo': (0, 1, 0)}


def _cara(c, cara, rect, R, T):
    q = Cara()
    q.cara = cara
    w, h = int(round(rect[2] * K)), int(round(rect[3] * K))
    if w < 1 or h < 1:
        return None
    q.w, q.h = w, h
    q.i, q.j = np.meshgrid(np.arange(w), np.arange(h))
    s, t = (q.i + 0.5) / K, (q.j + 0.5) / K
    (x0, y0, z0), (W, H, D) = c.origen, c.tam
    um = np.ones_like(s)
    if cara == 'frente':
        p = (x0 + s, y0 + t, z0 * um)
    elif cara == 'detras':
        p = (x0 + W - s, y0 + t, (z0 + D) * um)
    elif cara == 'lado_a':
        p = (x0 * um, y0 + t, z0 + D - s)
    elif cara == 'lado_b':
        p = ((x0 + W) * um, y0 + t, z0 + s)
    elif cara == 'arriba':
        p = (x0 + s, y0 * um, z0 + D - t)
    else:
        p = (x0 + s, (y0 + H) * um, z0 + D - t)
    q.x, q.y, q.z = p
    q.a = (q.x - x0 - W / 2.0) / max(W / 2.0, 0.01)
    q.b = (q.y - y0 - H / 2.0) / max(H / 2.0, 0.01)
    q.c = (q.z - z0 - D / 2.0) / max(D / 2.0, 0.01)
    A = np.stack([q.x, q.y, q.z], -1) @ R.T + T
    q.X, q.Y, q.Z = A[..., 0], A[..., 1], A[..., 2]
    q.n = R @ np.array(NORMAL[cara], float)
    q.R, q.tam = R, c.tam
    return q


LUZ = np.array([0, -0.94, -0.34])


def redondeo(q, fuerza=1.0):
    """Luz como si la caja fuera de cantos blandos."""
    W, H, D = q.tam
    m = max(W, H, D)
    f = lambda t, L: np.sign(t) * np.abs(t) ** 3 * min(1, L / 3.0)
    v = np.stack([f(q.a, W), f(q.b, H), f(q.c, D)], -1) @ q.R.T
    v = v * 0.55 + q.n
    v = v / np.linalg.norm(v, axis=-1, keepdims=True)
    lado = np.abs(v[..., 0])
    return 1 + fuerza * (0.17 * (v @ LUZ) - 0.05 - 0.05 * (lado < 0.8) * 0)


def mechas(q, largo=7, fuerza=0.13, caida=0.5, s=0, grosor=1):
    """Pelo: mechones finos en la direccion en que cae (hacia atras y abajo en los costados). Devuelve un factor de luz."""
    if q.cara in ('lado_a', 'lado_b'):
        al = q.i if q.cara == 'lado_b' else q.w - 1 - q.i     # hacia atras
        ab = q.j
        if caida >= 1.5:                                       # pelo que cuelga
            along, across = ab, al
        else:
            along, across = al, ab - np.floor(al * caida)
    elif q.cara == 'arriba':
        along, across = q.h - 1 - q.j, q.i
    elif q.cara == 'abajo':
        along, across = q.h - 1 - q.j, q.i
    else:
        along, across = q.j, q.i
    across = np.floor(across / float(grosor))
    cx = np.round(q.X.mean() * 3); cz = np.round(q.Z.mean() * 3)
    base = s * 31 + int(cx) * 7 + int(cz) * 13 + {'frente': 1, 'detras': 2, 'lado_a': 3, 'lado_b': 3, 'arriba': 5, 'abajo': 6}[q.cara]
    o = np.zeros_like(across)
    des = np.floor(_h(across, o, o, base) * largo * 3)
    seg = np.floor((along + des) / largo); fase = (along + des) % largo
    r = _h(across, seg, o, base + 5)
    f = (r - 0.5) * 2 * fuerza
    f = f + np.where(fase == largo - 1, -fuerza * 0.9, 0) + np.where((fase >= largo - 3) & (fase < largo - 1) & (r > 0.45), fuerza * 0.6, 0)
    return 1 + f


def pelo(color, largo=7, fuerza=0.12, caida=0.5, vol=1.0, s=0, grosor=1):
    """Material de pelaje: color es un rgb o una funcion de q."""
    def m(q):
        c = color(q) if callable(color) else color
        alfa = None
        if isinstance(c, tuple):
            c, alfa = c
        c = np.broadcast_to(c, q.X.shape + (3,)).astype(float)
        f = mechas(q, largo, fuerza, caida, s, grosor) * redondeo(q, vol)
        return c * f[..., None], alfa
    return m


def liso(color, vol=1.0, grano=0.03, s=0):
    def m(q):
        c = color(q) if callable(color) else color
        c = np.broadcast_to(c, q.X.shape + (3,)).astype(float)
        g = 1 + (_h(q.i, q.j, q.i * 0, s + int(abs(q.X.mean()) * 5)) - 0.5) * 2 * grano
        return c * (g * redondeo(q, vol))[..., None], None
    return m


def flecos(color, borde='abajo', hondo=0.5, fuerza=0.16, s=0, ancho=2):
    """Plano con el filo deshilachado en mechones de punta: melenas, papadas, borlas, crines."""
    def m(q):
        c = color(q) if callable(color) else color
        c = np.broadcast_to(c, q.X.shape + (3,)).astype(float)
        t = {'abajo': q.b, 'arriba': -q.b, 'z1': q.c, 'z0': -q.c, 'x1': q.a, 'x0': -q.a}[borde] * 0.5 + 0.5
        ejes = {'abajo': (q.x, q.z), 'arriba': (q.x, q.z), 'z1': (q.x, q.y), 'z0': (q.x, q.y), 'x1': (q.y, q.z), 'x0': (q.y, q.z)}[borde]
        k = ejes[0] if np.ptp(ejes[0]) > np.ptp(ejes[1]) else ejes[1]
        k = np.floor((k - k.min()) * K + 0.01)
        o = np.zeros_like(k)
        g = np.floor(k / ancho)
        largo = 1 - hondo * _h(g, o, o, s + 11)
        dentro = np.abs((k % ancho) - (ancho - 1) / 2.0) / ancho         # puntas afiladas
        alfa = t < largo - dentro * 0.35 * hondo
        f = 1 + (_h(k, o, o, s + 3) - 0.5) * 2 * fuerza - 0.18 * t + 0.1 * (t > largo - 0.18)
        return c * f[..., None], alfa.astype(float)
    return m


def dibujo(filas, pal):
    """Mapa de letras a texeles: devuelve (rgb, mascara). El punto es transparente."""
    h, w = len(filas), max(len(f) for f in filas)
    rgb = np.zeros((h, w, 3)); m = np.zeros((h, w), bool)
    for y, f in enumerate(filas):
        for x, ch in enumerate(f):
            if ch in pal:
                rgb[y, x] = pal[ch]; m[y, x] = True
    return rgb, m


def pega(img, d, x, y, espejo=False):
    """Pega un dibujo sobre la imagen de una cara con la esquina en el texel (x, y)."""
    rgb, m = d
    if espejo:
        rgb, m = rgb[:, ::-1], m[:, ::-1]
    H, W = img.shape[:2]
    for j in range(m.shape[0]):
        for i in range(m.shape[1]):
            if m[j, i] and 0 <= y + j < H and 0 <= x + i < W:
                img[y + j, x + i] = rgb[j, i]


OJOS = {
    # K linea del parpado, I iris, i iris claro, o iris oscuro, N pupila, W brillo, w blanco del ojo, d lagrimal
    'felino': ["KK......",
               "KKKKK...",
               ".KIINKK.",
               ".KIWNNKK",
               ".KiiNNoK",
               "..KiiokK",
               "...KKKKd",
               "......Kd"],
    'canido': [".KKKKK..",
               "KIINNIK.",
               "KiWNNIKd",
               ".KiNNoKd",
               "..KKKK.."],
    'dulce': [".KKKKK.",
              "KNNNNNK",
              "KWWNNNK",
              "KWNNNIK",
              "KNNNIiK",
              ".KIiiK.",
              "..KKK.."],
    'manso': ["KKKKKK..",
              ".KNNNNK.",
              "KNWWNNNK",
              "KNWNNNNK",
              "KoNNNNIK",
              ".KoIIIK.",
              "..KKKK.."],
    'oso': [".KKKK.",
            "KIINNK",
            "KWNNNK",
            "KiNNoK",
            ".KKKK."],
    'sabio': ["KKKKKKK.",
              ".dddddKK",
              "KoIINNoK",
              "KoWWNNoK",
              ".KIiINK.",
              "..KKKK..",
              ".dd.dd.."],
}


def ojo(tipo, iris, linea, blanco='f4ead6', pupila='0c0908', lagrima=None):
    I, L = hx(iris), hx(linea)
    pal = dict(K=L, I=I, i=mez(I, hx('fff2c8'), 0.45), o=I * 0.62, N=hx(pupila), W=hx('ffffff'), w=hx(blanco),
               d=hx(lagrima) if lagrima else L * 0.6 + 40)
    return dibujo(OJOS[tipo], pal)


def cara_con_ojos(base, d, sep, arriba, extra=None):
    """Pone los dos ojos en la cara de delante. sep: texeles desde el centro hasta el ojo; arriba: fila donde empieza."""
    def m(q):
        img, alfa = base(q)
        if q.cara == 'frente':
            img = img.copy()
            n = d[1].shape[1]
            c = q.w // 2
            pega(img, d, c - sep - n, arriba)
            pega(img, d, q.w - (c - sep), arriba, espejo=True)
            if extra:
                extra(q, img)
        return img, alfa
    return m


# ------------------------------------------------------------------ pintar todo
def reposo(raiz):
    """Lista de (pieza, caja, R, T) con el animal en reposo."""
    out = []

    def rec(p, R, T):
        T = T + R @ np.array(p.pivote, float)
        R = R @ _rot(*p.rot)
        for c in p.cajas:
            out.append((p, c, R, T))
        for h in p.hijos:
            rec(h, R, T)
    rec(raiz, np.eye(3), np.zeros(3))
    return out


def textura(raiz, tam, solo=None):
    """solo: nombres de las piezas que se pintan (el resto queda transparente); para la capa de luz."""
    img = np.zeros((tam[1] * K, tam[0] * K, 4), np.uint8)
    hechas = set()
    for p, c, R, T in reposo(raiz):
        if c.clave and c.uv in hechas:
            continue
        hechas.add(c.uv)
        if solo and p.nombre not in solo:
            continue
        for cara, r in c.caras().items():
            q = _cara(c, cara, r, R, T)
            if q is None:
                continue
            q.pieza = p.nombre
            rgb, alfa = c.mat(q)
            u, v = int(round(r[0] * K)), int(round(r[1] * K))
            z = img[v:v + q.h, u:u + q.w]
            z[..., :3] = np.clip(rgb, 0, 255)
            z[..., 3] = 255 if alfa is None else np.where(alfa > 0.5, 255, 0)
    return Image.fromarray(img, 'RGBA')


def quads(raiz, ocultar=()):
    """Como modelo._quads pero con las caras orientadas como en el juego, y las medidas de textura en texeles."""
    out = []
    ocultas = set()

    def marca(p, si):
        si = si or p.nombre in ocultar
        if si:
            ocultas.add(id(p))
        for h in p.hijos:
            marca(h, si)
    marca(raiz, False)
    for p, c, R, T in reposo(raiz):
        if id(p) in ocultas:
            continue
        g = c.inflar
        x0, y0, z0 = np.array(c.origen) - g
        x1, y1, z1 = np.array([x0, y0, z0]) + np.array(c.tam) + 2 * g
        V = lambda *v: T + R @ np.array(v)
        defs = {'frente': [(x0, y0, z0), (x1, y0, z0), (x1, y1, z0), (x0, y1, z0)],
                'detras': [(x1, y0, z1), (x0, y0, z1), (x0, y1, z1), (x1, y1, z1)],
                'lado_a': [(x0, y0, z1), (x0, y0, z0), (x0, y1, z0), (x0, y1, z1)],
                'lado_b': [(x1, y0, z0), (x1, y0, z1), (x1, y1, z1), (x1, y1, z0)],
                'arriba': [(x0, y0, z1), (x1, y0, z1), (x1, y0, z0), (x0, y0, z0)],
                'abajo': [(x0, y1, z1), (x1, y1, z1), (x1, y1, z0), (x0, y1, z0)]}
        for n, r in c.caras().items():
            if r[2] and r[3]:
                out.append(([V(*v) for v in defs[n]], tuple(t * K for t in r)))
    return out
