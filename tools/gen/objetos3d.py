"""El 3D de los objetos cuando no estan en el inventario (en la mano, en el suelo, en marcos...).
 - La mayoria: el dibujo de 32x32 con grosor de verdad: ademas de la lamina de siempre lleva relieve redondeado (mas gordo cuanto mas al centro).
 - Los que lo piden (jaula, prismaticos, escudo, cuaderno, cubos, caca de wombat, silbato): modelo propio hecho a cajas.
En el inventario se ve el icono plano, como en Minecraft."""
import importlib
import json
import math
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import numpy as np  # noqa: E402
from PIL import Image  # noqa: E402

import armaduras_hd as ah  # noqa: E402
import escultor  # noqa: E402
from armaduras_hd import BC, Q, cuero, liso_, pelo, hx, capa, mez, _h  # noqa: E402
from modelo import P, RAIZ, repartir, _rot  # noqa: E402

A = os.path.join(RAIZ, 'src/main/resources/assets/animales'); r4 = lambda v: round(float(v), 3)
MANO = {'hacha_castor', 'cana_nutria', 'cana_nutria_lanzada', 'daga_tiburon', 'arpon_morsa'}
# cuanto se redondea cada cosa: 0 = lamina
GORDO = [(('piel_', 'pluma', 'pantalon', 'bigote', 'casco_pl', 'pua', 'cana_'), 0), (('peto', 'botas', 'hacha', 'arpon', 'flecha', 'daga', 'asta', 'collar', 'escama', 'garra', 'trozo', 'quitina', 'guante', 'grillo', 'gelatina', 'nido', 'lana', 'tentaculo', 'colmillo', 'diente', 'gusano'), .75), (('casco', 'pescado', 'carne', 'tortilla'), .8)]


def gordo(n):
    if n.startswith('piel_curtida'):
        return 1
    for pre, g in GORDO:
        if n.startswith(pre):
            return g
    return 1


# ---------------------------------------------------------------- relieve del icono
def relieve(n, im):
    """Cajas de relieve por delante y por detras, por niveles de distancia al borde."""
    g = gordo(n); a = np.array(im)[..., 3] > 0; h = np.zeros((16, 16))
    if not g:
        return []
    ys, xs = np.nonzero(~np.pad(a, 1))
    for y in range(16):
        for x in range(16):
            if a[2 * y:2 * y + 2, 2 * x:2 * x + 2].all():
                h[y, x] = np.sqrt(((ys - 1 - (2 * y + .5)) ** 2 + (xs - 1 - (2 * x + .5)) ** 2).min()) / 2.0
    mx = h.max(); el = []
    for umbral, k in ((.95, .42), (1.9, .72), (2.9, .92), (4.3, 1.05)):
        if mx < umbral:
            break
        gr = .5 + g * k * min(mx, 4.6) * .72; m = h >= umbral; m = m.copy()
        while m.any():       # rectangulo mas grande que quede
            mejor = (0,)
            for y in range(16):
                for x in range(16):
                    if m[y, x]:
                        an = 16
                        for y2 in range(y, 16):
                            w = 0
                            while x + w < 16 and w < an and m[y2, x + w]:
                                w += 1
                            if not w:
                                break
                            an = w
                            if (y2 - y + 1) * an > mejor[0]:
                                mejor = ((y2 - y + 1) * an, x, y, x + an, y2 + 1)
            s, x0, y0, x1, y1 = mejor; m[y0:y1, x0:x1] = False
            if s < 2 and umbral > 1:
                continue
            f = {'north': [x1, y0, x0, y1], 'south': [x0, y0, x1, y1], 'up': [x0, y0, x1, y0 + .5], 'down': [x0, y1 - .5, x1, y1], 'west': [x0, y0, x0 + .5, y1], 'east': [x1 - .5, y0, x1, y1]}
            el.append({'from': [x0, 16 - y1, r4(8 - gr)], 'to': [x1, 16 - y0, r4(8 + gr)], 'faces': {k_: {'uv': v, 'texture': '#layer0'} for k_, v in f.items()}})
    return el


# ---------------------------------------------------------------- modelos propios
def elementos(raiz, tam, esc=1.0, centro=(0, 16, 0), a=(8, 8, 8), tex='#0', giro=(0, 0, 0)):
    """Pasa un arbol de cajas (y hacia abajo, la cara mira a -z) a elementos de modelo de objeto."""
    M = np.diag([-1.0, -1.0, 1.0]); out = []; G0 = _rot(*[math.radians(v) for v in giro])
    for p, c, R, T in escultor.reposo(raiz):
        g = c.inflar; o = np.array(c.origen, float) - g; t = np.array(c.tam, float) + 2 * g; R, T = G0 @ R, G0 @ (np.array(T) - centro)
        medio = R @ (o + t / 2.0) + T; m2 = M @ medio * esc + np.array(a, float); R2 = M @ R @ M; s = t * esc / 2.0
        ry = math.asin(max(-1, min(1, -R2[2, 0])))
        if abs(math.cos(ry)) > 1e-5:
            rx, rz = math.atan2(R2[2, 1], R2[2, 2]), math.atan2(R2[1, 0], R2[0, 0])
        else:
            rx, rz = math.atan2(-R2[1, 2], R2[1, 1]), 0.0
        caras = {}
        for cara, (u, v, w, h) in c.caras().items():
            if w <= 0 or h <= 0:
                continue
            u0, v0, u1, v1 = u * 16.0 / tam[0], v * 16.0 / tam[1], (u + w) * 16.0 / tam[0], (v + h) * 16.0 / tam[1]
            n, uv = {'frente': ('north', (u0, v0, u1, v1)), 'detras': ('south', (u0, v0, u1, v1)), 'lado_a': ('east', (u0, v0, u1, v1)), 'lado_b': ('west', (u0, v0, u1, v1)), 'arriba': ('up', (u1, v1, u0, v0)), 'abajo': ('down', (u1, v0, u0, v1))}[cara]
            caras[n] = {'uv': [r4(q) for q in uv], 'texture': tex}
        e = {'from': [r4(q) for q in m2 - s], 'to': [r4(q) for q in m2 + s]}
        if max(abs(rx), abs(ry), abs(rz)) > 1e-3:
            e['rotation'] = {'origin': [r4(q) for q in m2], 'x': r4(math.degrees(rx)), 'y': r4(math.degrees(ry)), 'z': r4(math.degrees(rz))}
        e['faces'] = caras; out.append(e)
    return out


def recorte(f, hueco):
    """Quita (transparente) lo que diga hueco(q)."""
    def g(q):
        rgb, al = f(q); al = np.ones(q.X.shape) if al is None else al; return rgb, al * ~hueco(q)
    return g


MAD, MADO = hx('9a6a3c'), hx('6a4526'); BR, HI, HIO = hx('d8a040'), hx('b8c0ca'), hx('7a828e')
madera = capa(lambda q: mez(mez(MAD, MADO, (q.j % 4 == 3) * .8), hx('b88450'), (_h(q.i // 3, q.j, 0 * q.i, 3) > .75) * .5), .04, tipo='liso')
hierro = liso_(HI); hierro_o = liso_(HIO); bronce = liso_(BR)


def jaula():
    c = [BC(0, 14.4, -5, 10, 1.6, 10, madera), BC(0, 13.9, -4.6, 9.2, .6, 9.2, liso_(hx('6e4a2a'))), BC(0, 4.4, -4.8, 9.6, .8, 9.6, recorte(hierro_o, lambda q: (q.cara in ('arriba', 'abajo')) & (np.abs(q.x) < 4) & (np.abs(q.z) < 4))), BC(0, 9, -4.7, 9.4, .6, 9.4, recorte(hierro_o, lambda q: (q.cara in ('arriba', 'abajo')) & (np.abs(q.x) < 4) & (np.abs(q.z) < 4)))]
    for k in range(5):
        v = -4.4 + k * 2.2
        c += [BC(v, 4.8, -4.7, .6, 9.4, .6, hierro), BC(v, 4.8, 4.1, .6, 9.4, .6, hierro)]
        if 0 < k < 4:
            c += [BC(-4.4, 4.8, v - .3, .6, 9.4, .6, hierro), BC(4.4, 4.8, v - .3, .6, 9.4, .6, hierro)]
    h = [Q((s * 4.4 * (z == 0), 4.5, s * 4.4 * (z == 1)), ((-.95 * -s if z else 0), 0, (.95 * -s if not z else 0)), BC(0, -5.2, -.3, .6, 5.4, .6, hierro)) for s in (-1, 1) for z in (0, 1)]
    return P('root', hijos=[P('j', cajas=c + [BC(0, 1, -1, 2, 1, 2, bronce), BC(0, -1.2, -.35, 2.6, 2.4, .7, recorte(bronce, lambda q: (np.abs(q.x) < .7) & (np.abs(q.y - 0) < .7) & np.isin(q.cara, ('frente', 'detras')))), BC(0, 8.4, -5, 1.4, 1.8, .5, bronce)])] + h)


def prismaticos():
    n = cuero(hx('3a3a44'), hx('5a5a66')); lente = capa(lambda q: mez(hx('7ac8e8'), hx('ffffff'), ((q.i + q.j) % 7 < 2) * .8), .02, tipo='liso'); g = liso_(hx('24242c')); h = []
    for s in (-1, 1):
        h.append(Q((2.9 * s, 10, 0), (0, .05 * s, 0), BC(0, -2.4, -6, 4.8, 4.8, 5, n), BC(0, -2.7, -7, 5.4, 5.4, 1.6, g), BC(0, -2, -7.15, 4, 4, .4, lente), BC(0, -1.8, -1.2, 3.6, 3.6, 5, n), BC(0, -2.1, 2.6, 4.2, 4.2, 1, bronce), BC(0, -1.6, 3.4, 3.2, 3.2, 2, g), BC(0, -1.1, 5.2, 2.2, 2.2, .4, lente)))
    return P('root', hijos=h + [P('p', cajas=[BC(0, 9, -3.6, 3, 1.6, 2, g), BC(0, 8.6, .4, 2.2, 2.4, 2.4, bronce), BC(0, 8, 1, 1.2, 4, 1.2, g)])])


def escudo():
    C1, C2, C3 = hx('6a5630'), hx('a88a50'), hx('3a2e1c'); b = capa(lambda q: mez(C1, C3, (_h(q.i // 2, q.j // 2, 0 * q.i, 4) > .7) * .4), .05, tipo='liso')
    def pl(q):
        m = np.minimum(np.minimum(q.i, q.w - 1 - q.i), np.minimum(q.j, q.h - 1 - q.j)); r = mez(C1, C2, np.clip(m / 3.0, 0, 1)); r = mez(r, C3, (m == 0) * .8); return mez(r, hx('d0b478'), (m >= 3) * .4)
    e = capa(pl, .03, tipo='liso'); hu = liso_(hx('e8dcc0')); c = [BC(0, 1, -.5, 11, 14, 1.4, b), BC(0, 2.5, -.4, 14, 11, 1.2, b), BC(0, 0, -.3, 7, 16, 1, b), BC(0, 2.4, -1.4, 11, 11.2, 1.2, liso_(C3)), BC(0, 3.4, -2, 9, 9.2, .8, liso_(C3)),
        BC(0, 5.9, -3, 4.2, 4.2, 1.8, e)]
    for x, y, w, h, z in ((0, 2.6, 4, 3, -2.4), (0, 10.4, 4, 3, -2.4), (-3.7, 4.2, 3, 3.6, -2.4), (3.7, 4.2, 3, 3.6, -2.4), (-3.7, 8.2, 3, 3.6, -2.4), (3.7, 8.2, 3, 3.6, -2.4)):
        c.append(BC(x, y, z, w, h, 1.6, e))
    for k in range(5):
        c += [BC(-4.8 + 2.4 * k, .6 if k in (1, 2, 3) else 1.4, -1, 1.8, 1.6, 1, e), BC(-4.8 + 2.4 * k, 13.8 if k in (1, 2, 3) else 13, -1, 1.8, 1.6, 1, e)]
    for k in range(4):
        c += [BC(-6.2, 3.2 + 2.5 * k, -1, 1.5, 2, 1, e), BC(6.2, 3.2 + 2.5 * k, -1, 1.5, 2, 1, e)]
    c += [BC(0, 4, .9, 2, 1.4, 2, madera), BC(0, 10.6, .9, 2, 1.4, 2, madera), BC(0, 4, 2.6, 1.8, 8, 1.4, cuero(hx('7a4a26')))]
    return P('root', hijos=[P('e', cajas=c)])


def cuaderno():
    V = hx('3c8a44'); t = cuero(V, hx('d8b050')); hoj = capa(lambda q: mez(hx('f4ecd6'), hx('cdbf9c'), (q.i % 2 == 0) * .6 if q.cara in ('lado_a', 'lado_b') else (q.j % 2 == 0) * .6), .02, tipo='liso'); d = liso_(hx('e8d090'))
    c = [BC(0, 2, -1.7, 10, 12.6, .8, t), BC(0, 2, .9, 10, 12.6, .8, t), BC(4.7, 2, -1.5, .9, 12.6, 3, t), BC(-.4, 2.5, -.9, 8.8, 11.6, 1.8, hoj), BC(-3.4, 1.8, -1.95, 1.2, 13, 3.7, recorte(cuero(hx('b8482e')), lambda q: False & (q.x > 0))), BC(1, 7, -2, 2.8, 2.2, .4, d)]
    c += [BC(x, y, -2, 1, 1.3, .4, d) for x, y in ((-1, 5.8), (.4, 4.9), (1.8, 4.9), (3.1, 5.8))] + [BC(-5.6, 3, -.4, .9, 9, .9, liso_(hx('e8a030'))), BC(-5.6, 12, -.2, .5, 1, .5, liso_(hx('2a2a30')))]
    return P('root', hijos=[P('c', cajas=c)])


def caca():
    f = capa(lambda q: mez(hx('7e5e3c'), hx('54391f'), (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .62) * .7), .08, tipo='cuero'); return P('root', hijos=[P('c', cajas=[BC(0, 4.4, -3.8, 7.6, 7.6, 7.6, f)]), Q((4.4, 9.6, 2.6), (0, .5, 0), BC(0, 0, -1.2, 2.4, 2.4, 2.4, f))])


def cubo():
    dentro = lambda q: (q.cara == 'arriba') & (np.abs(q.x) < q.tam[0] / 2.0 - .8) & (np.abs(q.c) < 1 - 1.6 / q.tam[2]); h = lambda c: capa(lambda q: mez(mez(c, c * 1.25, (np.abs(q.a) < .3) * .5 if q.cara in ('frente', 'detras') else 0 * q.x), c * .7, (q.j == q.h - 1) * .7), .02, tipo='liso')
    agua = capa(lambda q: mez(hx('3f76e4'), hx('7aa8ff'), (_h(q.i // 2, q.j, 0 * q.i, 3) > .75) * .8), .02, tipo='liso')
    c = [BC(0, 14, -3, 6, 2, 6, h(HI * .9)), BC(0, 10.6, -3.5, 7, 3.6, 7, h(HI)), BC(0, 7.4, -4, 8, 3.4, 8, recorte(h(HI), dentro)), BC(0, 6.6, -4.4, 8.8, 1, 8.8, recorte(liso_(hx('d8dee6')), dentro)), BC(0, 7.5, -3.5, 7, .1, 7, agua)]
    return P('root', hijos=[P('c', cajas=c), Q((0, 7, 0), (.9, 0, 0), BC(-4.6, -.4, -.4, .6, .8, 5.6, hierro_o), BC(4.6, -.4, -.4, .6, .8, 5.6, hierro_o), BC(0, -.4, 4.8, 9.8, .8, .7, hierro_o))])


def silbato():
    b = bronce; return P('root', hijos=[P('s', cajas=[BC(0, 5, -7, 3.2, 3.2, 8, b), BC(0, 4.6, -7.6, 3.8, 1.2, 1.4, b), BC(0, 4.8, -1.6, 2, .5, 2.4, liso_(hx('2a1e10'))), BC(0, 5, 0, 3.4, 7, 6, b), BC(0, 6, -1, 3.4, 5, 8, b), BC(0, 4, 5.4, 1, 2, 2, recorte(liso_(hx('a87828')), lambda q: (np.abs(q.b) < .5) & (np.abs(q.c) < .5)))]), Q((0, 5, 6.8), (.5, 0, 0), BC(0, 0, -.3, .6, 6, .6, liso_(hx('b8382a'))), BC(0, 5.6, -.8, 1.4, 1.4, 1.6, liso_(hx('b8382a'))))])


T0 = dict(ground=([0, 0, 0], [0, 3, 0], .5), fixed=([0, 180, 0], [0, 0, 0], .9), head=([0, 180, 0], [0, 13, 7], 1))
def pose(tp, fp, tpl=None, fpl=None, **k):
    d = dict(T0, thirdperson_righthand=tp, firstperson_righthand=fp, **k); d['thirdperson_lefthand'] = tpl or tp; d['firstperson_lefthand'] = fpl or fp
    return {n: {'rotation': r, 'translation': t, 'scale': [s] * 3} for n, (r, t, s) in d.items()}


BLOQUE = pose(([75, 45, 0], [0, 2.5, 0], .45), ([0, 45, 0], [0, 0, 0], .5))
PROPIOS = {  # modelo, escala, centro (en las medidas del arbol), postura
    'jaula': (jaula, .92, (0, 7.6, 0), pose(([20, 0, 0], [0, -1.5, 1], .62), ([0, 25, 0], [0, 1.5, 0], .6))), 'prismaticos': (prismaticos, .9, (0, 10, 0), pose(([20, 0, 0], [0, 1.5, 0], .6), ([0, 185, 0], [0, 3, 0], .62))),
    'escudo_caparazon': (escudo, 1.0, (0, 8, 0), pose(([0, 90, 0], [1.5, 1.5, 1], .95), ([0, 10, 0], [-2, 1.5, -1], .85), ([0, -90, 0], [1.5, 1.5, 1], .95), ([0, -10, 0], [2, 1.5, -1], .85))),
    'cuaderno': (cuaderno, .95, (0, 8.3, 0), pose(([0, 0, 0], [0, 3, 1], .55), ([0, -25, 0], [1.13, 3.2, 1.13], .68))), 'caca_wombat': (caca, .9, (0, 8, 0), BLOQUE), 'silbato': (silbato, .8, (0, 8, 0), pose(([75, 45, 0], [0, 2.5, 0], .5), ([0, 150, 0], [0, 3, 0], .6)))}
CUBO = pose(([10, 0, 0], [0, 0, 1], .6), ([0, 30, 0], [0, 1.5, 0], .62))


def guarda(ruta, d):
    ruta = os.path.join(A, ruta); os.makedirs(os.path.dirname(ruta), exist_ok=True); json.dump(d, open(ruta, 'w'), separators=(',', ':'))


def textura(raiz, nombre):
    tam = repartir(raiz); im = escultor.textura(raiz, tam); ruta = os.path.join(A, 'textures/item/obj/%s.png' % nombre); os.makedirs(os.path.dirname(ruta), exist_ok=True); im.save(ruta); return tam


def seleccion(n, resto):
    """En el inventario, el icono; en todo lo demas, el 3D."""
    return {'type': 'minecraft:select', 'property': 'minecraft:display_context', 'cases': [{'when': 'gui', 'model': {'type': 'minecraft:model', 'model': 'animales:item/' + n}}], 'fallback': resto}


def plano(n, im):
    """Escribe icono, modelo plano y relieve; devuelve el modelo de fuera del inventario."""
    im.save(os.path.join(A, 'textures/item/%s.png' % n)); padre = 'minecraft:item/handheld' if n in MANO else 'minecraft:item/generated'
    guarda('models/item/%s.json' % n, {'parent': padre, 'textures': {'layer0': 'animales:item/' + n}}); base = {'type': 'minecraft:model', 'model': 'animales:item/' + n}; el = relieve(n, im)
    if not el:
        return base
    guarda('models/item/relieve/%s.json' % n, {'parent': padre, 'textures': {'layer0': 'animales:item/' + n, 'particle': 'animales:item/' + n}, 'elements': el})
    return {'type': 'minecraft:composite', 'models': [base, {'type': 'minecraft:model', 'model': 'animales:item/relieve/' + n}]}


def pez_en_cubo(i):
    """Los elementos del pez (su propio modelo) metido en el agua, y su textura copiada para los objetos."""
    raiz = importlib.import_module('animales.' + i).modelo(); tam = repartir(raiz); Image.open(os.path.join(A, 'textures/entity/%s/%s.png' % (i, i))).convert('RGBA').save(os.path.join(A, 'textures/item/obj/pez_%s.png' % i))
    pts = []
    for p, c, R, T in escultor.reposo(raiz):
        for k in range(8):
            pts.append(R @ (np.array(c.origen) + np.array(c.tam) * [(k >> b) & 1 for b in range(3)]) + T)
    pts = np.array(pts); mn, mx = pts.min(0), pts.max(0); med = (mn + mx) / 2; largo = max(mx[2] - mn[2], 1.5 * (mx[1] - mn[1])); e = min(1.0, 8.6 / largo)
    return elementos(raiz, tam, e * .82, med, (8, 11.4, 8), '#1', (-24, 0, 0))


def main(iconos):
    """iconos: {nombre: imagen}. Escribe texturas, modelos y definiciones de todos."""
    import shutil
    for d in ('models/item/relieve', 'models/item/obj', 'textures/item/obj'):
        shutil.rmtree(os.path.join(A, d), ignore_errors=True)
    textura(cubo(), 'cubo')
    rc = cubo(); tc = repartir(rc); ec = elementos(rc, tc, .92, (0, 8.6, 0))
    for n, im in iconos.items():
        fuera = plano(n, im)
        if n.startswith('cubo_'):
            i = n[5:]; guarda('models/item/obj/%s.json' % n, {'textures': {'0': 'animales:item/obj/cubo', '1': 'animales:item/obj/pez_' + i, 'particle': 'animales:item/obj/cubo'}, 'elements': ec + pez_en_cubo(i), 'display': CUBO}); fuera = {'type': 'minecraft:model', 'model': 'animales:item/obj/' + n}
        elif n in PROPIOS:
            f, esc, cen, dis = PROPIOS[n]; r = f(); t = textura(r, n); guarda('models/item/obj/%s.json' % n, {'textures': {'0': 'animales:item/obj/' + n, 'particle': 'animales:item/obj/' + n}, 'elements': elementos(r, t, esc, cen), 'display': dis}); fuera = {'type': 'minecraft:model', 'model': 'animales:item/obj/' + n}
        if fuera.get('model') != 'animales:item/obj/' + n and os.path.exists(os.path.join(A, 'models/item/obj/%s.json' % n)):
            pass
        rel = os.path.join(A, 'models/item/relieve/%s.json' % n)
        if fuera.get('model', '').startswith('animales:item/obj/') and os.path.exists(rel):
            os.remove(rel)
        if n == 'cana_nutria_lanzada':
            continue
        m = seleccion(n, fuera) if fuera != {'type': 'minecraft:model', 'model': 'animales:item/' + n} else fuera
        if n == 'cana_nutria':
            m = {'type': 'minecraft:condition', 'property': 'minecraft:fishing_rod/cast', 'on_false': m, 'on_true': {'type': 'minecraft:model', 'model': 'animales:item/cana_nutria_lanzada'}}
        if n == 'escudo_caparazon':
            d = json.load(open(os.path.join(A, 'models/item/obj/%s.json' % n))); p = {'parent': 'animales:item/obj/' + n, 'display': dict(d['display'], **pose(([35, 135, 0], [-1, 2.5, -2], .95), ([0, 0, 4], [-6, 3.5, -3], .95), ([35, -135, 0], [-1, 2.5, -2], .95), ([0, 0, -4], [6, 3.5, -3], .95)))}; guarda('models/item/obj/escudo_caparazon_alzado.json', p)
            m = {'type': 'minecraft:condition', 'property': 'minecraft:using_item', 'on_false': m, 'on_true': seleccion(n, {'type': 'minecraft:model', 'model': 'animales:item/obj/escudo_caparazon_alzado'})}
        guarda('items/%s.json' % n, {'model': m})


def todos():
    """Todos los iconos del mod: objetos, pescados, cubos y huevos."""
    from datos import ANIMALES, OBJETOS
    import huevos_mc
    import iconos_mc
    import peces_mc
    out = {}
    for o in OBJETOS:
        out[o] = iconos_mc.icono(o) if o in iconos_mc.ICONOS else peces_mc.cubo(o[5:]) if o.startswith('cubo_') else peces_mc.pescado(o[8:])
    out['cana_nutria_lanzada'] = iconos_mc.icono('cana_nutria_lanzada')
    for i in ANIMALES:
        out[i + '_spawn_egg'] = huevos_mc.huevo(i)
    return out


def previa(ruta):
    """Hoja para revisar los modelos propios sin el juego."""
    import modelo
    ims = []
    for f in (jaula, prismaticos, escudo, cuaderno, cubo, silbato, caca):
        for y in (-35, 145):
            ims.append(ah.vista(f(), y, 20, 300).crop((0, 60, 300, 380)))
    S = Image.new('RGB', (300 * 7, 640))
    for k, im in enumerate(ims):
        S.paste(im, (k // 2 * 300, k % 2 * 320))
    S.save(ruta)


if __name__ == '__main__':
    if len(sys.argv) > 1:
        previa(sys.argv[1])
    else:
        I = todos(); main(I); print(len(I), 'objetos')
