"""Cecilia: ni lombriz ni serpiente; un anfibio con anillos que vive bajo tierra."""
from animales.ofidio import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='5c5c86', cl='7e7eaa', os='3e3e60', vientre='a4a4c0', vientre_os='8282a0', anillo='e4d884', ojo='2a2a40', linea='22223a', boca='d8a0a8')
TIPOS = [{}, dict(lomo='d08ca4', cl='eab0c2', os='a8667e', vientre='f2ccd8', vientre_os='d8a4b4', anillo='f6dce4', linea='7a4056'), dict(lomo='3c3a40', cl='5a5862', os='242228', vientre='727080', vientre_os='565464', anillo='8a8894', linea='121014'),
         dict(lomo='4e9490', cl='74bcb4', os='326a68', vientre='a8d4cc', vientre_os='80b0a8', anillo='f0e078', linea='1a3a3a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def dib(q, l):
        r = mez(c['lomo'], c['cl'], ((q.cara == 'arriba') & (np.abs(q.x) < .6)) * .7 + (_h(q.i, q.j, 0 * q.i, 3) > .8) * .4) + 0 * q.X[..., None]; g = l % 1.25; r = mez(r, c['os'], (g < .5) * .85); return mez(r, c['anillo'], ((np.floor(l / 1.25) % 4 == 0) & (g >= .5) & (g < 1)) * .75)
    c['vientre_'] = c['vientre']
    rostro = lambda q: mez(mez(c['lomo'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .55) * .6), c['vientre'], ((q.b > .5) & (q.cara != 'arriba')) * .9 + (q.cara == 'abajo') * 1.0)
    R = capa(rostro, .03, tipo='liso')
    cabeza = P('head', (0, 0, -2.6), cajas=[BC(0, -1.5, -2.25, 3, 2.25, 2.75, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 0)), BC(0, -.9, -3.5, 2.25, 1.6, 1.5, capa(lambda q: mez(rostro(q), c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .6) < .3) & (q.j == 1)) * .9), .03, tipo='liso'))],
               hijos=[P('jaw', (0, .7, -.5), cajas=[BC(0, -.05, -2.75, 2.25, .7, 3, boca(c['vientre']))])])
    g = lambda u: 2.5 + .7 * np.sin(np.pi * min(1, u * .9 + .15)) - .7 * max(0, u - .8) / .2
    return ofidio(c, t, 7, 2.6, g, lambda u: .92 * g(u), dib, cabeza, c['vientre'])
