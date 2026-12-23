"""Topo de nariz estrellada: terciopelo negro, manazas y una estrella rosa por nariz."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='3e3430', lomo='2a2320', claro='584c46', vientre='5e524a', rosa='ea9aa2', rosa_cl='f8c8c8', rosa_os='c06c78', garra='e0d4c0', ojo='1a1010', linea='0a0808')
TIPOS = [{}, dict(piel='5c4838', lomo='423226', claro='7a624e', vientre='8a7258'), dict(piel='62666c', lomo='484c52', claro='80848a', vientre='8e9298'), dict(piel='f0dcd4', lomo='dcc4bc', claro='fcf0ea', vientre='fcf0ec', rosa='e8808c', rosa_cl='f8b4bc', rosa_os='c05a6c', ojo='9a3a50', linea='a8767a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 16.5, 19)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .76) * .6); return mez(r, c['vientre'], ((V > 21.3) & (q.pieza == 'body')) * .7)
    rostro = lambda q: mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1))
    rosa = lambda q: mez(c['rosa'], c['rosa_cl'], (_h(q.i, q.j, 0 * q.i, 6) > .7) * .7)

    def mano(q):
        r = mez(c['rosa'], c['rosa_os'], (q.cara == 'detras') * .5); return mez(r, c['garra'], ((q.cara in ('frente', 'arriba')) & (q.z < -1.6) if q.cara == 'arriba' else (q.cara == 'frente') & (q.i % 2 == 0)) * 1.0)
    pc, R, Ro, M = capa(pelaje, .13, dientes=.4), capa(rostro, .06), capa(rosa, .03, tipo='liso'), capa(mano, .03, tipo='liso')
    rayo = []
    for k in range(10):
        a = math.pi * (2 * k + 1) / 10.0
        rayo.append(P('ray%d' % k, (0, 0, 0), (0, 0, math.degrees(a)), cajas=[BC(0, -2, -.35 - .15 * (k % 2), .6, 1.4, .6, Ro)]))
    estrella = P('star', (0, .8, -5.1), cajas=[BC(0, -.75, -.5, 1.5, 1.5, .75, capa(lambda q: mez(c['rosa_os'], c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .4) < .25) & (np.abs(q.y) < .3)) * .9), .03, tipo='liso'))], hijos=rayo)
    cuerpo = P('body', (0, 19, 0), cajas=[BC(0, -2.75, -4.75, 5.25, 5.5, 5, pc), BC(0, -3, 0, 5.75, 5.75, 4.75, pc)], hijos=[P('tail', (0, 0, 4.5), (-14, 0, 0), cajas=[BC(0, -.6, -.25, 1.25, 1.25, 3, capa(c['piel'], .12))], hijos=[P('tail_tip', (0, 0, 2.6), (8, 0, 0), cajas=[BC(0, -.5, -.25, 1, 1, 3, capa(c['piel'], .12))])])])
    cabeza = P('head', (0, 18.75, -4.5), cajas=[BC(0, -2.4, -3.25, 4.5, 4.5, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 0)), BC(0, -.6, -4.75, 2.5, 2.4, 2, capa(lambda q: mez(c['piel'], c['rosa'], suave(q.c, .3, -.8) * .7), .05))], hijos=[estrella])
    del_ = lambda n, x: P(n, (x, 20.5, -3.25), cajas=[BC(0, -1.25, -1, 2, 2.5, 2.1, pc), BC(0, 1.1, -.9, 1.9, 1.4, 1.9, Ro), BC(0, 2.25, -2.6, 3.25, 1.25, 3.5, M)])
    tras = lambda n, x: P(n, (x, 20.75, 3), cajas=[BC(0, -1.4, -1.2, 2.1, 2.6, 2.6, pc), BC(0, 1, -.7, 1.5, 1.25, 1.6, Ro), BC(0, 2.25, -1.6, 2, 1, 2.75, M)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.6, 2.1))
