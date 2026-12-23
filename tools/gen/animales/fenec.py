"""Fénec: zorrito de arena con dos orejas como velas, ojos negros y cola de punta oscura."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='e8cc9c', lomo='d0aa72', claro='f4e2bc', blanco='fbf4e8', nariz='141010', rosa='eab4a4', ojo='3a2010', linea='241812', punta='2a1e16', garra='a88a60')
TIPOS = [{}, dict(piel='dcae72', lomo='bc8a4e', claro='ecc890', blanco='f6e8d0', rosa='e4a090', punta='3a2418'), dict(piel='f2e8d6', lomo='dccdb2', claro='faf4e8', blanco='fffaf0', rosa='f0c4bc', punta='4a3a30'),
         dict(piel='b08a5c', lomo='8c6a40', claro='c8a478', blanco='e4d4b8', rosa='cc8c7c', punta='1a1008')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 15, 17.5)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .78) * .5)
        return mez(r, c['blanco'], ((V > 19) & (q.pieza == 'body')) * .95)
    pierna = lambda q: mez(c['piel'], c['blanco'], suave(q.Y, 19, 21.5) * .8)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1.5)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['blanco'], ((q.y > .3) | ((x > 1.7) & (q.y > -.8)) | ((x > .8) & (q.y < -1.7) & (q.y > -2.3))) * .95); return mez(r, c['lomo'], ((np.abs(x - 1) < .3) & (q.y > .3) & (q.y < 1)) * .8)
        return mez(r, c['blanco'], ((q.y > .3) & (q.cara != 'arriba')) * .95)
    cola = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.b, -.6, .3)), c['punta'], ((q.pieza == 'tail_tip') & (q.z > 2.6)) * 1.0)
    pc, pp, R, T = capa(pelaje, .12, dientes=.5), capa(pierna, .05), capa(rostro, .05), capa(cola, .17, dientes=.5)
    cuerpo = P('body', (0, 17, 0), (-3, 0, 0), cajas=[BC(0, -2.25, -4.5, 4, 4.5, 4.75, pc), BC(0, -2.1, 0, 3.9, 4.25, 4.5, pc), BC(0, -1.5, -5, 3, 3.25, 1, capa(c['blanco'], .16, dientes=.6))], hijos=[
        P('tail', (0, -1, 4), (-32, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 3.5, T)], hijos=[P('tail_tip', (0, 0, 3), (22, 0, 0), cajas=[BC(0, -1.4, -.25, 2.75, 2.75, 5, T)])])])
    ore = capa(lambda q: mez(c['blanco'], c['rosa'], ((np.abs(q.a) < .5) & (q.b > -.6) & (q.b < .7)) * 1.0) if q.cara == 'frente' else mez(c['lomo'], c['piel'], .5), .04)
    cabeza = P('head', (0, 15, -4.5), cajas=[BC(0, -2.75, -3.25, 5.25, 4.25, 4, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 2)), BC(0, -.4, -5, 1.9, 1.6, 2.25, hocico(lambda q: c['blanco'] if q.cara != 'arriba' else c['piel'], c['nariz'], c['linea'], .5, .5))],
               hijos=orejas(1.9, -2.3, -.8, lambda l: [BC(0, -4.75, -.5, 3, 5, 1, ore), BC(0, -5.75, -.5, 1.9, 1, 1, capa(lambda q: c['blanco'] if q.cara == 'frente' else mez(c['lomo'], c['piel'], .5), .04))], 24))
    del_ = lambda n, x: P(n, (x, 18, -3.25), cajas=[BC(0, -1.5, -1, 1.75, 3.75, 2.1, pc), BC(0, 2, -.7, 1.4, 3, 1.4, pp), pie(6, 1.75, 2.25, -1.4, 1, c['blanco'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 17.75, 3), cajas=[BC(0, -1.5, -1.4, 1.9, 4, 3, pc), BC(0, 2.25, -.4, 1.4, 3, 1.4, pp), pie(6.25, 1.75, 2.25, -1.1, 1, c['blanco'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.25, 1.2))
