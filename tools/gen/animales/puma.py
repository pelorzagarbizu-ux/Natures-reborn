"""Puma: leonado liso, cabeza pequeña con bigotera oscura y cola gruesa de punta negra."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c08c58', lomo='a4703e', claro='d6ac7a', crema='f6ead8', negro='2c201a', nariz='bc7868', ojo='b8a83c', linea='1e1410', garra='8a7450')
TIPOS = [{}, dict(piel='a89e8e', lomo='8a8072', claro='c2b9a9', crema='eeeae0', ojo='b8c050'), dict(piel='bc7346', lomo='9c562e', claro='d49468', crema='f6e4d0', ojo='c8a030'),
         dict(piel='e0d0ac', lomo='c8b48a', claro='eee2c6', crema='fcf8ee', negro='6a5a48', nariz='d8948c', ojo='88b0c4', linea='4a3c30')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 10, 13)); r = mez(r, c['claro'], suave(V, 15, 17) * .8)
        return mez(r, c['crema'], ((V > 17.6) & (q.pieza == 'body')) * .9)
    pierna = lambda q: mez(c['piel'], c['claro'], suave(q.Y, 17, 21))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['crema'], ((x > .8) & (x < 2.4) & (q.y > -1.6) & (q.y < -.9)) * .9 + (q.y > 1) * 1.0); r = mez(r, c['negro'], ((x > 1.6) & (x < 2.3) & (q.y > .3) & (q.y < 1.4)) * .85)
        return mez(r, c['crema'], ((q.y > 1) & (q.cara != 'arriba')) * .9)

    def morro(q):
        r = c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .7)
        return mez(r, c['negro'], ((q.cara in ('lado_a', 'lado_b')) & (q.c > -.2)) * .85)
    cola = lambda q: mez(c['piel'], c['negro'], suave(q.y, 1.4, 2.2) if q.pieza == 'tail_tip' else 0 * q.y)
    pc, pp, R, pco = capa(pelaje, .08, dientes=.4), capa(pierna, .05), capa(rostro, .05), capa(cola, .1, dientes=.6)
    cuerpo = P('body', (0, 13, 0), cajas=[BC(0, -3.75, -9, 6.75, 8, 7.5, pc), BC(0, -3.25, -1.5, 6, 6.5, 6, pc), BC(0, -3.75, 4, 6.75, 7.5, 5.5, pc)], hijos=[
        P('tail', (0, -1.5, 9), (22, 0, 0), cajas=[BC(0, -.5, -1.25, 2.25, 6.25, 2.25, pco)], hijos=[P('tail_mid', (0, 5.5, 0), (15, 0, 0), cajas=[BC(0, -.25, -1.25, 2.25, 6.75, 2.25, pco)], hijos=[P('tail_tip', (0, 6.5, 0), (28, 0, 0), cajas=[BC(0, -.25, -1.25, 2.5, 4.5, 2.5, pco)])])])])
    ore = oreja(c['negro'], c['crema'], c['piel'])
    cabeza = P('head', (0, 10, -10), cajas=[
        BC(0, -3.5, -5, 6.25, 5.75, 5.75, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 4)), BC(0, -.5, -7.25, 3.5, 2.75, 2.75, hocico(morro, c['nariz'], c['linea'], 1, 1)), BC(0, -2.5, 0, 5, 5.5, 2.5, pc),
    ], hijos=[P('jaw', (0, 1.5, -4), cajas=[BC(0, .5, -2.75, 3, 1.25, 3.5, boca(c['crema']))])] + orejas(2.2, -3.2, -2, lambda l: [BC(0, -1.75, -.5, 2.25, 2.25, 1, ore)], 16))
    del_ = lambda n, x: P(n, (x, 15.5, -6.5), cajas=[BC(0, -3, -1.75, 3, 6, 3.75, pc), BC(0, 3, -1.25, 2.5, 4.25, 2.5, pp), pie(8.5, 3.25, 3.75, -2, 1.5, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 15, 6.5), cajas=[BC(0, -3, -2.5, 3.25, 7, 5, pc), BC(0, 4, -.5, 2.5, 4, 2.5, pp), pie(9, 3.25, 3.75, -1.5, 1.5, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.1, 2.1))
