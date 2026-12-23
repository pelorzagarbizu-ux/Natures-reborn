"""Bisonte: joroba enorme, capa de lana delante, barba, cuernos cortos y grupa estrecha."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='6b452c', lomo='553522', claro='855a3c', lana='3a2416', lana_cl='54371f', pata='33231a', casco='1a1410', morro='261a14', nariz='120c0a', ojo='4a2c18', linea='100a08', cuerno='2c2622', cuerno_cl='8a7c68')
TIPOS = [{}, dict(piel='412a1c', lomo='311f15', claro='57392a', lana='211409', lana_cl='352112', pata='21160f'), dict(piel='935f38', lomo='7a4c2c', claro='ae7a4e', lana='593820', lana_cl='7a4e2e', pata='4a3222'),
         dict(piel='ece4d2', lomo='dccfb8', claro='f8f3e6', lana='d2c2a2', lana_cl='e8dcc2', pata='c4b498', casco='6a5c4c', morro='a48c74', nariz='6a5648', linea='4a3a2e', cuerno='6a5e50')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.5 * ruido(q.X * .4, 0, q.Z * .4, 3), 4, 8)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 5, S * 0, 6) > .86)) * .4)
        return mez(r, c['lana'], suave(V, 13, 16) * .6)
    lana = lambda q: mez(c['lana'], c['lana_cl'], (ruido(q.X * .9, q.Y * .7, q.Z * .9, 4) > .56) * .75 + (q.cara == 'arriba') * .2)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 14, 17.5))

    def rostro(q):
        return mez(c['lana'], c['lana_cl'], (ruido(q.X * .9, q.Y * .9, q.Z * .9, 6) > .6) * .5)

    def bezo(q):
        r = mez(c['lana'], c['morro'], suave(q.c, .6, -.2)); x = np.abs(q.x)
        return mez(r, c['nariz'], ((q.cara == 'frente') & ((q.b < -.45) | ((np.abs(x - 1.2) < .55) & (q.b < .1)))) * 1.0)
    pc, pp, G, R = capa(pelaje, .12, dientes=.9), capa(pierna, .08, dientes=.6), capa(lana, .26, dientes=1.5), capa(rostro, .2)
    cuerno = lambda n, s: P(n, (s * 4, -3, -3), (0, 0, s * 62), cajas=[BC(0, -3, -.75, 1.5, 3.25, 1.5, capa(c['cuerno'], .05, tipo='liso'))], hijos=[P(n + '_t', (0, -2.9, 0), (0, 0, -s * 66), cajas=[BC(0, -2.5, -.5, 1, 2.75, 1, capa(lambda q: mez(c['cuerno_cl'], c['cuerno'], suave(q.b, -.6, .6)), .04, tipo='liso'))])])
    cuerpo = P('body', (0, 9, 0), (-4, 0, 0), cajas=[BC(0, -6.5, -9, 11.5, 13, 9.5, G), BC(0, -5, 0, 9.5, 10.5, 9, pc), BC(0, -9.5, -8, 8.5, 3.5, 8, G), BC(0, -7.25, -.5, 6, 2.5, 4.5, G), BC(0, 5.5, -8, 8, 1.75, 6.5, G)], hijos=[
        P('tail', (0, -4.5, 9), (18, 0, 0), cajas=[BC(0, 0, -.5, 1.25, 6.5, 1.25, pc), BC(0, 6, -.75, 2, 3, 2, G)])])
    ore = oreja(c['lana'], c['lana_cl'], c['lana'])
    cabeza = P('head', (0, 7, -8.5), cajas=[
        BC(0, -4.5, -6, 8, 8.5, 6.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 3, 7)), BC(0, -5.5, -5, 6, 1.75, 5, G), BC(0, .25, -8.75, 5, 4.25, 3.25, capa(bezo, .05)), BC(0, 4, -5.5, 4, 3.5, 3.5, G)
    ], hijos=orejas(3.7, -2, -1.5, lambda l: [BC(0, -2.75, -.5, 1.75, 3, 1, ore)], 72) + [cuerno('right_horn', -1), cuerno('left_horn', 1), P('jaw', (0, 4, -5), cajas=[BC(0, 0, -3.25, 4, 1.25, 3.5, boca(c['morro']))])])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 14, -5.5), cajas=[BC(0, -3, -2.5, 4.5, 7, 5, G), BC(0, 4, -1.75, 3.25, 4.5, 3.25, pp), BC(0, 8, -2.25, 3.75, 2, 4, cas)])
    tras = lambda n, x: P(n, (x, 14, 5.5), cajas=[BC(0, -4, -2.75, 4, 8, 5.75, pc), BC(0, 4, -1, 3, 4.5, 3.25, pp), BC(0, 8, -1.75, 3.5, 2, 4, cas)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.3, 3.2))
