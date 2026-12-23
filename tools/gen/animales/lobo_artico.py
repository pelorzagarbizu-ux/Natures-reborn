"""Lobo ártico: gorguera enorme, orejas cortas, pelaje níveo con sombra gris en el lomo."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='e6e6e4', lomo='c6c8cc', claro='f6f6f4', crema='fffefb', gorg='f2f2f0', oreja='c2c2c4', raya='8c8e94', nariz='1c1a1c', ojo='d8a030', linea='2a2628', garra='6a686c')
TIPOS = [{}, dict(piel='e6dcc4', lomo='cbb998', claro='f2ead6', crema='fbf6ea', gorg='eee4cc', oreja='c0a880', raya='a08a64'),
         dict(piel='b0aca4', lomo='74726f', claro='ccc8be', crema='e6e2d8', gorg='c2beb4', oreja='7c7a76', raya='4c4b4a', ojo='c89a38'),
         dict(piel='38353e', lomo='232128', claro='4a4650', crema='625e6a', gorg='413e48', oreja='2a2830', raya='121116', ojo='e8b830', linea='0c0b0e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manto(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.6 * ruido(q.X * .6, 0, q.Z * .6, 3), 9.6, 11.8))
        r = mez(r, c['raya'], ((_h(q.i, q.j // 3, S * 0, 5) > .9) & (V < 11)) * .3)
        return mez(r, c['claro'], suave(V, 13.5, 15.5) * .9)
    gorg = lambda q: mez(mez(c['lomo'], c['gorg'], suave(q.Y, 8, 10)), c['crema'], suave(q.Y, 12.5, 15) * .85)
    pierna = lambda q: mez(c['piel'], c['claro'], suave(q.Y, 14, 18))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['crema'], ((x > .9) & (x < 2.6) & (q.y > -2.6) & (q.y < -1.9)) * .9); r = mez(r, c['lomo'], (x < .5) * (q.y < -.8) * .6)
        return mez(r, c['crema'], (q.y > .9) * .9)
    cola = lambda q: mez(mez(c['piel'], c['lomo'], (q.cara == 'frente') * .7 + (q.cara in ('lado_a', 'lado_b')) * .2), c['raya'], (q.y > 9) * .7)
    pc, G, R, pco = capa(manto, .13, dientes=1.0), capa(gorg, .17, dientes=1.2), capa(rostro, .06), capa(cola, .14, dientes=.9)
    cuerpo = P('body', (0, 12.5, 0), cajas=[BC(0, -3.75, -7, 7.5, 7.5, 7, pc), BC(0, -3.4, 0, 7, 6.5, 5.5, pc), BC(0, -3.75, 5, 7, 7, 4.5, pc), BC(0, -5, -9.75, 9.5, 9.5, 5.5, G)], hijos=[
        P('tail', (0, -2.5, 9), (35, 0, 0), cajas=[BC(0, -.5, -1.25, 2.5, 3.5, 2.5, pco), BC(0, 2.5, -1.75, 3.5, 8, 3.5, pco)])])
    ore = oreja(c['oreja'], c['crema'], c['piel'])
    cabeza = P('head', (0, 10, -9.5), cajas=[
        BC(0, -4, -4.5, 7.5, 6.5, 5.5, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 3)),
        BC(-4, -1, -3, 1.75, 4.5, 3.5, G), BC(4, -1, -3, 1.75, 4.5, 3.5, G),
        BC(0, -.5, -8.75, 3.25, 3, 5, hocico(lambda q: mez(c['piel'], c['lomo'], .5) if q.cara == 'arriba' else c['crema'], c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 3, -5), cajas=[BC(0, -.75, -3.25, 2.5, 1.25, 4.5, boca(c['crema']))])] + orejas(2.4, -3.7, -1.6, lambda l: [BC(0, -1.75, -.5, 2.5, 2.25, 1, ore), BC(0, -2.5, -.5, 1.5, .75, 1, capa(c['oreja']))], 10))
    del_ = lambda n, x: P(n, (x, 16, -5.5), cajas=[BC(0, -2.5, -1.75, 3.25, 5, 3.5, pc), BC(0, 2.5, -1.25, 2.25, 4.25, 2.25, capa(pierna, .07)), pie(8, 3, 3.5, -2, 1.5, c['claro'], c['garra'], 2)])
    tras = lambda n, x: P(n, (x, 16, 6.5), cajas=[BC(0, -3, -2, 3.25, 6, 4, pc), BC(0, 2.5, -.25, 2.25, 4.25, 2.25, capa(pierna, .07)), pie(8, 3, 3.5, -1.25, 1.5, c['claro'], c['garra'], 2)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.2, 2.1))
