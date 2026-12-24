"""Marta: chocolate por fuera y vainilla en la garganta."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='6a442a', lomo='4e301c', claro='8e6240', babero='f0d088', cara='9a7450', pata='3a2418', nariz='241614', ore='ecd8b4', cola='4a2e1c', ojo='1c100a', linea='140a06', garra='d8c8b0')
TIPOS = [{}, dict(piel='b0743c', lomo='8e5a2a', claro='cc9458', babero='fbe8b8', cara='cca070', pata='5a3a20', cola='8a5628'), dict(piel='34261e', lomo='241a16', claro='524034', babero='e8a83c', cara='5e4a3c', pata='18110e', cola='201612'), dict(piel='ece0cc', lomo='dccdb4', claro='fbf4e4', babero='fff4cc', cara='fbf6ec', pata='c8b498', nariz='c08078', ore='ffffff', cola='e4d6bc', linea='7a6248')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 16, 18.4)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .74) * .5); return mez(r, c['babero'], ((L < -4) & (V > 18) & (q.pieza == 'body')) * 1.0)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2.4, -1)), c['cara'], (((q.y > .1) & (q.cara != 'arriba')) | ((q.cara == 'frente') & (np.abs(q.x) > 1) & (q.y < -1.2))) * .8)
    moro = lambda q: mez(c['cara'], c['babero'], (q.b > .2) * .8)
    pc, R = capa(pelaje, .1, dientes=.5), capa(rostro, .06); N = capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 19.5, 21.5)), .07); T = capa(lambda q: mez(c['cola'], c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .74) * .6), .24, dientes=1)
    cuerpo = P('body', (0, 18.25, 0), (-3, 0, 0), cajas=[BC(0, -2.1, -6, 3.75, 4.1, 4.5, pc), BC(0, -2, -1.75, 3.5, 3.9, 4.25, pc), BC(0, -2.4, 2, 4, 4.4, 4, pc), BC(0, -.4, -6.4, 2.75, 2.9, 1.5, capa(lambda q: mez(c['babero'], c['piel'], ((q.cara in ('lado_a', 'lado_b')) & (q.c > .3)) * .8), .14, dientes=.5))], hijos=[P('tail', (0, -1.25, 5.5), (4, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 4.25, T)], hijos=[P('tail_mid', (0, 0, 3.75), (-8, 0, 0), cajas=[BC(0, -1.25, -.25, 2.5, 2.5, 4.25, T)], hijos=[P('tail_tip', (0, 0, 3.75), (-6, 0, 0), cajas=[BC(0, -1.1, -.25, 2.2, 2.2, 4.5, T)])])])])
    ore = oreja(c['ore'], c['cara'], c['piel'], .6, -.5)
    cabeza = P('head', (0, 16.6, -5.9), cajas=[BC(0, -2.4, -3.1, 4, 3.75, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -4.6, 2.1, 1.75, 2, hocico(moro, c['nariz'], c['linea'], .75, .5)), BC(0, -1.4, .3, 3.1, 3.4, 1.6, pc)], hijos=[P('jaw', (0, 1, -2.4), cajas=[BC(0, .1, -1.75, 1.6, .7, 2.2, boca(c['babero']))])] + orejas(1.5, -2, -.7, lambda l: [BC(0, -1.6, -.4, 1.75, 1.9, .9, ore)], 20))
    del_ = lambda n, x: P(n, (x, 19.25, -4.25), cajas=[BC(0, -1.3, -1, 1.75, 3.1, 2.1, pc), BC(0, 1.6, -.7, 1.4, 2.25, 1.5, N), pie(4.75, 1.75, 2.25, -1.3, 1, c['pata'], c['pata'] * .5, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 19, 4), cajas=[BC(0, -1.6, -1.5, 1.9, 3.75, 3, pc), BC(0, 1.9, -.4, 1.4, 2.25, 1.5, N), pie(5, 1.75, 2.75, -1.3, 1, c['pata'], c['pata'] * .5, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.25, 1.3))
