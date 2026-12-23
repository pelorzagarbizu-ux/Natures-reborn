"""Capibara: un barril tranquilo, cabeza de ladrillo con morro ancho y orejitas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='9a6a42', lomo='74492b', claro='ba8a5c', morro='5a4030', pata='4c3424', nariz='2c1e18', ojo='2a1a12', linea='1c120c')
TIPOS = [{}, dict(piel='bd9654', lomo='92703a', claro='d8b678', morro='6a5038', pata='6a4e32'), dict(piel='7e7266', lomo='5c5148', claro='9c9084', morro='463c36', pata='3e3630'), dict(piel='dccaa8', lomo='c0aa84', claro='eee2c8', morro='b09478', pata='a8906e', nariz='8a6658', ojo='7a2a2a', linea='6a5444')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.4 * ruido(q.X * .5, 0, q.Z * .5, 3), 8, 12)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 5, S * 0, 6) > .8)) * .5)
        return mez(r, c['claro'], suave(V, 17, 20) * .5)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 17.5, 20.5))
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -3.5, -1.5)), c['morro'], ((q.cara == 'frente') & (np.abs(q.x) < 1.4)) * .3)

    def bezo(q):
        r = mez(c['morro'], c['piel'], suave(q.c, -.5, 1) * .9); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((np.abs(x - 1.1) < .5) & (q.b > -.75) & (q.b < -.35)) * 1.0); r = mez(r, c['linea'], ((x < .4) & (q.b > -.35)) * .5 + ((q.j == q.h - 2) & (x < 1.8)) * .5)
        return r
    pc, pp, R, M = capa(pelaje, .16, dientes=.9), capa(pierna, .07), capa(rostro, .07), capa(bezo, .05)
    cuerpo = P('body', (0, 15, 0), cajas=[BC(0, -5, -7.5, 9.5, 9.5, 7.5, pc), BC(0, -5.5, 0, 10.5, 10.25, 8, pc), BC(0, -6, 1, 7, 1, 5.5, pc)])
    ore = oreja(c['lomo'], c['morro'], c['lomo'])
    cabeza = P('head', (0, 12, -7), cajas=[BC(0, -4.5, -5, 7, 8, 6.5, con_ojos(R, 'sereno', t['ojo'], t['linea'], 3, 1, t['claro'])), BC(0, -1.75, -9.25, 5.75, 5.5, 5, M)],
               hijos=orejas(2.7, -4.2, -.6, lambda l: [BC(0, -1.25, -.5, 1.75, 1.75, 1, ore)], 18))
    del_ = lambda n, x: P(n, (x, 18, -4.5), cajas=[BC(0, -2.5, -1.75, 3.25, 4.5, 3.5, pc), BC(0, 2, -1.25, 2.5, 2.75, 2.5, pp), pie(6, 3, 3.5, -2, 1.25, c['pata'], c['pata'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 18, 5), cajas=[BC(0, -3, -2.25, 3.5, 5, 4.5, pc), BC(0, 2, -1, 2.5, 2.75, 2.5, pp), pie(6, 3, 3.75, -1.75, 1.25, c['pata'], c['pata'] * .5, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.9, 3))
