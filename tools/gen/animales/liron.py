"""Lirón: antifaz, cola de plumero y un sueño que no puede con él."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='a89078', lomo='86705a', claro='c8b298', vientre='f8f0e0', antifaz='2a2020', cola='8a7460', cola_p='f4ece0', ore='e0a898', ore_f='a88c74', nariz='d08c84', pata='f0dcc8', ojo='0e0a0a', linea='0a0606')
TIPOS = [{}, dict(piel='d08a48', lomo='b06c30', claro='e4a868', cola='c07c40', cola_p='fbe8c8', ore_f='c48448', antifaz='5a2e18'), dict(piel='8a8e94', lomo='6a6e76', claro='aeb2b8', cola='6e727a', cola_p='ecf0f2', ore_f='84888e', antifaz='1c1c22'), dict(piel='f4ead8', lomo='e6d8c0', claro='fffaf0', vientre='ffffff', antifaz='c8a88c', cola='f0e2cc', cola_p='ffffff', ore_f='f0e0cc', ore='f8c4b8', linea='8a6a54')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 18, 19.8)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .68) * .6); return mez(r, c['vientre'], ((V > 21.3) & (q.pieza == 'body')) * 1.0)

    def rostro(q):        # antifaz de ladron, del morro a la oreja
        x = np.abs(q.x); r = mez(c['lomo'], c['piel'], suave(q.y, -2.4, -1)); r = mez(r, c['vientre'], ((q.y > .3) & (q.cara != 'arriba')) * 1.0); return mez(r, c['antifaz'], (((q.cara == 'frente') & (x > .4) & (q.y > -1.9) & (q.y < .3)) | ((q.cara in ('lado_a', 'lado_b')) & (q.y > -1.6) & (q.y < 0) & (q.z < -.4))) * .95)
    cola = lambda q: mez(mez(c['cola'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .6) * .6), c['cola_p'], (((q.pieza == 'tail_tip') & (q.z > 1.75)) | (q.cara == 'abajo') | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .5))) * .9)
    pc, R, N, T = capa(pelaje, .16, dientes=.6), capa(rostro, .08), capa(c['pata'], .04), capa(cola, .24, dientes=.8); ore = capa(lambda q: mez(c['ore_f'], c['ore'], ((q.cara == 'frente') & (np.hypot(q.a, q.b) < .72)) * 1.0), .03)
    cuerpo = P('body', (0, 20, 0), (-6, 0, 0), cajas=[BC(0, -2, -3.25, 4, 4.4, 3.5, pc), BC(0, -2.75, -.25, 5, 5.4, 4, pc)], hijos=[P('tail', (0, -.5, 3.25), (24, 0, 0), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 3.1, T)], hijos=[P('tail_mid', (0, 0, 2.6), (16, 0, 0), cajas=[BC(0, -1.1, -.25, 2.25, 2.25, 3.5, T)], hijos=[P('tail_tip', (0, 0, 3), (-20, 0, 0), cajas=[BC(0, -1.4, -.25, 2.9, 2.9, 4, T)])])])])
    big = [B((-3.4 if s < 0 else .9, .2 + .5 * k, -3.1), (2.5, .12, .12), capa(c['linea'], .01, tipo='liso')) for s in (-1, 1) for k in (0, 1)]
    par = capa(lambda q: mez(c['antifaz'], c['claro'], (q.j == q.h - 1) * 1.0), .02)
    cabeza = P('head', (0, 18.75, -3), cajas=[BC(0, -2.5, -2.75, 4, 3.75, 3.4, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -3.75, 2, 1.6, 1.4, hocico(c['vientre'], c['nariz'], c['linea'], .5, .5))] + big, hijos=orejas(1.6, -2, -.3, lambda l: [BC(0, -1.9, -.35, 2.25, 2.25, .7, ore)], 28, 10) + [P('lids', (0, -1.3, -2.3), cajas=[BC(s * 1.25, -.75, 0, 1.45, 1.75, .4, par) for s in (-1, 1)])])
    del_ = lambda n, x: P(n, (x, 21.25, -2), cajas=[BC(0, -.9, -.7, 1.2, 2, 1.4, pc), BC(0, .9, -.5, .95, 1.25, 1, N), pie(2.75, 1.2, 1.6, -1, .7, c['pata'], c['pata'] * .6, 3)])
    tras = lambda n, x: P(n, (x, 21, 1.9), cajas=[BC(0, -1.3, -1.4, 1.75, 2.9, 2.75, pc), BC(0, 1.2, -.4, 1.1, 1.25, 1.2, N), pie(3, 1.4, 2.5, -1.4, .7, c['pata'], c['pata'] * .6, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.25, 1.75))
