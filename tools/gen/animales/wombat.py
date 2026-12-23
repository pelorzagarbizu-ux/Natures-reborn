"""Wombat: un cojín con patas, morro chato pelado y orejitas redondas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='7a6a58', lomo='5e5042', claro='a08e78', vientre='a08f7a', morro='4e443a', nariz='241e1c', ojo='3a2818', linea='0c0a08', oreja='c0a48e', garra='c8bca8')
TIPOS = [{}, dict(piel='8e8a82', lomo='6e6a64', claro='b2aea4', vientre='b8b4aa', morro='6a665e', nariz='3e3834'), dict(piel='4e4036', lomo='362c24', claro='6e5e4e', vientre='5e5044', morro='2e2620', nariz='141010', oreja='8a7060'),
         dict(piel='d8cdb8', lomo='c4b8a2', claro='eae2d0', vientre='eee6d6', morro='d8bcb0', nariz='c08a88', ojo='9a1c24', linea='6a4a40', oreja='e8bcb0', garra='c8bca6')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 11.5, 15)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .76) * .55)
        return mez(r, c['vientre'], ((V > 20) & (q.pieza == 'body')) * .7)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3.5, -1.5)); return mez(r, c['claro'], ((q.y > .8) & (q.cara != 'arriba')) * .6)
    pc, R, N = capa(pelaje, .15, dientes=.6), capa(rostro, .09), capa(lambda q: mez(c['lomo'], c['piel'], .5), .08)
    cuerpo = P('body', (0, 16.5, 0), cajas=[BC(0, -4.5, -6.5, 8.75, 9, 6.75, pc), BC(0, -5, 0, 9.5, 9.75, 7, pc), BC(0, -5.5, 1, 6.5, 1, 5, pc)], hijos=[P('tail', (0, -1, 6.9), (-20, 0, 0), cajas=[BC(0, -.5, -.25, 1.25, 1.25, 1.25, pc)])])
    ore = oreja(c['lomo'], c['oreja'], c['piel'], .45, -.3)
    cabeza = P('head', (0, 14.75, -6.25), cajas=[BC(0, -3.75, -4.75, 7, 6.75, 5.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 3, 4)), BC(0, -.6, -6.75, 4.5, 3.25, 2.5, hocico(lambda q: mez(c['morro'], c['claro'], suave(q.c, .2, 1) * .6 + ((q.cara == 'frente') & (q.b > .1)) * .5), c['nariz'], c['linea'], 1.25, 1.25))],
               hijos=orejas(2.6, -3.3, -1, lambda l: [BC(0, -1.5, -.5, 1.9, 1.9, 1, ore)], 20))
    del_ = lambda n, x: P(n, (x, 18.5, -4), cajas=[BC(0, -2, -1.6, 3.25, 4.5, 3.4, pc), BC(0, 2, -1.25, 2.75, 2.25, 2.6, N), pie(5.5, 3, 3.5, -2, 1.4, c['lomo'], c['lomo'] * .5, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 18.5, 4.25), cajas=[BC(0, -2.25, -2, 3.5, 4.75, 4.25, pc), BC(0, 2, -1.1, 2.75, 2.25, 2.6, N), pie(5.5, 3, 3.75, -1.9, 1.4, c['lomo'], c['lomo'] * .5, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.8, 2.9))
