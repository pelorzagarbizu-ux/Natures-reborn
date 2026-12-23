"""Cerdo hormiguero: orejas de burro, hocico de tubo, espalda arqueada y cola gorda."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b89a84', lomo='97806c', claro='d0b6a0', vientre='dcc8b4', pata='6a5648', nariz='c88c88', rosa='d8a498', ojo='3a2416', linea='1a100c', garra='4a3c32')
TIPOS = [{}, dict(piel='8e7866', lomo='6e5c4e', claro='a8907c', vientre='b8a490', pata='4a3a30', rosa='b88a7e'), dict(piel='cda878', lomo='a98658', claro='e2c498', vientre='ecd8b0', pata='7a5c3c', rosa='dcA088'),
         dict(piel='dccac0', lomo='c0aca2', claro='efe2da', vientre='f6ece6', pata='a48c80', nariz='e8a0a0', rosa='f0b8b4', garra='8a786c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 9, 12.5)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .82) * .4)
        return mez(r, c['vientre'], ((V > 16.6) & (q.pieza == 'body')) * .7)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 16, 20))
    rostro = lambda q: mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1))
    morro = lambda q: mez(c['piel'], c['rosa'], suave(q.c, .8, -.6) * .8)

    def jeta(q):
        r = mez(c['rosa'], c['piel'], (q.cara != 'frente') * .4)
        return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .6) < .3) & (np.abs(q.b + .1) < .4)) * .85)
    pc, pp, R = capa(cuero, .1, tipo='pelo'), capa(pierna, .07), capa(rostro, .05)
    cuerpo = P('body', (0, 13, 0), cajas=[BC(0, -3, -7, 6.5, 7, 5.5, pc), BC(0, -4.25, -2, 7.5, 8.75, 5.5, pc), BC(0, -3.5, 3, 7, 7.5, 4.5, pc)], hijos=[
        P('tail', (0, -.75, 7), (-34, 0, 0), cajas=[BC(0, -1.75, -.5, 3.75, 3.5, 4.75, pc)], hijos=[P('tail_mid', (0, 0, 4), (4, 0, 0), cajas=[BC(0, -1.25, -.25, 2.75, 2.5, 4.25, pc)], hijos=[P('tail_tip', (0, 0, 3.75), (6, 0, 0), cajas=[BC(0, -.75, -.25, 1.75, 1.6, 4, pc)])])])])
    ore = oreja(c['lomo'], c['rosa'], c['piel'], .5, -.7)
    cabeza = P('head', (0, 11, -6.5), (12, 0, 0), cajas=[BC(0, -2.5, -4, 4.75, 4.75, 5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -.75, -7.25, 3, 2.9, 3.75, capa(morro, .05)), BC(0, -.6, -8.25, 3.25, 2.6, 1.25, capa(jeta, .03, tipo='cuero'))],
               hijos=orejas(1.5, -2.2, .2, lambda l: [BC(0, -5, -.5, 2.25, 5.25, 1, ore), BC(0, -5.75, -.5, 1.25, .75, 1, capa(c['lomo'], .04))], 16, 10))
    del_ = lambda n, x: P(n, (x, 15, -4.5), cajas=[BC(0, -2.75, -1.6, 2.75, 5.75, 3.25, pc), BC(0, 2.75, -1.25, 2.4, 4.75, 2.5, pp), pie(9, 2.75, 3.5, -1.9, 1.75, c['pata'], c['garra'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 14.75, 4.75), cajas=[BC(0, -3, -2, 3.25, 6.5, 4.25, pc), BC(0, 3.25, -1, 2.5, 4.5, 2.6, pp), pie(9.25, 2.75, 3.5, -1.6, 1.75, c['pata'], c['garra'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.2, 2.3))
