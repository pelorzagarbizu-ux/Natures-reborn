"""Oso negro: compacto, orejas grandes, morro canela y mancha clara en el pecho."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='332c29', lomo='211c1b', claro='4a403b', morro='ac865a', pata='1c1817', pecho='4a403b', nariz='100d0d', ojo='7a4e24', linea='080606', garra='b8ac94')
TIPOS = [{}, dict(piel='74482c', lomo='58341e', claro='8e6040', morro='c49e6c', pata='472a1a', pecho='8e6040', linea='241208'), dict(piel='88683f', lomo='6c502e', claro='a48456', morro='ceb084', pata='54402a', pecho='a48456', linea='2c1e10'),
         dict(piel='ddd0b2', lomo='c8b892', claro='ece2ca', morro='f0e6d0', pata='bcaa86', pecho='f2ead6', nariz='5a463a', linea='4a3a2c', garra='8a7c68')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.4 * ruido(q.X * .6, 0, q.Z * .6, 3), 7, 11)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .84)) * .45)
        return mez(r, c['pecho'], ((q.cara == 'frente') & (q.pieza == 'body') & (np.abs(np.abs(q.X) * .7 + 13.2 - q.Y) < .9)) * .9)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 16, 20))
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -4, -1)), c['morro'], ((q.cara == 'frente') & (np.abs(q.x) < 1.9) & (q.y > -.6)) * .75)
    pc, pp, R = capa(pelaje, .15, dientes=.7), capa(pierna, .1), capa(rostro, .08)
    cuerpo = P('body', (0, 12.5, 0), cajas=[BC(0, -4.75, -7.5, 9.5, 9.5, 8, pc), BC(0, -5, .5, 10, 10, 8, pc), BC(0, -5.75, -5, 6.5, 1.25, 9, pc)], hijos=[P('tail', (0, -3, 8.5), (-10, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 1.5, pc)])])
    ore = oreja(c['piel'], c['claro'], c['lomo'])
    cabeza = P('head', (0, 10.5, -7), cajas=[
        BC(0, -4, -5.5, 7.5, 7, 6.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 4)), BC(0, -.5, -9, 3.5, 3.25, 4, hocico(lambda q: mez(c['morro'], c['piel'], (q.cara == 'arriba') * suave(q.c, .2, 1) * .6), c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 2.5, -5), cajas=[BC(0, 0, -3.5, 2.75, 1.25, 4.5, boca(c['morro']))])] + orejas(3, -3.6, -2, lambda l: [BC(0, -2, -.5, 2.75, 2.5, 1.25, ore)], 20))
    del_ = lambda n, x: P(n, (x, 15.5, -4.5), cajas=[BC(0, -3, -2.5, 4.25, 5.5, 5, pc), BC(0, 2.5, -2, 3.75, 4.5, 4, pp), pie(8.5, 4.25, 5.25, -3, 1.75, c['pata'], c['pata'] * .5, 4, c['garra'])])
    tras = lambda n, x: P(n, (x, 15.5, 5.5), cajas=[BC(0, -3.5, -2.75, 4.5, 6.5, 5.5, pc), BC(0, 3, -1.75, 3.75, 4, 4, pp), pie(8.5, 4.25, 5.25, -2.75, 1.75, c['pata'], c['pata'] * .5, 4, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.8, 2.9))
