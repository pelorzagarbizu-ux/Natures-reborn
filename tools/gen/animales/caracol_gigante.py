"""Caracol gigante: la casa a cuestas y ninguna prisa."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='a08a6c', cl='c8b494', os='6e5c44', pie='d8c8a8', concha='8a5a30', concha_cl='c89654', concha_os='4e2e18', banda='e8cc94', ojo='141010', linea='100a0a')
TIPOS = [{}, dict(piel='5e564e', cl='8a8076', os='38322c', pie='a89e90', concha='d8c49a', concha_cl='f4e8c8', concha_os='a08a5e', banda='8a5a3a'), dict(piel='c8b0a0', cl='e4d4c8', os='94786a', pie='f0e4da', concha='c86a6a', concha_cl='f0a08a', concha_os='7a3438', banda='fbe0c0'), dict(piel='e8e4d8', cl='fbf9f2', os='bcb6a4', pie='f8f4ea', concha='6a9a8a', concha_cl='a8d4bc', concha_os='3a6458', banda='eaf4d8')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def babosa(q):
        r = mez(c['piel'], c['os'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 4) > .62)) * .5); r = mez(r, c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .74) * .7); return mez(r, c['pie'], ((q.cara != 'arriba') & (q.Y > 22.9)) * .9)

    def casa(q):          # espiral vista de lado, bandas a lo largo
        r = mez(c['concha'], c['concha_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .66) * .5)
        if q.cara in ('lado_a', 'lado_b'):
            x, y = q.z - 3.1, q.y + 3.6; d = np.hypot(x, y); g = np.arctan2(y, x) / (2 * math.pi); f = (d / 1.9 - g + 8) % 1; r = mez(r, c['banda'], ((f > .3) & (f < .55)) * .9); return mez(r, c['concha_os'], (f < .2) * .9)
        f = (q.a * .5 + .5) * 5; r = mez(r, c['banda'], ((f > 1) & (f < 1.7) | (f > 3.3) & (f < 4)) * .85); return mez(r, c['concha_os'], ((q.j % 5 == 0)) * .5)
    M, S_ = capa(babosa, .06, tipo='cuero'), capa(casa, .04, tipo='liso'); O = lambda q: (np.broadcast_to(c['ojo'], q.X.shape + (3,)).astype(float) if q.cara != 'frente' else mez(c['ojo'], hx('ffffff'), ((q.i == 0) & (q.j == 0)) * 1.0), None)
    cuerno = lambda l, s: P(l + '_eye', (s * .95, -1.4, -2), (18, 0, s * 12), cajas=[BC(0, -3, -.35, .75, 3.1, .75, M), BC(0, -3.9, -.6, 1.25, 1.25, 1.25, O)])
    pal = lambda l, s: P(l + '_palp', (s * .8, .6, -2.7), (-50, 0, s * 10), cajas=[BC(0, -1.2, -.25, .5, 1.3, .5, M)])
    cab = P('head', (0, -.4, -4.5), cajas=[BC(0, -1.6, -3, 3.4, 3.1, 4, M)], hijos=[cuerno('right', -1), cuerno('left', 1), pal('right', -1), pal('left', 1)])
    concha = P('shell', (0, -1, -.6), cajas=[BC(0, -6.75, 0, 4.75, 6.75, 6.75, S_), BC(0, -5.9, -.9, 4.1, 5.75, 8.4, S_), BC(0, -7.5, 1.1, 3.6, 1, 4.4, S_), BC(0, -5.4, .9, 6, 4.4, 4.75, S_)])
    cuerpo = P('body', (0, 22, 0), cajas=[BC(0, -1.25, -4.75, 3.9, 3.25, 7.75, M), BC(0, .5, -5.5, 4.75, 1.5, 10, M)], hijos=[cab, concha, P('tail', (0, .75, 3), cajas=[BC(0, -.9, -.2, 3.25, 2.1, 3.4, M)], hijos=[P('tail_tip', (0, .3, 3), cajas=[BC(0, -.4, -.2, 2, 1.3, 2.75, M)])])])
    return P('root', hijos=[cuerpo])
