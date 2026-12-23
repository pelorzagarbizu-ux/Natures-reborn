"""Libélula: ojos de casco, cuatro alas de encaje y una aguja por cola."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(cuerpo='2a9ad0', cl='7adcf4', os='14587e', negro='121a22', ojos='1e7a6a', ojos_cl='6af0c0', ala='dcecf2', vena='3a5a6a', pinta='2a3a44', ojo='0a1416', linea='0a1416')
TIPOS = [{}, dict(cuerpo='d8321e', cl='f47a4a', os='8a1a10', negro='3a0e0a', ojos='8a2016', ojos_cl='f08a5a', ala='f4e0cc', vena='8a4a2a', pinta='a83a1c'), dict(cuerpo='4aa83a', cl='a8ea6a', os='246a22', negro='14240e', ojos='7a6a1a', ojos_cl='e8d85a', vena='4a6a3a'), dict(cuerpo='6a3aa0', cl='b88af0', os='3a1c62', negro='160c22', ojos='2a2a6a', ojos_cl='8a9af4', ala='1e1a34', vena='4a3a8a', pinta='c0a8f0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'cuerpo', 'cl', 'os', .6)
    M = capa(lambda q: mez(Q(q), c['negro'], ((np.abs(q.x) < .3) & (q.cara == 'arriba')) * .7 + ((q.cara in ('lado_a', 'lado_b')) & ((q.z + q.y * .6 + 20) % 1.5 < .5)) * .8), .04, tipo='liso'); T = capa(lambda q: mez(Q(q), c['negro'], ((q.z + 20) % 2 < .6) * .95), .03, tipo='liso'); N = capa(c['negro'], .03, tipo='liso')
    E_ = capa(lambda q: mez(mez(c['ojos'], c['ojos_cl'], ((q.i + q.j) % 2 == 0) * .3 + (q.b < -.4) * .4), hx('ffffff'), ((q.cara == 'frente') & (q.i == 1) & (q.j == 1)) * 1.0), .02, tipo='liso')

    def encaje(s, gi, a, b):
        def f(q):
            r, g, u, w = ovalo(q, s, a * math.cos(math.radians(gi)), a * math.sin(math.radians(gi)), a, b, gi); d = r < 1; fila = (np.floor(w * 1.3 + 30) + np.floor(u * .7 + 40)) % 2 == 0
            red = (np.abs((w * 1.3 + 30) % 1 - .5) < .3) & (np.abs((u * .7 + 40) % 1 - .5) < .36); col = mez(c['vena'], c['ala'], red * .95); col = mez(col, c['pinta'], ((u > a * .55) & (u < a * .85) & (w < -b * .1)) * 1.0); return col, d & ~(red & fila & (r < .8))
        return f
    al = []
    for l, s in (('right', -1), ('left', 1)):
        al += [ala(l + '_wing', s, .7, -1.5, -.8, (0, 6, -4), 10.5, -3, 5, encaje(s, -4, 5.1, 1.35)), ala(l + '_wing_low', s, .7, -1.45, .6, (0, -10, -2), 9.5, -2, 5, encaje(s, 6, 4.6, 1.6))]
    cab = P('head', (0, -.6, -2), cajas=[BC(0, -.7, -1.4, 1.75, 1.6, 1.4, M), BC(-.9, -1.1, -1.5, 1.6, 1.75, 1.6, E_), BC(.9, -1.1, -1.5, 1.6, 1.75, 1.6, E_)], hijos=[P('jaw', (0, .6, -.8), cajas=[BC(0, 0, -.5, 1, .5, .8, N)])])
    cola = P('tail', (0, -.5, 1.4), (-2, 0, 0), cajas=[BC(0, -.6, 0, 1.2, 1.2, 4.2, T)], hijos=[P('tail2', (0, 0, 4), cajas=[BC(0, -.5, 0, 1, 1, 4.2, T)], hijos=[P('tail3', (0, 0, 4), cajas=[BC(0, -.6, 0, 1.2, 1.1, 2.2, T), BC(0, -.2, 2, .8, .4, .8, N)])])])
    cuerpo = P('body', (0, 20.5, 0), (-6, 0, 0), cajas=[BC(0, -1.5, -2.1, 2.1, 2.4, 3.6, M)], hijos=[cab, cola] + al + patas_art(3, .6, .7, -1.7, .6, [-44, -14, 20], [1.7, 1.9, 2.1], 26, 68, (.4, .3), N, None, 20.5))
    return P('root', hijos=[cuerpo])
