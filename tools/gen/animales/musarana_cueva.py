"""Musaraña de cueva: terciopelo gris, hocico de trompetilla y mil pulsaciones por minuto."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='5e5e68', lomo='44444e', claro='7e7e88', vientre='a4a4aa', nariz='d89a9a', rosa='d8a8a0', ojo='1a1414', linea='0c0a0c')
TIPOS = [{}, dict(piel='6e5848', lomo='523e2e', claro='8e7662', vientre='b0a090'), dict(piel='3e3e3e', lomo='2a2a2a', claro='585858', vientre='6e6e6e'), dict(piel='dcd4c8', lomo='c4bcb0', claro='f0eae0', vientre='f8f4ee', ojo='a82828', linea='8a4a4a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 19, 21)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .76) * .55); return mez(r, c['vientre'], ((V > 21.75) & (q.pieza == 'body')) * .85)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -1.5, -.4)), c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .7)

    def trompa(q):
        r = mez(c['piel'], c['nariz'], suave(q.z, -3.6, -4.9)); return mez(r, c['vientre'], ((q.b > .3) & (q.z > -4)) * .6)
    pc, R, N = capa(pelaje, .13, dientes=.4), capa(rostro, .06), capa(c['rosa'], .04); T = capa(lambda q: mez(c['lomo'], c['rosa'], (q.cara == 'abajo') * .5), .08)
    cuerpo = P('body', (0, 20.75, 0), (3, 0, 0), cajas=[BC(0, -1.4, -3, 2.75, 2.9, 3, pc), BC(0, -1.75, -.25, 3.25, 3.4, 3.25, pc)], hijos=[
        P('tail', (0, 0, 2.75), (-10, 0, 0), cajas=[BC(0, -.4, -.25, .8, .8, 2.6, T)], hijos=[P('tail_tip', (0, 0, 2.25), (8, 0, 0), cajas=[BC(0, -.3, -.25, .6, .6, 2.6, T)])])])
    ore = oreja(c['piel'], c['rosa'], c['piel'], .5, -.4)
    cabeza = P('head', (0, 20.25, -2.75), (4, 0, 0), cajas=[BC(0, -1.4, -2.1, 3.1, 2.6, 2.6, capa(lambda q: mez(rostro(q), c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - 1) < .5) & (q.j >= 1) & (q.j < 3)) * 1.0) * (1 - ((q.cara == 'frente') & (np.abs(np.abs(q.x) - 1.25) < .26) & (q.j == 1))[..., None]) + 255 * ((q.cara == 'frente') & (np.abs(np.abs(q.x) - 1.25) < .26) & (q.j == 1))[..., None], .05)), BC(0, -.25, -3.6, 1.6, 1.5, 1.75, capa(trompa, .04)), BC(0, -.1, -5, .9, .9, 1.75, capa(trompa, .03, tipo='liso'))],
               hijos=orejas(1.3, -1.1, -.3, lambda l: [BC(0, -.9, -.3, 1.1, 1.1, .6, ore)], 28))
    H = lambda y, z: pie(y, 1.1, 1.6, z, .6, c['rosa'], c['rosa'] * .6, 3)
    del_ = lambda n, x: P(n, (x, 21.75, -1.9), cajas=[BC(0, -.75, -.6, 1.1, 1.4, 1.25, pc), BC(0, .5, -.4, .8, 1.25, .9, N), H(2.25, -1)])
    tras = lambda n, x: P(n, (x, 21.5, 1.75), cajas=[BC(0, -1, -.9, 1.4, 2, 1.9, pc), BC(0, .75, -.4, .9, 1.25, 1, N), H(2.5, -1.1)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1, 1.1))
