"""Tarántula: un peluche con ocho rodillas naranjas y malas pulgas."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='3a2a26', cl='5e463e', os='221614', pelo='8a6a5a', rodilla='e8782a', rod_cl='ffb060', cara='4a3630', borde='c89a78', queli='5a3428', colmillo='120a0a', panza_p='c8603a', ojo='0a0606', linea='100808', yema='e89a8a')
TIPOS = [{}, dict(base='2a3a5e', cl='4a68a0', os='16203a', pelo='7aa8e8', rodilla='f0b83a', rod_cl='ffe08a', cara='3a4a70', borde='8ab4e8', queli='2a3458', panza_p='6a4a9a', yema='c8d8f8'), dict(base='c89a62', cl='e8c48c', os='94683a', pelo='f8e0b4', rodilla='6a4226', rod_cl='8e623e', cara='d8ae78', borde='f8e4c0', queli='8a5a34', panza_p='a8703e', yema='f0c8b0'), dict(base='ece4e0', cl='ffffff', os='c8bab4', pelo='ffffff', rodilla='f4a8b0', rod_cl='ffd4d8', cara='f4ece8', borde='ffffff', queli='d0a8a0', colmillo='7a4a48', panza_p='f8c8c0', ojo='8a1a2a', linea='6a4a4a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def peluda(q):
        r = mez(c['base'], c['cl'], (_h(q.i, q.j // 3, 0 * q.i, 5) > .62) * .7) + 0 * q.X[..., None]; r = mez(r, c['os'], (_h(q.i, q.j // 3, 0 * q.i, 8) > .8) * .6); return mez(r, c['pelo'], (_h(q.i, q.j // 2, 0 * q.i, 13) > .9) * .8)
    abdo = lambda q: mez(peluda(q), c['panza_p'], ((_h(q.i, q.j // 3, 0 * q.i, 21) > .8) & (q.cara != 'abajo')) * .8)

    def escudo(q):        # el escudo de la cabeza, con el borde claro y los surcos en estrella
        r = mez(c['cara'], c['base'], (_h(q.i, q.j, 0 * q.i, 6) > .7) * .5) + 0 * q.X[..., None]; a = q.cara == 'arriba'; r = mez(r, c['os'], (a & (np.hypot(q.a, q.c) < .22)) * .9); g = np.arctan2(q.c, q.a); r = mez(r, c['os'], (a & (np.abs(((g + 9) * .96) % 1 - .5) < .09) & (np.hypot(q.a, q.c) < .8)) * .5)
        return mez(r, c['borde'], ((a & (np.maximum(np.abs(q.a), np.abs(q.c)) > .86)) | (~np.array(a) & (q.j == 0))) * .8)

    def zanca(q):         # rodilla de color y punta clarita
        x = np.abs(q.x); r = peluda(q); tib = 'tib' in q.pieza; r = mez(r, c['rodilla'], ((x < 1.5) if tib else (x > 3.4)) * .95); return mez(r, c['rod_cl'], (((x < 1.5) if tib else (x > 3.4)) & (_h(q.i, q.j, 0 * q.i, 4) > .6)) * .8)
    M, C_, Z = capa(abdo, .3, dientes=.9), capa(escudo, .06), capa(zanca, .16, dientes=.6); K_ = capa(lambda q: mez(c['queli'], c['pelo'], (_h(q.i, q.j // 2, 0 * q.i, 5) > .75) * .7), .12, dientes=.4); D = capa(c['colmillo'], .02, tipo='liso')
    que = lambda l, s: P(l + '_fang', (s * 1, 1.0, -2.5), (10, 0, 0), cajas=[BC(0, -1, -1.6, 1.75, 2.4, 2.1, K_), BC(0, 1.2, -1.4, .7, 1.4, .7, D)])

    def palpo(l, s):
        return P(l + '_palp', (s * 2.1, .4, -2), (-18, -s * 22, 0), cajas=[BC(0, -.6, -3, 1.2, 1.2, 3.25, K_)], hijos=[P(l + '_palp_tip', (0, 0, -2.8), (58, 0, 0), cajas=[BC(0, -.55, -2.4, 1.1, 1.1, 2.75, K_)])])
    cab = P('head', (0, -.1, -1.9), cajas=[BC(0, -1.7, -2.75, 4.5, 2.75, 3, con_ojos(C_, 'cuenta', t['ojo'], t['linea'], 0, 1))], hijos=[que('right', -1), que('left', 1), palpo('right', -1), palpo('left', 1)])
    abd = P('tail', (0, -.6, 2.4), (10, 0, 0), cajas=[BC(0, -3, 0, 6.5, 5.5, 6, M), BC(0, -2.3, 5.5, 5, 4.25, 1.75, M), BC(0, -3.7, 1, 4.75, 1, 4.25, M)], hijos=[P('spinners', (0, .9, 7), cajas=[BC(-.7, -.3, 0, .7, .7, 1.25, K_), BC(.7, -.3, 0, .7, .7, 1.25, K_)])])
    y0 = 18.9
    cuerpo = P('body', (0, y0, 0), cajas=[BC(0, -1.9, -2.5, 5.5, 3.5, 5.25, C_)], hijos=[cab, abd] + patas_art(4, 2.3, .3, -1.7, 1.2, [-50, -16, 18, 50], [4.75, 4.5, 4.5, 5], 44, 68, (1.5, 1.2), Z, None, y0))
    return P('root', hijos=[cuerpo])
