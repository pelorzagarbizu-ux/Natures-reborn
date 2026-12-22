"""Oso polar: cuello largo, cabeza estrecha, pelaje marfil y zarpas anchas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='efe9da', lomo='e2dac6', claro='f8f4ea', sombra='cfc5ae', pata='e8e0ce', morro='e6dcc6', nariz='1c1a1a', ojo='3a2a20', linea='2a2422', garra='4a4440')
TIPOS = [{}, dict(piel='e6d6a8', lomo='d6c28a', claro='f0e4c0', sombra='bfa870', pata='dccc9a', morro='dccb9a'),
         dict(piel='c8b292', lomo='ac9474', claro='dccaac', sombra='8a7256', pata='7a6048', morro='c8b492', garra='2e2620')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.5 * ruido(q.X * .5, 0, q.Z * .5, 3), 3, 6))
        r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .82) & (V < 11)) * .7)
        return mez(r, c['sombra'], suave(V, 12.5, 16) * .55)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 13.5, 17))
    rostro = lambda q: mez(mez(c['piel'], c['claro'], suave(q.y, -3.5, -1) * .8), c['sombra'], (q.cara == 'frente') * (np.abs(q.x) < .8) * (q.y < -.5) * .3)
    pc, pp, R = capa(pelaje, .15, dientes=1.0), capa(pierna, .12), capa(rostro, .07)
    cuerpo = P('body', (0, 9.5, 0), (-2, 0, 0), cajas=[BC(0, -5, -10.5, 11, 10.5, 10, pc), BC(0, -5.5, -.5, 12, 11.5, 10.5, pc), BC(0, -6.25, -5, 8, 1.5, 12, pc)], hijos=[
        P('tail', (0, -4, 9.5), (-25, 0, 0), cajas=[BC(0, -1, 0, 2, 2, 1.5, pc)])])
    ore = oreja(c['piel'], c['sombra'], c['claro'])
    cabeza = P('head', (0, 7, -10), cajas=[
        BC(0, -3.25, -1.5, 7, 7, 3, pc), BC(0, -3.5, -7, 7, 6.5, 6, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 3)),
        BC(0, -.5, -11, 3.5, 3.25, 4.5, hocico(lambda q: mez(c['morro'], c['claro'], (q.cara == 'arriba') * .6 + (q.c > .3) * .3), c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 3, -6), cajas=[BC(0, -.5, -4.25, 2.5, 1.25, 5, boca(c['morro'] * .95))])] + orejas(2.8, -3.2, -3.2, lambda l: [BC(0, -1.25, -.5, 2, 1.75, 1.25, ore)], 16))
    del_ = lambda n, x: P(n, (x, 14, -6.5), cajas=[BC(0, -3, -2.75, 5.25, 6, 5.5, pc), BC(0, 3, -2.25, 4.5, 5.5, 4.5, pp), pie(10, 5.25, 6.25, -3.5, 2, c['pata'], c['sombra'], 4, c['garra'])])
    tras = lambda n, x: P(n, (x, 14, 6.5), cajas=[BC(0, -3.5, -3, 5.5, 7.5, 6, pc), BC(0, 4, -2, 4.5, 4.5, 4.5, pp), pie(10, 5.25, 6.25, -3.25, 2, c['pata'], c['sombra'], 4, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.3, 3.5))
