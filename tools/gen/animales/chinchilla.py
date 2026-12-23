"""Chinchilla: una nube con orejas de radar."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='9aa0aa', lomo='727882', claro='bcc2ca', vientre='f0f2f2', ore='d0a8a8', ore_f='7e8088', nariz='c08a8a', cola='6a6e78', pata='d0ccca', ojo='140e0e', linea='101014')
TIPOS = [{}, dict(piel='c4ac88', lomo='a48c68', claro='dcc8a8', vientre='fbf4e6', ore='e8bca8', ore_f='b09874', cola='947c5a'), dict(piel='34343c', lomo='222228', claro='52525e', vientre='6a6a76', ore='6e5a60', ore_f='28282e', cola='1c1c22', pata='4e4a4e', nariz='7a5a5a'), dict(piel='f2f0ee', lomo='e0dcd8', claro='ffffff', vientre='ffffff', ore='f0c0bc', ore_f='e4dcd8', cola='d8d0ca', pata='f0d8d0', nariz='e09a96', ojo='8a2020', linea='8a7a78')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def nube(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + 1.4 * ruido(q.X * .7, 0, q.Z * .7, 3), 15.5, 18)); r = mez(r, c['claro'], (_h(q.i // 2, (q.j + (q.i // 2 % 2) * 2) // 3, 0 * q.i, 6) > .6) * .6); return mez(r, c['vientre'], ((V > 21) & (q.pieza == 'body')) * .95)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1)), c['claro'], ((q.y > .3) & (q.cara != 'arriba')) * .7)
    pc, R, N = capa(nube, .2, dientes=.8), capa(rostro, .1), capa(c['pata'], .05); T = capa(lambda q: mez(c['cola'], c['claro'], ((np.abs(q.b) > .5) | (_h(q.i, q.j // 2, 0 * q.i, 5) > .7)) * .6), .24, dientes=1)
    cuerpo = P('body', (0, 19, 0), (-8, 0, 0), cajas=[BC(0, -2.6, -4, 5, 5.25, 4.25, pc), BC(0, -3.5, -.6, 6.25, 6.6, 5, pc), BC(0, -2.75, 4, 4.75, 5.25, 1.25, pc)], hijos=[P('tail', (0, -.75, 4.75), (34, 0, 0), cajas=[BC(0, -1, -.25, 1.9, 2, 3, T)], hijos=[P('tail_tip', (0, 0, 2.6), (26, 0, 0), cajas=[BC(0, -1.4, -.25, 2.4, 2.75, 3.6, T)])])])

    def oido(q):
        r = np.hypot(q.a, q.b * .95); col = mez(c['ore_f'], c['ore'], ((r < .72) & (q.cara == 'frente')) * 1.0); return col
    O = capa(oido, .03); big = '%s'
    bi = lambda q: mez(c['pata'], c['linea'], 0 * q.X)
    cabeza = P('head', (0, 17.5, -3.5), cajas=[BC(0, -2.6, -3.2, 4.4, 4.1, 4, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -4.2, 2.4, 1.9, 1.5, hocico(c['claro'], c['nariz'], c['linea'], .5, .5))] + [B((-3.9 if s < 0 else 1.1, .4 + .5 * k, -3.4), (2.8, .12, .12), capa(c['linea'], .01, tipo='liso')) for s in (-1, 1) for k in (0, 1)], hijos=orejas(1.75, -2.1, -.4, lambda l: [BC(0, -3.2, -.4, 2.75, 3.5, .8, O), BC(0, -3.7, -.35, 1.75, .75, .7, capa(c['ore_f'], .03))], 26, 10))
    del_ = lambda n, x: P(n, (x, 20.6, -2.6), cajas=[BC(0, -1, -.7, 1.3, 2.1, 1.5, pc), BC(0, .9, -.5, 1, 1.75, 1.1, N), pie(3.4, 1.2, 1.75, -1.1, .75, c['pata'], c['pata'] * .6, 3)])
    tras = lambda n, x: P(n, (x, 20, 2), cajas=[BC(0, -1.75, -1.9, 2.1, 3.9, 3.75, pc), BC(0, 1.75, -.4, 1.2, 1.75, 1.4, N), pie(4, 1.5, 3.75, -2.4, .8, c['pata'], c['pata'] * .6, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.5, 2.25))
