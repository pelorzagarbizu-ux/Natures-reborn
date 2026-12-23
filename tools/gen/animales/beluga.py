"""Beluga: una perla que sonríe, con la frente de gelatina."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='f0f2f2', cl='ffffff', os='d2dadd', panza='fbfcfb', panza_os='e2e8e8', boca='e0a0a8', ojo='1a1614', linea='6a7478', raya='a4b0b4')
TIPOS = [{}, dict(lomo='a4b0ba', cl='bac4cc', os='86949e', panza='ccd4d8', panza_os='b2bcc2', linea='4a545c', raya='6e7c86'), dict(lomo='f4ecd8', cl='fcf6e6', os='dccfae', panza='fdf9ee', panza_os='ece2c8', linea='8a7c5c', raya='bcab84'), dict(lomo='dceaf4', cl='eef6fc', os='b4cee0', panza='f4fafd', panza_os='cfe2ee', linea='4a6a84', raya='88a8c0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['cl'], suave(ruido(q.X * .3, q.Y * .3, q.Z * .3, 5), .5, .75) * .7); r = mez(r, c['os'], (_h(q.i // 3, q.j // 2, 0 * q.i, 4) > .9) * .5); r = mez(r, c['os'], ((V < 12.6) & (np.abs(q.X) < 1) & (q.Z > -3)) * .7); return mez(r, mez(c['panza'], c['panza_os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .85) * .5), suave(V, 18, 19.4))
    aleta = lambda q: mez(c['lomo'], c['os'], suave(np.abs(q.a), .4, 1) * .8 + (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .8) * .3)
    M, F = capa(piel, .03, tipo='liso'), capa(aleta, .03, tipo='liso')
    sonrisa = capa(lambda q: mez(piel(q), c['raya'], ((q.cara in ('frente', 'lado_a', 'lado_b')) & (q.j == q.h - 1)) * .9 + ((q.cara in ('lado_a', 'lado_b')) & (q.j == q.h - 2) & (q.c > .4)) * .8), .03, tipo='liso')
    melon = P('melon', (0, -2.4, -3.4), cajas=[BC(0, -1.6, -2.25, 4.75, 3.6, 4, M), BC(0, -2.1, -1, 4, .9, 3, M)])
    cabeza = P('head', (0, -.25, -5.75), cajas=[BC(0, -3.25, -4.25, 7.75, 7, 5.25, ojos_l(M, t['ojo'], t['linea'], 6, 6)), BC(0, .4, -6.75, 4.75, 2.1, 3, sonrisa)], hijos=[melon, P('jaw', (0, 2.4, -2), cajas=[BC(0, -.1, -4.6, 4.25, 1.4, 4.75, boca(c['panza']))])])
    cresta = P('dorsal', (0, -4.25, 2.5), cajas=[BC(0, -.5, -3, 1, .9, 7, F)])
    return P('root', hijos=[P('body', (0, 17.5, 0), cajas=[BC(0, -4.25, -6.5, 9.75, 9.25, 8, M), BC(0, -4, 1.25, 8.75, 8.4, 6, M)], hijos=[cabeza, cresta, cola(-.25, 7, (6.5, 6.25, 5.5), (4, 4.25, 5), (5.75, 3.75, 1), M, F, 14)] + aletas(4.4, 3.25, -4.5, 4.75, 4, 1, F, 30, 18))])
