"""Estrella de mar: cinco brazos, y si pierde uno, ya le saldrá otro."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='f07830', cl='ffa860', os='c04c18', bulto='ffd8a0', filo='f8c078', centro='e86020')
TIPOS = [{}, dict(piel='8a4ab0', cl='b478d8', os='5c2a80', bulto='e8c8f8', filo='c89ae4', centro='7a3aa0'), dict(piel='f0dcb0', cl='fff2d4', os='c8ac78', bulto='4a2c1c', filo='f8ecd0', centro='e4cc98'), dict(piel='2a7ae0', cl='64a8f8', os='184c9c', bulto='a8d8ff', filo='7ab8f8', centro='2268c8')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):          # granulosa, con el borde mas claro
        r = mez(c['piel'], c['cl'], (_h(q.i, q.j, 0 * q.i, 6) > .66) * .7); r = mez(r, c['os'], (_h(q.i, q.j, 0 * q.i, 9) > .84) * .7); r = mez(r, c['bulto'], ((q.cara == 'arriba') & (q.i % 3 == 1) & (q.j % 3 == 1) & (_h(q.i // 3, q.j // 3, 0 * q.i, 3) > .35)) * .85); r = mez(r, c['filo'], ((q.cara not in ('arriba', 'abajo')) & (q.b > .2)) * .7); return mez(r, c['filo'], (q.cara == 'abajo') * .7)
    M, U = capa(piel, .04, tipo='cuero'), capa(lambda q: mez(c['bulto'], c['centro'], (q.b > .2) * .5), .03, tipo='liso'); rayos = []
    for k in range(5):
        a = math.radians(72 * k); x, z = math.sin(a), -math.cos(a)
        fin = P('rayb%d' % k, (0, .15, -2.75), (0, 0, 0), cajas=[BC(0, -.5, -2.25, 1.1, 1.0, 2.5, M)])
        med = P('raya%d' % k, (0, .15, -3.1), (0, 0, 0), cajas=[BC(0, -.75, -3, 2, 1.4, 3.3, M), BC(0, -1.3, -1.6, .75, .75, .75, U)], hijos=[fin])
        rayos.append(P('ray%d' % k, (1.5 * x, .1, 1.5 * z), (0, -72 * k, 0), cajas=[BC(0, -1.1, -3.4, 3, 2, 4, M), BC(-.6, -1.75, -1.4, .75, .9, .75, U), BC(.5, -1.7, -2.75, .75, .9, .75, U)], hijos=[med]))
    cuerpo = P('body', (0, 22.75, 0), cajas=[BC(0, -1.4, -1.75, 3.5, 2.5, 3.5, M)], hijos=[P('head', (0, 0, 0), cajas=[BC(0, -2, -.75, 1.5, 1, 1.5, U)])] + rayos)
    return P('root', hijos=[cuerpo])
