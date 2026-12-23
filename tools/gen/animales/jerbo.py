"""Jerbo: medio ratón, medio muelle, con orejas prestadas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='d0a468', lomo='ae8248', claro='e6c492', vientre='fdf8ec', ore='eebca0', ore_f='c89a64', nariz='c07a6a', cola='c89c66', negro='241a16', blanco='fbf8f0', pata='f0dcc0', ojo='120c0a', linea='2a1a10')
TIPOS = [{}, dict(piel='a89a88', lomo='887a68', claro='c8bcaa', vientre='f6f2ea', ore='d8b0a0', ore_f='9a8c78', cola='a09280'), dict(piel='c07444', lomo='9a5428', claro='da9a6a', vientre='fbe8d2', ore='eaa890', ore_f='b46a3c', cola='b87246'), dict(piel='f2e8d2', lomo='e0d2b4', claro='fbf6e8', vientre='ffffff', ore='f4c8b8', ore_f='e8dcc0', cola='e8dabc', negro='8a7050', ojo='6a1c1c', linea='8a7050')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 15, 17)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .72) * .6); return mez(r, c['vientre'], (((V > 18.4) | ((q.cara == 'frente') & (np.abs(q.X) < 1.4))) & (q.pieza == 'body')) * 1.0)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2.4, -1)), c['vientre'], (((q.y > .5) & (q.cara != 'arriba')) | ((q.cara in ('lado_a', 'lado_b')) & (q.c > .1) & (q.y > -.6) & (q.y < .3))) * .95)
    cola = lambda q: mez(mez(c['cola'], c['negro'], ((q.pieza == 'tail_tip') & (q.z > 2.4)) * 1.0), c['blanco'], ((q.pieza == 'tail_tip') & (q.z > 4.4)) * 1.0)
    pc, R, T, N = capa(pelaje, .1, dientes=.4), capa(rostro, .05), capa(cola, .06), capa(c['pata'], .04); O = capa(lambda q: mez(c['ore_f'], c['ore'], ((q.cara == 'frente') & (np.abs(q.a) < .6) & (q.b > -.75)) * 1.0), .03)
    cuerpo = P('body', (0, 17, 0), (-30, 0, 0), cajas=[BC(0, -1.9, -3, 3.4, 4, 3.25, pc), BC(0, -2.3, 0, 4.1, 4.75, 3.75, pc)], hijos=[P('tail', (0, .6, 3.5), (6, 0, 0), cajas=[BC(0, -.35, -.25, .75, .75, 5, T)], hijos=[P('tail_mid', (0, 0, 4.6), (22, 0, 0), cajas=[BC(0, -.3, -.25, .6, .6, 4.75, T)], hijos=[P('tail_tip', (0, 0, 4.4), (18, 0, 0), cajas=[BC(0, -.3, -.25, .6, .6, 2.75, T), BC(0, -.75, 2.2, 1.5, 1.5, 3.4, T)])])])])
    cabeza = P('head', (0, 14, -2.4), cajas=[BC(0, -2.6, -2.75, 3.75, 3.6, 3.5, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 1)), BC(0, -.5, -3.9, 1.75, 1.6, 1.6, hocico(c['vientre'], c['nariz'], c['linea'], .5, .5))], hijos=orejas(1.15, -2.3, -.2, lambda l: [BC(0, -5.25, -.35, 1.9, 5.5, .7, O)], 14, 8))
    del_ = lambda n, x: P(n, (x, 17, -2.2), cajas=[BC(0, -.75, -.5, .9, 1.6, 1.1, pc), BC(0, .7, -.4, .7, 1.4, .8, N), pie(2.6, .8, 1, -.7, .6, c['pata'], c['pata'] * .6, 3)])
    tras = lambda n, x: P(n, (x, 17.75, 1.5), cajas=[BC(0, -1.6, -1.6, 1.75, 3.75, 3.1, pc), BC(0, 2, -.4, .9, 3.75, 1, N), pie(6.25, 1.25, 4.1, -2.6, .75, c['pata'], c['pata'] * .6, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.1, 1.6))
