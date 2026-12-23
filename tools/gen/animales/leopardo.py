"""Leopardo: largo y elástico, rosetas pequeñas y apretadas, cola larga que se curva arriba."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='dcae58', lomo='c4923c', claro='ecca86', crema='faf0da', roseta='1e140e', centro='b8843a', nariz='b8786c', ojo='98b83c', linea='1a100c', garra='8a7450')
TIPOS = [{}, dict(piel='2c2624', lomo='1e1a19', claro='3a3230', crema='463c38', roseta='0c0a0a', centro='231d1b', nariz='3a2c2a', ojo='e0b820', linea='080606', garra='6a5e54'),
         dict(piel='eae2d0', lomo='d8cdb6', claro='f6f0e2', crema='fffcf4', roseta='6a5e54', centro='cfc2aa', nariz='dca49c', ojo='90bcd8', linea='4a4038'), dict(piel='e4a65e', lomo='cf8a42', claro='f0c48c', crema='faecd2', roseta='6e3216', centro='c87c3a', linea='3a1a0c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); c0 = lambda q: q.pieza == 'body'

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 8, 11)); r = mez(r, c['claro'], suave(V, 13, 15) * .7); r = mez(r, c['crema'], ((V > 16.4) & c0(q)) * 1.0)
        d, d2, z = celdas(S * 5 + .5, V / 2.5, L / 2.5, 23, .45)
        r = mez(r, c['centro'], (d < .3) * .8)
        return mez(r, c['roseta'], (d < .36) & (d > .17) & (ruido(L * .9, V * .9, S * 6, 6) > .34) & ((V < 16.4) | ~np.array(c0(q))))

    def motas(q):
        V, L, S = desplegar(q); d, _, z = celdas(S * 5 + .5, V / 1.7, L / 1.7, 14, .5)
        return mez(mez(c['piel'], c['claro'], suave(q.Y, 16, 21)), c['roseta'], (d < .27) & (z > .25) & (q.Y < 21.5))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['crema'], ((x > .9) & (x < 2.6) & (q.y > -2.1) & (q.y < -1.4)) * .9 + (q.y > 1) * 1.0)
            return mez(r, c['roseta'], ((_h(q.i, q.j, 0 * q.i, 5) > .8) & (q.y < -2)) | ((x > 2.6) & (_h(q.i, q.j, 0 * q.i, 6) > .72)))
        d, _, z = celdas((q.x + 20) / 1.3, q.y / 1.3, q.z / 1.3, 5, .5)
        return mez(mez(r, c['crema'], (q.y > 1) * (q.cara != 'arriba')), c['roseta'], (d < .31) & (z > .1) & (q.y < 1.2))

    def cola(q):
        z = q.z + (7 if q.pieza == 'tail_tip' else 0); d, _, k = celdas((q.X + 9) / 1.6, q.Y / 1.6, z / 1.9, 7, .4)
        return mez(mez(c['piel'], c['crema'], (q.cara == 'abajo') * .8), c['roseta'], ((d < .32) & (z < 9)) | ((z % 2.5 < 1.1) & (z >= 9)) | (z > 13))
    pc, pp, R, pco = capa(cuero, .06), capa(motas, .06), capa(rostro, .05), capa(cola, .08)
    cuerpo = P('body', (0, 12.5, 0), cajas=[BC(0, -4.25, -8.5, 7.5, 8.5, 8, pc), BC(0, -3.75, -.5, 6.75, 7.25, 5.5, pc), BC(0, -4.25, 4.5, 7.25, 8, 5.5, pc)], hijos=[
        P('tail', (0, -3, 9.5), (-30, 0, 0), cajas=[BC(0, -1, -.5, 2, 2, 7.75, pco)], hijos=[P('tail_tip', (0, 0, 7), (38, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 7.5, pco)])])])
    ore = oreja(c['roseta'], c['crema'], c['piel'])
    cabeza = P('head', (0, 10, -9.5), cajas=[
        BC(0, -3.75, -5, 7, 6.25, 6, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 4)), BC(0, -.5, -7.25, 3.75, 3, 2.75, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], 1, 1)),
    ], hijos=[P('jaw', (0, 2, -4), cajas=[BC(0, .25, -2.75, 3.25, 1.25, 3.5, boca(c['crema']))])] + orejas(2.5, -3.5, -2, lambda l: [BC(0, -1.5, -.5, 2.25, 2, 1, ore)], 18))
    del_ = lambda n, x: P(n, (x, 14.5, -5.5), cajas=[BC(0, -3, -2, 3.25, 6.5, 4, pc), BC(0, 3.5, -1.25, 2.75, 4.5, 2.75, pp), pie(9.5, 3.5, 4, -2.25, 1.5, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 14, 6.5), cajas=[BC(0, -3, -2.5, 3.25, 7.5, 5, pc), BC(0, 4.5, -.5, 2.5, 4.25, 2.5, pp), pie(10, 3.5, 4, -1.75, 1.5, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.3, 2.2))
