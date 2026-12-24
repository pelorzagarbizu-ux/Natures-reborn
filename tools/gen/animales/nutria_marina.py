"""Nutria marina: un peluche mojado que siempre lleva la herramienta encima."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
OCULTAR = ('stone', 'clam')
BASE = dict(piel='5a3e2c', lomo='3e2a1e', claro='7a583e', cara='e0c8a4', cara_os='b8986e', pata='2e2018', nariz='1a1210', ojo='140c0a', linea='120a08', piedra='8a8c90', piedra_cl='b0b2b6', concha='c88a6a', concha_cl='f0c8a8')
TIPOS = [{}, dict(piel='4a3a34', lomo='322622', claro='685248', cara='f4ead8', cara_os='ccb89c', pata='221a16'), dict(piel='8a5a36', lomo='6a4226', claro='aa7a50', cara='f4d8a8', cara_os='d0a870', pata='4a2e1c'), dict(piel='e4d8c8', lomo='d0c0ac', claro='f8f0e4', cara='fffaf0', cara_os='ecdcc4', pata='b8a08c', nariz='c88a84', linea='7a665a', ojo='5a3a3a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):        # pelo tupidisimo, en mechones mojados
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 15.5, 18)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .72) * .55); return mez(r, c['lomo'], (_h(q.i // 2, q.j // 3, 0 * q.i, 9) > .82) * .5)

    def rostro(q):        # la cara clara, como empolvada
        r = mez(c['cara'], c['cara_os'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .6); return mez(r, c['piel'], (q.cara == 'detras') * 1.0)
    pc, R = capa(pelaje, .16, dientes=.8), capa(rostro, .1, dientes=.4); N = capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 20.5, 22)), .06); T = capa(lambda q: mez(c['piel'], c['lomo'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .6), .1)
    pie_ = capa(lambda q: mez(c['pata'], c['claro'], ((q.cara == 'arriba') & (q.i % 3 == 0)) * .4), .04, tipo='cuero')
    piedra = P('stone', (0, 3.4, -2.3), cajas=[BC(0, -.5, -1.4, 3.25, 1.4, 2.75, capa(lambda q: mez(c['piedra'], c['piedra_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 4) > .5) * .7), .03, tipo='liso'))])
    almeja = P('clam', (0, 5.4, -3.2), cajas=[BC(0, -.7, -1.1, 2.5, 1.25, 2, capa(lambda q: mez(c['concha'], c['concha_cl'], (q.i % 2 == 0) * .7), .03, tipo='liso'))])
    cuerpo = P('body', (0, 18.75, 0), cajas=[BC(0, -3.25, -6.75, 6.75, 6.4, 6.5, pc), BC(0, -3.5, -.5, 7.5, 7, 7.5, pc)], hijos=[piedra, almeja, P('tail', (0, -.4, 6.5), (-8, 0, 0), cajas=[BC(0, -1.1, -.5, 3.5, 2.25, 3.75, T)], hijos=[P('tail_mid', (0, 0, 3), cajas=[BC(0, -.9, -.25, 3, 1.9, 3.5, T)], hijos=[P('tail_tip', (0, 0, 3), cajas=[BC(0, -.75, -.25, 2.25, 1.5, 2.75, T)])])])])
    ore = oreja(c['cara_os'], c['piel'], c['cara_os']); big = [B((-4.6 if s < 0 else 1.6, .2 + .6 * k, -6.4), (3, .12, .12), capa('fffaf0' if 0 else c['cara'], .01, tipo='liso')) for s in (-1, 1) for k in (0, 1)]
    cabeza = P('head', (0, 17.25, -6.5), cajas=[BC(0, -3.25, -4.5, 6.25, 5.5, 5.25, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 2)), BC(0, -.6, -6.25, 4, 2.6, 2.25, hocico(c['cara'], c['nariz'], c['linea'], 1.25, 1)), BC(-1.6, .1, -6.4, 1.6, 1.6, 1, R), BC(1.6, .1, -6.4, 1.6, 1.6, 1, R)] + big, hijos=orejas(2.9, -1.5, -1.4, lambda l: [BC(0, -.9, -.5, 1.1, 1.1, .9, ore)], 30))
    del_ = lambda n, x: P(n, (x, 20.5, -4.25), cajas=[BC(0, -1.5, -1.1, 2.4, 3, 2.4, N), BC(0, 1.25, -.9, 1.9, 1.5, 1.9, N), pie(3.5, 2.1, 2.4, -1.4, 1, c['pata'], c['pata'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 20.75, 5), cajas=[BC(0, -1.75, -1.6, 2.75, 3, 3.25, N), BC(0, 1, -.9, 2.25, 1.75, 2.25, N), pie(3.25, 3.6, 5.5, -2.6, 1, c['pata'], c['pata'] * .5, 4)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.25, 2.4))
