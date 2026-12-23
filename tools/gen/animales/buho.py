"""Buho: cabezon, disco de plumas en la cara, ojos de farol y orejas de quita y pon."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pardo='8a6440', cl='b08a5c', os='4a3220', pecho='d8b47e', raya='4a3220', disco='c49460', borde='3a2616', blanco='f6eede', pico='4a4650', ojo='f49a1c', ojo_cl='ffc85a', penacho='6a4a2c', remera='6a4c30', remera_os='3a2818', calzon='d8bc90', una='26201c', linea='22140a')
TIPOS = [{}, dict(pardo='766654', cl='a29078', os='3c322a', pecho='c8b89e', raya='40352c', disco='b87848', borde='241c16', pico='3a3a42', ojo='f4d020', ojo_cl='fff080', penacho='4a3e34', remera='5e5044', remera_os='352c24', calzon='c0a888'),
         dict(pardo='f2f0ec', cl='ffffff', os='b0aca6', pecho='fbfaf6', raya='c4bfb8', disco='ffffff', borde='e4e0d8', pico='3a3a40', ojo='f2c81c', ojo_cl='ffe858', penacho=None, remera='ece8e2', remera_os='a8a29a', calzon='ffffff'),
         dict(pardo='d09a58', cl='e4b878', os='8c8e94', pecho='fbf5ea', raya='c89a60', disco='fffaf2', borde='b07838', pico='e8d4bc', ojo='1c1410', ojo_cl='4a3a30', penacho=None, remera='c08a4c', remera_os='7c7468', calzon='f8f0e0', linea='6a4a38')]


def modelo():
    pen = TIPOS[SEMILLA[0] // 13].get('penacho', '6a4a2c'); tp = [dict(d, penacho='000000') if 'penacho' in d and d['penacho'] is None else d for d in TIPOS]
    t, c = paleta(BASE, tp, SEMILLA[0]); mota = (.5, .5, .85, .92)[SEMILLA[0] // 13]

    def dorso(q):
        r = mez(c['pardo'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .7); r = plumas(q, r, c['os'], c['cl'], 3, .8); return mez(r, c['blanco'], (_h(q.i // 2, q.j // 3, 0 * q.i, 9) > .88) * .7)

    def cuerpo_(q):
        V, L, S = desplegar(q); d = dorso(q); p = mez(c['pecho'], c['raya'], ((_h(q.i // 2, q.j // 3, 0 * q.i, 4) > mota) & (q.i % 2 == 0) & (q.j % 3 != 2)) * .85); p = mez(p, c['raya'], ((q.j % 4 == 3) & (_h(q.i, q.j, 0 * q.i, 5) > .55)) * .4); f = (q.cara in ('abajo', 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .3))
        return mez(d, p, f * 1.0)

    def cara(q):
        r = dorso(q)
        if q.cara != 'frente':
            return mez(r, c['borde'], ((q.cara in ('lado_a', 'lado_b')) & (q.c < -.8)) * .8)
        x = np.abs(q.x); y = q.j / 2.0; d = np.sqrt(((x - 1.7) / 1.9) ** 2 + ((y - 2.4) / 2.5) ** 2); r = mez(r, c['borde'], (d < 1.12) * .95); r = mez(r, c['disco'], (d < .92) * 1.0); r = mez(r, c['cl'], ((d < .92) & (d > .6) & (q.i % 2 == 0)) * .5)
        r = mez(r, c['blanco'], ((x < .8) & (y < 2.2)) * .9 + ((np.abs(y - .5 - .9 * (1 - np.clip(x / 2.2, 0, 1))) < .5) & (x < 2.4)) * .5); return r

    def ala(q):
        r = dorso(q); n = remeras(q, mez(c['remera'], c['remera_os'], (q.i // 2 % 3 == 0) * .8), c['remera_os'], c['cl']); return mez(r, n, ((q.b > .25) | ('tip' in q.pieza)) * 1.0)
    rabo = lambda q: mez(c['remera'], c['remera_os'], (q.j // 2 % 2 == 0) * .8)

    def oreja_(q):
        r = mez(c['penacho'], c['cl'], (q.i % 2 == 0) * .45) + 0 * q.X[..., None]; return r, None
    if pen is None:
        oreja_ = lambda q: (np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape))
    ojo_ = dibujo(["KKKK", "KWIK", "KINK", "KIIK"], dict(K=c['linea'], W=hx('ffffff'), I=c['ojo'], N=hx('0c0808')))
    ojo_g = dibujo(["KKKK", "KNWK", "KNNK", ".KK."], dict(K=c['linea'], W=hx('ffffff'), N=c['ojo']))
    base_ = capa(cara, .05)

    def rostro(q):
        img, a = base_(q)
        if q.cara == 'frente':
            img = img.copy(); d = ojo_ if SEMILLA[0] // 13 != 3 else ojo_g; m = q.w // 2; pega(img, d, m - 1 - 4, 3); pega(img, d, m + 1, 3, espejo=True)
        return img, a
    M, A = capa(cuerpo_, .06), capa(ala, .04, tipo='liso')
    cuerpo = P('body', (0, 17, .25), (-62, 0, 0), cajas=[BC(0, -2.75, -4, 6, 5.5, 3.5, M), BC(0, -3, -1, 6.75, 6, 5, M), BC(0, -2.4, 3.5, 5, 4.75, 1.75, M)], hijos=[P('tail', (0, -2, 4.5), (28, 0, 0), cajas=[BC(0, -.5, -.5, 4, 1, 4, capa(rabo, .04, tipo='liso'))])] + alas(3.4, -2.9, -3.25, 9, 5.25, A, cuerda=.82, grueso=1, punta=1.1))
    pn = lambda n, s: P(n, (s * 2.6, -4.6, -1.2), (-14, 0, s * 16), cajas=[BC(0, -1.6, -.5, 1.5, 2, 1, oreja_), BC(s * .15, -2.75, -.35, .9, 1.4, .75, oreja_)])
    cabeza = P('head', (0, 13.1, -.4), cajas=[BC(0, -5, -2.9, 7.25, 5.5, 5.25, rostro), BC(0, -5.5, -2, 6, .75, 4, capa(dorso, .06)), BC(0, -2.25, -3.6, 1, 1.6, 1, capa(c['pico'], .03, tipo='liso')), BC(0, -.2, -2.4, 6, 1.2, 4.4, capa(cuerpo_, .06))],
               hijos=[pn('right_ear', -1), pn('left_ear', 1), P('lids', (0, -3, -2.5), cajas=[BC(s * 1.55, -.5, 0, 2.1, 2, .5, capa(lambda q: mez(mez(c['disco'], c['pardo'], .5), c['linea'], (q.j == q.h - 1) * .9), .04)) for s in (-1, 1)]), P('jaw', (0, -.9, -2.8), cajas=[BC(0, -.1, -.6, .75, .6, .75, boca(c['pico'] * .8))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.7, 20.25, .1, (2.5, 2, 2.75), (1.75, 1.75), (2.5, 3.25, .75), capa(lambda q: plumas(q, c['calzon'], c['raya'], c['blanco'], 2, .3), .1), lambda q: mez(c['calzon'], c['raya'], (_h(q.i, q.j, 0 * q.i, 3) > .8) * .4), c['una']))
