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
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, hx(c['vientre']), hx(c['vientre']), mechon=0.05)
        else:
            base = hx(c.get('lomo', c['flanco'])) if cara == 'arriba' else hx(c['flanco'])
            pelaje(p, r, cara, base, hx(c.get('claro', c['flanco'])), mechon=mechon, densidad=0.28)
            if vientre and zona == 'cuerpo':
                franja_vientre(p, r, cara, hx(c['vientre']), vientre)
        dibujos(p, r, cara, dib, zona)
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
    """Cabeza: pelo, ojos a los lados (o de frente), cejas y mejillas."""
    base = piel(c, dib, 'cabeza', vientre=0, mechon=0.06)

    def f(p, cara, r):
        base(p, cara, r)
        u, v, w, h = r
        ojo = hx(c.get('ojo', '0c0a08'))
        if ojos == 'lado' and cara in ('lado_a', 'lado_b'):
            x = kx(cara, u, w, max(0, w // 2 - 1))
            y = v + max(0, h // 2 - 1)
            p.put(x, y, ojo)
            if grande:
                p.put(kx(cara, u, w, max(0, w // 2)), y, ojo)
            if y > v:
                p.put(x, y - 1, oscurecer(hx(c['flanco']), 0.2))
        elif ojos == 'frente' and cara == 'frente':
            y = v + max(0, h // 2 - 1)
            for x0 in (u + 1, u + w - 2):
                p.put(x0, y, ojo)
                if grande and w >= 6:
                    p.put(x0 + (1 if x0 == u + 1 else -1), y, ojo)
            if 'cara' in c:
                for x in range(u + 1, u + w - 1):
                    p.put(x, v + h - 1, hx(c['cara']))
        if cara == 'frente' and ojos == 'lado' and 'cara' in c:
            for x in range(u, u + w):
                for y in range(v + h // 2, v + h):
                    p.put(x, y, hx(c['cara']))
    return f


def hocico_pintor(c, nariz=True):
    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, hx(c.get('hocico', c['flanco'])), hx(c.get('hocico', c['flanco'])), mechon=0.03)
        if cara == 'frente' and nariz:
            n = hx(c.get('nariz', '1a1614'))
            if w >= 3:
                p.put(u + w // 2 - 1, v, n); p.put(u + w // 2, v, n)
                if w >= 4:
                    p.put(u, v + (1 if h > 1 else 0), n); p.put(u + w - 1, v + (1 if h > 1 else 0), n)
            else:
                p.put(u + w // 2, v, n)
            for x in range(u, u + w):
                p.put(x, v + h - 1, oscurecer(hx(c.get('hocico', c['flanco'])), 0.3))
    return f


def oreja_pintor(c, interior=None, punta=None):
    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, hx(c.get('lomo', c['flanco'])), hx(c['flanco']), mechon=0.05)
        if cara == 'frente' and interior:
            for x in range(u + (1 if w > 2 else 0), u + w - (1 if w > 2 else 0)):
                for y in range(v + 1, v + h):
                    p.put(x, y, hx(interior))
        if punta:
            for x in range(u, u + w):
                p.put(x, v, hx(punta))
                if h > 3:
                    p.put(x, v + 1, hx(punta))
    return f


def pezuna(color='2a2420'):
    def f(p, cara, r):
        u, v, w, h = r
        p.liso(r, cara, hx(color))
        if cara == 'frente' and w >= 2:
            for y in range(v, v + h):
                p.put(u + w // 2, y, oscurecer(hx(color), 0.3))
    return f


def zarpa(c, unas='2a2420'):
    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, hx(c.get('pata', c['flanco'])), hx(c.get('pata', c['flanco'])), mechon=0.04)
        if cara == 'frente':
            for x in range(u, u + w, 2):
                p.put(x, v + h - 1, hx(unas))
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

    pie = pezuna(c.get('pezuna', '2a2420')) if pies == 'pezuna' else zarpa(c, c.get('unas', '2a2420'))
    pint_pata = piel(c, list(dib) + list(dib_pata), 'pata', vientre=0, mechon=0.06)

    def pata_d(n, x):
        return P(n, (x, alto, -L / 2 + g / 2 + 1), cajas=[C((-g / 2, 0, -g / 2), (g, lp - 1, g), pint_pata, clave='pd'),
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
    body = P('body', (0, yb, 0), (inclinacion, 0, 0), cajas=[C((-W / 2, -H / 2, -L / 2), (W, H, L), plum('cuerpo'))] + list(extras_cuerpo), hijos=[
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
        col = {'ala': c.get('ala', c['flanco']), 'cola': c.get('cola', c.get('ala', c['flanco'])),
               'cuello': c.get('cuello', c['flanco'])}.get(zona, c['flanco'])
        plumon(p, r, cara, hx(col), oscurecer(hx(col), 0.2), aclarar(hx(col), 0.12))
        if zona == 'cuerpo' and cara == 'abajo' or (zona == 'cuerpo' and cara == 'frente' and 'vientre' in c):
            pelaje(p, r, cara, hx(c.get('vientre', col)), hx(c.get('vientre', col)), mechon=0.05)
        if zona == 'ala' and 'punta_ala' in c and cara in ('lado_a', 'lado_b', 'abajo', 'arriba'):
            u, v, w, h = r
            for x in range(u, u + w):
                k = (x - u) if cara == 'lado_b' else (u + w - 1 - x)
                if k >= w - max(2, w // 3):
                    for y in range(v, v + h):
                        p.put(x, y, hx(c['punta_ala']))
        dibujos(p, r, cara, dib, zona)
    return f


def _cabeza_ave(c, dib, grande):
    def f(p, cara, r):
        u, v, w, h = r
        col = hx(c.get('cabeza', c.get('cuello', c['flanco'])))
        plumon(p, r, cara, col, oscurecer(col, 0.15), aclarar(col, 0.1))
        dibujos(p, r, cara, dib, 'cabeza')
        if cara in ('lado_a', 'lado_b'):
            x = kx(cara, u, w, 1 if w > 2 else 0)
            y = v + max(0, h // 2 - 1)
            p.put(x, y, hx(c.get('ojo', '0c0a08')))
            if grande:
                p.put(x, y + 1, hx(c.get('ojo', '0c0a08')))
            if 'anillo_ojo' in c:
                if y > v:
                    p.put(x, y - 1, hx(c['anillo_ojo']))
                p.put(kx(cara, u, w, (1 if w > 2 else 0) + 1), y, hx(c['anillo_ojo']))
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
    body = P('body', (0, yb, 0), cajas=[C((-W / 2, -H / 2, -L / 2), (W, H, L), _cetaceo_piel(c, dib))] + list(extras_cuerpo) +
             ([C((0, -H / 2 - aleta[1], 0), (aleta[0], aleta[1], aleta[2]), liso(c['lomo']), clave='dorsal')] if aleta[1] else []), hijos=[
        P('head', (0, 0, -L / 2), cajas=[C((-hw / 2, -hh / 2, -hl), (hw, hh, hl), _cetaceo_piel(c, dib, cabeza=True))] + list(extras_cabeza)),
        P('tail', (0, 0, L / 2), cajas=[C((-W / 2 + 1.5, -H / 2 + 1.5, 0), (W - 3, H - 3, L // 3), _cetaceo_piel(c, dib), clave='cola')], hijos=[
            P('tail_fin', (0, 0, L // 3), cajas=[C((-cola[0] / 2, -0.5, 0), cola, _aleta_caudal(c), clave='caudal')])]),
        P('right_fin', (-W / 2, H / 2 - 2, -L / 4), (0, 0, 30), cajas=[C((-aleta_pecho[0], 0, -aleta_pecho[2] / 2), aleta_pecho, liso(c['lomo']), clave='pecho')]),
        P('left_fin', (W / 2, H / 2 - 2, -L / 4), (0, 0, -30), cajas=[C((0, 0, -aleta_pecho[2] / 2), aleta_pecho, liso(c['lomo']), clave='pecho')]),
    ])
    return P('root', hijos=[body])


def _cetaceo_piel(c, dib, cabeza=False):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                t = (y - v) / max(1, h - 1)
                if cara == 'abajo':
                    col = hx(c['vientre'])
                elif cara == 'arriba':
                    col = hx(c['lomo'])
                else:
                    col = hx(c['lomo']) if t < c.get('corte', 0.55) else hx(c['vientre'])
                if p.rng.random() < 0.06:
                    col = aclarar(col, 0.05)
                p.put(x, y, col)
        dibujos(p, r, cara, dib, 'cabeza' if cabeza else 'cuerpo')
        if cabeza and cara in ('lado_a', 'lado_b'):
            p.put(kx(cara, u, w, max(1, w // 2)), v + h // 2, OJO)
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
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                col = hx(c['vientre']) if cara == 'abajo' else hx(c['flanco'])
                if cara != 'abajo' and (x + y) % 2 == 0:
                    col = oscurecer(col, 0.08)
                p.put(x, y, col)
        dibujos(p, r, cara, dib, 'cuerpo')
    return f


def _cabeza_serpiente(c):
    def f(p, cara, r):
        u, v, w, h = r
        p.liso(r, cara, hx(c.get('cabeza', c['flanco'])))
        if cara in ('lado_a', 'lado_b'):
            p.put(kx(cara, u, w, 1), v, hx(c.get('ojo', 'd8b030')))
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, hx(c['vientre']))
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
