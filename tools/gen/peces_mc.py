"""Peces y cubos del inventario: cada pez se dibuja con su silueta y sus colores de verdad (tabla de peces_base)."""
import math

import numpy as np

from escultor import _h
from peces_base import PECES
from pixel import Dibujo as D, N, E

H = lambda x, y, s=0: float(_h(np.array(int(x) & 1023), np.array(int(y) & 1023), np.array(0), s))


def pez(d, i, cx, cy, ang, largo=None):
    """Pinta el pez con el morro hacia donde diga ang (grados; 0 = a la izquierda) y el centro en cx, cy."""
    n, (an, al, la), forma, dor, fla, vie, ale, pat, ext = PECES[i]
    if i == 'gamba_ciega':
        return gamba(d, cx, cy, ang)
    X, Y = D.malla(); a = math.radians(ang); X, Y = X - cx, Y - cy
    prop = al / float(la) if forma != 'plano' else 1.05 * an / la
    L = largo or (16 if forma == 'largo' else 13.2 if prop < .45 else 12 if prop < .68 else 10.6 if prop < 1.1 else 9.4); H0 = max(2.0 if forma == 'largo' else 2.5, min(5, L * prop * .47)); cola = L * (.2 if 'velo' not in ext else .34)
    U = (X * math.cos(a) + Y * math.sin(a)) + (L + cola) / 2.0; W = -X * math.sin(a) + Y * math.cos(a)      # U: del morro a la cola; W: abajo positivo
    u = U / L; morro = .55 if forma != 'plano' else .42; per = np.where(u < .42, np.clip(u / .42, 0, 1) ** morro, 1 - .80 * np.clip((u - .42) / .58, 0, 1) ** 1.5) * ((u >= 0) & (u <= 1.02)); hu, hd = H0 * per, H0 * per * .95
    if 'joroba' in ext:
        hu = hu * (1 + .35 * np.exp(-((u - .18) / .13) ** 2))
    fin = d.c(ale); pf = d.c(dor); f = d.c(fla); v = d.c(vie)
    # aletas y cola, detras
    t = (U - L * .96) / cola; abre = min(H0, 3.6) * (.35 + .75 * np.clip(t, 0, 1)) * (1.25 if 'velo' in ext else 1) * (.8 if forma == 'largo' else 1); m = (t > 0) & (t <= 1) & (np.abs(W) <= abre)
    if 'horquilla' in ext:
        m &= np.abs(W) > (t - .35) * abre * 1.2
    if 'cola_corta' in ext:
        m = (t > -.3) & (t <= .25) & (np.abs(W) <= H0 * .8)
    cc = d.c('f0c81e') if 'cola_amarilla' in ext else fin; d._pon(m, cc)
    alto = H0 * (.35 if 'dorsal_alta' not in ext else .7) + .6
    if 'aleta_continua' in ext:
        d._pon((u > .3) & (u < 1.08) & (np.abs(W) < hu + 1.0), fin)
    elif forma == 'plano' and i != 'rape':
        d._pon((u > .12) & (u < .95) & (np.abs(W) < hu + 1.1), fin)
    else:
        x0, x1 = (.2, .9) if 'dorsal_larga' in ext or i == 'pez_leon' else (.3, .72); s = np.clip((u - x0) / (x1 - x0), 0, 1); d._pon((u > x0) & (u < x1) & (W < 0) & (-W < hu + alto * (1 - s) ** .5 * np.clip(s * 6, 0, 1)), fin)
        s = np.clip((u - .58) / .28, 0, 1); d._pon((u > .58) & (u < .86) & (W > 0) & (W < hd + alto * .7 * (1 - s) ** .5 * np.clip(s * 6, 0, 1)), fin)
    if 'pinulas' in ext:
        d._pon((u > .7) & (u < .97) & (np.abs(W) < hu + .7) & ((U * E).astype(int) % 3 == 0), d.c('e8c040' if i == 'atun' else ale))
    if 'espinas' in ext:
        for k in range(7):
            p = -1.2 + k * .42; x0, y0 = L * (.25 + k * .05), 0; dx, dy = math.sin(p * .8) * .55 + .25, -math.cos(p * .8); T_ = (U - x0) * dx + (W - y0) * dy; Q = np.abs(-(U - x0) * dy + (W - y0) * dx) * 1.0; d._pon((T_ > 0) & (T_ < H0 + 3.4) & (Q < .5), pf if k % 2 else fin)
    cuerpo = (W >= -hu) & (W <= hd) & (per > 0); d._pon(cuerpo, f)
    if forma != 'plano' or i == 'rape':
        d._pon(cuerpo & (W < -hu * .3), pf); d._pon(cuerpo & (W > hd * .45), v)
    d.tope.update({pf: 2.5, f: 2.5, v: 2})
    osc = lambda c: d.c(c); px, py = (U * E).astype(int), ((W + 20) * E).astype(int)
    def pinta(m, c):
        for y, x in zip(*np.nonzero(m & cuerpo)):
            d.pin[(x, y)] = c
    R = lambda s, k: np.vectorize(lambda p, q: H(p // k, q // k, s))(px + 200, py)
    if pat in ('manchas', 'manchas_suaves', 'trucha', 'puntos', 'manchas_claras', 'tuberculos'):
        c = osc({'manchas_claras': 'c8c87a', 'trucha': '3a2e22', 'tuberculos': '4a3e2a'}.get(pat, dor if dor != fla else '3a3428')); pinta((R(3, 2) > (.72 if pat != 'manchas_suaves' else .84)) & (W < hd * .6), c)
        if pat == 'trucha':
            pinta((R(9, 2) > .8) & (np.abs(W) < H0 * .4), osc('d84a3a'))
    elif pat in ('rayas_v', 'rayas_tenues', 'ondas'):
        c = osc({'perca': '3a4414', 'pez_angel': '2a2a34'}.get(i, dor)); w = 5 if pat != 'rayas_tenues' else 6; pinta(((px + (np.abs(np.sin(W * 1.6)) * 1.6 if pat == 'ondas' else 0)).astype(int) % w < 2) & (W < hd * (.0 if pat == 'ondas' else .55)) & (u > .2), c)
    elif pat == 'payaso':
        n_ = osc('201410'); b = osc('ffffff')
        for k in (.27, .58, .9):
            pinta(np.abs(u - k) < .1, n_); pinta(np.abs(u - k) < .06, b)
    elif pat == 'leon':
        pinta(px % 4 < 2, osc('a03a1c'))
    elif pat == 'escamas':
        pinta(((px + py // 2 % 2 * 2) % 4 == 0) & (u > .25), osc(dor))
    elif pat == 'placas':
        pinta((np.abs(W) < .5) & (px % 4 < 2), osc('d8d4c0'))
    elif pat == 'koi':
        pinta((R(4, 5) > .55) & (W < hd * .4), osc('e85a1c')); pinta((R(8, 4) > .84) & (W < 0), osc('2a2226'))
    elif pat == 'cirujano':
        c = osc('141430'); pinta((W < -hu * .35) & (u > .22) & (u < .9) | ((np.abs(W) < hu * .5) & (u > .75) & (u < .9)), c)
    elif pat == 'neon':
        pinta(np.abs(W + .2) < .6, osc('2ad0f0')); pinta((W > .4) & (u > .45), osc('e8302a'))
    elif pat == 'mariposa':
        pinta(np.abs(u - .2) < .06, osc('1a1a1a')); pinta(((U + W) * E).astype(int) % 5 == 0, osc('c8b890'))
    elif pat == 'napoleon':
        pinta(((px + py) % 5 == 0) & (u > .25), osc('8ae0c0')); pinta((np.abs(u - .12) < .03), osc('e0a060'))
    elif pat == 'puntos_azules':
        pinta((R(3, 2) > .76), osc('2a6ae0'))
    elif pat in ('franja_plata', 'linea', 'puntos_linea'):
        pinta((np.abs(W + hu * .1) < .3) & (u > .25) & ((px % 4 < 2) | (pat != 'puntos_linea')), osc('f4f8fa' if pat == 'franja_plata' else '4a5866'))
    elif pat == 'dorada':
        pinta((np.abs(u - .1) < .05) & (W < 0), osc('f0c040')); pinta((np.abs(u - .3) < .05) & (W < 0), osc('3a3a44'))
    elif pat == 'hombro':
        pinta((u - .36) ** 2 * 60 + (W + H0 * .3) ** 2 < .7, osc('2a1a1e'))
    elif pat == 'franja_amarilla':
        pinta(np.abs(W) < .5, osc('f0c03a'))
    # branquia, ojo y boca
    B = (np.abs(u - .27) < .35 / L * 1.4) & (np.abs(W) < hu * .62) & cuerpo
    for y, x in zip(*np.nonzero(B)):
        d.t[y, x] -= 1
    def en(uu, ww):
        q = uu * L - (L + cola) / 2.0; return cx + q * math.cos(a) - ww * math.sin(a), cy + q * math.sin(a) + ww * math.cos(a)
    ex, ey = en(.15 if forma != 'largo' else .1, -H0 * .22 if forma != 'plano' else -H0 * .3); ex, ey = int(round(ex * E)) - 1, int(round(ey * E)) - 1
    if i != 'pez_ciego':
        g = 3 if H0 > 3.4 else 2
        for p in range(g):
            for q in range(g):
                if 0 <= ex + p < N and 0 <= ey + q < N:
                    d._fija(ex + p, ey + q, 'ffffff' if (p, q) == (0, 0) else '14121c')
    if forma == 'plano' and i != 'rape':
        x2, y2 = en(.15, H0 * .3); d._fija(int(x2 * E), int(y2 * E), '14121c'); d._fija(int(x2 * E) + 1, int(y2 * E), 'ffffff')
    bx = d.c({'pirana': '2a1414', 'pez_loro': 'f4e8d8'}.get(i, dor)); mb = cuerpo & (u < (.1 if 'bocazas' not in ext else .2)) & (np.abs(W - H0 * .16) < .3)
    for y, x in zip(*np.nonzero(mb)):
        d.pin[(x, y)] = bx; d.t[y, x] -= 1
    if 'dientes' in ext:
        for y, x in zip(*np.nonzero(cuerpo & (u < .16) & (np.abs(W - H0 * .16 - .55) < .28) & (px % 2 == 0))):
            d._fija(x, y, 'fbf6ea')
    if 'pico_loro' in ext:
        d._pon(cuerpo & (u < .08), d.c('f2e6d4'))
    if 'pico' in ext:
        d._pon((U < .3) & (U > -4.6) & (np.abs(W) < .28 + (U + 4.6) * .06), d.c('3a3a5a'))
    if 'hocico_largo' in ext:
        d._pon((U < 1.6) & (U > -1.6) & (np.abs(W - .2) < .4 + (U + 1.6) * .22), d.c(dor))
    if 'bigotes' in ext:
        for k in (0, 1):
            d._pon((np.abs(U - .8 - k * .9 - (W - H0 * .3) * .3) < .28) & (W > H0 * .25) & (W < H0 * .55 + 1.9), d.c('c8b490' if i != 'salmonete' else 'f0b090'))
    if 'senuelo' in ext:
        d._pon((np.abs(U - 1.6 + (-W - H0) * .5) < .3) & (W < -hu * .5) & (W > -H0 - 2.6), d.c('8a7a56')); x2, y2 = en(-.03, -H0 - 2.5); d.elipse(x2, y2, .9, .9, d.c('b8f0c0'))
    # aleta del costado
    s = (u - .36) / .2; largo_al = 1.0 if 'alas' not in ext else 4.2
    if forma != 'plano':
        if 'alas' in ext:
            d._pon((U > L * .3) & (U < L * .3 + 4.6) & (W > H0 * .1) & (W < H0 * .2 + (U - L * .3) * .9) & (W > (U - L * .3) * .35), d.c('c8dcf4'))
        else:
            d._pon((s > 0) & (s < 1) & (np.abs(W - H0 * .28) < H0 * (.12 + .26 * s)), fin)
    return d


def gamba(d, cx, cy, ang):
    a = math.radians(ang); P = lambda u, w: (cx + u * math.cos(a) - w * math.sin(a), cy + u * math.sin(a) + w * math.cos(a)); c = d.c('f2cfc4'); b = d.c('e0a898'); o = d.c('fae8e0')
    for q in (-1, 0):
        d.trazo([P(-5, -.6), P(-7.6, -3 + q * 1.6), P(-3, -6 + q)], .9, .8, b)
    for k in range(5):
        d.trazo([P(-2.4 + k * 1.3, 1.2), P(-3 + k * 1.3, 4)], .8, .7, b)
    d.trazo([P(3.4, .4), P(6, 2.6)], 3, 4.2, b); d.trazo([P(-5.4, -.4), P(-1, -1), P(3, -.6), P(5, 2)], 3, 2.6, c, 4.8)
    x, y = D.malla(); U = (x - cx) * math.cos(a) + (y - cy) * math.sin(a)
    return d.toca(lambda i, j, z: z == c and int((U[j, i] + 20) * 2) % 4 == 0 and U[j, i] > -2, -1, True)


def pescado(i):
    n, (an, al, la), forma, *_ = PECES[i]; return pez(D(), i, 8, 8.2 if forma != 'plano' else 8, 33 if forma != 'largo' else 42).imagen()


def cubo(i):
    """Cubo de hierro con agua y el pez asomando la cabeza."""
    n, (an, al, la), forma, *_ = PECES[i]; d = D(); pez(d, i, 8.2, 5.4, 26, 10.6 if forma != 'largo' else 12.5)
    x, y = D.malla(); d.borra(y > 9)
    borde = d.c('c4cad2'); agua = d.c('3f76e4'); metal = d.c('a4acb8'); os_ = d.c('808894'); d.tope[metal] = 3
    frente = ((x - 8) / 6.4) ** 2 + ((y - 7.2) / 2) ** 2; pz = d.z.copy(); fj = dict(d.fijo); pin = dict(d.pin); t = d.t.copy()
    d._pon(frente <= 1, borde); d._pon(((x - 8) / 5.4) ** 2 + ((y - 7.2) / 1.35) ** 2 <= 1, agua); d.liso.add(agua); d.plano.add(agua)
    m = (pz >= 0) & (y < 7.9); d.z[m] = pz[m]; d.t[m] = t[m]; d.fijo.update({k: v for k, v in fj.items() if k[1] < 7.9 * E}); d.pin = {k: v for k, v in pin.items() if k[1] < 7.9 * E}
    cuerpo = (y > 7.6) & (frente > 1) & (y < 15.4 - .0 * x) & (np.abs(x - 8) < 6.4 - (y - 7.6) * .19) & (y < 14.4 + .9 * np.sqrt(np.clip(1 - ((x - 8) / 5) ** 2, 0, 1))); d._pon(cuerpo, metal)
    d._pon(cuerpo & (np.abs(y - 13.2) < .3), os_); d.toca(lambda i, j, z: z == agua and (i + 2 * j) % 7 < 2, 1, True)
    ch = d.c('dfeaff')
    for k in ((4.6, 6.6), (11.4, 6.2)):
        d.elipse(k[0], k[1], .6, .6, ch)
    return d.imagen()


if __name__ == '__main__':
    import sys
    from pixel import hoja
    hoja([(i, pescado(i)) for i in PECES] + [('cubo ' + i, cubo(i)) for i in PECES], sys.argv[1], 4, 11)
