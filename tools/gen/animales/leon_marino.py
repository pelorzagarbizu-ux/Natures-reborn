"""León marino: pecho de atleta, cuello largo, orejitas y aletas que sirven de patas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='6a4a32', lomo='4e3524', claro='8a6a4c', vientre='7a5a40', hocico='8a6a4c', nariz='1a1210', ojo='1a0e0a', aleta='3a2a1e', melena='5e4230', linea='120a08')
TIPOS = [{}, dict(piel='3e2e24', lomo='2a1d16', claro='6a5240', vientre='4a382a', hocico='9a7c5a', aleta='241810', melena='4a382c'), dict(piel='b8905c', lomo='987448', claro='d8b886', vientre='c8a070', hocico='d8b886', aleta='8a6a40', melena='c49c68'),
         dict(piel='e4d4b8', lomo='ccb898', claro='f2e8d4', vientre='ece0c8', hocico='f2e8d4', nariz='6a5048', ojo='a83040', aleta='c8b494', melena='dccaaa', linea='8a6a5c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .4, 0, q.Z * .4, 3), 12.5, 16)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .8) * .4); r = mez(r, c['melena'], (q.pieza == 'neck') * .5)
        return mez(r, c['vientre'], suave(V, 20.5, 22) * .7)
    aleta = lambda q: mez(c['aleta'], c['piel'], suave(q.Y, 20.5, 17) * .7 + ((q.i % 3 == 0) & (q.cara in ('arriba', 'frente'))) * .25)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -3, -1)), c['hocico'], ((q.y > .6) & (q.cara != 'arriba')) * .5)

    def morro(q):
        x = np.abs(q.x); r = c['hocico'] + 0 * q.X[..., None]
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((x < .8) & (q.j < 2)) * 1.0); r = mez(r, c['linea'], ((x < .3) & (q.j >= 2)) * .8 + ((q.j == q.h - 1) & (x < 1.4)) * .6 + ((x > .8) & (q.i % 2 == 0) & (q.j == 2)) * .5)
        return mez(r, c['nariz'], ((q.cara == 'arriba') & (x < .8) & (q.j == q.h - 1)) * 1.0)
    pc, R, A = capa(pelaje, .1, dientes=.4), capa(rostro, .06), capa(aleta, .05); W = capa(hx('ece4d4'), .01, tipo='liso')
    cuerpo = P('body', (0, 17, 0), cajas=[BC(0, -4, -5.5, 7.75, 8, 5.5, pc), BC(0, -3, -.5, 8, 8.5, 5.25, pc), BC(0, -1, 4.25, 6.75, 7.25, 6.5, pc)], hijos=[P('tail', (0, 4, 10.5), (-6, 0, 0), cajas=[BC(0, -.6, -.5, 1.5, 1.25, 1.75, pc)])])
    ore = capa(c['lomo'], .05); bigote = lambda s: [BC(s * 1.9, .2 + .6 * k, -5, 1.75, .2, .2, W) for k in range(2)]
    cabeza = P('head', (0, -5.5, -2), (12, 0, 0), cajas=[BC(0, -2.5, -3.5, 5, 4.75, 4.5, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 1)), BC(0, -.25, -5.5, 3.1, 2.4, 2.5, capa(morro, .03))] + bigote(1) + bigote(-1),
               hijos=orejas(2.4, -.6, -.4, lambda l: [BC(0, -.2, 0, .6, 1.1, .9, ore)], 0) + [P('jaw', (0, 1.75, -1), cajas=[BC(0, -.05, -4.25, 2.6, .9, 4.25, boca(c['hocico']))])])
    cuello = P('neck', (0, 14.5, -4), (-12, 0, 0), cajas=[BC(0, -3.25, -3.75, 6.75, 7, 5.5, pc), BC(0, -6, -3.5, 5.4, 4, 4.5, pc)], hijos=[cabeza])

    def del_(n, x):
        s = np.sign(x); return P(n, (x, 17.5, -3.5), cajas=[BC(s * .5, -2, -1.75, 2.1, 4.5, 3.5, pc), BC(s * 1, 2, -1.4, 1.6, 3.75, 2.9, A), BC(s * 2, 5.4, -1.9, 4, 1.1, 3.9, A)])

    def tras(n, x):
        s = np.sign(x); return P(n, (x, 20.75, 8), cajas=[BC(s * .2, -1.5, -1.5, 2.1, 2.6, 3.25, pc), BC(s * .5, .75, -1.1, 1.75, 1.6, 2.4, A), BC(s * 1.25, 2.25, -3.25, 3, 1, 4.75, A)])
    return P('root', hijos=[cuerpo, cuello] + cuatro(del_, tras, 3.5, 2.75))
