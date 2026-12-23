"""Lechuza: un fantasma con cara de corazón."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(oro='d8a458', cl='ecc484', os='8a8a92', perla='f8f4ec', pecho='fbf6ec', mota='a88858', disco='fffaf2', borde='b0743a', pico='ecd8c0', pata='e8dcc8', una='4a3c30', remera='c08c4a', remera_os='806a50', linea='241812')
TIPOS = [{}, dict(oro='b06a34', cl='d08c50', os='6a5a54', pecho='e0a468', mota='6a3c1c', disco='f4dcc0', borde='7a4018', remera='9a5a2c', remera_os='5a3a24'), dict(oro='6a6468', cl='8c868a', os='3c383c', perla='e0dce0', pecho='b4aeb0', mota='4a4448', disco='dcd6d4', borde='3c3438', remera='585256', remera_os='34302f', pico='b8a89c'), dict(oro='f0e8dc', cl='fbf7f0', os='d0c8bc', pecho='ffffff', mota='dcd0c0', disco='ffffff', borde='d8bc98', remera='e8dfd0', remera_os='c8bca8', pata='f2e6d6', linea='5a4638')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def dorso(q):
        r = mez(c['oro'], c['os'], suave(ruido(q.X * .7, q.Y * .7, q.Z * .7, 4), .5, .7) * .7); r = mez(r, c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .7) * .5); return mez(r, c['perla'], ((_h(q.i // 2, q.j // 3, 0 * q.i, 9) > .84) & (q.j % 3 == 1)) * .9)

    def cuerpo_(q):
        p = mez(c['pecho'], c['mota'], (_h(q.i, q.j // 1, 0 * q.i, 4) > .92) * .9); f = (q.cara in ('abajo', 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .15)); return mez(dorso(q), p, f * 1.0)

    def cara(q):          # el corazon: dos lobulos que se juntan abajo, con el filo dorado
        r = dorso(q)
        if q.cara != 'frente':
            return mez(r, c['borde'], ((q.cara in ('lado_a', 'lado_b')) & (q.c < -.86)) * .8)
        x = np.abs(q.x); y = q.j / 2.0; d = np.where(y < 2.3, np.hypot((x - 1.55) / 1.75, (y - 2.3) / 2.0), np.hypot(np.maximum(x - 1.55 * np.clip(1 - (y - 2.3) / 3.0, 0, 1), 0) / 1.75, np.maximum(y - 3.1, 0) / 2.2)); d = np.where((x < .35) & (y < 1.1), 1.3, d); r = mez(r, c['borde'], (d < 1.22) * 1.0); r = mez(r, c['disco'], (d < .98) * 1.0); return mez(r, c['borde'], ((x < .5) & (y > 1.1) & (y < 2.6)) * .35)
    ala = lambda q: mez(dorso(q), remeras(q, mez(c['remera'], c['remera_os'], (q.i // 2 % 4 == 0) * .8), c['remera_os'], c['cl']), ((q.b > .3) | ('tip' in q.pieza)) * 1.0); rabo = lambda q: mez(c['remera'], c['remera_os'], (q.j // 2 % 3 == 0) * .7)
    ojo_ = dibujo(["KKK", "KWK", "KKK"], dict(K=hx('100a0a'), W=hx('ffffff'))); base_ = capa(cara, .05)

    def rostro(q):
        img, a = base_(q)
        if q.cara == 'frente':
            img = img.copy(); m = q.w // 2; pega(img, ojo_, m - 1 - 3, 4); pega(img, ojo_, m + 1, 4, espejo=True)
        return img, a
    M, A = capa(cuerpo_, .06), capa(ala, .04, tipo='liso')
    cuerpo = P('body', (0, 16.25, .25), (-66, 0, 0), cajas=[BC(0, -2.4, -4, 5.1, 4.75, 3.5, M), BC(0, -2.6, -1, 5.6, 5.25, 4.75, M), BC(0, -2, 3.25, 4, 4, 1.75, M)], hijos=[P('tail', (0, -1.75, 4.25), (32, 0, 0), cajas=[BC(0, -.45, -.5, 3.25, .9, 3.5, capa(rabo, .04, tipo='liso'))])] + alas(2.8, -2.5, -3.25, 9.75, 4.6, A, cuerda=.84, grueso=.9, punta=1.15))
    cabeza = P('head', (0, 12.4, -.4), cajas=[BC(0, -5.25, -2.6, 6.75, 5.75, 4.75, rostro), BC(0, -5.8, -1.8, 5.25, .8, 3.5, capa(dorso, .06)), BC(0, -2.4, -3.15, .8, 1.5, .8, capa(c['pico'], .03, tipo='liso')), BC(0, .1, -2.1, 5, 1, 3.9, capa(cuerpo_, .06))], hijos=[P('lids', (0, -2.6, -2.2), cajas=[BC(s * 1.25, -.6, 0, 1.6, 1.6, .4, capa(lambda q: mez(c['disco'], c['linea'], (q.j == q.h - 1) * .8), .03)) for s in (-1, 1)]), P('jaw', (0, -1.1, -2.5), cajas=[BC(0, -.1, -.5, .6, .5, .6, boca(c['pico'] * .8))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.4, 19, .1, (2, 2, 2.25), (1.2, 1.2), (2.1, 2.9, .7), capa(lambda q: plumas(q, c['pata'], c['mota'], c['perla'], 2, .3), .08), c['pata'], c['una']))
