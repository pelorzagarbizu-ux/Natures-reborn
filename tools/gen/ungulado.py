"""Piezas comunes de los ungulados pintados "en el espacio" (ñu, yak, okapi, ciervo, reno)."""
from comun import hx, mezcla, oscurecer, aclarar, TRANSP
from esqueleto import tope


def ruido(x, y, z, t=2.0):
    n = (int((x + 40) // t) * 73856093) ^ (int((y + 40) // t) * 19349663) ^ (int((z + 40) // t) * 83492791)
    return ((n >> 3) % 1000) / 1000.0


def grano(col, x, y, z, oscuro=0.12, claro=0.08, t=1.6):
    r = ruido(x, y, z, t)
    if r < 0.2:
        col = oscurecer(col, oscuro)
    elif r > 0.83:
        col = aclarar(col, claro)
    return col


def capa(lomo, flanco, vientre, y_lomo, y_vientre):
    """Degradado lomo - flanco - vientre por altura, con grano de pelo."""
    def f(q):
        x, y, z = q
        col = mezcla(lomo, flanco, tope((y - y_lomo) / 4.0))
        col = mezcla(col, vientre, tope((y - y_vientre) / 2.5))
        return grano(col, x, y, z)
    return f


def fleco(c1, c2, largo=0.0):
    """Pelo largo colgante: mechones claros y oscuros, con el borde de abajo recortado."""
    def f(q, lp, cara):
        k = int((q[0] * 1.7 + q[2] * 1.3 + 90))
        col = c1 if k % 3 else c2
        return oscurecer(col, 0.12) if ruido(q[0], q[1], q[2], 1.0) < 0.2 else col
    return f


def recortar(caja, minimo=2):
    """Deja en punta el borde de abajo de una caja de flecos."""
    def detalle(p, caras):
        for cara in ('frente', 'detras', 'lado_a', 'lado_b'):
            u, v, w, h = caras[cara]
            for i in range(w):
                corte = p.rng.randrange(0, minimo + 1) if i % 2 else 0
                for j in range(h - corte, h):
                    p.put(u + i, v + j, TRANSP)
        u, v, w, h = caras['abajo']
        for i in range(w):
            for j in range(h):
                p.put(u + i, v + j, TRANSP)
    caja.detalle = detalle


def ojo(caja, ceja, cerco, iris):
    """Ojo en los lados de la cabeza: ceja, cerco claro, iris y brillo (la cabeza mide 5 o más de largo y alto)."""
    def f(p, caras):
        for cara in ('lado_a', 'lado_b'):
            u, v, w, h = caras[cara]
            col = (lambda k, u=u, w=w, c=cara: u + w - 1 - k if c == 'lado_a' else u + k)
            for k in (1, 2, 3):
                p.put(col(k), v, hx(ceja))
                p.put(col(k), v + 3, hx(cerco))
            p.put(col(1), v + 1, hx('ffffff'))
            p.put(col(2), v + 1, hx(iris))
            p.put(col(1), v + 2, hx('120b08'))
            p.put(col(2), v + 2, oscurecer(hx(iris), 0.4))
            p.put(col(3), v + 1, hx(cerco))
            p.put(col(3), v + 2, hx(cerco))
    caja.detalle = f


def patas(e, dx, zf, zh, largo, g, color, casco):
    """Cuatro patas articuladas: muslo grueso, caña fina y pezuña. El pivote queda a 'largo' del suelo."""
    y = 24 - largo
    alto = largo // 2 + 1
    hechas = []
    for nombre, x, z, atras in (('right_front_leg', -dx, zf, False), ('left_front_leg', dx, zf, False),
                                ('right_hind_leg', -dx, zh, True), ('left_hind_leg', dx, zh, True)):
        gz = g + (2 if atras else 1)
        hechas.append(e.parte(nombre, (x, y, z), (0, 0, 0), [
            ((-(g + 1) / 2, -2, -gz / 2), (g + 1, alto + 1, gz), color, 'muslo_t' if atras else 'muslo_d', {'inflar': 0.05}),
            ((-g / 2, alto - 1, -g / 2 + (0.4 if atras else 0)), (g, largo - alto - 1 + 1, g), color, 'cana_t' if atras else 'cana_d', {'inflar': 0.0}),
            ((-(g + 0.6) / 2, largo - 2, -g / 2 - 0.6), (g + 1, 2, g + 1), casco, 'casco', {'inflar': 0.0}),
        ]))
    return hechas


def casco(q, lp, cara):
    if cara == 'frente' and abs(lp[0]) < 0.6:
        return hx('050403')
    return hx('2a231e') if q[1] < 23.0 else hx('100d0a')


def plano(color):
    return lambda q, lp, cara: hx(color)
