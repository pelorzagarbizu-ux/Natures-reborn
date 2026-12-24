"""Ciervo almizclero: sin cuernos y con colmillos de vampiro."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='5e4838', lomo='42322a', claro='846a52', mota='b89a78', blanco='e8dcc8', nariz='140e0c', pata='6e5442', casco='1c1614', ojo='1a0e0a', linea='0c0806', ore='c8b09c', diente='fffaec')
TIPOS = [{}, dict(piel='8a6244', lomo='66462e', claro='ae8662', mota='dcb48a', pata='9a704e'), dict(piel='6c6a66', lomo='504e4c', claro='92908a', mota='c4c0b8', pata='7e7a74'), dict(piel='dccfba', lomo='c6b69c', claro='eee4d2', mota='ffffff', blanco='ffffff', pata='e6dac4', nariz='b07c74', linea='6e5a46')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):        # pelo basto con motas en fila
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + 1.2 * ruido(q.X * .5, 0, q.Z * .5, 3), 10.5, 13)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .55); mo = (_h(q.i // 2, q.j // 2, 0 * q.i, 15) > .8) & ((q.i // 2 + q.j // 2) % 2 == 0) & (L > -3); r = mez(r, c['mota'], mo * .8); return mez(r, c['blanco'], (V > 18.2) * .6)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 16, 18.5)); rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1)), c['claro'], (q.y > .6) * .5)

    def pecho(q):         # dos franjas blancas por la garganta
        r = mez(c['piel'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .5); x = np.abs(q.x); return mez(r, c['blanco'], ((q.cara == 'frente') & (x > .5) & (x < 1.3)) * .95)
    pc, pp, R, Cu = capa(pelaje, .2, dientes=.8), capa(pierna, .07), capa(rostro, .08), capa(pecho, .16, dientes=.4); D = capa(c['diente'], .02, tipo='liso')
    # la grupa mas alta que la cruz
    cuerpo = P('body', (0, 14, 0), (6, 0, 0), cajas=[BC(0, -2.9, -5.5, 5, 6, 5.5, pc), BC(0, -3.9, -.5, 5.75, 7, 6, pc)], hijos=[P('tail', (0, -2, 5.25), (20, 0, 0), cajas=[BC(0, -.2, -.4, 1.25, 1.75, .8, pc)])])
    ore = oreja(c['piel'], c['ore'], c['lomo']); colm = lambda s: BC(s * 1.15, .6, -4.7, .5, 2.75, .6, D)
    cabeza = P('head', (0, -4.6, -.2), cajas=[BC(0, -2.9, -3.25, 4, 4.1, 4.25, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 2)), BC(0, -.75, -5.6, 2.4, 2.25, 2.6, hocico(lambda q: mez(c['piel'], c['blanco'], (q.b > .1) * .7), c['nariz'], c['linea'], 1, .75)), colm(-1), colm(1)],
               hijos=[P('jaw', (0, 1.1, -2.6), cajas=[BC(0, .1, -2.6, 1.6, .7, 3, boca(c['blanco']))])] + orejas(1.6, -2.1, .2, lambda l: [BC(0, -3.5, -.5, 2, 3.75, 1, ore)], 30, 14))
    nuca = P('neck', (0, 13, -4.6), (26, 0, 0), cajas=[BC(0, -5, -1.5, 3, 6.5, 3.4, Cu)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .3)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 16, -4), cajas=[BC(0, -2, -1.25, 2, 4.4, 2.6, pc), BC(0, 2.1, -.7, 1.3, 4.75, 1.4, pp), BC(0, 6.75, -1.1, 1.7, 1.25, 2, cas)])
    tras = lambda n, x: P(n, (x, 15.25, 4), cajas=[BC(0, -2.6, -1.9, 2.5, 5.5, 4, pc), BC(0, 2.6, -.2, 1.3, 5, 1.4, pp), BC(0, 7.5, -.6, 1.7, 1.25, 2, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 1.5, 1.6))
