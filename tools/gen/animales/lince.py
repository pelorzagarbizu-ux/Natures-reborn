"""Lince: patilargo, barbas blancas y negras, pinceles en las orejas y cola corta."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c08a4e', lomo='a06c36', claro='d8aa70', crema='f8f0de', mancha='2a1c12', nariz='a8685c', ojo='d0a83c', linea='1c120c', garra='8a7450')
TIPOS = [{}, dict(piel='b0a088', lomo='8e7e64', claro='c8bba4', crema='f6f2e8', mancha='4a4034', ojo='c8b84a'), dict(piel='c47a42', lomo='a25c2c', claro='dc9c62', crema='faecd8'),
         dict(piel='a2a098', lomo='82807a', claro='bebcb4', crema='f2f0ea', mancha='4e4c48', ojo='d0c050')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 5, 8)); r = mez(r, c['claro'], suave(V, 10, 12) * .7); r = mez(r, c['crema'], ((V > 13) & (q.pieza == 'body')) * 1.0)
        d, _, z = celdas(S * 5 + .5, V / 2.1, L / 2.1, 8, .55)
        return mez(r, c['mancha'], ((d < .24) & (z > .25) & ((V < 13) | (q.pieza != 'body'))) * .92)

    def pierna(q):
        V, L, S = desplegar(q)
        d, _, z = celdas(S * 5 + .5, V / 1.9, L / 1.9, 12, .5)
        return mez(mez(c['piel'], c['claro'], suave(q.Y, 15, 21)), c['mancha'], ((d < .23) & (q.Y < 20.5) & (z > .4)) * .9)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['crema'], ((x > .9) & (x < 2.6) & (q.y > -2.1) & (q.y < -1.4)) * .9 + (q.y > .9) * 1.0)
            return mez(r, c['mancha'], ((np.abs(x - .75) < .3) & (q.y < -2.4)) * .9)
        r = mez(r, c['crema'], (q.y > .9) * (q.cara != 'arriba'))
        return mez(r, c['mancha'], (np.abs(q.y - .2) < .3) & (q.cara in ('lado_a', 'lado_b')) & (q.z > -3.5) & (q.z < -.5))
    cola = lambda q: mez(c['piel'], c['mancha'], (q.pieza == 'tail_tip') * 1.0)

    def barba(q):
        r = mez(c['crema'], c['mancha'], ((q.c > .1) & (q.b > -.3)) * 1.0)
        return r
    pc, pp, R = capa(cuero, .08, dientes=.4), capa(pierna, .06), capa(rostro, .05)
    B_ = capa(barba, .08, dientes=.5)
    cuerpo = P('body', (0, 10.5, 0), (-3, 0, 0), cajas=[BC(0, -3.75, -8.5, 7, 8, 7.5, pc), BC(0, -3.5, -1, 6.5, 7, 4.5, pc), BC(0, -4.25, 2.5, 7, 7.75, 6, pc)], hijos=[
        P('tail', (0, -3, 7.5), (-40, 0, 0), cajas=[BC(0, -1.25, 0, 2.5, 2.5, 3.5, capa(cola))], hijos=[P('tail_tip', (0, 0, 3), (-10, 0, 0), cajas=[BC(0, -1.5, 0, 3, 3, 2, capa(cola))])])])
    ore = oreja(c['mancha'], c['crema'], c['piel'])
    N = capa(c['mancha'], .04)
    cabeza = P('head', (0, 7.5, -9.5), cajas=[
        BC(0, -3.75, -5, 7.5, 6, 6, con_ojos(R, 'fiera', t['ojo'], t['linea'], 2, 4)),
        BC(0, -.25, -7, 3.5, 2.75, 2.5, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 2, -4), cajas=[BC(0, .25, -2.5, 3, 1.25, 3.5, boca(c['crema']))]),
              P('right_beard', (-3.9, 1.5, -2), (0, 0, 6), cajas=[BC(-.25, -1.5, -2.25, 1.5, 4.75, 4, B_)]), P('left_beard', (3.9, 1.5, -2), (0, 0, -6), cajas=[BC(.25, -1.5, -2.25, 1.5, 4.75, 4, B_)])]
        + [P(n, (s * 2.5, -3.4, -2.2), (0, 0, s * 10), cajas=[BC(0, -2.5, -.5, 2.5, 3, 1, ore)], hijos=[P(m, (0, -2.5, 0), cajas=[BC(0, -2, -.25, .5, 2.25, .5, N)])]) for n, m, s in (('right_ear', 'right_tuft', -1), ('left_ear', 'left_tuft', 1))])
    del_ = lambda n, x: P(n, (x, 13.5, -6), cajas=[BC(0, -3, -1.75, 3.25, 6.5, 3.75, pc), BC(0, 3.5, -1.25, 2.5, 5.5, 2.5, pp), pie(10, 3.75, 4, -2.25, 1.5, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 12, 5.5), cajas=[BC(0, -3, -2.25, 3.25, 8.5, 5, pc), BC(0, 5.5, -.5, 2.5, 5, 2.5, pp), pie(12, 3.75, 4, -1.75, 1.5, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2, 2))
