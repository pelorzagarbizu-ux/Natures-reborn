"""Lobo de crin: zorro con zancos; crin negra, medias negras, orejones y cola blanca."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c66a34', lomo='a4501f', claro='dc8e54', crema='f2e2ca', negro='211713', nariz='100c0a', ojo='b8841f', linea='140d0a', garra='544840', punta='f2e2ca')
TIPOS = [{}, dict(piel='dca05a', lomo='bc7e3a', claro='ecbc7e', negro='54402c'), dict(piel='84442a', lomo='602c16', claro='a4643e', crema='d8bc9c', negro='150e0b', punta='c8a888'), dict(piel='eee4d2', lomo='dccfb6', claro='f8f2e6', crema='fffdf8', negro='cbbca2', nariz='d09098', ojo='7a9ac0', linea='6a5a4c', punta='ffffff')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 7.5, 10.5)); r = mez(r, c['claro'], suave(V, 13, 15) * .6)
        return r
    pierna = lambda q: mez(c['piel'], c['negro'], (q.Y > 15.2) * 1.0)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1.5)); x = np.abs(q.x)
        return mez(r, c['crema'], ((q.y > .8) & (q.cara != 'arriba')) * 1.0)
    crin = capa(lambda q: mez(c['negro'], c['lomo'], (_h(q.i, q.j // 3, 0 * q.i, 4) > .85) * .5), .15, dientes=.6)
    cola = lambda q: mez(c['piel'], c['punta'], suave(q.y, .8, 1.6) if q.pieza == 'tail_tip' else 0 * q.y)
    pc, pp, R, T = capa(pelaje, .11, dientes=.6), capa(pierna, .06, dientes=1.0), capa(rostro, .06), capa(cola, .13, dientes=.8)
    cuerpo = P('body', (0, 10.5, 0), cajas=[BC(0, -3, -5, 5, 6.5, 5.5, pc), BC(0, -2.75, .25, 4.5, 5.5, 5, pc), BC(0, -3.75, -5.25, 3, 1.5, 5.5, crin)], hijos=[
        P('tail', (0, -1.5, 4.75), (28, 0, 0), cajas=[BC(0, -.25, -1.25, 2.25, 4.25, 2.25, T)], hijos=[P('tail_tip', (0, 3.5, 0), (-4, 0, 0), cajas=[BC(0, 0, -1.5, 3, 5, 3, T)])])])
    ore = oreja(c['lomo'], c['crema'], c['piel'], .6, -.7)
    cabeza = P('head', (0, 8.5, -4.5), cajas=[BC(0, -2, -.5, 3.5, 4.5, 2, pc), BC(0, -3, -4, 5, 4.5, 4, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 2)), BC(0, -.75, -7.5, 2.25, 2.25, 4, hocico(lambda q: mez(c['negro'], c['piel'], suave(q.c, .1, 1) * .8) if q.cara == 'arriba' else mez(c['crema'], c['negro'], (q.c < 0) * .8), c['nariz'], c['linea'], .75, .75))],
               hijos=[P('jaw', (0, 1, -3), cajas=[BC(0, .25, -4, 1.75, 1, 4.5, boca(c['crema']))])] + orejas(1.6, -2.7, -1.2, lambda l: [BC(0, -4, -.5, 2.25, 4.25, 1, ore), BC(0, -4.75, -.5, 1.25, .75, 1, capa(c['negro']))], 14))
    del_ = lambda n, x: P(n, (x, 12, -3.5), cajas=[BC(0, -2, -1.25, 2.25, 5, 2.75, pc), BC(0, 3, -.75, 1.75, 8, 1.75, pp), pie(12, 2.25, 2.75, -1.5, 1.25, c['negro'], c['garra'], 2)])
    tras = lambda n, x: P(n, (x, 12, 4), cajas=[BC(0, -2.5, -1.75, 2.25, 5.75, 3.5, pc), BC(0, 3, -.5, 1.75, 8, 1.75, pp), pie(12, 2.25, 2.75, -1, 1.25, c['negro'], c['garra'], 2)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.5, 1.4))
