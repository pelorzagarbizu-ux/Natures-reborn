"""Narval: un colmillo en espiral pegado a un torpedo con lunares."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='7e868c', cl='a4acb0', os='5c646a', mota='34393e', panza='f0efea', panza_os='cfcfca', marfil='f6eed8', marfil_os='c4b48c', ojo='1a1614', linea='14181c', boca='b87a80')
TIPOS = [{}, dict(lomo='c0c4c6', cl='dcdfe0', os='a0a6aa', mota='767c82', panza='f8f8f4'),
         dict(lomo='566a7c', cl='6e8496', os='3e5062', mota='42566a', panza='b4c2cc', panza_os='94a4b0', marfil='e8e0cc'),
         dict(lomo='f0eee8', cl='fdfcf8', os='d4d0c8', mota='ccc6bc', panza='fffdf8', panza_os='e8e2da', ojo='8a4048', linea='b0a4a0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); dens = (.62, .8, .9, .86)[SEMILLA[0] // 13]

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['cl'], suave(ruido(q.X * .3, q.Y * .3, q.Z * .3, 5), .5, .75) * .7); m = _h(q.i // 2, q.j // 2, 0 * q.i, 4) + suave(V, 14, 22) * .5; r = mez(r, c['mota'], (m < 1 - dens + .12 * suave(V, 15, 11)) * .9)
        b = suave(V + .8 * np.sin(L * .6), 18, 19.4); return mez(r, mez(c['panza'], c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .94) * .5), b)
    espiral = lambda q: mez(c['marfil'], c['marfil_os'], ((np.floor(-q.z * 2 + (q.i if q.cara in ('arriba', 'abajo') else q.j) * 1.0) % 4 == 0)) * .85)
    aleta = lambda q: mez(mez(c['lomo'], c['os'], suave(np.abs(q.a), .5, 1) * .7), c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .8) * .6)
    M, F, T = capa(piel, .03, tipo='liso'), capa(aleta, .03, tipo='liso'), capa(espiral, .02, tipo='liso')
    sonrisa = capa(lambda q: mez(piel(q), c['mota'], ((q.cara in ('frente', 'lado_a', 'lado_b')) & (q.j == q.h - 2)) * .8), .03, tipo='liso')
    colmillo = P('tusk', (-1, 1, -6.4), (-3, 1.5, 0), cajas=[BC(0, -.9, -8, 1.75, 1.75, 8.25, T), BC(0, -.65, -15.25, 1.25, 1.25, 7.5, T), BC(0, -.4, -20.5, .75, .75, 5.5, T)])
    cabeza = P('head', (0, -.25, -6), cajas=[BC(0, -3.75, -5, 8.75, 7.75, 6, ojos_l(M, t['ojo'], t['linea'], 5, 6)), BC(0, -3.1, -6.75, 6.75, 5, 2.25, sonrisa)], hijos=[colmillo, P('jaw', (0, 2, -2), cajas=[BC(0, -.25, -4.4, 5, 1.6, 4.5, boca(c['panza']))])])
    cresta = P('dorsal', (0, -4.5, 3), cajas=[BC(0, -.6, -3, 1, 1, 7.5, F)])
    return P('root', hijos=[P('body', (0, 17.25, 0), cajas=[BC(0, -4.75, -6.75, 10.5, 9.75, 8.25, M), BC(0, -4.35, 1.25, 9.25, 8.75, 6.5, M)], hijos=[cabeza, cresta, cola(-.25, 7.5, (7, 6.75, 6), (4.25, 4.5, 5.5), (6.75, 4, 1), M, F, 12)] + aletas(4.75, 3.1, -4.75, 5.25, 3.75, 1, F, 26, 20))])
