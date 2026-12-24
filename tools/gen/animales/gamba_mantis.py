"""Gamba mantis: arcoíris con puños de boxeador."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='2e9a5a', cl='6ad894', os='17603a', junta='0e4a3a', azul='2a7ae0', rojo='e0402a', naranja='f48a2a', pata='f0a03a', club='e84a30', club_cl='ff9a6a', club_os='9a2018', ojo_f='c888e8', ojo_cl='f4d8fc', linea='1a0a24', mota='1a2a30', abanico='e04a30')
TIPOS = [{}, dict(base='d8843a', cl='f4b46c', os='9a5420', junta='7a3a14', azul='3ab8c8', rojo='c83a3a', naranja='f8d05a', pata='e8b060', club='3a9ad8', club_cl='8ad4f8', club_os='1e5a8a', abanico='3aa8c0'), dict(base='4a4ac0', cl='8a8af0', os='2a2a7a', junta='1c1c58', azul='30d0c0', rojo='e83a90', naranja='f0a0e0', pata='a088f0', club='f03a80', club_cl='ff90c0', club_os='90184a', abanico='e84aa0'), dict(base='f0e0ec', cl='ffffff', os='ccb0c8', junta='b898b4', azul='b8d8f8', rojo='f8b0b8', naranja='fcdcb8', pata='f8d8d0', club='f8a8b8', club_cl='ffe0e6', club_os='d07a90', ojo_f='f0b0c8', linea='8a5a78', mota='c8a0c0', abanico='f8c0d0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os', .7)
    arete = lambda q: mez(mez(mez(Q(q), c['junta'], ((q.c > .6) & (q.cara != 'abajo')) * .9), c['rojo'], ((q.cara in ('lado_a', 'lado_b')) & (q.b > .3)) * .8), c['azul'], ((q.cara == 'arriba') & (np.abs(np.abs(q.a) - .7) < .16) & (q.c < .4)) * .9)

    def cora(q):          # motas de leopardo en los costados
        r = Q(q); return mez(mez(r, c['azul'], ((q.cara == 'arriba') & (np.abs(q.a) < .22)) * .8), c['mota'], ((q.cara in ('lado_a', 'lado_b')) & (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .55)) * .85)
    S, C_ = capa(arete, .03, tipo='liso'), capa(cora, .03, tipo='liso'); L_ = capa(lambda q: mez(c['pata'], c['naranja'], suave(np.abs(q.x), 1, 3) * .8), .03, tipo='liso'); K_ = capa(lambda q: mez(mez(c['club'], c['club_cl'], ((_h(q.i, q.j, 0 * q.i, 4) > .8) | (q.j == 0)) * .8), c['club_os'], (q.cara == 'abajo') * .7), .03, tipo='liso'); Br = capa(lambda q: mez(c['azul'], c['base'], suave(q.c, -.4, .8)), .03, tipo='liso'); Y = capa(c['naranja'], .02, tipo='liso')

    def globo(q):         # ojo de caramelo con una banda en medio
        r = mez(c['ojo_f'], c['ojo_cl'], (_h(q.i, q.j, 0 * q.i, 3) > .6) * .6)
        if q.cara == 'frente':
            r = mez(r, c['linea'], (np.abs(q.b) < .34) * 1.0); r = mez(r, hx('ffffff'), ((q.j == 0) & (q.i == 0)) * 1.0)
        return r, None
    ojo = lambda l, s: P(l + '_eye', (s * 1.0, -1, -1.6), (0, 0, s * 26), cajas=[BC(0, -1.4, -.35, .7, 1.6, .7, capa(c['azul'], .03, tipo='liso')), BC(0, -3.1, -.9, 1.6, 1.9, 1.6, globo)])

    def maza(l, s):       # el brazo plegado: antebrazo hacia delante y la maza recogida debajo
        pin = P(l + '_pincer', (0, 0, -2.9), (0, 0, 0), cajas=[BC(0, -.25, -1.9, .5, .5, 2, Y)])
        mano = P(l + '_hand', (0, 0, -3.1), (128, 0, 0), cajas=[BC(0, -.75, -3, 1.6, 1.5, 3.2, K_), BC(0, -1, -.75, 2.1, 2, 1.75, K_)], hijos=[pin])
        return P(l + '_claw', (s * 1.75, 1, -3.6), (-22, -s * 8, 0), cajas=[BC(0, -.7, -3.2, 1.3, 1.4, 3.7, Br)], hijos=[mano])
    esc_ = lambda l, s: P(l + '_scale', (s * 1.2, .3, -2), (0, -s * 40, s * 10), cajas=[BC(0, -.12, -3, 1.75, .25, 3.2, capa(lambda q: mez(c['naranja'], c['rojo'], (np.abs(q.a) > .6) * .8), .02, tipo='liso'))])
    ant = lambda l, s: P(l + '_antenna', (s * .5, -.5, -2.2), (-34, -s * 20, 0), cajas=[BC(0, -.15, -5, .35, .35, 5.2, Y)])
    cab = P('head', (0, -.2, -3.5), cajas=[BC(0, -1.3, -2.1, 2.75, 2.5, 2.4, C_), BC(0, -1.1, -2.9, 1.5, 1.5, 1, Br)], hijos=[ojo('right', -1), ojo('left', 1), esc_('right', -1), esc_('left', 1), ant('right', -1), ant('left', 1)])
    seg = lambda n, z, a, h: P(n, (0, 0, z), (-2, 0, 0), cajas=[BC(0, -a * .36, -.3, a, a * .7, 2.5, S)], hijos=h)
    hoja = lambda n, x, g: P(n, (x, 0, 1.6), (0, g, 0), cajas=[BC(0, -.25, -.2, 1.5, .5, 2.9, capa(lambda q: mez(mez(c['abanico'], c['azul'], (np.abs(q.c - .3) < .25) * .9), c['cl'], (q.c > .8) * .8), .03, tipo='liso'))])
    rabo = seg('tail', 4, 3.6, [seg('tail_a', 2.2, 3.75, [seg('tail_b', 2.2, 3.75, [seg('tail_c', 2.2, 3.5, [hoja('fan0', 0, 0), hoja('fan1', -1.2, -30), hoja('fan2', 1.2, 30), hoja('fan3', -1.8, -62), hoja('fan4', 1.8, 62)])])])])
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -1.75, -3.6, 3.25, 3, 4, C_), BC(0, -1.5, .2, 3.4, 2.75, 4, S)], hijos=[cab, rabo, maza('right', -1), maza('left', 1)] + patas_art(3, 1.4, .8, -1, 1.7, [-14, 4, 22], 2.2, 28, 68, (.7, .5), L_, None, 20))
    return P('root', hijos=[cuerpo])
