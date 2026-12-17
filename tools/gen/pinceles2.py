"""Pinceles de la segunda tanda: lunares, arrugas, rayas de cebra, anillos, placas, plumón."""
import random
from pintura import hx, mezcla, aclarar, oscurecer, pelaje, TRANSP


def lunares(p, r, cara, color, paso=3, prob=0.75, semilla=0, grande=0.25):
    """Lunares macizos (guepardo): puntos de 1 px y algunos de 2x2 en rejilla desplazada."""
    if cara == 'abajo':
        return
    u, v, w, h = r
    rnd = random.Random(semilla + u * 7 + v * 31)
    fila = 0
    for y in range(v + rnd.randrange(paso), v + h, paso):
        for x in range(u + (paso // 2 if fila % 2 else 0) + rnd.randrange(2), u + w, paso):
            if rnd.random() > prob:
                continue
            xx, yy = x + rnd.randrange(-1, 2) * (rnd.random() < 0.3), y
            pts = [(0, 0)]
            if rnd.random() < grande:
                pts += [(1, 0), (0, 1), (1, 1)]
            for dx, dy in pts:
                if u <= xx + dx < u + w and v <= yy + dy < v + h:
                    p.put(xx + dx, yy + dy, color)
        fila += 1


def arrugas(p, r, cara, base, oscuro, claro=None, densidad=0.5, semilla=0, direccion='h', ruido=0.25):
    """Piel gruesa y arrugada (elefante, rinoceronte, morsa): base con pliegues cortos más oscuros y brillos."""
    u, v, w, h = r
    rnd = random.Random(semilla + u * 5 + v * 19)
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = base if rnd.random() > ruido else (oscurecer(base, 0.05) if rnd.random() < 0.5 else aclarar(base, 0.04))
            p.put(x, y, c)
    n = int(w * h * densidad / 3) + 1
    for _ in range(n):
        x, y = u + rnd.randrange(w), v + rnd.randrange(h)
        largo = rnd.randrange(2, 5)
        for k in range(largo):
            xx, yy = (x + k, y + (rnd.random() < 0.3)) if direccion == 'h' else (x + (rnd.random() < 0.3), y + k)
            if u <= xx < u + w and v <= yy < v + h:
                p.put(xx, yy, oscuro)
                if claro and v <= yy - 1 and yy - 1 >= v and rnd.random() < 0.5:
                    p.put(xx, yy - 1, claro)


def rayas_cebra(p, r, cara, negro, blanco, sep=2, semilla=0, verticales=True, grosores=(1, 1, 2, 2, 3)):
    """Rayas de cebra: bandas negras gruesas y finas que se bifurcan; cada semilla da un dibujo distinto."""
    u, v, w, h = r
    rnd = random.Random(semilla * 97 + u * 3 + v * 11)
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, blanco)
    if cara == 'abajo':
        return
    largo, ancho = (w, h) if verticales else (h, w)
    pos = rnd.randrange(sep)
    while pos < largo:
        grosor = rnd.choice(grosores)
        deriva = 0.0
        pend = rnd.uniform(-0.35, 0.35)
        corte = ancho if rnd.random() < 0.7 else rnd.randrange(ancho // 2, ancho + 1)
        for k in range(corte):
            deriva += pend + rnd.uniform(-0.25, 0.25)
            deriva = max(-2, min(2, deriva))
            g = grosor if k < corte - 1 else max(1, grosor - 1)
            for a in range(g):
                q = int(pos + deriva) + a
                if 0 <= q < largo:
                    if verticales:
                        p.put(u + q, v + k, negro)
                    else:
                        p.put(u + k, v + q, negro)
        pos += grosor + sep + rnd.randrange(0, 2)


def anillos(p, r, cara, base, anillo, cada=3, grosor=1, eje='z'):
    """Anillos alrededor de una cola: franjas transversales a lo largo de la caja."""
    u, v, w, h = r
    pelaje(p, r, cara, base, oscurecer(base, 0.1), mechon=0.08)
    if eje == 'z':
        if cara in ('arriba', 'abajo'):
            for y in range(v, v + h):
                if (y - v) % cada < grosor:
                    for x in range(u, u + w):
                        p.put(x, y, anillo)
        elif cara in ('lado_a', 'lado_b'):
            for x in range(u, u + w):
                if (x - u) % cada < grosor:
                    for y in range(v, v + h):
                        p.put(x, y, anillo)
    else:
        if cara not in ('arriba', 'abajo'):
            for y in range(v, v + h):
                if (y - v) % cada < grosor:
                    for x in range(u, u + w):
                        p.put(x, y, anillo)


def placas(p, r, cara, base, linea, claro=None, tam=3, semilla=0, relieve=True):
    """Escamas en placas rectangulares (cocodrilo): rejilla irregular con brillo arriba-izquierda."""
    u, v, w, h = r
    rnd = random.Random(semilla + u * 3 + v * 7)
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, base if rnd.random() > 0.2 else oscurecer(base, 0.08))
    for y in range(v, v + h):
        desfase = ((y - v) // tam) % 2 * (tam // 2)
        for x in range(u, u + w):
            lx, ly = (x - u + desfase) % tam, (y - v) % tam
            if lx == 0 or ly == 0:
                p.put(x, y, linea)
            elif relieve and claro and lx == 1 and ly == 1:
                p.put(x, y, claro)


def crestas(p, r, cara, base, punta, cada=2):
    """Escudos dorsales (cocodrilo): fila central de protuberancias más claras."""
    if cara != 'arriba':
        return
    u, v, w, h = r
    for y in range(v, v + h, cada):
        for x in (u + w // 2 - 1, u + w // 2 + (w % 2)):
            if u <= x < u + w:
                p.put(x, y, punta)


def plumon(p, r, cara, base, oscuro=None, claro=None):
    """Plumaje corto y denso (pingüinos, tucán): base con puntitos claros y oscuros."""
    u, v, w, h = r
    oscuro = oscuro or oscurecer(base, 0.12)
    claro = claro or aclarar(base, 0.1)
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, oscuro if q < 0.12 else claro if q < 0.22 else base)


def mascara(p, r, color, filas, desde=0):
    """Pinta una franja horizontal (antifaz del mapache)."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v + desde, min(v + h, v + desde + filas)):
            p.put(x, y, color)


def degradado_v(p, r, arriba, abajo, ruido=0.08):
    u, v, w, h = r
    for y in range(v, v + h):
        t = (y - v) / max(1, h - 1)
        c = mezcla(arriba, abajo, t)
        for x in range(u, u + w):
            q = p.rng.random()
            p.put(x, y, oscurecer(c, ruido) if q < 0.15 else aclarar(c, ruido * 0.7) if q < 0.25 else c)
