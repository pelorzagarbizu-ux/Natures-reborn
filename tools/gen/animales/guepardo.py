"""Guepardo: fino, pecho hondo, cabeza pequeña con lágrimas negras y manchas macizas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='dcae62', lomo='c4924a', claro='ecca8c', crema='f8efdc', mancha='261a12', nariz='4a2e28', ojo='c8842a', linea='1c120e', garra='8a7a60')
TIPOS = [{}, dict(piel='d2a456', lomo='b4843a', mancha='1a100a'), dict(piel='ecd8ae', lomo='d8bf90', claro='f4e6c8', crema='fbf6ea', mancha='7c6a58'),
         dict(piel='e8c08a', lomo='d2a066', claro='f2d4aa', crema='faf2e6', mancha='9a4e2c', linea='4a2416')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); rey = SEMILLA[0] == 13

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 6.5, 9.5)); r = mez(r, c['claro'], suave(V, 11.5, 14) * .8); r = mez(r, c['crema'], ((V > 14.6) & (q.pieza == 'body')) * 1.0)
        if rey:                                     # el guepardo rey lleva franjas en el lomo y borrones
            r = mez(r, c['mancha'], (np.abs(np.abs(q.X) - .9) < .45) & (q.cara == 'arriba'))
            n = ruido(S * 7, V * .42, L * .3, 5)
            return mez(r, c['mancha'], (np.abs(n - .5) < .055) & (V < 14))
        d, _, z = celdas(S * 5 + .5, V / 2.0, L / 2.0, 7, .55)
        return mez(r, c['mancha'], ((d < .26 + .06 * z) & ((V < 14.6) | (q.pieza != 'body'))) * 1.0)

    def pierna(q):
        V, L, S = desplegar(q)
        d, _, z = celdas(S * 5 + .5, V / 1.8, L / 1.8, 12, .5)
        return mez(mez(c['piel'], c['claro'], suave(q.Y, 15, 21)), c['mancha'], (d < .24) & (q.Y < 21) & (z > .2))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['claro'], ((x > .8) & (x < 2.8) & (q.y > -.6)) * .9)
            r = mez(r, c['mancha'], (x > .9) & (x < 1.6) & (q.y > -.1))                     # lagrimas
            return mez(r, c['mancha'], (_h(q.i, q.j, 0 * q.i, 3) > .84) & (q.y < -1.9))
        d, _, z = celdas((q.x + 20) / 1.4, q.y / 1.4, q.z / 1.4, 5, .5)
        r = mez(r, c['mancha'], (d < .24) & (z > .35) & (q.y < 1)) if q.cara != 'abajo' else r
        return mez(r, c['crema'], (q.y > 1.4) * 1.0)

    def cola(q):
        z = q.z + (8 if q.pieza == 'tail_tip' else 0)
        r = mez(c['piel'], c['crema'], (z > 7.5) * .9)
        r = mez(r, c['mancha'], (z > 7) & (z % 2.5 < 1.1) & (z < 12))
        d = _h(np.floor(z), q.i, 0 * q.i, 4) > .8
        return mez(mez(r, c['mancha'], d & (z < 7)), c['crema'], (z > 12) * 1.0)
    pc, pp, R, pco = capa(cuero, .05), capa(pierna, .05), capa(rostro, .05), capa(cola, .05)
    cuerpo = P('body', (0, 12, 0), cajas=[BC(0, -3.75, -8, 6.5, 8.5, 8, pc), BC(0, -3.5, 0, 5.5, 6, 6, pc), BC(0, -3.9, 5.5, 6, 6.5, 5, pc), BC(0, -4.25, -7.5, 3.5, 1, 6, pc)], hijos=[
        P('tail', (0, -2.5, 10), (-40, 0, 0), cajas=[BC(0, -.75, -.5, 1.5, 1.5, 8.5, pco)], hijos=[P('tail_tip', (0, 0, 8), (-20, 0, 0), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 5.5, pco)])])])
    ore = oreja(c['mancha'], c['crema'], c['piel'])
    cabeza = P('head', (0, 10, -8), cajas=[
        BC(0, -3.25, -4, 6, 5.5, 5, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 3)),
        BC(0, -.5, -5.75, 3, 2.75, 2, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 2, -3), cajas=[BC(0, -.25, -2.25, 2.5, 1, 3, boca(c['crema']))])] + orejas(2, -2.9, -1.6, lambda l: [BC(0, -1.25, -.5, 2, 1.75, 1, ore)], 20))
    del_ = lambda n, x: P(n, (x, 15, -6), cajas=[BC(0, -3, -1.75, 3, 6, 3.5, pc), BC(0, 3, -1, 2, 5, 2, pp), pie(9, 2.5, 3, -1.75, 1.25, c['crema'], c['garra'], 2)])
    tras = lambda n, x: P(n, (x, 14, 8), cajas=[BC(0, -3, -2.25, 3, 7.5, 4.5, pc), BC(0, 4.5, -.5, 2, 4.5, 2, pp), pie(10, 2.5, 3, -1.25, 1.25, c['crema'], c['garra'], 2)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.9, 1.9))
