"""Gamba ciega de cueva: de cristal, sin ojos y con unas antenas que no se acaban."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(carne='f8d0c4', cl='fff0ea', os='dc9a8c', vena='d0705c', organo='ec9048', pata='fbe0d8', pinza='f0947c', antena='f4a48c', abanico='f4b4a4', cicatriz='e8b4a8')
TIPOS = [{}]


def modelo():
    t, c = paleta(BASE, TIPOS, 0)

    def coraza(q):
        r = mez(c['carne'], c['cl'], (_h(q.i, q.j, 0 * q.i, 5) > .6) * .7) + 0 * q.X[..., None]; r = mez(r, c['organo'], ((q.pieza == 'body') & (q.cara != 'abajo') & (np.abs(q.Z + 1.2) < 1) & (q.b < .4)) * .6); r = mez(r, c['vena'], ((q.cara == 'arriba') & (np.abs(q.x) < .3)) * .8); return mez(r, c['os'], ((q.cara in ('lado_a', 'lado_b')) & (q.j == q.h - 1)) * .7 + ((q.cara in ('lado_a', 'lado_b')) & (q.i == q.w - 1)) * .5)
    M = capa(coraza, .02, tipo='liso'); A = capa(lambda q: mez(c['antena'], c['cl'], (np.floor(q.z * 2) % 3 == 0) * .7), .02, tipo='liso'); Z = capa(lambda q: mez(c['pata'], c['os'], (q.j % 3 == 0) * .5), .02, tipo='liso'); N = capa(c['pinza'], .04, tipo='liso'); U = capa(lambda q: mez(c['abanico'], c['cl'], (q.i % 2 == 0) * .5), .02, tipo='liso')
    ant = lambda n, x, l, rx, ry: P(n, (x, -1, -3.8), (rx, ry, 0), cajas=[BC(0, -.25, -l, .5, .5, l, A)], hijos=[P(n + '_tip', (0, 0, -l + .1), (16, ry * .8, 0), cajas=[BC(0, -.25, -l * .8, .5, .5, l * .8, A)])])
    pinza = lambda n, s: P(n, (s * 1.1, .9, -3.2), (18, -s * 14, 0), cajas=[BC(0, -.35, -2.75, .7, .7, 3, Z), BC(0, -.55, -4.75, 1.1, 1.1, 2.25, N)])
    patas = [P('leg%d%s' % (k, l), (s * 1.1, 1.1, -2 + 1.1 * k), (10 * k - 8, 0, -s * 16), cajas=[BC(0, 0, -.25, .5, 2.4, .5, Z)]) for k in range(3) for l, s in (('r', -1), ('l', 1))]
    aletas_ = [P('pleo%d%s' % (k, l), (s * .8, 1.1 + .35 * k, 1.2 + 1.5 * k), (24, 0, -s * 14), cajas=[BC(0, 0, -.25, .75, 1.6, .5, U)]) for k in range(3) for l, s in (('r', -1), ('l', 1))]
    cola = P('tail_fin', (0, 1.4, 5.4), (26, 0, 0), cajas=[BC(0, -.75, -.5, 1.5, 1.4, 2, M), BC(0, -.3, 1.25, 1.1, .6, 2, U)], hijos=[P(n, (s * .5, 0, 1), (0, s * 32, 0), cajas=[BC(s * .4, -.3, 0, 1.25, .55, 2.5, U)]) for n, s in (('uro_r', -1), ('uro_l', 1))])
    return P('root', hijos=[P('body', (0, 20.5, 0), cajas=[BC(0, -1.75, -4, 2.75, 3, 4.5, M), BC(0, -2.1, -5.75, .6, .75, 3, N), BC(0, -1.5, .25, 2.4, 2.75, 2, M), BC(0, -1.1, 2, 2.1, 2.5, 2, M), BC(0, -.5, 3.75, 1.9, 2.25, 2, M)], hijos=[cola, ant('ant_r', -.7, 5.5, -10, 16), ant('ant_l', .7, 5.5, -10, -16), ant('antb_r', -.4, 2.5, -30, 10), ant('antb_l', .4, 2.5, -30, -10), pinza('claw_r', -1), pinza('claw_l', 1)] + patas + aletas_)])
