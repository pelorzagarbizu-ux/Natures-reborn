"""Estilo limpio aplicado solo a los animales que aún no se han rehecho a mano: quita el ruido de la textura y lo
cambia por mechones, pasa los ojos a la cara (grandes y con brillo) y engorda las patas."""
from modelo import C
from pintura import hx

PUPILA = hx('100c0a'); BRILLO = hx('fbf6ea')
PATAS = ('right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')


def _lum(c):
    return (c[0] * 3 + c[1] * 6 + c[2]) / 10


def _dif(a, b):
    return abs(a[0] - b[0]) + abs(a[1] - b[1]) + abs(a[2] - b[2])


def _parte(raiz, n):
    try:
        return raiz.buscar(n)
    except KeyError:
        return None


def patas(raiz):
    for n in PATAS:
        p = _parte(raiz, n)
        if p is None or not p.cajas:
            continue
        b = max(p.cajas, key=lambda c: c.origen[1] + c.tam[1])   # la que llega al suelo
        (ox, oy, oz), (w, h, d) = b.origen, b.tam
        fondo = oy + h
        if h < 4 or w < 2 or d < 2 or any(c.tam[0] > w and c.origen[1] + c.tam[1] >= fondo - 0.5 for c in p.cajas):
            continue
        p.cajas = list(p.cajas) + [C((ox - 0.5, fondo - 2, oz - 1), (w + 1, 2, d + 1), b.pintar, inflar=0.02,
                                     clave='pie_a%d%d' % (w, d))]


def limpiar(img, caras, rng):
    for u, v, w, h in caras.values():
        w, h = int(w), int(h)
        u, v = int(u), int(v)
        if w * h < 6:
            continue
        antes = {(x, y): img.getpixel((u + x, v + y)) for x in range(w) for y in range(h)}
        for (x, y), p in antes.items():
            if p[3] == 0:
                continue
            igual = [antes[k] for k in ((x - 1, y), (x + 1, y), (x, y - 1), (x, y + 1))
                     if k in antes and antes[k][3] and _dif(antes[k], p) < 70]
            if len(igual) >= 2:
                media = [sum(c[i] for c in igual + [p]) / (len(igual) + 1) for i in range(3)]
                img.putpixel((u + x, v + y), tuple(int(p[i] * 0.3 + media[i] * 0.7) for i in range(3)) + (p[3],))
        for _ in range(int(w * h * 0.07)):
            x, y = rng.randrange(w), rng.randrange(h)
            f = -0.09 if rng.random() < 0.6 else 0.08
            for k in range(2):
                if y + k < h:
                    r, g, b, a = img.getpixel((u + x, v + y + k))
                    rgb = [c + (255 - c) * f if f > 0 else c * (1 + f) for c in (r, g, b)]
                    img.putpixel((u + x, v + y + k), tuple(int(c) for c in rgb) + (a,))


def _tapado(cab, caja, x, y):
    z = caja.origen[2]
    otras = [(c, (0, 0, 0)) for c in cab.cajas if c is not caja]
    otras += [(c, h.pivote) for h in cab.hijos for c in h.cajas]
    for c, (px, py, pz) in otras:
        x0, y0, z0 = c.origen[0] + px, c.origen[1] + py, c.origen[2] + pz
        if x0 < x < x0 + c.tam[0] and y0 < y < y0 + c.tam[1] and z0 < z - 0.05:
            return True
    return False


def sitio_ojos(raiz):
    """(cabeza, caja, columna, fila, lado del ojo) para dos ojos simétricos que se vean en la cara; None si no caben."""
    cab = _parte(raiz, 'head')
    if cab is None or not cab.cajas:
        return None
    caja = cab.cajas[0]
    w, h = int(caja.tam[0]), int(caja.tam[1])
    if w < 4 or h < 3:
        return None
    t = 2 if w >= 7 and h >= 4 else 1
    alto = 2
    medio = max(1, int(h * 0.3))
    filas = sorted(range(0, h - alto + 1), key=lambda j: (abs(j - medio), j))
    for ancho in ([2, 1] if t == 2 else [1]):   # si el hocico tapa los ojos grandes, prueban a caber más estrechos
        columnas = list(range(1 if w >= 5 else 0, w // 2 - ancho + 1)) + ([0] if w >= 5 else [])
        for j in filas:
            if j > h * 0.6:
                continue
            for i in columnas:
                libre = all(not _tapado(cab, caja, caja.origen[0] + col + 0.5, caja.origen[1] + fila + 0.5)
                            for dx in range(ancho) for col in (i + dx, w - 1 - i - dx) for fila in range(j, j + alto))
                if libre:
                    return cab, caja, i, j, ancho
    return None

def quitar_ojos_de_delante(img, caras, sitio):
    """Borra los ojos que la cara ya tuviera pintados a la altura de los nuevos, para que no salgan dobles."""
    _, _, _, j, _ = sitio
    u, v, w, h = (int(n) for n in caras['frente'])
    pix = {(x, y): img.getpixel((u + x, v + y)) for x in range(w) for y in range(h)}
    fondo = sorted(pix.values(), key=_lum)[len(pix) // 2]
    for y in range(max(0, j - 1), min(h, j + 3)):
        raros = [x for x in range(w) if _dif(pix[(x, y)], fondo) > 110 and (_lum(pix[(x, y)]) < 45 or _lum(pix[(x, y)]) > 225)]
        if len(raros) <= w // 2 + 1:          # una franja entera es un dibujo (antifaz, raya), no un ojo
            for x in raros:
                img.putpixel((u + x, v + y), fondo)


def quitar_ojos_de_lado(img, caras):
    """Borra de los lados de la cabeza los puntos sueltos muy oscuros o muy claros (los ojos pintados)."""
    for nombre in ('lado_a', 'lado_b'):
        u, v, w, h = (int(n) for n in caras[nombre])
        if w < 2 or h < 2:
            continue
        pix = {(x, y): img.getpixel((u + x, v + y)) for x in range(w) for y in range(h)}
        orden = sorted(pix.values(), key=_lum)
        fondo = orden[len(orden) // 2]
        raros = {k for k, p in pix.items() if (_lum(p) < 40 or _lum(p) > 225) and _dif(p, fondo) > 110 and k[1] < h * 0.75}
        vistos = set()
        for k in list(raros):
            if k in vistos:
                continue
            grupo, cola = [], [k]
            vistos.add(k)
            while cola:
                x, y = cola.pop()
                grupo.append((x, y))
                for n in ((x - 1, y), (x + 1, y), (x, y - 1), (x, y + 1), (x - 1, y - 1), (x + 1, y + 1)):
                    if n in raros and n not in vistos:
                        vistos.add(n)
                        cola.append(n)
            if len(grupo) <= 4:
                for x, y in grupo:   # el ojo y lo que lo rodea (iris) pasan a ser pelo
                    for xx in range(max(0, x - 1), min(w, x + 2)):
                        if _dif(pix[(xx, y)], fondo) > 110 or (xx, y) == (x, y):
                            img.putpixel((u + xx, v + y), fondo)


def ojos_delante(img, sitio, iris):
    cab, caja, i, j, t = sitio
    u, v, w, h = (int(n) for n in caja.caras()['frente'])
    piel = img.getpixel((u + w // 2, v + j))
    sombra = tuple(int(c * 0.62) for c in piel[:3]) + (255,)
    for x0, dentro in ((u + i, 1), (u + w - i - t, -1)):
        for dx in range(t):
            x = x0 + dx
            if j > 0:
                img.putpixel((x, v + j - 1), sombra)          # párpado
            fuera = t == 2 and dx == (0 if dentro == 1 else 1)
            img.putpixel((x, v + j), BRILLO if fuera else PUPILA)
            img.putpixel((x, v + j + 1), iris if fuera or t == 1 else PUPILA)
