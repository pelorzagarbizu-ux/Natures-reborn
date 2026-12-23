"""Yak: montaña de lana con faldón hasta las rodillas, joroba, morro claro y cuernos altos."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='2e2420', lomo='1c1512', claro='47382e', morro='a8a098', cuerno='d8d0bc', punta='3a342c', casco='14100e', nariz='3a3230', ojo='4a2c18', linea='0e0a08', cola='221a16')
TIPOS = [{}, dict(piel='6a3c22', lomo='4a2a18', claro='8c5a34', morro='c8b8a4', cuerno='e0d8c4', cola='583420'), dict(piel='c89c5c', lomo='a87a42', claro='e2c285', morro='e8d8c0', cuerno='6a5a48', punta='2a2420', casco='3a2e24', cola='d8b070'),
         dict(piel='362c28', lomo='2a2220', claro='f0eae0', morro='e8e0d4', cola='f0eae0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); pio = SEMILLA[0] // 13 == 3

    def lana(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.4 * ruido(q.X * .4, 0, q.Z * .4, 3), 3, 9)); m = _h(q.i, (q.j + 3 * (q.i % 3)) // 7, S * 0, 6)
        if pio:
            return mez(r, c['claro'], (ruido(q.X * .18 + 3, q.Y * .18, q.Z * .18 + S * 3, 21) > .56) * 1.0)
        return mez(r, c['claro'], (m > .76) * .6)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -1)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .85) * .5)
        return mez(r, c['claro'], (pio and q.cara == 'frente') * (np.abs(q.x) < 1) * 1.0)

    def bezo(q):
        r = mez(c['morro'], c['piel'], suave(q.c, .2, 1) * .9); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((np.abs(x - 1.3) < .5) & (np.abs(q.b + .35) < .25)) * 1.0); r = mez(r, c['nariz'], ((np.abs(q.b - .5) < .12) & (x < 1.8)) * .6)
        return r
    pc, fal, R, M = capa(lana, .18, dientes=.8), capa(lana, .24, dientes=2.6), capa(rostro, .16, dientes=.4), capa(bezo, .05)
    asta = capa(c['cuerno'], .05, tipo='liso'); pu = capa(lambda q: mez(c['punta'], c['cuerno'], suave(q.b, -.5, .6)), .04, tipo='liso')

    def cuerno(n, s):
        return P(n, (s * 2.8, -3.5, -2), (0, 0, s * 78), cajas=[BC(0, -3.75, -.9, 1.75, 4.25, 1.75, asta)], hijos=[P(n + '_tip', (0, -3.4, 0), (-8, 0, -s * 80), cajas=[BC(0, -5, -.6, 1.25, 5.25, 1.25, pu)])])
    bo, he = hx('8a5a34'), hx('5a3820')
    bolsa = capa(lambda q: mez(mez(bo, he, ((np.abs(q.a) > .8) | (np.abs(q.b) > .85) | (np.abs(q.b + .35) < .12)) * .8), hx('d8b04a'), ((np.abs(q.a) < .16) & (np.abs(q.b + .15) < .16)) * 1.0), .05, tipo='cuero')
    cincha = capa(he, .04, tipo='cuero')
    cuerpo = P('body', (0, 9, 0), cajas=[BC(0, -6.5, -9, 11.5, 11.5, 9, pc), BC(0, -5.75, -.25, 11, 10.5, 10, pc), BC(0, -8, -8, 7.5, 1.75, 8, pc), BC(0, 2.5, -8.5, 12.5, 8.25, 8.75, fal), BC(0, 2.75, 0, 12, 7.5, 9.25, fal)], hijos=[
        P('tail', (0, -4, 9.75), (16, 0, 0), cajas=[BC(0, 0, -1, 2, 4, 2, pc), BC(0, 3.5, -1.5, 3, 9, 3, capa(c['cola'], .2, dientes=1.6))]),
        P('bags', cajas=[BC(-7, -3.5, 1, 2.5, 6.5, 6.5, bolsa), BC(7, -3.5, 1, 2.5, 6.5, 6.5, bolsa), BC(0, -6.3, 3.25, 11.6, .75, 2, cincha)])])
    ore = oreja(c['piel'], c['morro'], c['lomo'])
    cabeza = P('head', (0, 8, -9.5), (14, 0, 0), cajas=[BC(0, -3.75, -5.25, 6.5, 7.5, 6.25, con_ojos(R, 'chico', t['ojo'], t['linea'], 3, 2)), BC(0, -.75, -9.25, 4.75, 4.5, 4.75, M), BC(0, -5, -4.75, 5.5, 2.5, 4.5, capa(lana, .2, dientes=1.0)), BC(0, 3.25, -5, 4, 2.5, 4, fal)],
               hijos=orejas(3, -1.2, -.6, lambda l: [BC(0, -3, -.5, 2, 3.25, 1, ore)], 104) + [cuerno('right_horn', -1), cuerno('left_horn', 1)])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 14, -5.5), cajas=[BC(0, -3, -2.25, 4, 6.5, 4.5, pc), BC(0, 3, -1.6, 3.25, 5.25, 3.25, pc), BC(0, 8, -2, 3.75, 2, 4, cas)])
    tras = lambda n, x: P(n, (x, 14, 6.5), cajas=[BC(0, -3, -2.5, 4, 6.5, 5, pc), BC(0, 3, -1.25, 3.25, 5.25, 3.25, pc), BC(0, 8, -1.6, 3.75, 2, 4, cas)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.4, 3.2))
