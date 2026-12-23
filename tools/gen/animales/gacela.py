"""Gacela: fina, franja negra en el costado, cara con antifaz claro y cuernos anillados."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c4854a', lomo='a4663a', claro='dca670', franja='2e2018', blanco='f8f2e6', pata='c8925c', casco='241c17', nariz='241a16', ojo='2a1810', linea='1c120e', cuerno='3e342c', cuerno_cl='6e6052')
TIPOS = [{}, dict(piel='b48a5c', lomo='967046', claro='cca880', franja='7a5a3a', pata='bc9870', cuerno='463a30'), dict(piel='dcba86', lomo='c49e68', claro='eed4a8', franja='b08a5a', pata='e0c498', cuerno='4a4036')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 7, 9.5)); r = mez(r, c['claro'], ((V > 10.4) & (V < 11.4)) * .8)
        if q.pieza == 'body':
            r = mez(r, c['franja'], ((V > 11.4) & (V < 13)) * 1.0); r = mez(r, c['blanco'], (V >= 13) * 1.0)
            r = mez(r, c['blanco'], ((q.cara == 'detras') & (np.abs(q.X) < 1.8)) * 1.0)
        return r
    pierna = lambda q: mez(c['piel'], c['blanco'], ((np.abs(q.X) < 1.3) * .9 + suave(q.Y, 17, 22) * .5))
    cuello = lambda q: mez(c['piel'], c['blanco'], (q.cara == 'frente') * (np.abs(q.a) < .75) * .95)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1.5)); x = np.abs(q.x)
        if q.cara == 'frente':
            return mez(r, c['blanco'], ((x > 1.1) & (q.y < -.2)) * .85)
        return mez(mez(r, c['blanco'], ((q.y < .2) & (q.y > -1.2) & (q.cara in ('lado_a', 'lado_b'))) * .7), c['blanco'], (q.y > 1) * .9)

    def morro(q):
        r = mez(c['piel'], c['blanco'], (q.b > .1) * 1.0)
        return mez(r, c['franja'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.b + .2) < .35)) * .8)
    anillo = capa(lambda q: mez(c['cuerno'], c['cuerno_cl'], (q.j % 3 == 0) * .8), .04, tipo='liso')
    pc, pp, R, Cu = capa(pelaje, .05), capa(pierna, .05), capa(rostro, .04), capa(cuello, .06)

    def cuerno(n, s):
        return P(n, (s, -2.7, -.8), (-14, 0, s * 10), cajas=[BC(0, -4.75, -.5, 1, 5, 1, anillo)], hijos=[P(n + '_tip', (0, -4.5, 0), (34, 0, -s * 8), cajas=[BC(0, -4, -.4, .75, 4.25, .75, anillo)])])
    cuerpo = P('body', (0, 9, 0), cajas=[BC(0, -3.5, -5.5, 5.5, 7.25, 5.5, pc), BC(0, -3.25, 0, 5.25, 6.5, 6, pc)], hijos=[P('tail', (0, -2.5, 5.75), (22, 0, 0), cajas=[BC(0, -.25, -.4, 1, 3.5, .75, capa(c['franja'], .08))])])
    ore = oreja(c['piel'], c['blanco'], c['franja'])
    cabeza = P('head', (0, -7, 0), (-22, 0, 0), cajas=[BC(0, -3, -3.25, 4.25, 4.25, 4.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -1.25, -6.25, 2.75, 2.5, 3.5, hocico(morro, c['nariz'], c['linea'], .75, .75))],
               hijos=orejas(1.8, -2, .4, lambda l: [BC(0, -3.5, -.5, 1.75, 3.75, 1, ore)], 58, 10) + [cuerno('right_horn', -1), cuerno('left_horn', 1)])
    nuca = P('neck', (0, 7.5, -4.75), (32, 0, 0), cajas=[BC(0, -7.75, -1.5, 3, 9.5, 3.25, Cu)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .3)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 13, -4.25), cajas=[BC(0, -3, -1.5, 2, 6, 3, pc), BC(0, 3, -.75, 1.5, 6.75, 1.5, pp), BC(0, 9.5, -1.25, 2, 1.5, 2.25, cas)])
    tras = lambda n, x: P(n, (x, 13, 4.25), cajas=[BC(0, -3.5, -1.75, 2.25, 6.75, 4, pc), BC(0, 3, -.25, 1.5, 6.75, 1.5, pp), BC(0, 9.5, -.75, 2, 1.5, 2.25, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 1.6, 1.4))
