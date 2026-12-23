"""Bogavante: dos pinzas distintas, una para cortar y otra para machacar."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='2c4a7a', cl='5a86c0', os='16284a', junta='0e1a34', pinza='345690', borde='e08a4a', pata='c86a3a', vientre='e0a06a', antena='d8502c', diente='f8ecd8', ojo='0a0a10', linea='000000')
TIPOS = [{}, dict(base='8a3a20', cl='c06a3c', os='54200e', junta='381408', pinza='9a4426', borde='f0b060', pata='b0502a', vientre='e8a870', antena='e06a34'), dict(base='4a5a34', cl='7a8c54', os='2a361c', junta='1a2410', pinza='566a3c', borde='d8b050', pata='8a6a34', vientre='d8c890', antena='a84a24'), dict(base='e8e4f0', cl='ffffff', os='b8b0cc', junta='9088b0', pinza='f0ecf8', borde='c8b8f0', pata='d8d0ec', vientre='fbf8ff', antena='c8a8e0', diente='fffaf0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os', .6)
    cora = lambda q: mez(mez(Q(q), c['cl'], (_h(q.i, q.j, 0 * q.i, 12) > .86) * .7), c['borde'], ((q.cara in ('lado_a', 'lado_b')) & (q.j >= q.h - 2)) * .7); arete = lambda q: mez(mez(Q(q), c['junta'], ((q.cara in ('arriba', 'lado_a', 'lado_b')) & (q.c > .6)) * .9), c['borde'], ((q.cara in ('lado_a', 'lado_b')) & (q.b > .4)) * .8)
    C_, S, N = capa(cora, .03, tipo='liso'), capa(arete, .03, tipo='liso'), capa(lambda q: mez(mez(quitina(c, 'pinza', 'cl', 'os', .6)(q), c['borde'], suave(-q.c, .3, 1) * .6), c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 7) > .82) * .7), .03, tipo='liso'); T_ = capa(lambda q: mez(c['pata'], c['base'], suave(np.abs(q.x), 1.6, .4) * .8), .03, tipo='liso'); D = capa(c['diente'], .02, tipo='liso'); Y = capa(lambda q: mez(c['antena'], c['os'], (np.floor(q.z * 1.2) % 2 == 0) * .4), .02, tipo='liso'); O = lambda q: (np.broadcast_to(c['ojo'], q.X.shape + (3,)).astype(float) if q.cara != 'frente' else mez(c['ojo'], hx('ffffff'), ((q.i == 0) & (q.j == 0)) * 1.0), None)

    def pinza(l, s, g):   # g: gordura (machacadora o cortadora)
        dientes = [BC(-s * .15, -.35, -1 - .9 * k, .5, .7, .5, D) for k in range(3)]
        mov = P(l + '_pincer', (-s * .85 * g, -.1, -3.1), cajas=[BC(-s * .2, -.6 * g, -3.6, .95 * g, 1.2 * g, 3.8, N)] + dientes)
        mano = P(l + '_hand', (0, 0, -3), (0, s * 34, 0), cajas=[BC(0, -1.1 * g, -3.5, 3 * g, 2.2 * g, 3.9, N), BC(s * .7 * g, -.75 * g, -6.9, 1.35 * g, 1.5 * g, 3.75, N), BC(s * .55 * g, -.4, -7.4, .8, .8, .8, D)], hijos=[mov])
        return P(l + '_claw', (s * 1.5, .3, -4.4), (6, -s * 44, 0), cajas=[BC(0, -.6, -3.4, 1.3, 1.3, 3.75, T_)], hijos=[mano])
    ojo = lambda l, s: P(l + '_eye', (s * .95, -1, -1.4), (0, 0, s * 14), cajas=[BC(0, -.9, -.4, .55, 1.1, .6, C_), BC(0, -1.5, -.6, 1.05, 1, 1, O)])
    ant = lambda l, s: P(l + '_antenna', (s * 1.2, -.3, -1.7), (-38, -s * 24, 0), cajas=[BC(0, -.25, -3.6, .5, .5, 3.8, Y)], hijos=[P(l + '_antenna_mid', (0, 0, -3.5), (-26, -s * 8, 0), cajas=[BC(0, -.18, -4.5, .38, .38, 4.6, Y)], hijos=[P(l + '_antenna_tip', (0, 0, -4.4), (-34, 0, 0), cajas=[BC(0, -.13, -4.5, .28, .28, 4.6, Y)])])])
    cab = P('head', (0, -.3, -4.4), cajas=[BC(0, -1.4, -1.9, 2.75, 2.6, 2.4, C_), BC(0, -1.3, -3.6, .7, .7, 2, C_), BC(-.6, .7, -2.5, .6, 1, .9, T_), BC(.6, .7, -2.5, .6, 1, .9, T_)], hijos=[ojo('right', -1), ojo('left', 1), ant('right', -1), ant('left', 1)])
    seg = lambda n, z, a, h: P(n, (0, 0, z), (-4, 0, 0), cajas=[BC(0, -a * .4, -.3, a, a * .78, 2.6, S)], hijos=h)
    hoja = lambda n, x, g: P(n, (x, 0, 1.6), (0, g, 0), cajas=[BC(0, -.25, -.2, 1.5, .5, 2.9, capa(lambda q: mez(Q(q), c['borde'], (q.c > .55) * .9), .03, tipo='liso'))])
    rabo = seg('tail', 4, 3.75, [seg('tail_a', 2.3, 3.5, [seg('tail_b', 2.3, 3.2, [seg('tail_c', 2.3, 2.75, [hoja('fan0', 0, 0), hoja('fan1', -1, -26), hoja('fan2', 1, 26), hoja('fan3', -1.5, -54), hoja('fan4', 1.5, 54)])])])])
    cuerpo = P('body', (0, 20.5, 0), cajas=[BC(0, -2, -4.6, 3.75, 3.5, 4.75, C_), BC(0, -2.1, 0, 4, 3.75, 4.25, C_)], hijos=[cab, rabo, pinza('right', -1, 1.45), pinza('left', 1, 1.1)] + patas_art(4, 1.5, .8, -2.75, 1.5, [-26, -6, 14, 34], [2.6, 2.8, 2.8, 2.6], 30, 66, (.75, .55), T_, None, 20.5))
    return P('root', hijos=[cuerpo])
