"""Dragón volador: lagartija con planeador incorporado."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a7a62', cl='b0a084', os='5a4c3a', vientre='d8d0b8', mota='5a8a7a', vela='e8842a', vela_cl='f8c04a', negro='2a1c18', papada='f4d83a', ojo='e0a040', linea='1a120c', garra='3a3028')
TIPOS = [{}, dict(piel='5e7a5a', cl='84a47c', os='3c5238', vientre='c8dcb8', mota='3a6a8a', vela='2a8ad0', vela_cl='7ad0f0', negro='16243a', papada='f0f4f0'), dict(piel='6a4a44', cl='90685e', os='46302c', vientre='dcb8a4', mota='8a3a4a', vela='c8304a', vela_cl='f07a7a', negro='2c1018', papada='f8a03a'), dict(piel='e4dcd0', cl='f8f4ec', os='c4b8a8', vientre='ffffff', mota='d0b8d8', vela='e0b0e8', vela_cl='f8e0fb', negro='a884b8', papada='fce8a0', ojo='d0506a', linea='7a6a70', garra='b0a090')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def corteza(q):      # color de corteza con liquen
        V, L, S = desplegar(q); r = mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .55) * .7); r = mez(r, c['os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .7) * .8); r = mez(r, c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 13) > .84) * .8); r = mez(r, c['os'], ((q.z + 40) % 2.4 < .8) * .7) if 'tail' in q.pieza else r; r = mez(r, c['vientre'], suave(V, 21.6, 22.2) * (q.pieza == 'body') * .9); return esc(q, r, c['os'], c['cl'], 2, .16)

    def membrana(q):     # costillas negras y manchas sobre la tela
        k = suave(q.b, -1, 1) if 'tip' not in q.pieza else 1; r = mez(c['vela'], c['vela_cl'], suave(np.abs(q.c), .1, .9) * .7); r = mez(r, c['negro'], ((q.i % 4 == 0) | ((_h(q.i // 3, q.j // 2, 0 * q.i, 6) > .8) & (q.b < .5))) * .8); a = 1.0 + 0 * q.X
        if 'tip' in q.pieza:
            r = mez(r, c['negro'], (np.abs(q.b - .55) < .14) * .9); a = (q.b < 1 - .75 * q.c ** 2 + .1 * (q.i % 4 == 0)) * 1.0
        return r, a
    M, R = capa(corteza, .04, tipo='cuero'), capa(lambda q: mez(corteza(q), c['vientre'], (q.y > .5) * .6), .04, tipo='cuero')

    def vela(n, s):
        return P(n + '_sail', (s * 1.4, -.75, -.25), (0, 0, s * -4), cajas=[B((0 if s > 0 else -.15, 0, -2.5), (.15, 2.75, 6), membrana)], hijos=[P(n + '_sail_tip', (0, 2.7, 0), (0, 0, s * 176), cajas=[B((.05 if s > 0 else -.2, 0, -2.5), (.15, 3.25, 6), membrana)])])
    cuerpo = P('body', (0, 20.75, 0), cajas=[BC(0, -1.1, -3.5, 2.75, 2.4, 3.75, M), BC(0, -1.1, 0, 2.9, 2.5, 3.75, M)], hijos=[vela('right', -1), vela('left', 1), P('tail', (0, -.1, 3.5), (-2, 0, 0), cajas=[BC(0, -.7, -.25, 1.5, 1.4, 4.5, M)], hijos=[P('tail_mid', (0, .05, 4), cajas=[BC(0, -.5, -.25, 1, 1, 5, M)], hijos=[P('tail_tip', (0, .05, 4.5), cajas=[BC(0, -.35, -.25, .7, .7, 5.5, M)])])])])
    papada = P('dewlap', (0, 1, -2), (64, 0, 0), cajas=[BC(0, 0, -1, .25, 2.4, 2.1, capa(lambda q: mez(c['papada'], c['vela'], (q.b > .5) * .4), .02, tipo='liso'))])
    cabeza = P('head', (0, 20, -3.4), cajas=[BC(0, -1.4, -2.6, 2.75, 2.4, 3, con_ojos(R, 'chico', t['ojo'], t['linea'], 0, 1)), BC(0, -.5, -3.75, 1.9, 1.4, 1.5, R)], hijos=[papada, P('jaw', (0, .8, -.4), cajas=[BC(0, .05, -3.1, 1.9, .6, 3.4, boca(c['vientre']))])])
    D_, T = pata(corteza, c['os'], c['garra'], .95, .8, 1.75, 1.5), pata(corteza, c['os'], c['garra'], 1.1, .8, 2, 1.6)
    return P('root', hijos=[cuerpo, cabeza] + patas((D_, 1.25, 21, -2.6), (T, 1.25, 21, 2.6)))
