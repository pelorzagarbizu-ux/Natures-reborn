"""Mandril: hocico rojo y azul estriado, barba dorada, capa espesa y nalgas de colores."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='6a5c3a', lomo='44391f', claro='94855a', vientre='b0a888', cara='2a2224', nariz='d01c24', azul='4a7ae0', azul_os='24489c', barba='e0a838', mano='3a3236', nalga='d8486a', lila='8a7ad8', ojo='c07a28', linea='120c0c')
TIPOS = [{}, dict(piel='766850', lomo='544834', claro='a09478', vientre='c0b8a0', nariz='a04048', azul='7a8ab0', azul_os='50608a', barba='d8c4a0', nalga='a8626a', lila='8a86a8'),
         dict(piel='8a7c5a', lomo='665a3c', claro='b0a274', vientre='d0c8a8', nariz='e0505a', azul='90b0ee', azul_os='6080c8', barba='f0d890', nalga='e88a9a', lila='a8a0e8'),
         dict(piel='3c3222', lomo='241c10', claro='5a4c32', vientre='6a6050', nariz='b81824', azul='2a50c0', azul_os='16307c', barba='b88420', nalga='a02448', lila='5a48b0', mano='1e181a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 9, 13)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .7) * .6)
        return mez(r, c['vientre'], ((V > 17) & (q.pieza == 'body')) * .8)

    def nalga(q):
        x = np.abs(q.x); return mez(c['nalga'], c['lila'], (x > 1.4) * .9)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['cara'], ((x < 2.3) & (q.y > -1.9)) * 1.0)
        return mez(r, c['barba'], ((q.y > 1) & (q.cara in ('lado_a', 'lado_b'))) * .6)

    def morro(q):
        x = np.abs(q.x)
        if q.cara in ('lado_a', 'lado_b'):
            return mez(mez(c['azul'], c['azul_os'], (q.j % 2 == 1) * .75), c['cara'], ((q.c > .8) | (q.b > .75)) * .9)
        if q.cara == 'arriba':
            return mez(mez(c['azul'], c['azul_os'], (q.i % 2 == 0) * .6), c['nariz'], (x < .75) * 1.0)
        r = mez(c['nariz'], c['cara'], (q.b > .3) * 1.0)
        return mez(r, c['linea'], ((np.abs(x - .55) < .3) & (np.abs(q.b + .3) < .25)) * .9)
    pc, pm, R = capa(pelaje, .14, dientes=.6), capa(pelaje, .2, dientes=1.2), capa(rostro, .07)
    pierna = capa(lambda q: mez(pelaje(q), c['mano'], suave(q.Y, 19, 21.5) * .6), .1)
    cuerpo = P('body', (0, 13, 0), (-10, 0, 0), cajas=[BC(0, -4.5, -7, 7.75, 8.75, 7, pm), BC(0, -3.5, -.25, 6.5, 7, 6.75, pc), BC(0, -2.75, 6.1, 4.5, 4.25, .75, capa(nalga, .04, tipo='cuero'))], hijos=[
        P('tail', (0, -3, 6.25), (55, 0, 0), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 3, pc)])])
    ba = capa(c['barba'], .2, dientes=1.2)
    cabeza = P('head', (0, 9, -7), cajas=[BC(0, -3.75, -3.5, 5.5, 6, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 4)), BC(0, -4.75, -1, 7.25, 8, 2.5, pm), BC(0, -2.6, -4, 5, .9, 1.25, capa(c['cara'], .05)), BC(0, -.1, -7.75, 3.25, 2.5, 4.5, capa(morro, .03, tipo='liso'))],
               hijos=[P('jaw', (0, 2.4, -3), cajas=[BC(0, 0, -4.25, 2.75, 1, 4.5, boca(c['cara'])), BC(0, .9, -3.5, 2.5, 2.75, 2.5, ba)])])
    cabeza.hijos += orejas(3.55, -1.6, -.2, lambda l: [BC(0, -1, -.5, .9, 1.75, 1.25, capa(c['cara'], .05))], 6)
    H = capa(lambda q: mez(c['mano'], c['linea'], ((q.cara == 'frente') & (q.i % 2 == 0)) * .5), .04)
    del_ = lambda n, x: P(n, (x, 13, -4.75), cajas=[BC(0, -2.5, -1.75, 3, 6.5, 3.5, pierna), BC(0, 3.5, -1.25, 2.5, 6.25, 2.5, pierna), BC(0, 9.5, -2, 2.75, 1.5, 3.5, H)])
    tras = lambda n, x: P(n, (x, 13.5, 4.5), cajas=[BC(0, -2.5, -2, 3, 6.75, 4.25, pierna), BC(0, 3.75, -1, 2.5, 5.5, 2.5, pierna), BC(0, 9, -1.75, 2.75, 1.5, 3.75, H)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.8, 2.3))
