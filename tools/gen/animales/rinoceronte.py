"""Rinoceronte: coraza de piel con pliegues, joroba, cabeza baja y dos cuernos (el indio, uno)."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='928d86', oscuro='6c6762', claro='aca79f', cuerno='6a5c4c', cuerno_cl='b8a88c', una='c4b8a2', ojo='4a3420', linea='36322e')
TIPOS = [{}, dict(piel='6e6359', oscuro='4c433c', claro='8a7d70', cuerno='54483c', linea='2a2420'), dict(piel='7e7b77', oscuro='56534f', claro='989590', linea='2c2a28')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); indio = SEMILLA[0] == 26

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['claro'], c['piel'], suave(V, 1, 6)); r = mez(r, c['oscuro'], suave(V, 12, 16.5) * .7)
        pl = (np.abs(L + 4.5 + .12 * (V - 9)) < .3) | (np.abs(L - 6 - .15 * (V - 9)) < .3)                   # pliegues de la coraza
        r = mez(r, c['oscuro'], (pl & (V > 2) & (V < 15)) * (.95 if indio else .55))
        lz = (np.abs(L + 3.9 + .12 * (V - 9)) < .3) | (np.abs(L - 6.6 - .15 * (V - 9)) < .3)
        r = mez(r, c['claro'], (lz & (V > 2) & (V < 15)) * (.6 if indio else .3))
        if indio:                                                                                             # verrugas del indio
            r = mez(r, c['claro'], ((q.i % 4 < 1) & ((q.j + 2 * (q.i // 4 % 2)) % 4 < 1)) * .55 * ((L < -5.2) | (L > 7)))
        return r

    def pierna(q):
        r = mez(c['piel'], c['oscuro'], suave(q.Y, 15, 22) * .7)
        return mez(r, c['oscuro'], ((np.abs(q.Y - 17.3) < .3) | (np.abs(q.Y - 19.8) < .3)) * .6)

    def rostro(q):
        r = mez(c['claro'], c['piel'], suave(q.y, -4, -1)); r = mez(r, c['oscuro'], suave(q.y, 1.5, 4) * .5)
        return mez(r, c['oscuro'], (q.cara in ('lado_a', 'lado_b')) * (np.abs(q.z + 3.2 - .3 * q.y) < .3) * .5)

    def belfo(q):
        r = mez(c['piel'], c['claro'], .35); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['linea'], ((np.abs(x - 2) < .55) & (q.b > -.6) & (q.b < -.05)) * .85 + ((q.j == q.h - 2) & (x < 2.6)) * .5)
        return r

    def cu(sin=False):
        def f(q):
            r = mez(c['cuerno_cl'], c['cuerno'], suave(q.Y - q.Y.min() + (0 if q.pieza else 0), 0, 6) * .0 + (q.b > .2) * .5)
            return mez(r, c['cuerno'], (q.j % 3 == 0) * .45)
        m = capa(f, .04, tipo='liso')

        def g(q):
            rgb, a = m(q)
            return rgb, (np.zeros(q.X.shape) if sin and indio else None)
        return g
    pc, pp, R = capa(cuero, tipo='cuero'), capa(pierna, tipo='cuero'), capa(rostro, tipo='cuero')
    cuerpo = P('body', (0, 10, 0), cajas=[BC(0, -7, -11, 13, 13.5, 11, pc), BC(0, -6.5, 0, 12.5, 13, 12, pc), BC(0, -9, -10, 10, 2.5, 8, pc), BC(0, -5.5, 11.5, 10.5, 9.5, 1.5, pc)], hijos=[
        P('tail', (0, -5, 13), (-20, 0, 0), cajas=[BC(0, 0, -.5, 1, 6.5, 1, pp)], hijos=[P('tail_tip', (0, 6, 0), cajas=[BC(0, 0, -.75, 1.5, 2.5, 1.5, capa(c['linea']))])])])
    ore = oreja(c['oscuro'], mez(c['piel'], hx('b89088'), .5), c['piel'])
    cabeza = P('head', (0, 8, -11), (25, 0, 0), cajas=[
        BC(0, -4, -1.5, 9, 9, 3.5, pc), BC(0, -3.5, -8, 8, 7.5, 7.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 4, 4)), BC(0, -2, -13, 6.5, 6.25, 5.5, capa(belfo, tipo='cuero')),
    ], hijos=[
        P('horn', (0, -1.5, -11.5), (-12, 0, 0), cajas=[BC(0, -3, -1.5, 3, 3.5, 3, cu()), BC(0, -6, -1, 2, 3.25, 2, cu()), BC(0, -8.5, -.5, 1, 2.75, 1, cu())]),
        P('horn2', (0, -3, -7.5), (-10, 0, 0), cajas=[BC(0, -2, -1, 2, 2.5, 2, cu(True)), BC(0, -4, -.5, 1, 2.25, 1, cu(True))])]
        + orejas(3, -3.2, -1.4, lambda l: [BC(0, -2.75, -.5, 2.25, 3, 1, ore)], 24))

    def planta(q):
        r = mez(c['oscuro'], c['piel'], .3)
        return mez(r, c['una'], ((q.j >= q.h - 2) & (q.i % 4 >= 1) & (q.i % 4 < 4)) * .9) if q.cara == 'frente' else r
    pata = lambda z, tr: lambda n, x: P(n, (x, 16, z), cajas=[BC(0, -3, -3, 5.75, 7, 6 + tr, pc), BC(0, 3, -2.5, 5, 3.5, 5, pp), BC(0, 6, -3, 5.5, 2, 6, capa(planta, .04, tipo='cuero'))])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(pata(-7, 0), pata(8, .5), 4, 3.8))
