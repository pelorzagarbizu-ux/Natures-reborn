"""Moldes de la cuarta tanda: cuadrúpedo, ave, primate, marino y serpiente.

Primero lo genérico (forma y pelaje a partir de una ficha) y luego cada animal añade sus detalles propios
(cuernos, púas, crines, picos...) con 'extras'. Los nombres de las partes son fijos para que la animación Java
sea común: root > body (tail, mane...), neck > head (jaw, ears, horns...), right/left_front_leg, right/left_hind_leg,
o right/left_leg + right/left_arm (primates y aves), right/left_wing.
"""
import math
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, franja_vientre
from pinceles2 import lunares, placas, plumon, crestas

OJO = hx('0c0a08'); BRILLO = hx('f4f0e8')


def kx(cara, u, w, k):
    """Columna k contada desde delante (cabeza) en una cara lateral."""
    return u + w - 1 - k if cara == 'lado_a' else u + k


def _px(p, x, y):
    try:
        return p.img.getpixel((x, y))
    except Exception:
        return TRANSP


def luz(p, r, cara, fuerza=1.0):
    """Sombreado suave: borde superior con brillo, base con sombra (oclusión), y nada en las caras ocultas."""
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
    """Mechones de pelo más largos y orientados hacia abajo y atrás."""
    u, v, w, h = r
    if cara in ('arriba', 'abajo'):
        return
    for x in range(u, u + w):
        for y in range(v, v + h):
            if p.rng.random() < prob:
                for k in range(p.rng.randrange(1, largo + 1)):
                    if y + k < v + h:
                        p.put(x, y + k, color)


def ojo(p, cara, u, v, w, h, k, y, c, grande=False):
    """Ojo con pupila, iris, brillo, párpado y lagrimal."""
    pup = hx('0c0a08')
    base = _px(p, kx(cara, u, w, k), y)
    iris = hx(c.get('ojo', '3a2814'))
    oscuro = sum(base[:3]) < 210
    if oscuro and sum(iris[:3]) < 200:   # pelaje oscuro: iris dorado para que se vea
        iris = hx('c09a3c')
    if oscuro:                           # y ojo grande con brillo, para que no se pierda en la cara
        grande = True
    p.put(kx(cara, u, w, k), y, pup)
    if w >= 4:
        p.put(kx(cara, u, w, k + 1), y, iris if grande or c.get('ojo') or sum(base[:3]) < 210 else oscurecer(base, 0.35))
    if y > v:
        p.put(kx(cara, u, w, k), y - 1, oscurecer(base, 0.28))   # párpado
        if w >= 4:
            p.put(kx(cara, u, w, k + 1), y - 1, oscurecer(base, 0.18))
    if y + 1 < v + h:
        p.put(kx(cara, u, w, k), y + 1, aclarar(base, 0.12))
    if grande and y + 1 < v + h:
        p.put(kx(cara, u, w, k), y + 1, pup)
        p.put(kx(cara, u, w, k + 1), y + 1, iris)
    if k > 0:
        p.put(kx(cara, u, w, k - 1), y, oscurecer(base, 0.2))      # lagrimal
    if oscuro and w >= 4:
        p.put(kx(cara, u, w, k + 1), y, hx('f6f2e8'))               # brillo


# ---------------------------------------------------------------- pinceles
def dibujos(p, r, cara, dib, zona):
    u, v, w, h = r
    for d in dib:
        tipo, color = d[0], hx(d[1])
        zonas = d[2] if len(d) > 2 else ('cuerpo',)
        if zona not in zonas:
            continue
        lado = cara in ('lado_a', 'lado_b')
        if tipo == 'manchas':
            lunares(p, r, cara, color, paso=3, prob=0.6, semilla=u * 7 + v, grande=0.3)
        elif tipo == 'motas':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    if p.rng.random() < 0.14:
                        p.put(x, y, color)
        elif tipo == 'rayas_v' and (lado or cara in ('frente', 'detras', 'arriba')):
            for x in range(u, u + w):
                if (x - u) % 3 == 1:
                    for y in range(v, v + h):
                        if p.rng.random() < 0.9:
                            p.put(x, y, color)
        elif tipo == 'rayas_h' and cara not in ('arriba', 'abajo'):
            for y in range(v, v + h):
                if (y - v) % 2 == 0:
                    for x in range(u, u + w):
                        p.put(x, y, color)
        elif tipo == 'banda_lateral' and lado:
            yb = v + int(h * 0.55)
            for x in range(u, u + w):
                p.put(x, yb, color)
                if h > 5:
                    p.put(x, yb + 1, color)
        elif tipo == 'anca' and cara in ('detras', 'lado_a', 'lado_b'):
            if cara == 'detras':
                for x in range(u + 1, u + w - 1):
                    for y in range(v + 1, v + h):
                        p.put(x, y, color)
            else:
                for k in (w - 1, w - 2):
                    for y in range(v + 1, v + h - 2):
                        p.put(kx(cara, u, w, k), y, color)
        elif tipo == 'franja_pecho' and cara in ('frente', 'lado_a', 'lado_b'):
            for x in range(u, u + w):
                k = (x - u) if cara == 'lado_b' else (u + w - 1 - x)
                if cara == 'frente' or k <= 1:
                    for y in range(v + h // 3, v + h // 3 + 2):
                        p.put(x, y, color)
        elif tipo == 'manto' and cara in ('arriba', 'lado_a', 'lado_b', 'frente', 'detras'):
            alto = h if cara == 'arriba' else max(1, int(h * 0.45))
            for x in range(u, u + w):
                for y in range(v, v + alto):
                    p.put(x, y, color if p.rng.random() > 0.12 else aclarar(color, 0.1))
        elif tipo == 'placas':
            placas(p, r, cara, color, oscurecer(color, 0.35), aclarar(color, 0.15), tam=2, semilla=u + v)
        elif tipo == 'puntas':
            for x in range(u, u + w):
                p.put(x, v, color)
                if h > 2:
                    p.put(x, v + 1, color)
        elif tipo == 'calcetin' and cara not in ('arriba', 'abajo'):
            for x in range(u, u + w):
                for y in range(v + h - max(1, h // 3), v + h):
                    p.put(x, y, color)
        elif tipo == 'lomo_oscuro' and cara in ('arriba', 'lado_a', 'lado_b'):
            for x in range(u, u + w):
                p.put(x, v, color)
                if cara == 'arriba':
                    for y in range(v, v + h):
                        if abs(x - u - w / 2) < 1.5:
                            p.put(x, y, color)


def piel(c, dib=(), zona='cuerpo', vientre=2, mechon=0.12):
    lomo, flanco = hx(c.get('lomo', c['flanco'])), hx(c['flanco'])
    claro, vien = hx(c.get('claro', c['flanco'])), hx(c['vientre'])

    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, vien, vien, mechon=0.06, densidad=0.3)
        elif cara == 'arriba':
            pelaje(p, r, cara, lomo, lomo, mechon=mechon, densidad=0.4)
            vetas(p, r, 'frente', oscurecer(lomo, 0.12), prob=0.05)
        else:
            u, v, w, h = r
            pelaje(p, r, cara, mezcla(lomo, flanco, 0.35), mezcla(flanco, claro, 0.5), mechon=mechon, densidad=0.38)
            vetas(p, r, cara, oscurecer(flanco, 0.14), prob=0.05)
            vetas(p, r, cara, aclarar(flanco, 0.10), prob=0.04, largo=2)
            if vientre and zona == 'cuerpo':
                franja_vientre(p, r, cara, vien, vientre)
                for x in range(u, u + w):   # borde difuso del vientre
                    y = v + h - vientre - 1
                    if y > v and p.rng.random() < 0.55:
                        p.put(x, y, mezcla(_px(p, x, y), vien, 0.5))
        dibujos(p, r, cara, dib, zona)
        luz(p, r, cara)
    return f


def pata_pintor(c, dib=()):
    base = piel(c, dib, 'pata', vientre=0, mechon=0.06)

    def f(p, cara, r):
        base(p, cara, r)
        u, v, w, h = r
        if cara in ('arriba', 'abajo'):
            return
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            for x in range(u, u + w):
                q = _px(p, x, y)
                if q[3]:
                    p.put(x, y, oscurecer(q, 0.12 * t))
        rod = v + int(h * 0.42)
        if h >= 6 and cara == 'frente':
            for x in range(u, u + w):
                p.put(x, rod, oscurecer(_px(p, x, rod), 0.18))     # rodilla
        if h >= 6 and cara in ('lado_a', 'lado_b'):
            p.put(kx(cara, u, w, 0), rod, oscurecer(_px(p, kx(cara, u, w, 0), rod), 0.2))
    return f


def liso(color):
    def f(p, cara, r):
        p.liso(r, cara, hx(color))
    return f


def cuerno(color, punta=None):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                cc = hx(color)
                if p.rng.random() < 0.2:
                    cc = oscurecer(cc, 0.12)
                p.put(x, y, cc)
        if punta and cara in ('lado_a', 'lado_b', 'frente', 'detras'):
            for x in range(u, u + w):
                p.put(x, v, hx(punta))
    return f


def cabeza_pintor(c, dib=(), ojos='lado', grande=False):
    """Cabeza: pelo, ojos con párpado y brillo, frente más clara y mejillas."""
    base = piel(c, dib, 'cabeza', vientre=0, mechon=0.07)

    def f(p, cara, r):
        base(p, cara, r)
        u, v, w, h = r
        if ojos == 'lado' and cara in ('lado_a', 'lado_b'):
            y = v + max(0, h // 2 - 1)
            ojo(p, cara, u, v, w, h, max(0, w // 2 - 1), y, c, grande)
            if 'cara' in c:   # mejilla clara bajo el ojo
                for k in range(max(0, w // 2 - 2), w):
                    if y + 2 < v + h:
                        p.put(kx(cara, u, w, k), y + 2, mezcla(_px(p, kx(cara, u, w, k), y + 2), hx(c['cara']), 0.6))
        elif ojos == 'frente' and cara == 'frente':
            y = v + max(0, h // 2 - 1)
            iris = hx(c.get('ojo', '3a2814'))
            for x0, d in ((u + 1, 1), (u + w - 2, -1)):
                p.put(x0, y, hx('0c0a08'))
                if w >= 6:
                    p.put(x0 + d, y, iris)
                if y > v:
                    p.put(x0, y - 1, oscurecer(_px(p, x0, y - 1), 0.25))
                if grande and y + 1 < v + h:
                    p.put(x0, y + 1, iris)
            if 'cara' in c:
                for x in range(u + 1, u + w - 1):
                    p.put(x, v + h - 1, hx(c['cara']))
        if cara == 'frente' and ojos == 'lado':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    if 'cara' in c and y >= v + h // 2:
                        p.put(x, y, mezcla(_px(p, x, y), hx(c['cara']), 0.85))
            cx = u + w // 2
            for y in range(v, v + h // 2):   # puente de la nariz más claro
                p.put(cx, y, aclarar(_px(p, cx, y), 0.08))
                if w % 2 == 0:
                    p.put(cx - 1, y, aclarar(_px(p, cx - 1, y), 0.08))
    return f


def hocico_pintor(c, nariz=True):
    col = hx(c.get('hocico', c['flanco']))
    n = hx(c.get('nariz', '1a1614'))

    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, col, aclarar(col, 0.08), mechon=0.04, densidad=0.2)
        if cara == 'frente':
            if nariz:
                if w >= 3:
                    for x in range(u + max(0, w // 2 - 2), u + min(w, w // 2 + 2)):
                        p.put(x, v, n)                         # trufa
                    if w >= 4:
                        p.put(u + w // 2 - 2 if w >= 5 else u, v + (1 if h > 1 else 0), oscurecer(n, 0.3))
                        p.put(u + w // 2 + 1 if w >= 5 else u + w - 1, v + (1 if h > 1 else 0), oscurecer(n, 0.3))
                        p.put(u + w // 2 - 1, v, aclarar(n, 0.25))   # brillo de la trufa
                else:
                    p.put(u + w // 2, v, n)
                if h >= 3:
                    for y in range(v + 1, v + h - 1):          # surco del labio
                        p.put(u + w // 2, y, oscurecer(col, 0.25))
            for x in range(u, u + w):
                p.put(x, v + h - 1, oscurecer(col, 0.32))     # boca
        elif cara in ('lado_a', 'lado_b'):
            for k in range(w):
                p.put(kx(cara, u, w, k), v + h - 1, oscurecer(col, 0.3 if k < w - 1 else 0.15))
            if h >= 2 and w >= 2:
                p.put(kx(cara, u, w, 0), v, oscurecer(n, 0.0) if nariz else col)   # aleta de la nariz
            for k in range(1, w, 2):                            # poros de los bigotes
                if h >= 3:
                    p.put(kx(cara, u, w, k), v + 1, oscurecer(col, 0.15))
        luz(p, r, cara, 0.7)
    return f


def oreja_pintor(c, interior=None, punta=None):
    lomo, flanco = hx(c.get('lomo', c['flanco'])), hx(c['flanco'])

    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, lomo, flanco, mechon=0.06)
        if cara == 'frente' and interior:
            ii = hx(interior)
            for x in range(u + (1 if w > 2 else 0), u + w - (1 if w > 2 else 0)):
                for y in range(v + 1, v + h):
                    t = (y - v) / max(1, h - 1)
                    p.put(x, y, mezcla(ii, oscurecer(ii, 0.35), t))   # más oscuro hacia dentro
            if w > 2 and h > 3:
                for y in range(v + 2, v + h):
                    if p.rng.random() < 0.4:
                        p.put(u + w // 2, y, aclarar(flanco, 0.25))     # pelillos
        if punta:
            for x in range(u, u + w):
                p.put(x, v, hx(punta))
                if h > 3:
                    p.put(x, v + 1, hx(punta))
        luz(p, r, cara, 0.6)
    return f


def pezuna(color='2a2420'):
    def f(p, cara, r):
        u, v, w, h = r
        col = hx(color)
        p.liso(r, cara, col)
        for x in range(u, u + w):
            p.put(x, v, aclarar(col, 0.18))                   # corona
        if cara == 'frente' and w >= 2:
            for y in range(v, v + h):
                p.put(u + w // 2, y, oscurecer(col, 0.45))     # pezuña partida
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, oscurecer(col, 0.25))
    return f


def zarpa(c, unas='2a2420'):
    col = hx(c.get('pata', c['flanco']))
    almo = hx(c.get('almohadilla', '2a2222'))

    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, col, col, mechon=0.04)
        if cara == 'frente':
            for x in range(u, u + w):
                if (x - u) % 2 == 1 and x < u + w - 1:
                    for y in range(v, v + h):
                        p.put(x, y, oscurecer(col, 0.3))       # dedos separados
                else:
                    p.put(x, v + h - 1, hx(unas))               # uñas
        elif cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, almo if (x + y) % 2 == 0 or w < 3 else oscurecer(almo, 0.2))
        luz(p, r, cara, 0.7)
    return f


def flecos(color, color2=None):
    """Pelo largo colgante (plano recortado)."""
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            largo = p.rng.randrange(max(1, h - 2), h + 1)
            for y in range(v, v + h):
                cc = hx(color) if p.rng.random() > 0.25 else hx(color2 or color)
                p.put(x, y, cc if y - v < largo else TRANSP)
    return f


def puas(color, punta):
    """Púas: plano de varillas con la punta clara."""
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            largo = h if (x - u) % 2 == 0 else max(1, h - 1 - p.rng.randrange(2))
            for y in range(v, v + h):
                k = v + h - 1 - y
                if k < largo:
                    p.put(x, y, hx(punta) if k >= largo - 1 else (hx(color) if (k % 2 == 0) else hx(punta)))
                else:
                    p.put(x, y, TRANSP)
    return f


# ---------------------------------------------------------------- cuadrúpedo
def cuadrupedo(c, cuerpo=(8, 8, 14), pata=(3, 10), cuello=None, cabeza=(6, 6, 6), hocico=(4, 3, 3), oreja=(2, 3, 1),
               orejas_rot=20, cola=('normal', 2, 6), dib=(), dib_cabeza=(), dib_pata=(), pies='pezuna', extras_cuerpo=(),
               extras_cabeza=(), hijos_cuerpo=(), interior_oreja=None, punta_oreja=None, ojos='lado', muslo=True, mandibula=False,
               inclinacion=0, cabeza_rot=0, ojo_grande=False):
    W, H, L = cuerpo
    g, lp = pata
    alto = 24 - lp                     # donde empiezan las patas
    yb = alto - H / 2 + 1              # centro del cuerpo
    cajas = [C((-W / 2, -H / 2, -L / 2), (W, H, L), piel(c, dib))] + list(extras_cuerpo)
    if W >= 5 and L >= 8:   # volumen: lomo redondeado, pecho y barriga
        cajas += [C((-W / 2 + 1, -H / 2 - 0.6, -L / 2 + 1.5), (W - 2, 1, L - 3), piel(c, dib), clave='lomo_b'),
                  C((-W / 2 + 0.5, -H / 2 + 1, -L / 2 - 0.6), (W - 1, max(2, H - 3), 1), piel(c, dib), clave='pecho_b'),
                  C((-W / 2 + 1, H / 2 - 0.4, -L / 2 + 2), (W - 2, 1, L - 4), piel(c, dib), clave='barriga_b')]
    hijos = list(hijos_cuerpo)
    tipo, cg, cl = cola
    if tipo != 'nada':
        pint = piel(c, dib, 'cola', vientre=0)
        if tipo == 'pompon':
            hijos.append(P('tail', (0, -H / 2 + 1, L / 2), (-40, 0, 0), cajas=[C((-cg / 2, -cg / 2, 0), (cg, cg, cl), pint, inflar=0.3)]))
        elif tipo == 'plumero':
            hijos.append(P('tail', (0, -H / 2 + 1, L / 2), (30, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, cl, 1), pint),
                                                                             C((-cg / 2, cl - 1, -cg / 2), (cg, 3, cg), flecos(c.get('cola', c['flanco'])), clave='borla')]))
        else:
            hijos.append(P('tail', (0, -H / 2 + 1.5, L / 2 - 0.5), (-25 if tipo == 'normal' else -60, 0, 0),
                           cajas=[C((-cg / 2, -cg / 2, 0), (cg, cg, cl), pint)]))
    body = P('body', (0, yb, 0), (inclinacion, 0, 0), cajas=cajas, hijos=hijos)

    hw, hh, hl = cabeza
    sw, sh, sl = hocico
    cab_cajas = [C((-hw / 2, -hh / 2, -hl), (hw, hh, hl), cabeza_pintor(c, dib_cabeza, ojos, ojo_grande))]
    if hw >= 4 and hl >= 4:   # frente abombada y mejillas
        cab_cajas += [C((-hw / 2 + 0.5, -hh / 2 - 0.5, -hl + 0.5), (hw - 1, 1, hl - 1), piel(c, dib_cabeza, 'cabeza', vientre=0), clave='frente_b'),
                      C((-hw / 2 - 0.4, 0, -hl + 1), (1, max(1, hh // 2), max(1, hl - 2)), piel(c, dib_cabeza, 'cabeza', vientre=0), clave='mejilla_b'),
                      C((hw / 2 - 0.6, 0, -hl + 1), (1, max(1, hh // 2), max(1, hl - 2)), piel(c, dib_cabeza, 'cabeza', vientre=0), clave='mejilla_b')]
    if sl:
        cab_cajas.append(C((-sw / 2, hh / 2 - sh, -hl - sl), (sw, sh, sl), hocico_pintor(c)))
    cab_cajas += list(extras_cabeza)
    cab_hijos = []
    if mandibula:
        cab_hijos.append(P('jaw', (0, hh / 2, -hl + 1), cajas=[C((-sw / 2 + 0.5, 0, -sl - 0.5), (max(1, sw - 1), 1, sl + 1), hocico_pintor(c, False))]))
    ow, oh, od = oreja
    if oh:
        cab_hijos += [P('right_ear', (-hw / 2 + 0.5, -hh / 2, -hl / 2), (0, 0, -orejas_rot), cajas=[
                          C((-ow / 2, -oh, -od / 2), (ow, oh, od), oreja_pintor(c, interior_oreja, punta_oreja), clave='oreja')]),
                      P('left_ear', (hw / 2 - 0.5, -hh / 2, -hl / 2), (0, 0, orejas_rot), cajas=[
                          C((-ow / 2, -oh, -od / 2), (ow, oh, od), oreja_pintor(c, interior_oreja, punta_oreja), clave='oreja')])]
    if cuello:
        nw, nh, nl, nang = cuello
        head = P('head', (0, -nh + 1, 0), (-nang + cabeza_rot, 0, 0), cajas=cab_cajas, hijos=cab_hijos)
        cabeza_p = P('neck', (0, yb - H / 2 + 2, -L / 2 + 1), (nang, 0, 0), cajas=[C((-nw / 2, -nh, -nl / 2 - 1), (nw, nh, nl), piel(c, dib, 'cuello', vientre=0))],
                     hijos=[head])
    else:
        cabeza_p = P('head', (0, yb - H / 2 + hh / 2, -L / 2), (cabeza_rot, 0, 0), cajas=cab_cajas, hijos=cab_hijos)
        nw_, nh_ = max(2, hw - 2), max(2, hh - 1)
        if H >= 5:   # cuello corto que une la cabeza con el cuerpo
            cajas.append(C((-nw_ / 2, -H / 2 + 0.5, -L / 2 - 1.5), (nw_, nh_, 3), piel(c, dib, 'cuello', vientre=0), clave='cuello_corto'))

    pie = pezuna(c.get('pezuna', '2a2420')) if pies == 'pezuna' else zarpa(c, c.get('unas', '2a2420'))
    pint_pata = pata_pintor(c, list(dib) + list(dib_pata))

    def pata_d(n, x):
        hombro = [C((-g / 2 - 0.3, -1.5, -g / 2 - 0.3), (g, max(2, lp // 3), g), piel(c, dib, 'cuerpo', vientre=0), inflar=0.3, clave='hombro')] if muslo and lp >= 6 else []
        return P(n, (x, alto, -L / 2 + g / 2 + 1), cajas=hombro + [C((-g / 2, 0, -g / 2), (g, lp - 1, g), pint_pata, clave='pd'),
                                                       C((-g / 2, lp - 1, -g / 2 - (0.5 if pies != 'pezuna' else 0)), (g, 1, g + (1 if pies != 'pezuna' else 0)), pie, clave='pie')])

    def pata_t(n, x):
        cj = []
        if muslo:
            cj.append(C((-g / 2 - 0.5, -1, -g / 2 - 0.5), (g + 1, max(2, lp // 2), g + 1), piel(c, dib, 'cuerpo', vientre=0), clave='muslo'))
        cj += [C((-g / 2, 0, -g / 2), (g, lp - 1, g), pint_pata, clave='pd'),
               C((-g / 2, lp - 1, -g / 2 - (0.5 if pies != 'pezuna' else 0)), (g, 1, g + (1 if pies != 'pezuna' else 0)), pie, clave='pie')]
        return P(n, (x, alto, L / 2 - g / 2 - 1), cajas=cj)
    sep = W / 2 - g / 2
    return P('root', hijos=[body, cabeza_p, pata_d('right_front_leg', -sep), pata_d('left_front_leg', sep),
                            pata_t('right_hind_leg', -sep), pata_t('left_hind_leg', sep)])


# ---------------------------------------------------------------- ave
def ave(c, cuerpo=(6, 6, 9), cuello=None, cabeza=(4, 4, 4), pico=(1, 1, 3), pico_color='d8b060', pata=(1, 6), ala=(1, 5, 8),
        cola=(4, 1, 5), extras_cabeza=(), extras_cuerpo=(), hijos_cabeza=(), dib=(), pata_color='3a3430', inclinacion=-10,
        ojo_grande=False, pico_rot=0):
    W, H, L = cuerpo
    g, lp = pata
    alto = 24 - lp
    yb = alto - H / 2 + 1
    plum = lambda zona: _pluma(c, dib, zona)
    aw, ah, al = ala
    biseles = [C((-W / 2 + 0.5, -H / 2 + 1, -L / 2 - 0.7), (W - 1, H - 2, 1), plum('cuerpo'), clave='pechuga'),
               C((-W / 2 + 0.5, -H / 2 - 0.5, -L / 2 + 1), (W - 1, 1, L - 2), plum('cuerpo'), clave='lomo_ave')] if W >= 4 and H >= 4 else []
    body = P('body', (0, yb, 0), (inclinacion, 0, 0), cajas=[C((-W / 2, -H / 2, -L / 2), (W, H, L), plum('cuerpo'))] + biseles + list(extras_cuerpo), hijos=[
        P('right_wing', (-W / 2, -H / 2 + 1, -L / 2 + 1), cajas=[C((-aw, 0, 0), (aw, ah, al), plum('ala'), clave='ala')]),
        P('left_wing', (W / 2, -H / 2 + 1, -L / 2 + 1), cajas=[C((0, 0, 0), (aw, ah, al), plum('ala'), clave='ala')]),
        P('tail', (0, -H / 2 + 1, L / 2 - 1), (-15, 0, 0), cajas=[C((-cola[0] / 2, 0, 0), (cola[0], cola[1], cola[2]), plum('cola'))]),
    ])
    hw, hh, hl = cabeza
    pw, ph, pl = pico
    cab = P('head', (0, 0, 0), cajas=[C((-hw / 2, -hh, -hl / 2), (hw, hh, hl), _cabeza_ave(c, dib, ojo_grande))] + list(extras_cabeza), hijos=[
        P('beak', (0, -hh / 2 + (0 if ph > 1 else 0.5), -hl / 2), (pico_rot, 0, 0), cajas=[C((-pw / 2, -ph / 2, -pl), (pw, ph, pl), liso(pico_color))])] + list(hijos_cabeza))
    if cuello:
        nw, nl, nang = cuello
        cab.pivote = (0, -nl + 0.5, 0)
        cab.rot = (math.radians(-nang), 0, 0)
        cabeza_p = P('neck', (0, yb - H / 2 + 1, -L / 2 + 1), (nang, 0, 0), cajas=[C((-nw / 2, -nl, -nw / 2), (nw, nl, nw), plum('cuello'))], hijos=[cab])
    else:
        cab.pivote = (0, yb - H / 2 + 1, -L / 2 + 1)
        cabeza_p = cab
    pt = liso(pata_color)

    def pierna(n, x):
        return P(n, (x, alto, 0.5), cajas=[C((-g / 2, 0, -g / 2), (g, lp - 1, g), pt, clave='pata'),
                                           C((-g / 2 - 0.5, lp - 1, -2), (g + 1, 1, 3), pt, clave='dedos')])
    return P('root', hijos=[body, cabeza_p, pierna('right_leg', -W / 4 - 0.5), pierna('left_leg', W / 4 + 0.5)])


def _pluma(c, dib, zona):
    def f(p, cara, r):
        u, v, w, h = r
        col = hx({'ala': c.get('ala', c['flanco']), 'cola': c.get('cola', c.get('ala', c['flanco'])),
                  'cuello': c.get('cuello', c['flanco'])}.get(zona, c['flanco']))
        plumon(p, r, cara, col, oscurecer(col, 0.2), aclarar(col, 0.12))
        if zona == 'cuerpo' and cara in ('abajo', 'frente') and 'vientre' in c:
            pelaje(p, r, cara, hx(c['vientre']), hx(c['vientre']), mechon=0.05)
        if zona in ('cuerpo', 'cuello') and cara != 'abajo':   # escamado de plumas
            for x in range(u, u + w):
                for y in range(v, v + h):
                    if (y - v) % 2 == 1 and (x + (y - v) // 2) % 3 == 0:
                        p.put(x, y, oscurecer(_px(p, x, y), 0.14))
        if zona == 'ala' and cara in ('lado_a', 'lado_b', 'arriba', 'abajo'):
            for x in range(u, u + w):
                kk = (x - u) if cara == 'lado_b' else (u + w - 1 - x)
                for y in range(v, v + h):
                    t = (y - v) / max(1, h - 1)
                    q = _px(p, x, y)
                    if cara in ('lado_a', 'lado_b'):
                        if t < 0.3:
                            p.put(x, y, aclarar(q, 0.1))                 # cobertoras
                        elif (y - v) % 2 == 0 and t < 0.6:
                            p.put(x, y, oscurecer(q, 0.12))
                        if kk >= w // 2 and (kk - w // 2) % 2 == 1:
                            p.put(x, y, oscurecer(q, 0.22))              # primarias separadas
                    if 'punta_ala' in c and kk >= w - max(2, w // 3):
                        p.put(x, y, hx(c['punta_ala']) if (kk + y) % 4 else aclarar(hx(c['punta_ala']), 0.12))
        if zona == 'cola':
            for x in range(u, u + w):
                if (x - u) % 2 == 1:
                    for y in range(v, v + h):
                        p.put(x, y, oscurecer(_px(p, x, y), 0.18))
        dibujos(p, r, cara, dib, zona)
        luz(p, r, cara, 0.8)
    return f


def _cabeza_ave(c, dib, grande):
    def f(p, cara, r):
        u, v, w, h = r
        col = hx(c.get('cabeza', c.get('cuello', c['flanco'])))
        plumon(p, r, cara, col, oscurecer(col, 0.15), aclarar(col, 0.1))
        dibujos(p, r, cara, dib, 'cabeza')
        if cara in ('lado_a', 'lado_b'):
            k = 1 if w > 2 else 0
            y = v + max(0, h // 2 - 1)
            if 'anillo_ojo' in c:
                for dk, dy in ((-1, 0), (1, 0), (0, -1), (0, 1)):
                    if 0 <= k + dk < w and v <= y + dy < v + h:
                        p.put(kx(cara, u, w, k + dk), y + dy, hx(c['anillo_ojo']))
            p.put(kx(cara, u, w, k), y, hx(c.get('ojo', '0c0a08')))
            if grande and y + 1 < v + h:
                p.put(kx(cara, u, w, k), y + 1, hx(c.get('ojo', '0c0a08')))
            if w >= 4 and y > v and 'anillo_ojo' not in c:
                p.put(kx(cara, u, w, k + 1), y - 1, aclarar(col, 0.25))   # ceja clara
            if w >= 3:
                p.put(kx(cara, u, w, 0), min(v + h - 1, y + 1), oscurecer(col, 0.3))   # comisura del pico
        luz(p, r, cara, 0.7)
    return f


# ---------------------------------------------------------------- primate
def primate(c, cuerpo=(8, 10, 5), cabeza=(6, 6, 5), hocico=(4, 2, 2), brazo=(3, 12), pierna=(3, 8), oreja=(1, 2, 1),
            dib=(), cola=None, extras_cabeza=(), cara_color=None, inclinacion=25, ojos_grandes=False):
    W, H, L = cuerpo
    bg, bl = brazo
    pg, pl = pierna
    alto = 24 - pl
    yb = alto - H + 1
    body = P('body', (0, alto + 0.5, 0), (inclinacion, 0, 0), cajas=[C((-W / 2, -H, -L / 2), (W, H, L), piel(c, dib, vientre=0))],
             hijos=([P('tail', (0, -1, L / 2), (40, 0, 0), cajas=[C((-cola[0] / 2, -cola[0] / 2, 0), (cola[0], cola[0], cola[1]),
                                                                    piel(c, dib, 'cola', vientre=0))])] if cola else []))
    hw, hh, hl = cabeza
    sw, sh, sl = hocico
    cc = dict(c)
    if cara_color:
        cc['cara'] = cara_color
        cc['hocico'] = cara_color
    cab = P('head', (0, alto - H * 0.85 - 0.5, -L / 2 * 0.6), cajas=[C((-hw / 2, -hh, -hl / 2), (hw, hh, hl), cabeza_pintor(cc, dib, 'frente', ojos_grandes)),
                                                                   C((-sw / 2, -sh - 0.5, -hl / 2 - sl), (sw, sh, sl), hocico_pintor(cc))] + list(extras_cabeza),
            hijos=[P('right_ear', (-hw / 2, -hh / 2 - 1, 0), cajas=[C((-oreja[0], -oreja[1] / 2, -oreja[2] / 2), oreja, oreja_pintor(cc, cara_color), clave='oreja')]),
                   P('left_ear', (hw / 2, -hh / 2 - 1, 0), cajas=[C((0, -oreja[1] / 2, -oreja[2] / 2), oreja, oreja_pintor(cc, cara_color), clave='oreja')])])
    bp = piel(c, dib, 'pata', vientre=0, mechon=0.15)
    mano = zarpa({'flanco': cara_color or c['flanco'], 'pata': cara_color or c['flanco']})

    def brazo_p(n, x):
        return P(n, (x, alto - H + 2, -L / 4), cajas=[C((-bg / 2, -1, -bg / 2), (bg, bl - 1, bg), bp, clave='brazo'),
                                                     C((-bg / 2, bl - 2, -bg / 2), (bg, 1, bg), mano, clave='mano')])

    def pierna_p(n, x):
        return P(n, (x, alto, 1), cajas=[C((-pg / 2, 0, -pg / 2), (pg, pl - 1, pg), bp, clave='pierna'),
                                          C((-pg / 2, pl - 1, -pg / 2 - 1), (pg, 1, pg + 1), mano, clave='pie')])
    return P('root', hijos=[body, cab, brazo_p('right_arm', -W / 2 - bg / 2), brazo_p('left_arm', W / 2 + bg / 2),
                            pierna_p('right_leg', -W / 4 - 0.5), pierna_p('left_leg', W / 4 + 0.5)])


# ---------------------------------------------------------------- marino (cetáceo)
def cetaceo(c, cuerpo=(10, 9, 22), cabeza=(9, 8, 7), cola=(14, 1, 6), aleta=(1, 5, 4), aleta_pecho=(6, 1, 4), extras_cabeza=(),
            extras_cuerpo=(), dib=()):
    W, H, L = cuerpo
    yb = 24 - H / 2 - 1
    hw, hh, hl = cabeza
    body = P('body', (0, yb, 0), cajas=[C((-W / 2, -H / 2, -L / 2), (W, H, L), _cetaceo_piel(c, dib)),
                                        C((-W / 2 + 1, -H / 2 - 0.6, -L / 2 + 2), (W - 2, 1, L - 4), _cetaceo_piel(c, dib), clave='lomo_c'),
                                        C((-W / 2 + 1, H / 2 - 0.4, -L / 2 + 2), (W - 2, 1, L - 6), _cetaceo_piel(c, dib), clave='quilla')] + list(extras_cuerpo) +
             ([C((0, -H / 2 - aleta[1], 0), (aleta[0], aleta[1], aleta[2]), liso(c['lomo']), clave='dorsal')] if aleta[1] else []), hijos=[
        P('head', (0, 0, -L / 2), cajas=[C((-hw / 2, -hh / 2, -hl), (hw, hh, hl), _cetaceo_piel(c, dib, cabeza=True)),
                                         C((-hw / 2 + 1, -hh / 2 + 1, -hl - 1), (hw - 2, hh - 3, 1), _cetaceo_piel(c, dib, cabeza=True), clave='melon')]
          + list(extras_cabeza)),
        P('tail', (0, 0, L / 2), cajas=[C((-W / 2 + 1.5, -H / 2 + 1.5, 0), (W - 3, H - 3, L // 3), _cetaceo_piel(c, dib), clave='cola')], hijos=[
            P('tail_fin', (0, 0, L // 3), cajas=[C((-cola[0] / 2, -0.5, 0), cola, _aleta_caudal(c), clave='caudal')])]),
        P('right_fin', (-W / 2, H / 2 - 2, -L / 4), (0, 0, 30), cajas=[C((-aleta_pecho[0], 0, -aleta_pecho[2] / 2), aleta_pecho, liso(c['lomo']), clave='pecho')]),
        P('left_fin', (W / 2, H / 2 - 2, -L / 4), (0, 0, -30), cajas=[C((0, 0, -aleta_pecho[2] / 2), aleta_pecho, liso(c['lomo']), clave='pecho')]),
    ])
    return P('root', hijos=[body])


def _cetaceo_piel(c, dib, cabeza=False):
    lomo, vien = hx(c['lomo']), hx(c['vientre'])
    corte = c.get('corte', 0.55)

    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                t = (y - v) / max(1, h - 1)
                if cara == 'abajo':
                    col = vien
                elif cara == 'arriba':
                    col = aclarar(lomo, 0.04) if (x + y) % 5 == 0 else lomo
                else:
                    d = t - corte + (0.06 if ((x * 7 + y * 3) % 5 == 0) else 0)
                    if d < -0.08:
                        col = mezcla(lomo, aclarar(lomo, 0.1), t)
                    elif d > 0.08:
                        col = vien
                    else:
                        col = mezcla(lomo, vien, 0.5)
                if p.rng.random() < 0.05:
                    col = aclarar(col, 0.06)
                p.put(x, y, col)
        dibujos(p, r, cara, dib, 'cabeza' if cabeza else 'cuerpo')
        if cabeza and cara in ('lado_a', 'lado_b'):
            y0 = v + int(h * corte)
            for k in range(0, w - 1):                     # comisura de la boca
                yy = min(v + h - 1, y0 + k // 3)
                p.put(kx(cara, u, w, k), yy, oscurecer(_px(p, kx(cara, u, w, k), yy), 0.35))
            ye = v + h // 2 - 1
            p.put(kx(cara, u, w, max(1, w // 2)), ye, OJO)
            p.put(kx(cara, u, w, max(1, w // 2) + 1), ye, oscurecer(lomo, 0.3))
        if cabeza and cara == 'arriba':
            p.put(u + w // 2, v + h - 2, oscurecer(lomo, 0.5))   # espiráculo
        if not cabeza and cara in ('lado_a', 'lado_b') and w > 6 and p.rng.random() < 0.7:   # cicatrices
            x0, y0 = u + p.rng.randrange(w - 3), v + p.rng.randrange(max(1, int(h * corte)))
            for k in range(3):
                p.put(x0 + k, y0, aclarar(lomo, 0.22))
        luz(p, r, cara, 0.6)
    return f


def _aleta_caudal(c):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                col = hx(c['lomo']) if cara != 'abajo' else hx(c.get('caudal_abajo', c['lomo']))
                medio = abs(x - u - (w - 1) / 2)
                if cara in ('arriba', 'abajo') and (y - v) > h - 2 and medio < 1.2:
                    col = TRANSP                       # muesca central
                p.put(x, y, col)
    return f


# ---------------------------------------------------------------- serpiente
def serpiente(c, grosor=3, tramos=8, largo=5, cabeza=(4, 2, 4), dib=(), capucha=None):
    pint = _escamas(c, dib)
    head_cajas = [C((-cabeza[0] / 2, -cabeza[1], -cabeza[2]), cabeza, _cabeza_serpiente(c))]
    hijos_cab = [P('tongue', (0, -0.3, -cabeza[2]), cajas=[C((-0.5, 0, -2), (1, 0, 2), liso('c02a3a'))])]
    if capucha:
        hijos_cab.append(P('hood', (0, -0.5, 0), cajas=[C((-capucha[0] / 2, -capucha[1], 0), (capucha[0], capucha[1], 0), _capucha(c))]))
    actual = P('head', (0, 0, -largo / 2), cajas=head_cajas, hijos=hijos_cab)
    # tramos de cuerpo encadenados de la cabeza a la cola, cada uno hijo del anterior
    cola = None
    for i in reversed(range(tramos)):
        g = grosor if i < tramos - 3 else max(1, grosor - (i - (tramos - 4)))
        nodo = P('seg%d' % i, (0, 0, largo if i else 0), cajas=[C((-g / 2, -g, 0), (g, g, largo), pint, clave='seg%d' % g)],
                 hijos=[cola] if cola else [])
        cola = nodo
    body = P('body', (0, 24, 0), hijos=[actual, cola])
    return P('root', hijos=[body])


def _escamas(c, dib):
    fl, vi = hx(c['flanco']), hx(c['vientre'])

    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                if cara == 'abajo':
                    col = vi if (y - v) % 2 == 0 else oscurecer(vi, 0.12)       # placas ventrales
                else:
                    rombo = (x + y) % 3 == 0 or (x - y) % 3 == 0
                    col = oscurecer(fl, 0.12) if rombo else fl
                    if cara in ('lado_a', 'lado_b') and y == v + h - 1:
                        col = mezcla(fl, vi, 0.5)
                    if cara == 'arriba' and p.rng.random() < 0.08:
                        col = aclarar(fl, 0.1)
                p.put(x, y, col)
        dibujos(p, r, cara, dib, 'cuerpo')
        luz(p, r, cara, 0.6)
    return f


def _cabeza_serpiente(c):
    def f(p, cara, r):
        u, v, w, h = r
        cab = hx(c.get('cabeza', c['flanco']))
        p.liso(r, cara, cab)
        if cara == 'arriba':   # escudos de la cabeza
            for x in range(u, u + w):
                for y in range(v, v + h):
                    if (x - u) % 2 == 0 and (y - v) % 2 == 0:
                        p.put(x, y, oscurecer(cab, 0.15))
        if cara in ('lado_a', 'lado_b'):
            p.put(kx(cara, u, w, 1), v, hx(c.get('ojo', 'd8b030')))
            if w >= 4:
                p.put(kx(cara, u, w, 2), v, hx('0c0a08'))                     # pupila
            p.put(kx(cara, u, w, 0), v, oscurecer(cab, 0.35))                 # narina
            if h >= 2:
                for k in range(w):
                    p.put(kx(cara, u, w, k), v + h - 1, mezcla(cab, hx(c['vientre']), 0.6))   # labios
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, hx(c['vientre']))
        luz(p, r, cara, 0.5)
    return f


def _capucha(c):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                borde = abs(x - u - (w - 1) / 2) > (w / 2) * (0.6 + 0.4 * (y - v) / max(1, h - 1))
                col = hx(c['flanco']) if cara == 'detras' else hx(c.get('capucha', c['vientre']))
                if cara == 'detras' and (y - v) % 3 == 0:
                    col = hx(c.get('banda', c['vientre']))
                p.put(x, y, TRANSP if borde else col)
    return f
