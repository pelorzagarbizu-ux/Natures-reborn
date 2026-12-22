"""Jaguar: macizo, cabezón, patas cortas y rosetas grandes con motas dentro."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='dc9c3a', lomo='c07e26', claro='eebe6a', crema='faeed4', roseta='22160e', centro='b87420', nariz='c07a6c', ojo='d8b030', linea='1a100c', garra='8a7450')
TIPOS = [{}, dict(piel='2e2826', lomo='1e1a1a', claro='3c3432', crema='4a403c', roseta='0e0b0b', centro='241e1c', nariz='3a2c2a', ojo='e0b830', linea='080606', garra='6a5e54'),
         dict(piel='e4b468', lomo='cc964a', claro='f2d098', crema='fcf4e0', centro='c88e44'),
         dict(piel='efe8da', lomo='ddd2be', claro='f8f3e8', crema='fffdf8', roseta='8a7c6c', centro='d6c8b0', nariz='e0a8a0', ojo='88b8d8', linea='5a4e44')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 5, 8)); r = mez(r, c['claro'], suave(V, 10, 12.5) * .7); r = mez(r, c['crema'], ((V > 14) & (q.pieza == 'body')) * 1.0)
        d, d2, z = celdas(S * 5 + .5, V / 3.4, L / 3.6, 21, .42)
        r = mez(r, c['centro'], (d < .33) * .8)
        r = mez(r, c['roseta'], (d < .37) & (d > .23) & (ruido(L * .8, V * .8, S * 6, 6) > .3))
        r = mez(r, c['roseta'], (d < .08) & (z > .3))
        e, _, y = celdas(S * 5 + .5, V / 1.5 + .4, L / 1.5, 9, .5)
        return mez(r, c['roseta'], (e < .2) & (d > .48) & (y > .35) & ((V < 14) | (q.pieza != 'body')))

    def motas(q):
        V, L, S = desplegar(q)
        d, _, z = celdas(S * 5 + .5, V / 1.9, L / 1.9, 14, .5)
        r = mez(mez(c['piel'], c['claro'], suave(q.Y, 14, 20)), c['crema'], ((np.abs(q.X) < 1.3) * .8))
        return mez(r, c['roseta'], (d < .29) & (z > .2) & (q.Y < 21.5))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4.5, -2.5)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['crema'], ((x > 1) & (x < 3) & (q.y > -2.6) & (q.y < -1.9)) * .9 + (q.y > 1.4) * 1.0)
            return mez(r, c['roseta'], ((x < .5) & (q.y < -3)) | ((np.abs(x - 1.75) < .3) & (q.y < -3)) | ((np.abs(x - 3.25) < .3) & (np.abs(q.y % 1.5 - .75) < .3)))
        d, _, z = celdas((q.x + 20) / 1.6, q.y / 1.5, q.z / 1.6, 5, .5)
        r = mez(r, c['crema'], (q.y > 1.4) * (q.cara != 'arriba'))
        return mez(r, c['roseta'], (d < .28) & (z > .3) & (q.y < 1.6))

    def cola(q):
        z = q.z + (6 if q.pieza == 'tail_tip' else 0)
        return mez(mez(c['piel'], c['crema'], (q.cara == 'abajo') * .7), c['roseta'], ((z % 2.5 < 1) & (z > 3)) | (z > 9.4) | ((_h(np.floor(z), q.i, 0 * q.i, 4) > .7) & (z < 3)))
    pc, pp, R, pco = capa(cuero, .06), capa(motas, .06), capa(rostro, .05), capa(cola, .06)
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -5, -9, 9, 9.5, 8.5, pc), BC(0, -4.25, -.5, 8, 8.5, 5, pc), BC(0, -4.75, 4, 8.5, 9, 5.5, pc)], hijos=[
        P('tail', (0, -3, 9), (-38, 0, 0), cajas=[BC(0, -1, -.5, 2, 2, 6.5, pco)], hijos=[P('tail_tip', (0, 0, 6), (-15, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 4.5, pco)])])])
    ore = oreja(c['roseta'], c['crema'], c['piel'])
    cabeza = P('head', (0, 8.5, -10), cajas=[
        BC(0, -4.25, -5.5, 8.5, 7.5, 6.5, con_ojos(R, 'fiera', t['ojo'], t['linea'], 2, 4)),
        BC(-4.5, -.25, -4, 1, 3.25, 3, capa(lambda q: c['crema'])), BC(4.5, -.25, -4, 1, 3.25, 3, capa(lambda q: c['crema'])),
        BC(0, -.5, -8.25, 4.5, 3.5, 3, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], 1.5, 1)),
    ], hijos=[P('jaw', (0, 2, -4.5), cajas=[BC(0, .5, -3.25, 3.5, 1.5, 4, boca(c['crema']))])] + orejas(3, -4, -2.6, lambda l: [BC(0, -1.5, -.5, 2.5, 2, 1, ore)], 18))
    del_ = lambda n, x: P(n, (x, 13.5, -5.5), cajas=[BC(0, -3, -2.25, 4, 7, 4.5, pc), BC(0, 4, -1.75, 3.5, 5, 3.5, pp), pie(10.5, 4.25, 4.75, -2.75, 1.75, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 13, 6.5), cajas=[BC(0, -3, -2.75, 4, 8, 5.5, pc), BC(0, 5, -.75, 3.25, 4.75, 3.25, pp), pie(11, 4.25, 4.75, -2, 1.75, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.8, 2.6))
