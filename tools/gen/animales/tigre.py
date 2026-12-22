"""Tigre: hombros altos, patillas blancas y rayas limpias que se afinan hacia el vientre."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='de8434', lomo='c46a22', claro='eca252', crema='faf0dc', raya='241812', nariz='d08a80', ojo='e0ac2c', linea='1c120e', garra='8a7864')
TIPOS = [{}, dict(piel='e6a058', lomo='d08844', claro='f2be80', crema='faecd0', raya='34221a'),
         dict(piel='f0eadf', lomo='e2dacb', claro='f8f5ec', crema='fffefa', raya='5a4c42', nariz='e8a8a4', ojo='62a8e0', linea='3a302a'),
         dict(piel='e8c480', lomo='d6ac62', claro='f4dcaa', crema='fcf2dc', raya='a86a34', linea='5a341a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def raya(L, V, S, paso, g, s):
        f = (L + (ruido(S * 9, V * .22, L * .2, s) - .5) * 3) / paso
        n = np.floor(f)
        return np.abs(f - n - .5) < g * (.75 + .6 * _h(n, S, n * 0, s)), n

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .7, q.Y * .7, q.Z * .7, 2) * 2, 5.5, 9)); r = mez(r, c['claro'], suave(V, 10.5, 13.5) * .8)
        r = mez(r, c['crema'], (V > 14.4) * 1.0)
        a, n = raya(L, V, S, 3.0, .19, 7)
        fin = 9.5 + 4.5 * _h(n, S, n * 0, 5)
        a = a & (V < fin) & (V > 3.5 + 1.5 * _h(n, S * 0, n * 0, 8))
        b, n = raya(L + 1.5, V, S, 3.0, .15, 12)
        b = b & (V > 11.5 + 1.5 * _h(n, S, n * 0, 3)) & (V < 14.6)
        orla, _ = raya(L, V, S, 3.0, .27, 7)                        # orla tostada alrededor de cada raya
        r = mez(r, c['lomo'], (orla & ~a & (V < fin + 1)) * .55)
        return mez(r, c['raya'], (a | b) * 1.0)

    def pierna(q):
        r = mez(c['piel'], c['claro'], suave(q.Y, 14, 19)); r = mez(r, c['crema'], ((np.abs(q.X) < 1.6) | (q.Y > 21)) * .85)
        f = q.Y % 2.5
        return mez(r, c['raya'], (f < .6) & (q.Y > 15) & (q.Y < 20.5) & ((q.cara in ('lado_a', 'lado_b')) & (q.c > -.4) | (q.cara == 'detras')))

    def rostro(q):
        x = np.abs(q.x)
        r = mez(c['lomo'], c['piel'], suave(q.y, -4.5, -2.5))
        if q.cara == 'frente':
            r = mez(r, c['crema'], ((x > 1) & (x < 3.5) & (q.y > -2.6) & (q.y < -1.5)) * 1.0 + (q.y > 1.4) * 1.0)
            r = mez(r, c['raya'], ((x < .5) & (q.y < -2)) | ((x > 1) & (x < 2.5) & (np.abs(q.y + 3.25) < .3)) | ((x > 3.5) & (np.abs(q.y % 2 - .75) < .3)))
        elif q.cara != 'abajo':
            r = mez(r, c['crema'], (q.y > 1.4) * (q.cara != 'arriba'))
            r = mez(r, c['raya'], ((q.z + .3 * q.y + 20) % 2.0 < .6) & ((q.y < 2.5) if q.cara != 'arriba' else (x < 3.5)))
        return r
    patilla = lambda q: mez(c['crema'], c['raya'], (np.abs((q.y + 20 + .5 * q.z) % 2 - 1) < .3) * (q.cara != 'frente'))
    pc, pp, R = capa(cuero, .05, dientes=.4), capa(pierna, .05, dientes=.3), capa(rostro, .04)
    cola = capa(lambda q: mez(mez(c['piel'], c['crema'], (q.cara == 'detras') * .7), c['raya'], (((q.y + (10 if q.pieza == 'tail_tip' else 0)) % 3 < 1.1) | ((q.pieza == 'tail_tip') & (q.y > 6))) * 1.0), .04)
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -5, -11, 9.5, 10, 9, pc), BC(0, -4.25, -2, 8.5, 9, 8, pc), BC(0, -4.75, 5.5, 9, 9, 6, pc)], hijos=[
        P('tail', (0, -3.5, 11), (55, 0, 0), cajas=[BC(0, -.5, -1, 2, 10.5, 2, cola)], hijos=[P('tail_tip', (0, 10, 0), (-35, 0, 0), cajas=[BC(0, -.25, -1, 2, 8, 2, cola)])])])
    ore = oreja(c['raya'], c['crema'], c['piel'])
    cabeza = P('head', (0, 8, -12), cajas=[
        BC(0, -4, -6, 9, 8, 7, con_ojos(R, 'fiera', t['ojo'], t['linea'], 2, 5)),
        BC(-5, -.5, -4.5, 1.5, 4.5, 3, capa(patilla, .03)), BC(5, -.5, -4.5, 1.5, 4.5, 3, capa(patilla, .03)),
        BC(0, 0, -9, 4.5, 3.5, 3, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], 1.5, 1)),
    ], hijos=[P('jaw', (0, 3.5, -6.5), cajas=[BC(0, -.25, -2, 3.5, 1.25, 4, boca(c['crema']))])] + orejas(3.2, -3.8, -3, lambda l: [BC(0, -2.25, -.5, 3, 2.5, 1, ore)], 12))
    del_ = lambda n, x: P(n, (x, 13, -7.5), cajas=[BC(0, -3, -2.5, 4.5, 7, 5, pc), BC(0, 4, -1.75, 3.5, 5.5, 3.5, pp), pie(11, 4.5, 5, -3, 2, c['crema'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 12, 7.5), cajas=[BC(0, -3, -3, 4.5, 8, 6, pc), BC(0, 5, -.75, 3.5, 5.5, 3.5, pp), pie(12, 4.5, 5, -2.25, 2, c['crema'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3, 2.9))
