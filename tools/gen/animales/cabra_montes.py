"""Cabra montés: recia, perilla, medias negras y cuernos en cimitarra con nudos."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a7458', lomo='6e5a42', claro='a48c6c', blanco='d8ccb8', negro='241e1a', cuerno='5a5046', cuerno_cl='8a7e6c', nariz='1a1412', ojo='c89a3a', linea='14100c')
TIPOS = [{}, dict(piel='8a7a68', lomo='68594a', claro='a49686', blanco='e4dac6', negro='4a3e34', cuerno='6a5e50', cuerno_cl='9a8c78'), dict(piel='c4a474', lomo='8a6a44', claro='d8bc90', blanco='f0e4cc', negro='3a2a1c', cuerno='5e5040', cuerno_cl='8e7c62')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 6.5, 10)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .8) * .5)
        if q.pieza == 'body':
            r = mez(r, c['negro'], (((q.cara == 'arriba') & (np.abs(q.x) < .6)) | ((V > 14.3) & (V < 15.3))) * .85); r = mez(r, c['blanco'], (V >= 15.3) * 1.0)
        return r

    def pierna(q):
        r = mez(c['piel'], c['negro'], suave(q.Y, 14.5, 16) * (q.X * np.sign(q.X.mean()) > np.abs(q.X.mean()) - .9))
        return mez(r, c['blanco'], ((q.Y > 20.4) & (q.Y < 21.4)) * .9)
    cuello = lambda q: mez(mez(c['lomo'], c['piel'], .7), c['negro'], ((q.cara == 'frente') & (np.abs(q.a) < .5) & (q.b > 0)) * .6)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1.5)); x = np.abs(q.x)
        return mez(mez(r, c['negro'], ((q.cara == 'frente') & (x < .9)) * .6), c['blanco'], (q.y > 1.2) * .7)
    morro = lambda q: mez(mez(c['piel'], c['negro'], (q.cara == 'arriba') * .5), c['blanco'], (q.b > .2) * .8)
    pc, pp, R, Cu = capa(pelaje, .11, dientes=.5), capa(pierna, .06), capa(rostro, .05), capa(cuello, .13, dientes=.4)
    nudo = capa(lambda q: mez(c['cuerno'], c['cuerno_cl'], (q.j % 3 == 0) * .9), .05, tipo='liso')

    def cuerno(n, s):
        return P(n, (s * 1.35, -2.8, -.8), (-22, 0, s * 12), cajas=[BC(0, -4.25, -1, 1.75, 4.75, 2.25, nudo)], hijos=[
            P(n + '_mid', (0, -4, .1), (-38, 0, s * 4), cajas=[BC(0, -4.25, -.9, 1.5, 4.5, 2, nudo)], hijos=[P(n + '_tip', (0, -4, .1), (-40, 0, s * 4), cajas=[BC(0, -3.75, -.6, 1.1, 4, 1.4, nudo)])])])
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -4.5, -6.5, 6.75, 9, 6.75, pc), BC(0, -4, 0, 6.5, 8.25, 7, pc)], hijos=[P('tail', (0, -3.25, 6.75), (30, 0, 0), cajas=[BC(0, -.25, -.5, 1.5, 3, 1.25, capa(c['negro'], .14, dientes=.5))])])
    ore = oreja(c['piel'], c['blanco'], c['negro'])
    cabeza = P('head', (0, -6.25, 0), (-30, 0, 0), cajas=[BC(0, -3, -3.75, 4.75, 5, 5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -1.25, -7, 3, 3.25, 3.75, hocico(morro, c['nariz'], c['linea'], .75, .75)), BC(0, 1.75, -5.75, 1.75, 4, 1.75, capa(c['negro'], .16, dientes=1.4))],
               hijos=orejas(2.1, -1.8, .3, lambda l: [BC(0, -3, -.5, 1.5, 3.25, 1, ore)], 72, 10) + [cuerno('right_horn', -1), cuerno('left_horn', 1)])
    nuca = P('neck', (0, 9, -5), (38, 0, 0), cajas=[BC(0, -7, -2, 4.25, 8.75, 4.75, Cu)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['negro'], c['negro'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .3)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 14, -4.5), cajas=[BC(0, -3.5, -1.75, 2.75, 7, 3.5, pc), BC(0, 3, -1.1, 2.1, 5.25, 2.2, pp), BC(0, 8, -1.5, 2.5, 2, 2.75, cas)])
    tras = lambda n, x: P(n, (x, 14, 4.75), cajas=[BC(0, -3.75, -2, 2.9, 7.25, 4.25, pc), BC(0, 3, -.6, 2.1, 5.25, 2.2, pp), BC(0, 8, -1, 2.5, 2, 2.75, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 2.2, 2.1))
