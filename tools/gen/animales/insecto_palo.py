"""Insecto palo: una ramita que de repente se va andando."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='8a6642', cl='b08c62', os='5a3e24', nudo='4a321c', musgo='7a9a4a', brote='a8c86a', ojo='1a100a', linea='20140a')
TIPOS = [{}, dict(base='6a9a3e', cl='98c862', os='426a22', nudo='34541a', musgo='b8d87a', brote='e0f0a0', ojo='1a2008', linea='1c2a0c'), dict(base='9a9488', cl='c4beb0', os='68625a', nudo='4e4a42', musgo='a8c0a0', brote='d8e4c8', linea='2a2622'), dict(base='f0ece6', cl='ffffff', os='c4bab0', nudo='3a322c', musgo='d8d0c4', brote='fff8ec', ojo='3a2a20', linea='4a3a30')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def corteza(q):       # vetas a lo largo, nudos y algo de musgo
        r = mez(c['base'], c['cl'], (_h(q.i, q.j // 5, 0 * q.i, 5) > .6) * .8) + 0 * q.X[..., None]; r = mez(r, c['os'], (_h(q.i, q.j // 4, 0 * q.i, 8) > .78) * .7); r = mez(r, c['nudo'], ((q.cara != 'frente') & (np.floor(q.Z * 2) % 9 == 0)) * .7); return mez(r, c['musgo'], ((_h(q.i, q.j // 2, 0 * q.i, 12) > .88) & (q.cara == 'arriba')) * .9)
    ramita = lambda q: mez(mez(c['base'], c['cl'], (_h(q.i // 3, q.j, 0 * q.i, 5) > .6) * .8), c['nudo'], ((np.floor(np.abs(q.x) * 2) % 7 == 0)) * .8)
    M, Z = capa(corteza, .03, tipo='cuero'), capa(ramita, .02, tipo='liso'); B_ = capa(c['brote'], .02, tipo='liso')
    ant = lambda l, s: P(l + '_antenna', (s * .35, -.5, -1.6), (-14, -s * 12, 0), cajas=[BC(0, -.15, -4.6, .3, .3, 4.7, Z)])
    cab = P('head', (0, -.1, -7.5), cajas=[BC(0, -.75, -2, 1.5, 1.4, 2.25, con_ojos(M, 'cuenta', t['ojo'], t['linea'], 0, 0))], hijos=[ant('right', -1), ant('left', 1)])
    rabo = P('tail', (0, 0, 4), cajas=[BC(0, -.65, -.3, 1.3, 1.3, 5.75, M), BC(.4, -1.3, 2.2, .4, .9, .4, B_)], hijos=[P('tail_tip', (0, 0, 5.25), cajas=[BC(0, -.5, -.25, 1, 1, 4.25, M), BC(-.35, -.3, 3.75, .3, .4, 1.1, M), BC(.35, -.3, 3.75, .3, .4, 1.1, M)])])
    y0 = 17.5
    cuerpo = P('body', (0, y0, 0), cajas=[BC(0, -.7, -7.75, 1.25, 1.25, 6, M), BC(0, -.8, -2, 1.5, 1.5, 6.25, M), BC(-.5, -1.4, -4.2, .4, .9, .4, B_), BC(.5, -1.5, 1, .4, .9, .4, B_)], hijos=[cab, rabo] + patas_art(3, .6, .1, [-6.4, -2.1, 1.6][0], 3.9, [-52, -8, 40], [5.4, 5, 5.6], 34, 66, (.5, .38), Z, None, y0))
    return P('root', hijos=[cuerpo])
