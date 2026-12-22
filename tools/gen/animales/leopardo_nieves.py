"""Leopardo de las nieves: bajo, zarpas grandes, rosetas ahumadas y cola gorda con anillos."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='d2cfc7', lomo='b6b2a8', claro='e4e2db', crema='f8f7f3', roseta='4c4944', centro='a19d93', nariz='b98a84', ojo='96c49c', linea='2a2724', garra='8a857c')
TIPOS = [{}, dict(piel='e0d4b4', lomo='c8b890', claro='eee4ca', crema='faf4e4', centro='b8a478', roseta='5a4c38'),
         dict(piel='eae7e0', lomo='d8d4cb', claro='f4f2ec', crema='fefdfb', roseta='8a867e', centro='cbc6bb', linea='5a564e', ojo='a4c4dc'),
         dict(piel='a4a19a', lomo='86837c', claro='bebbb3', crema='d8d5cd', roseta='2c2a28', centro='716e66')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 7, 10)); r = mez(r, c['crema'], suave(V, 13.5, 15.5))
        d, _, z = celdas(S * 5.0 + .5, V / 3.0, L / 3.2, 3, .4)
        r = mez(r, c['centro'], (d < .30) * 1.0); r = mez(r, c['roseta'], ((d < .33) & (d > .19) & (ruido(L * .9, V * .9, S * 6, 6) > .36)) * 1.0)
        d2, _, z2 = celdas(S * 5.0 + .5, V / 1.5 + .3, L / 1.6, 11, .5)            # motitas entre las rosetas
        r = mez(r, c['roseta'], ((d2 < .2) & (d > .47) & (z2 > .35)) * .75)
        return mez(r, c['crema'], (V > 15) * 1.0)

    def motas(q):
        V, L, S = desplegar(q)
        d, _, z = celdas(S * 5 + .5, V / 2.2, L / 2.2, 14, .5)
        return mez(mez(c['claro'], c['crema'], suave(q.Y, 17, 22)), c['roseta'], ((d < .3) & (z > .15) & (q.Y < 21)) * .9)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3.5, -1.5))
        if q.cara == 'frente':
            x = np.abs(q.x)
            r = mez(r, c['roseta'], (((x > .9) & (x < 1.6) & (q.y < -2.4)) | ((x > 2.4) & (x < 3.1) & (q.y < -1.9) & (q.y > -2.6))) * .9)
        elif q.cara != 'abajo':
            d, _, z = celdas((q.x + 20) / 1.7, q.y / 1.6, q.z / 1.7, 5, .4)
            r = mez(r, c['roseta'], ((d < .27) & (z > .3) & (q.y < 1)) * .9)
        return mez(r, c['crema'], (q.y > 1) * 1.0)

    def cola(q):
        y = q.y + {'tail': 0, 'tail_mid': 8, 'tail_tip': 15}[q.pieza]
        return mez(mez(c['piel'], c['crema'], (q.cara == 'detras') * .8), c['roseta'], ((y % 3.5 < 1.1) | (y > 20.5)) * 1.0)
    pc, pp, R, pco = capa(cuero, .06), capa(motas, .06), capa(rostro, .05), capa(cola, .06)
    cuerpo = P('body', (0, 12.5, 0), cajas=[BC(0, -4, -9, 8, 8, 9, pc), BC(0, -3.75, 0, 8.25, 8, 6, pc), BC(0, -4.25, 5, 8, 8, 5, pc)], hijos=[
        P('tail', (0, -2.5, 10), (80, 0, 0), cajas=[BC(0, -.5, -1.5, 3, 8.5, 3, pco)], hijos=[P('tail_mid', (0, 8, 0), (-12, 0, 0), cajas=[BC(0, -.25, -1.75, 3.5, 7.5, 3.5, pco)], hijos=[
            P('tail_tip', (0, 7, 0), (2, 0, 0), cajas=[BC(0, -.25, -2, 4, 7, 4, pco)])])])])
    ore = oreja(c['roseta'], c['crema'], c['roseta'])
    cabeza = P('head', (0, 10, -9), cajas=[
        BC(0, -3.5, -5, 8, 6.5, 6, con_ojos(R, 'fiera', t['ojo'], t['linea'], 2, 3)),
        BC(-4.25, 0, -3.5, 1, 3, 3, capa(c['crema'])), BC(4.25, 0, -3.5, 1, 3, 3, capa(c['crema'])),
        BC(0, -.5, -7, 4, 3, 2, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 3, -5), cajas=[BC(0, -.5, -1.5, 3, 1.25, 3, boca(c['crema']))])] + orejas(2.8, -3.2, -2.4, lambda l: [BC(0, -1.5, -.5, 2.5, 2, 1, ore)], 18))
    del_ = lambda n, x: P(n, (x, 16, -6), cajas=[BC(0, -3, -2, 4, 6, 4, pc), BC(0, 3, -1.75, 3.5, 3.5, 3.5, pp), pie(8, 4.5, 5, -3, 2, c['crema'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 16, 7), cajas=[BC(0, -3, -2.5, 4, 6, 5, pc), BC(0, 3, -1.25, 3.5, 3.5, 3.5, pp), pie(8, 4.5, 5, -2.5, 2, c['crema'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.6, 2.6))
