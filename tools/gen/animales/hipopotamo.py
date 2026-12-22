"""Hipopótamo: barril de piel lisa, morro enorme, ojos altos y colmillos pequeños."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8e7e8a', oscuro='6a5c68', claro='a8969e', vientre='caaeb2', morro='b0969e', nariz='4a3a42', una='5a4a52', ojo='2e1e1c', linea='4a3a44', diente='e6dcc0')
TIPOS = [{}, dict(piel='a4726a', oscuro='7e4a44', claro='bc8a80', vientre='d6aca4', morro='c29288', linea='5e3632'), dict(piel='46424a', oscuro='2c2a30', claro='5e5a64', vientre='948482', morro='6c626a', nariz='201c20', una='2a262a', linea='1c1a1e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['oscuro'], c['piel'], suave(V + 1.5 * ruido(q.X * .3, 0, q.Z * .3, 3), 4, 10)); r = mez(r, c['vientre'], suave(V, 16.5, 19) * .9 * (q.pieza == 'body'))
        return mez(r, c['claro'], (ruido(q.X * .35, q.Y * .35, q.Z * .35, 9) > .66) * .3)
    pierna = lambda q: mez(c['piel'], c['oscuro'], suave(q.Y, 16, 21) * .8)

    def rostro(q):
        r = mez(c['oscuro'], c['piel'], suave(q.y, -4.5, -1.5)); r = mez(r, c['vientre'], suave(q.y, 2, 4) * .5)
        return r

    def belfo(q):
        r = mez(c['morro'], c['claro'], (q.cara == 'arriba') * .5); x = np.abs(q.x)
        if q.cara == 'arriba':
            r = mez(r, c['nariz'], ((np.abs(x - 1.75) < .8) & (q.c < -.35) & (q.c > -.85)) * .95)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((np.abs(x - 1.75) < .8) & (q.j < 1)) * .8); r = mez(r, c['linea'], ((q.i % 5 == 2) & (q.j % 3 == 1) & (q.b > -.3)) * .3)
        return r

    def fauce(q):
        if q.cara == 'arriba':
            l = (np.abs(q.a) < .55) & (q.c > -.7)
            return mez(hx('a4504e'), hx('cc7672'), l * 1.0)
        return mez(c['morro'], c['vientre'], .4)
    diente = capa(c['diente'], .03, tipo='liso')
    pc, pp, R = capa(cuero, tipo='cuero'), capa(pierna, tipo='cuero'), capa(rostro, tipo='cuero')
    cuerpo = P('body', (0, 12.5, 0), cajas=[BC(0, -5.5, -11.5, 13, 11, 11.5, pc), BC(0, -6, -.5, 14, 11.75, 12, pc), BC(0, -6.75, -8, 9, 1.5, 17, pc)], hijos=[
        P('tail', (0, -4, 11), (-25, 0, 0), cajas=[BC(0, -.5, -.5, 1.25, 1.25, 4.5, pp)])])
    ore = oreja(c['piel'], c['vientre'], c['oscuro'])

    def bulto(q):
        return mez(c['piel'], c['claro'], .3)
    ojos = lambda s: con_ojos(capa(bulto, tipo='cuero'), 'chico', t['ojo'], t['linea'], 0, 1)
    cabeza = P('head', (0, 11, -11), cajas=[
        BC(0, -4.25, -7.5, 9.5, 8.5, 8.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 5, 2)), BC(-3.5, -5, -7, 2.5, 1.5, 3, capa(bulto, tipo='cuero')), BC(3.5, -5, -7, 2.5, 1.5, 3, capa(bulto, tipo='cuero')),
        BC(0, -.75, -13.5, 10.5, 5, 6.5, capa(belfo, tipo='cuero')), BC(-3.75, -1.25, -13, 2, 1, 3, capa(belfo, tipo='cuero')), BC(3.75, -1.25, -13, 2, 1, 3, capa(belfo, tipo='cuero')),
    ], hijos=[P('jaw', (0, 4, -7), cajas=[BC(0, 0, -6.25, 9, 2, 7.5, capa(fauce, .04, tipo='liso')), BC(-3.25, -1, -6.75, 1, 1.75, 1, diente), BC(3.25, -1, -6.75, 1, 1.75, 1, diente)])]
        + orejas(4.2, -4, -2, lambda l: [BC(0, -1.75, -.5, 2, 2.25, 1, ore)], 22))

    def planta(q):
        return mez(c['oscuro'], c['una'], ((q.j >= q.h - 2) & (q.i % 3 < 2)) * .9) if q.cara == 'frente' else c['oscuro']
    pata = lambda z: lambda n, x: P(n, (x, 17, z), cajas=[BC(0, -3, -2.75, 5.5, 6, 5.75, pc), BC(0, 2, -2.25, 4.75, 3.25, 4.75, pp), BC(0, 5, -2.75, 5.25, 2, 5.5, capa(planta, .04, tipo='cuero'))])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(pata(-7.5), pata(7.5), 4.2, 4.4))
