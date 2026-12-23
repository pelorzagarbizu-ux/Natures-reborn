"""Órix: máscara de payaso serio, franja negra y dos espadas rectas en la frente."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b0a294', lomo='988a7c', claro='c8bcae', franja='1c1614', blanco='f6f2ea', pata='f0eae0', casco='2a2220', nariz='1a1414', ojo='2a1810', linea='100a08', cuerno='2e2622', cuerno_cl='5a4e46', silla='f6f2ea')
TIPOS = [{}, dict(piel='c89a68', lomo='b08250', claro='dcb688', franja='4a2c1a', cuerno='3a2c22'), dict(piel='f0ebe0', lomo='e2dacb', claro='faf7f0', franja='5a4636', pata='7a6450', cuerno='3e342c'), dict(piel='8a5a3e', lomo='72462e', claro='a87454', franja='2a1812', blanco='ecdcc8')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 3, 6)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .85) * .4)
        if q.pieza == 'body':
            r = mez(r, c['franja'], ((V > 10.6) & (V < 12.4)) * 1.0); r = mez(r, c['blanco'], (V >= 12.4) * 1.0); r = mez(r, c['franja'], ((np.abs(q.x) < .7) & ((q.cara == 'arriba') | ((q.cara == 'detras') & (q.Y < 8)))) * .8)
        return r

    def pierna(q):
        r = mez(c['piel'], c['pata'], suave(q.Y, 12.5, 13.5)); return mez(r, c['franja'], (((q.Y > 10.5) & (q.Y < 13)) | ((q.cara == 'frente') & (q.Y > 15) & (q.Y < 18.5) & (np.abs(q.a) < .6))) * .95)
    cuello = lambda q: mez(c['piel'], c['franja'], ((q.cara == 'frente') & (np.abs(q.x) < .7) | ((q.cara == 'detras') & (np.abs(q.x) < .5))) * .9)

    def rostro(q):
        x = np.abs(q.x); r = c['blanco'] + 0 * q.X[..., None]
        if q.cara == 'frente':
            return mez(r, c['franja'], (((x < 1.3) & (q.y < -.6)) | ((x > 1.1) & (x < 2.0))) * 1.0)
        return mez(mez(r, c['franja'], ((np.abs(q.z + 2.2 + q.y * .3) < .55) & (q.cara != 'arriba')) * 1.0), c['piel'], ((q.z > -.4) | (q.cara == 'arriba')) * 1.0)

    def morro(q):
        x = np.abs(q.x); return mez(c['blanco'], c['franja'], (((q.cara == 'arriba') & (x < .9)) | ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.c) < .3) & (q.b < .4))) * .95)
    an = capa(lambda q: mez(c['cuerno'], c['cuerno_cl'], ((q.j % 3 == 0) & (q.Y > -99)) * .7), .04, tipo='liso'); pu = capa(c['cuerno'], .04, tipo='liso')
    pc, pp, R, Cu = capa(pelaje, .05), capa(pierna, .05), capa(rostro, .03), capa(cuello, .06)
    cuerno = lambda n, s: P(n, (s * 1.1, -3, -.6), (-40, 0, s * 6), cajas=[BC(0, -8, -.6, 1.25, 8.5, 1.25, an)], hijos=[P(n + '_tip', (0, -7.75, 0), (-2, 0, 0), cajas=[BC(0, -7.25, -.4, .8, 7.5, .8, pu)])])
    cuerpo = P('body', (0, 7, 0), cajas=[BC(0, -4.5, -7.5, 7.25, 9.25, 7.75, pc), BC(0, -3.75, 0, 6.75, 8.25, 7.75, pc), BC(0, -5.4, -6.5, 4.5, 1.25, 5, pc)], hijos=[P('tail', (0, -2.5, 7.5), (10, 0, 0), cajas=[BC(0, 0, -.4, 1, 5, 1, pc)], hijos=[P('tail_tip', (0, 4.75, 0), cajas=[BC(0, -.25, -.9, 2, 5.5, 2, capa(c['franja'], .16))])])])
    ore = oreja(c['piel'], c['blanco'], c['franja'])
    cabeza = P('head', (0, -8, 0), (-14, 0, 0), cajas=[BC(0, -3.25, -3.75, 4.75, 5, 5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -1.4, -8, 3.25, 3.1, 4.75, hocico(morro, c['nariz'], c['linea'], .9, .9))], hijos=orejas(2.1, -2, .6, lambda l: [BC(0, -3.5, -.5, 2, 3.75, 1, ore)], 62, 10) + [cuerno('right_horn', -1), cuerno('left_horn', 1)])
    nuca = P('neck', (0, 5.5, -6.5), (30, 0, 0), cajas=[BC(0, -8.75, -2, 4, 10.75, 4.75, Cu), BC(0, -8.5, 2.25, 1, 9.5, 1.25, capa(c['franja'], .12))], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .3)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 11.5, -5.5), cajas=[BC(0, -4, -2, 2.75, 7, 4, pc), BC(0, 2.5, -1, 1.9, 8.5, 2, pp), BC(0, 10.75, -1.5, 2.4, 1.75, 2.9, cas)])
    tras = lambda n, x: P(n, (x, 11, 5.5), cajas=[BC(0, -4, -2.25, 3, 7.75, 5, pc), BC(0, 3, -.5, 1.9, 8.5, 2, pp), BC(0, 11.25, -1, 2.4, 1.75, 2.9, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 2.1, 1.9))
