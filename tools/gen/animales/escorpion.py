"""Escorpion: pinzas de boxeador y un signo de interrogacion con veneno."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='d09c48', cl='eec478', os='946628', junta='6a4418', pinza='dca850', pata='e4b868', aguijon='3a2410', bulbo='e08a30', ojo='140c06', linea='140c06', tenaza='7a4c1c')
TIPOS = [{}, dict(base='34343f', cl='565a70', os='1c1c24', junta='101014', pinza='2c2c38', pata='4a4a58', aguijon='7a3018', bulbo='4a3a34', tenaza='16161c', ojo='8a8aa0'), dict(base='ead47a', cl='fdf0ac', os='b89c44', junta='8e7630', pinza='f2de8a', pata='fbeaa8', aguijon='6a4a1c', bulbo='e0b840', tenaza='a88a3a'),
         dict(base='52663a', cl='7a9054', os='323f20', junta='1e2712', pinza='4a6034', pata='7a8c54', aguijon='2a1c0c', bulbo='8a7a34', tenaza='28341a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os')
    placas = lambda q: mez(Q(q), c['junta'], ((q.cara in ('arriba', 'lado_a', 'lado_b')) & ((q.z + 20) % 1.75 < .5)) * .9)
    M, S, N, T_ = capa(placas, .03, tipo='liso'), capa(Q, .03, tipo='liso'), capa(quitina(c, 'pinza', 'cl', 'os'), .03, tipo='liso'), capa(lambda q: mez(c['pata'], c['os'], suave(np.abs(q.x), 1.2, .2) * .7), .03, tipo='liso'); G = capa(c['tenaza'], .03, tipo='liso')

    def pinza(l, s):
        mov = P(l + '_pincer', (s * .9, -.1, -3.1), (0, 0, 0), cajas=[BC(s * .25, -.6, -3, .9, 1.25, 3.25, N), BC(-s * .05, -.45, -3.5, .75, .9, .9, G)])
        mano = P(l + '_hand', (0, 0, -3.4), (0, s * 62, 0), cajas=[BC(0, -1.4, -3.5, 3.25, 2.75, 3.75, N), BC(-s * .9, -.75, -6.25, 1, 1.4, 3, N), BC(-s * .6, -.5, -6.75, .75, 1, .9, G)], hijos=[mov])
        return P(l + '_claw', (s * 1.9, .1, -2.75), (0, -s * 52, 0), cajas=[BC(0, -.75, -3.75, 1.4, 1.4, 4, S)], hijos=[mano])
    cab = P('head', (0, -.1, -2.75), cajas=[BC(0, -1.4, -1.75, 4, 2.4, 2, con_ojos(S, 'ave', t['ojo'], t['linea'], 1, 0)), BC(-.75, .2, -2.6, .9, .9, 1.1, G), BC(.75, .2, -2.6, .9, .9, 1.1, G)])
    u = lambda n, y, z, r, a, l, h: P(n, (0, y, z), (r, 0, 0), cajas=[BC(0, -a * .45, -.3, a, a * .9, l + .3, S)], hijos=h)
    agu = P('stinger', (0, 0, 2.9), (62, 0, 0), cajas=[BC(0, -1.1, -.2, 2, 2, 2.4, capa(quitina(dict(c, b=c['bulbo']), 'b', 'cl', 'os'), .03, tipo='liso')), BC(0, -.1, 1.9, .9, .9, 1.4, capa(c['aguijon'], .02, tipo='liso')), BC(0, .5, 2.9, .6, .75, .75, capa(c['aguijon'], .02, tipo='liso'))])
    rabo = u('tail', -.4, 6.4, 34, 2.4, 2.75, [u('tail2', 0, 2.6, 34, 2.2, 2.75, [u('tail3', 0, 2.6, 40, 2.1, 2.9, [u('tail4', 0, 2.7, 44, 2, 3.1, [agu])])])])
    cuerpo = P('body', (0, 20.25, 0), cajas=[BC(0, -1.6, -3, 5, 2.9, 4, S), BC(0, -1.75, .75, 5.5, 3.1, 4, M), BC(0, -1.4, 4.5, 4, 2.5, 2.25, M)], hijos=[cab, rabo, pinza('right', -1), pinza('left', 1)] + patas_art(4, 2.2, .3, -1.9, 1.35, [-34, -8, 16, 40], [3, 3.1, 3.3, 3.5], 34, 62, (.95, .75), T_, None, 20.25))
    return P('root', hijos=[cuerpo])
