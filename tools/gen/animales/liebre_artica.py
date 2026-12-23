"""Liebre ártica: bola de nieve con zancas, orejas de punta negra y pies de raqueta."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='f0ede8', lomo='dedad4', claro='ffffff', vientre='ffffff', nariz='c89a9a', ojo='7a5226', linea='4a3828', punta='1a1616', interior='e8d0cc', cola='ffffff', garra='b8b0a6', muda=0)
TIPOS = [{}, dict(piel='8a7a64', lomo='6e5e4a', claro='a89880', vientre='d8d0c0', cola='f4f0e8', interior='d8b8b0'), dict(piel='e4ded2', lomo='a08e78', claro='f4f0e8', vientre='f4f0e8', muda=1),
         dict(piel='9a9aa0', lomo='7a7a82', claro='b8b8be', vientre='dcdce0', cola='e8e8ec', interior='d0b8bc')]


def modelo():
    t = dict(BASE, **TIPOS[SEMILLA[0] // 13]); c = {k: hx(v) for k, v in t.items() if k != 'muda'}

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 12, 15.5))
        if t['muda']:
            r = mez(c['piel'], c['lomo'], ((ruido(q.X * .5, q.Y * .5, q.Z * .5, 9) > .5) & (V < 18)) * .9)
        r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .74) * .6)
        return mez(r, c['vientre'], ((V > 18.5) & (q.pieza == 'body')) * .9)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1)); return mez(r, c['vientre'], (((q.y > .7) & (q.cara != 'arriba')) | ((q.cara == 'frente') & (x > .8) & (q.y < -1.6))) * .8)
    pc, R, pp = capa(pelaje, .13, dientes=.5), capa(rostro, .06), capa(lambda q: mez(c['piel'], c['vientre'], .5), .07)
    cuerpo = P('body', (0, 16.5, 0), (-10, 0, 0), cajas=[BC(0, -2.5, -5, 4.75, 5.25, 5.25, pc), BC(0, -3.4, -.25, 5.75, 6.25, 5.5, pc)], hijos=[P('tail', (0, -1, 5), (24, 0, 0), cajas=[BC(0, -1.25, -.25, 2.5, 2.5, 2.25, capa(c['cola'], .18, dientes=.4))])])

    def ore(q):
        r = mez(c['piel'], c['interior'], ((np.abs(q.a) < .45) & (q.cara == 'frente')) * .9)
        return mez(r, c['punta'], (q.y < -4.6) * 1.0)
    O = capa(ore, .04)
    cabeza = P('head', (0, 13.75, -4.75), cajas=[BC(0, -2.75, -3.75, 4.5, 4.75, 4.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -.25, -5, 2.75, 2, 1.75, hocico(c['vientre'], c['nariz'], c['linea'], .5, .5))],
               hijos=orejas(1.15, -2.5, -.4, lambda l: [BC(0, -6, -.5, 1.75, 6.25, .9, O)], 9))
    del_ = lambda n, x: P(n, (x, 17.75, -3.25), cajas=[BC(0, -1.5, -1, 1.75, 3.75, 2.25, pc), BC(0, 2, -.75, 1.4, 3.5, 1.5, pp), pie(6.25, 1.75, 3, -1.9, 1.1, c['vientre'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 17, 3), cajas=[BC(0, -2.25, -2.25, 2.4, 5.5, 4.75, pc), BC(0, 3, -.4, 1.6, 3.25, 1.9, pp), pie(7, 2.1, 5, -2.9, 1.25, c['vientre'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.35, 2.1))
