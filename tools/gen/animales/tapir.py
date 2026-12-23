"""Tapir: cuerpo de tonel, trompita móvil, orejas con filo blanco y manta clara (el malayo)."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='26242a', lomo='1c1b20', claro='3a383e', manta='ece8e0', morro='34323a', filo='e8e4dc', una='6e6860', nariz='121114', ojo='3e2618', linea='0a090a', garganta='2e2c32')
TIPOS = [{}, dict(piel='6e5844', lomo='544232', claro='866e58', manta='6e5844', morro='5a4838', garganta='7e6852', una='3a302a'), dict(piel='665244', lomo='503e32', claro='7e6856', manta='665244', morro='574438', garganta='c8b698', una='3a302a'), dict(piel='34363c', lomo='26282d', claro='4c4e56', manta='34363c', morro='44464e', garganta='44464e', filo='f0ece4', una='4a4642')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); malayo = SEMILLA[0] == 0

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 7, 11)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .84)) * .4)
        if malayo:
            borde = -1.2 + .8 * ruido(V * .6, S * 3, 0 * V, 5)
            return mez(r, c['manta'], ((L > borde) & (V < 17.5 - 1.2 * ruido(L * .5, S * 3, 0 * V, 7))) * 1.0)
        return r
    pierna = lambda q: mez(c['piel'], c['lomo'], suave(q.Y, 17, 21))
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -3.5, -1)), c['garganta'], suave(q.y, 1, 2) * .9)

    def trompa(q):
        r = mez(c['morro'], c['piel'], suave(q.c, 0, 1) * .6)
        return mez(r, c['nariz'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .7) < .35)) * 1.0)
    pc, pp, R, M = capa(cuero, .08, dientes=.3), capa(pierna, .06), capa(rostro, .06), capa(trompa, .05)
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -5, -9, 9.5, 10.25, 9, pc), BC(0, -5.75, -.5, 10.25, 11.25, 9.5, pc), BC(0, -6.5, 1, 7, 1, 6, pc)], hijos=[P('tail', (0, -3, 9), (26, 0, 0), cajas=[BC(0, -.5, -.5, 2, 2.75, 1.25, pc)])])

    def ore(q):
        if q.cara == 'frente':
            return mez(c['filo'], c['lomo'], ((np.abs(q.a) < .6) & (q.b > -.45)) * 1.0)
        return mez(c['piel'], c['filo'], (q.b < -.5) * 1.0)
    cabeza = P('head', (0, 9.5, -8), (13, 0, 0), cajas=[BC(0, -3.75, -5.5, 6.25, 7, 7, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 1)), BC(0, -1.25, -9, 4.5, 4.5, 4, M), BC(0, -4.75, -4.5, 2, 1.25, 6, pc)],
               hijos=orejas(2.6, -3.3, -.4, lambda l: [BC(0, -2.25, -.5, 2.25, 2.5, 1, capa(ore, .03))], 18) + [P('trunk', (0, .25, -8.6), (24, 0, 0), cajas=[BC(0, -1.25, -3, 3, 2.75, 3.5, M)])])

    def planta(q):
        r = c['lomo']
        return mez(r, c['una'], ((q.cara == 'frente') & (q.j >= q.h - 2) & (q.i % 3 < 2)) * .9)
    del_ = lambda n, x: P(n, (x, 16, -6), cajas=[BC(0, -3, -2.25, 4, 6.5, 4.5, pc), BC(0, 3.5, -1.5, 3, 3.5, 3, pp), BC(0, 6, -2, 3.5, 2, 3.75, capa(planta, .04))])
    tras = lambda n, x: P(n, (x, 16, 6.5), cajas=[BC(0, -3.5, -2.5, 4, 7, 5, pc), BC(0, 3.5, -1, 3, 3.5, 3, pp), BC(0, 6, -1.5, 3.5, 2, 3.75, capa(planta, .04))])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.2, 3.3))
