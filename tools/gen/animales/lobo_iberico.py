"""Lobo ibérico: gorguera, lomo oscuro, belfos claros y la raya negra de las patas de delante."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='a08664', lomo='66503a', claro='c4a87e', crema='ecdfc4', gorg='b2976e', oreja='8c6240', raya='2c211a', nariz='1c1614', ojo='e0a42c', linea='221812', garra='3a2e26')
TIPOS = [{}, dict(piel='b68c56', lomo='7c5632', claro='d8b27c', crema='f2e4c6', gorg='c89e66', oreja='9a6634'),
         dict(piel='92928d', lomo='545454', claro='b4b4ae', crema='e4e2dc', gorg='a6a6a0', oreja='6e6c66', raya='2a2a2a', ojo='d8b848'),
         dict(piel='3a3532', lomo='221f1d', claro='4e4844', crema='706860', gorg='443f3a', oreja='2c2724', raya='121010', ojo='ecb430')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manto(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.6 * ruido(q.X * .6, 0, q.Z * .6, 3), 10, 12.2))
        r = mez(r, c['raya'], ((_h(q.i, q.j // 3, S * 0, 5) > .86) & (V < 12)) * .45)      # puntas negras del pelo
        return mez(r, c['claro'], suave(V, 14, 16) * .9)
    gorg = lambda q: mez(mez(c['lomo'], c['gorg'], suave(q.Y, 8.2, 10.2)), c['crema'], suave(q.Y, 13, 15.5) * .85)
    pata_t = lambda q: mez(c['piel'], c['claro'], suave(q.Y, 14, 18))
    pata_d = lambda q: mez(pata_t(q), c['raya'], ((q.cara == 'frente') & (np.abs(q.a) < .5) & (q.Y > 17) & (q.Y < 22.5)) * .9)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2))
        if q.cara == 'frente':
            x = np.abs(q.x)
            r = mez(r, c['claro'], ((x > .9) & (x < 2.2) & (q.y > -2.6) & (q.y < -1.9)) * .9)
        return mez(r, c['crema'], (q.y > .9) * .9)
    cola = lambda q: mez(mez(c['piel'], c['lomo'], (q.cara == 'frente') * .7 + (q.cara in ('lado_a', 'lado_b')) * .25), c['raya'], (q.y > 8.5) * 1.0)
    pc, G, R, pco = capa(manto, .12, dientes=1.0), capa(gorg, .16, dientes=1.2), capa(rostro, .06), capa(cola, .12, dientes=.9)
    cuerpo = P('body', (0, 12.5, 0), cajas=[BC(0, -3.25, -7, 6.5, 7, 7, pc), BC(0, -3, 0, 6, 6, 5.5, pc), BC(0, -3.25, 5, 6, 6.5, 4.5, pc), BC(0, -4.25, -9.75, 8, 8.5, 5, G)], hijos=[
        P('tail', (0, -2.5, 9), (35, 0, 0), cajas=[BC(0, -.5, -1, 2, 3.5, 2, pco), BC(0, 2.5, -1.5, 3, 8, 3, pco)])])
    ore = oreja(c['oreja'], c['crema'], c['raya'])
    cabeza = P('head', (0, 9.5, -9.5), cajas=[
        BC(0, -3.5, -4.5, 7, 6, 5.5, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 3)),
        BC(-3.75, -.5, -3, 1.5, 3.5, 3, G), BC(3.75, -.5, -3, 1.5, 3.5, 3, G),
        BC(0, -.5, -9, 3, 2.5, 5, hocico(lambda q: mez(c['oreja'], c['piel'], .5) if q.cara == 'arriba' else mez(c['claro'], c['crema'], (q.b > -.3) * .9), c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 1.5, -5), cajas=[BC(0, .25, -3.5, 2.5, 1, 4.5, boca(c['crema']))])] + orejas(2.2, -3.2, -1.5, lambda l: [BC(0, -2.25, -.5, 2.5, 2.5, 1, ore), BC(0, -3.25, -.5, 1.5, 1.25, 1, capa(c['raya']))], 8))
    del_ = lambda n, x: P(n, (x, 15.5, -6), cajas=[BC(0, -2.5, -1.75, 3, 5, 3.5, pc), BC(0, 2.5, -1, 2, 4.75, 2, capa(pata_d, .05)), pie(8.5, 2.5, 3, -1.75, 1.5, mez(c['claro'], c['crema'], .3), c['garra'], 2)])
    tras = lambda n, x: P(n, (x, 15.5, 6.5), cajas=[BC(0, -3, -2, 3, 6, 4, pc), BC(0, 2.5, -.25, 2, 4.75, 2, capa(pata_t, .05)), pie(8.5, 2.5, 3, -1, 1.5, mez(c['claro'], c['crema'], .3), c['garra'], 2)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2, 1.9))
