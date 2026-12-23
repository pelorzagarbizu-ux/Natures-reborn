"""Serval: zancudo, cabecita con orejas enormes y pelaje de lunares y barras."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='d8a448', lomo='bc8630', claro='ecc878', crema='f8eed4', mancha='1e1610', nariz='5a3a30', ojo='c8a020', linea='1c120c', oreja='e8c8b0', garra='8a6a3c')
TIPOS = [{}, dict(piel='2e2923', lomo='201b16', claro='3e372f', crema='4c443a', mancha='0c0908', nariz='0e0a08', ojo='d8b020', oreja='6a5648', linea='060404'),
         dict(piel='e8c880', lomo='d0ac60', claro='f6e2a8', crema='fdf6e4', mancha='4a3420'), dict(piel='d8c8a0', lomo='c0ac80', claro='ece0c0', crema='faf4e6', mancha='4a4034', ojo='88a850')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manchas(q, r, tam, lim):
        V, L, S = desplegar(q); d, _, z = celdas(S * 5 + .5, V / tam, L / tam, 8, .5)
        return mez(r, c['mancha'], ((d < .26) & (z > .15) & ((V < lim) | (q.pieza != 'body'))) * .95)

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 6, 9)); r = mez(r, c['claro'], suave(V, 11, 13) * .7); r = mez(r, c['crema'], ((V > 13.6) & (q.pieza == 'body')) * 1.0)
        r = manchas(q, r, 1.9, 13.6)
        return mez(r, c['mancha'], ((V < 9.4) & (L < -2) & (np.abs((V - 6.6) % 1.6 - .5) < .3)) * .95)
    pierna = lambda q: manchas(q, mez(c['piel'], c['claro'], suave(q.Y, 15, 21)), 1.5, 30)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['mancha'], ((np.abs(x - .75) < .3) & (q.y < -1.9)) * .9); return mez(r, c['crema'], ((q.y > .7) | ((x > 1.2) & (x < 2.2) & (q.y < -1.5) & (q.y > -2.1))) * 1.0)
        return mez(mez(r, c['crema'], (q.y > .7) * (q.cara != 'arriba')), c['mancha'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.y - .1) < .3) & (q.z > -3)) * .8)
    cola = lambda q: mez(c['piel'], c['mancha'], ((np.floor((q.z + 100) / 1.1) % 3 == 0) | ((q.pieza == 'tail_tip') & (q.z > 3.2))) * 1.0)
    pc, pp, R, T = capa(cuero, .04), capa(pierna, .04), capa(rostro, .04), capa(cola, .05)
    cuerpo = P('body', (0, 10, 0), (-3, 0, 0), cajas=[BC(0, -3.1, -7.25, 5.25, 6.5, 7, pc), BC(0, -2.9, -.5, 4.9, 5.75, 4, pc), BC(0, -3.4, 2.75, 5.4, 6.25, 5, pc)], hijos=[
        P('tail', (0, -2.4, 7.25), (-46, 0, 0), cajas=[BC(0, -.8, -.25, 1.6, 1.6, 4, T)], hijos=[P('tail_tip', (0, 0, 3.5), (24, 0, 0), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 4.5, T)])])])

    def ore(q):
        if q.cara == 'frente':
            return mez(c['piel'], c['oreja'], ((np.abs(q.a) < .6) & (q.b > -.65)) * 1.0)
        return mez(mez(c['mancha'], c['crema'], (np.abs(q.b) < .2) * 1.0), c['piel'], (q.b > .75) * 1.0)
    O = capa(ore, .03)
    cuello = capa(cuero, .04)
    cabeza = P('head', (0, 6.25, -8), cajas=[BC(0, -3, -3.75, 5, 4.75, 4.75, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 3)), BC(0, -.1, -5.5, 2.75, 1.9, 2.25, hocico(lambda q: c['crema'] if q.cara != 'arriba' else c['piel'], c['nariz'], c['linea'], .75, .75)), BC(0, .5, -1.75, 3.5, 4, 3.25, cuello)],
               hijos=[P('jaw', (0, 1.4, -3.1), cajas=[BC(0, .25, -2.2, 2.25, 1, 3, boca(c['crema']))])] + orejas(1.55, -2.7, -.9, lambda l: [BC(0, -4.25, -.5, 2.5, 4.5, 1, O), BC(0, -5, -.5, 1.5, .75, 1, O)], 13))
    del_ = lambda n, x: P(n, (x, 12, -5), cajas=[BC(0, -2.5, -1.4, 2.4, 6.5, 3, pc), BC(0, 3.75, -.9, 1.9, 6.75, 1.9, pp), pie(12, 2.5, 3, -1.75, 1.5, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 11.5, 5), cajas=[BC(0, -2.5, -1.9, 2.5, 7.75, 4.25, pc), BC(0, 5, -.4, 1.9, 6.25, 1.9, pp), pie(12.5, 2.5, 3, -1.4, 1.5, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.5, 1.5))
