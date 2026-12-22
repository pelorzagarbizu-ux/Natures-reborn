"""Elefante: lomo redondo, frente en cúpula, orejas grandes y trompa con anillos."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8f8a86', oscuro='6e6966', claro='a8a39e', rosa='b48f88', marfil='f0e6cc', marfil_os='cdbd98', una='d8cfba', ojo='6a4a24', linea='3c3735')
TIPOS = [{}, dict(piel='a87a64', oscuro='845a48', claro='c0957c', rosa='c49484', linea='4a3028'), dict(piel='65615d', oscuro='474441', claro='7e7a75', rosa='947672', linea='2a2726')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['claro'], c['piel'], suave(V, -13, -6)); r = mez(r, c['oscuro'], suave(V, 3, 10) * .7)
        arr = (np.abs((q.Y + 40 + 1.5 * ruido(q.X * .3, 0, q.Z * .3, 3)) % 5 - 1) < .3) & (ruido(q.X * .25, q.Y, q.Z * .25, 6) > .6)
        return mez(r, c['oscuro'], arr * .5)

    def pierna(q):
        r = mez(c['piel'], c['oscuro'], suave(q.Y, 14, 23) * .7)
        return mez(r, c['oscuro'], ((q.Y % 4 < .5) & (q.Y > 13) & (q.Y < 20) & (np.abs(q.a) < .7)) * .6)

    def rostro(q):
        r = mez(c['claro'], c['piel'], suave(q.y, -9, -4))
        return mez(r, c['oscuro'], suave(q.y, 2, 5) * .4)

    def trompa(q):
        y = q.y + {'trunk': 0, 'trunk2': 8, 'trunk3': 16}[q.pieza]
        r = mez(c['piel'], c['oscuro'], ((y % 2 < .5) & (q.cara != 'detras') & (y > 1)) * .65)
        return mez(r, c['rosa'], (y > 22) * .6)

    def ore(q):
        if q.cara == 'frente':
            r = mez(c['rosa'], c['piel'], .35)
            vena = np.abs(ruido(q.x * .45 + 20, q.y * .45, 0 * q.x, 5) - .5) < .035                   # venas
            r = mez(r, c['oscuro'], vena * .4)
            borde = (np.abs(q.a) > .88) | (np.abs(q.b) > .9)
            return mez(r, c['piel'], borde * 1.0)
        return mez(c['piel'], c['oscuro'], suave(q.b, 0, 1) * .5)
    pc, pp, R, T, O = capa(cuero, tipo='cuero'), capa(pierna, tipo='cuero'), capa(rostro, tipo='cuero'), capa(trompa, .03, tipo='liso'), capa(ore, tipo='liso')
    marfil = capa(lambda q: mez(c['marfil_os'], c['marfil'], suave(q.b, -1, .2)), .03)
    cuerpo = P('body', (0, 0, 0), cajas=[BC(0, -12, -18, 18, 21, 19, pc), BC(0, -11, 1, 17, 20, 18, pc), BC(0, -14, -14, 12, 2.5, 26, pc)], hijos=[
        P('tail', (0, -8, 19), (-15, 0, 0), cajas=[BC(0, -.5, -.5, 1, 12.5, 1, pp)], hijos=[P('tail_tip', (0, 12, 0), cajas=[BC(0, -.5, -1, 2, 3.5, 2, capa(c['linea']))])])])
    cabeza = P('head', (0, -6, -19), cajas=[
        BC(0, -8, -9, 13, 14, 10, con_ojos(R, 'chico', t['ojo'], t['linea'], 8, 13)), BC(0, -10.5, -7.5, 9, 3, 7, R), BC(0, 1, -11, 6, 5, 3, R), BC(0, 5, -8.5, 5, 2.5, 5, R),
    ], hijos=[
        P('trunk', (0, 4, -9.5), (8, 0, 0), cajas=[BC(0, -1, -2, 4.5, 9.5, 4, T)], hijos=[P('trunk2', (0, 8, 0), cajas=[BC(0, -.25, -1.75, 3.5, 8.5, 3.5, T)], hijos=[P('trunk3', (0, 8, 0), cajas=[BC(0, -.25, -1.25, 2.5, 7.25, 2.5, T)])])]),
        P('right_tusk', (-3.5, 3.5, -9), (55, 0, 8), cajas=[BC(0, -1, -.75, 1.5, 5, 1.5, marfil), BC(0, 4, -.5, 1, 4, 1, marfil)]), P('left_tusk', (3.5, 3.5, -9), (55, 0, -8), cajas=[BC(0, -1, -.75, 1.5, 5, 1.5, marfil), BC(0, 4, -.5, 1, 4, 1, marfil)]),
        P('right_ear', (-5.5, -6, -4), (0, 30, 0), cajas=[B((-12, -2, 0), (12, 12, 1), O), B((-9, 10, 0), (8, 4, 1), O)]), P('left_ear', (5.5, -6, -4), (0, -30, 0), cajas=[B((0, -2, 0), (12, 12, 1), O), B((1, 10, 0), (8, 4, 1), O)])])

    def planta(q):
        r = mez(c['oscuro'], c['piel'], .4)
        return mez(r, c['una'], ((q.cara == 'frente') & (q.j >= q.h - 3) & (q.i % 5 >= 1) & (q.i % 5 < 4)) * 1.0) if q.cara == 'frente' else r
    pata = lambda z: lambda n, x: P(n, (x, 8, z), cajas=[BC(0, -1, -3, 6.5, 8, 6.5, pp), BC(0, 7, -2.75, 6, 6, 6, pp), BC(0, 13, -3.5, 7.5, 3, 7.5, capa(planta, .04))])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(pata(-13), pata(13), 5.4, 5.1))
