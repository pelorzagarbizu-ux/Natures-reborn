"""Quokka: una bola parda con la mejor sonrisa del reino animal."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a6a48', lomo='6a4e34', claro='ac8a62', vientre='d0b48c', cara='a8845a', ore='c89a82', nariz='241814', cola='8a6e56', pata='5a4230', ojo='2a180e', linea='140c08')
TIPOS = [{}, dict(piel='8e8478', lomo='70675c', claro='b0a698', vientre='d8d0c2', cara='a89e90', cola='8a8074', pata='5e564c'), dict(piel='b0683a', lomo='8e4e28', claro='cc8a58', vientre='ecc89c', cara='c47e4c', cola='a06a44', pata='6e3e22'), dict(piel='e4d4b8', lomo='ceba98', claro='f2e6d0', vientre='fbf4e6', cara='ecdcc2', ore='eab8a8', nariz='b87a70', cola='d8c4a4', pata='c0a884', linea='7a6448')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 13, 17)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, 0 * q.i, 6) > .72) * .6); return mez(r, c['vientre'], (((V > 20) | ((q.cara == 'frente') & (np.abs(q.X) < 1.7) & (q.Y > 16))) & (q.pieza == 'body')) * .85)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -3, -1.6)), c['cara'], ((q.cara == 'frente') & (np.abs(q.x) < 2.2) | (q.y > .2)) * .7)

    def sonrisa(q):       # comisuras hacia arriba
        r = mez(c['cara'], c['vientre'], (q.b > -.1) * .7); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((x < .95) & (q.j < 2)) * 1.0); r = mez(r, c['linea'], ((q.j == q.h - 2) & (x < 1.1)) * .75 + ((q.j == q.h - 3) & (x >= 1.1)) * .75)
        return mez(r, c['linea'], ((q.cara in ('lado_a', 'lado_b')) & (q.j == q.h - 4) & (q.c < -.1)) * .75)
    pc, R, N = capa(pelaje, .16, dientes=.7), capa(rostro, .08), capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 19, 21.5)), .07); T = capa(lambda q: mez(c['cola'], c['pata'], (q.i % 3 == 0) * .3), .05, tipo='cuero')
    cuerpo = P('body', (0, 17, 0), (-26, 0, 0), cajas=[BC(0, -2.75, -4.5, 5, 5.75, 4.75, pc), BC(0, -3.5, -.25, 6.5, 7.25, 5.75, pc)], hijos=[P('tail', (0, .75, 5), (14, 0, 0), cajas=[BC(0, -.75, -.25, 1.6, 1.5, 4, T)], hijos=[P('tail_tip', (0, 0, 3.5), (12, 0, 0), cajas=[BC(0, -.5, -.25, 1.1, 1.1, 4, T)])])])
    ore = oreja(c['piel'], c['ore'], c['lomo'], .5, -.4)
    cabeza = P('head', (0, 13.25, -3.75), cajas=[BC(0, -3.4, -3.6, 5, 5.1, 4.6, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 2)), BC(0, -.5, -5.1, 3.4, 2.5, 2, capa(sonrisa, .04)), BC(-2.3, -.6, -2.6, 1, 2, 2.4, R), BC(2.3, -.6, -2.6, 1, 2, 2.4, R)], hijos=orejas(1.75, -2.9, -.6, lambda l: [BC(0, -2, -.5, 1.9, 2.25, 1, ore)], 20) + [P('jaw', (0, 1.6, -2.6), cajas=[BC(0, .1, -2, 2.4, .8, 2.4, boca(c['vientre']))])])
    del_ = lambda n, x: P(n, (x, 17.25, -3.1), cajas=[BC(0, -1.4, -.9, 1.6, 3.5, 1.9, pc), BC(0, 1.75, -.6, 1.3, 3.75, 1.4, N), pie(6.75, 1.5, 2.1, -1.4, .9, c['pata'], c['pata'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 17.75, 2.5), cajas=[BC(0, -2.4, -2.6, 2.4, 5.4, 4.9, pc), BC(0, 2.6, -.5, 1.6, 2.75, 1.8, N), pie(6.25, 1.9, 5.1, -3.2, 1.1, c['pata'], c['pata'] * .5, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.75, 2.4))
