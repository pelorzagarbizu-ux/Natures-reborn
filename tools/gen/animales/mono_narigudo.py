"""Mono narigudo: la nariz llega un rato antes que él."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b8683a', lomo='94482a', claro='d08c58', gris='a8a49c', crema='ead2ac', cara='e0a488', cara_os='c07c64', nariz='e8a488', nariz_os='c4735c', mano='8e8a84', cola='d4d0c6', ore='d8987c', ojo='5a3418', linea='3a1c12')
TIPOS = [{}, dict(piel='c89a5c', lomo='a67a40', claro='dcb880', gris='c0b8a8', crema='f4e4c4', mano='a89c8c'), dict(piel='7a4632', lomo='582e22', claro='9c6448', gris='827c76', crema='caa684', cara='b87c68', cara_os='945a4a', nariz='bc7a66', nariz_os='945446', mano='5e5a56', cola='b0aaa0'), dict(piel='f0dcc0', lomo='dcc4a4', claro='fbeeda', gris='ece6dc', crema='fffaf0', cara='f4c0b0', cara_os='d8968a', nariz='f4b8a8', nariz_os='d88c80', mano='dcd2c4', cola='fbf6ec', ojo='6a4a8a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 12, 14.5)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .74) * .5); r = mez(r, c['crema'], ((V > 17.2) & (q.pieza == 'body')) * .95); return mez(r, c['gris'], ((L > 4.4) & (q.pieza == 'body')) * .9)
    pierna = lambda q: mez(c['piel'], c['gris'], suave(q.Y, 15.5, 17.5)); Mn = capa(c['mano'], .04, tipo='cuero')

    def rostro(q):        # cara pelada y rosada con la melena alrededor
        x = np.abs(q.x); r = mez(c['lomo'], c['piel'], suave(q.y, -3.4, -2)); r = mez(r, c['crema'], ((q.y > 1) & (q.cara != 'arriba')) * .9)
        if q.cara == 'frente':
            r = mez(r, c['cara'], ((x < 2.4) & (q.y > -2.2) & (q.y < 2)) * 1.0); r = mez(r, c['cara_os'], ((x < 2.4) & (q.y > -2.2) & (q.y < -1.6)) * .7 + ((np.abs(q.y - 1.6) < .28) & (x < 1.4)) * .8)
        return r
    nar = lambda q: mez(c['nariz'], c['nariz_os'], (q.b > .55) * .5 + ((q.cara == 'abajo') & (np.abs(np.abs(q.a) - .45) < .28)) * 1.0); N = capa(nar, .04, tipo='cuero')
    pc, pp, R = capa(pelaje, .12, dientes=.6), capa(pierna, .08), capa(rostro, .06); T = capa(lambda q: mez(c['cola'], c['gris'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .5), .08)
    cuerpo = P('body', (0, 14.5, 0), (-4, 0, 0), cajas=[BC(0, -3.1, -6, 5.6, 6, 6, pc), BC(0, -3, -.25, 6, 7, 6, pc)], hijos=[P('tail', (0, -1.75, 5.25), (30, 0, 0), cajas=[BC(0, -.7, -.25, 1.4, 1.4, 6, T)], hijos=[P('tail_mid', (0, 0, 5.5), (-34, 0, 0), cajas=[BC(0, -.6, -.25, 1.25, 1.25, 6, T)], hijos=[P('tail_tip', (0, 0, 5.5), (-20, 0, 0), cajas=[BC(0, -.7, -.25, 1.4, 1.4, 5, T)])])])])
    nariz = P('nose', (0, -.75, -3.1), (-10, 0, 0), cajas=[BC(0, -.4, -1.6, 1.4, 1.75, 1.9, N)], hijos=[P('nose_tip', (0, .9, -1), (6, 0, 0), cajas=[BC(0, -.2, -1.1, 1.9, 2.9, 1.75, N)])])
    cabeza = P('head', (0, 11.6, -5.6), cajas=[BC(0, -3.75, -3.4, 5.4, 6, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 3)), BC(0, -4.4, -2.6, 4, 1, 3.4, capa(c['lomo'], .12, dientes=.5)), BC(0, .75, -2.4, 6, 2.4, 3.6, capa(c['crema'], .16, dientes=.8))], hijos=[nariz, P('jaw', (0, 1.5, -2.6), cajas=[BC(0, 0, -1.1, 2.6, .9, 1.75, boca(c['cara']))])] + [P(n, (s * 2.7, -1, -.6), (0, -s * 24, 0), cajas=[BC(s * .3, -.9, -.4, .8, 1.75, 1.1, capa(c['ore'], .04, tipo='cuero'))]) for n, s in (('right_ear', -1), ('left_ear', 1))])
    H = lambda y, z: pie(y, 1.9, 3.1, z, 1.1, c['mano'], c['mano'] * .55, 4)
    del_ = lambda n, x: P(n, (x, 15.5, -4.4), cajas=[BC(0, -1.6, -1.2, 2.2, 5, 2.6, pc), BC(0, 3, -.9, 1.7, 5, 1.8, pp), H(7.4, -1.9)])
    tras = lambda n, x: P(n, (x, 15.5, 4), cajas=[BC(0, -2, -1.75, 2.6, 5.5, 3.75, pc), BC(0, 3.1, -.7, 1.75, 5, 1.9, pp), H(7.4, -1.75)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.9, 2.1))
