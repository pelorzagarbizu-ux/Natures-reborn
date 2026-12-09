"""Ayudas compartidas para pintar animales."""
from pintura import hx, aclarar, oscurecer, mezcla, TRANSP


def _px(p, x, y):
    try:
        return p.img.getpixel((x, y))
    except Exception:
        return TRANSP


def luz(p, r, cara, fuerza=1.0):
    """Sombreado suave: borde superior con brillo, base con sombra, y la cara de abajo más oscura."""
    u, v, w, h = r
    if cara in ('arriba', 'abajo') or h < 2:
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    c = _px(p, x, y)
                    if c[3]:
                        p.put(x, y, oscurecer(c, 0.10 * fuerza))
        return
    for x in range(u, u + w):
        c = _px(p, x, v)
        if c[3]:
            p.put(x, v, aclarar(c, 0.08 * fuerza))
        for k, t in ((1, 0.20), (2, 0.08)):
            y = v + h - k
            if y > v:
                c = _px(p, x, y)
                if c[3]:
                    p.put(x, y, oscurecer(c, t * fuerza))


def vetas(p, r, cara, color, prob=0.12, largo=3):
    """Mechones de pelo más largos y orientados hacia abajo."""
    u, v, w, h = r
    if cara in ('arriba', 'abajo'):
        return
    for x in range(u, u + w):
        for y in range(v, v + h):
            if p.rng.random() < prob:
                for k in range(p.rng.randrange(1, largo + 1)):
                    if y + k < v + h:
                        p.put(x, y + k, color)


def pelo(base, claro=None, oscuro=None, ruido=0.16, vientre=None):
    """Pintor de pelaje. Con `vientre`, la cara de abajo y la franja inferior de los lados se aclaran."""
    def f(p, cara, r):
        p.pelo(r, cara, base, claro, oscuro, ruido)
        if cara not in ('arriba', 'abajo') and r[3] >= 3:
            vetas(p, r, cara, oscurecer(base, 0.13), prob=0.05)
            vetas(p, r, cara, aclarar(claro or base, 0.08), prob=0.04, largo=2)
        if vientre:
            u, v, w, h = r
            if cara == 'abajo':
                p.pelo(r, cara, vientre, ruido=0.08)
            elif cara in ('lado_a', 'lado_b', 'frente', 'detras') and h >= 4:
                for x in range(u, u + w):
                    for y in range(v + h - max(1, h // 4), v + h):
                        p.put(x, y, vientre if p.rng.random() > 0.15 else oscurecer(vientre, 0.08))
        luz(p, r, cara, 0.8)
    return f


def liso(base):
    return lambda p, cara, r: p.liso(r, cara, base)


def color(c):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, c)
    return f


def plano_recortado(base, punta=None, densidad=0.5, desde_abajo=True):
    """Para planos de grosor 0 (crines, flecos, plumas): columnas de altura irregular, resto transparente."""
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            alto = p.rng.randrange(max(1, int(h * densidad)), h + 1) if (x - u) % 2 == 0 else p.rng.randrange(1, max(2, int(h * densidad) + 1))
            for y in range(v, v + h):
                k = (v + h - 1 - y) if desde_abajo else (y - v)
                if k < alto:
                    c = punta if (punta and k == alto - 1) else (base if p.rng.random() > 0.2 else oscurecer(base, 0.15))
                    p.put(x, y, c)
                else:
                    p.put(x, y, TRANSP)
    return f


def ojos_lado(iris, alto=1, desde_frente=1, fila=1, ancho=1, brillo=None, ceja=None):
    """Ojos en los dos lados de una cabeza (lado_a: frente a la derecha; lado_b: frente a la izquierda)."""
    def f(p, caras):
        for nombre in ('lado_a', 'lado_b'):
            u, v, w, h = caras[nombre]
            for k in range(ancho):
                x = (u + w - 1 - desde_frente - k) if nombre == 'lado_a' else (u + desde_frente + k)
                for j in range(alto):
                    p.put(x, v + fila + j, iris)
                if brillo:
                    p.put(x, v + fila, brillo)
                if ceja:
                    p.put(x, v + fila - 1, ceja)
    return f


def ojos_frente(iris, sep=1, fila=1, ancho=1, alto=1, brillo=None, ceja=None):
    """Ojos en la cara frontal, separados `sep` píxeles del borde."""
    def f(p, caras):
        u, v, w, h = caras['frente']
        for x0 in (u + sep, u + w - sep - ancho):
            for dx in range(ancho):
                for dy in range(alto):
                    p.put(x0 + dx, v + fila + dy, iris)
            if brillo:
                p.put(x0, v + fila, brillo)
            if ceja:
                for dx in range(ancho):
                    p.put(x0 + dx, v + fila - 1, ceja)
    return f


def nariz_frente(color_n, ancho=2, fila=0, fosas=None):
    def f(p, caras):
        u, v, w, h = caras['frente']
        x0 = u + (w - ancho) // 2
        for dx in range(ancho):
            p.put(x0 + dx, v + fila, color_n)
        if fosas:
            p.put(x0, v + fila, fosas)
            p.put(x0 + ancho - 1, v + fila, fosas)
    return f


def juntar(*fs):
    def f(p, caras):
        for g in fs:
            g(p, caras)
    return f
