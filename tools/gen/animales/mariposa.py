"""Mariposa: dos vidrieras con patas."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(cuerpo='1c1a1e', cl='3a363e', os='0e0c10', punto='f4f0e8', a1='e87a1c', a2='f6a83a', borde='1a1416', lunar='fbf6ea', baja='ea8424', ojo='0a0808', linea='0a0808', vena=1)
TIPOS = [{}, dict(a1='1e6ae0', a2='5ab4fa', borde='0e1226', lunar='cfe6ff', baja='2a7cea', vena=0), dict(a1='f4d83c', a2='fcf08a', borde='221c14', lunar='4a8ae0', baja='f4dc4a', vena=2), dict(a1='f6eef2', a2='ffffff', borde='c86a9a', lunar='7a3a6a', baja='f2d4e2', vena=0, cuerpo='6a5a62', cl='9a8a92', os='4a3e44')]


def modelo():
    v = dict(BASE, **TIPOS[SEMILLA[0] // 13])['vena']; t = {k: x for k, x in dict(BASE, **TIPOS[SEMILLA[0] // 13]).items() if k != 'vena'}; c = {k: hx(x) for k, x in t.items()}
    M = capa(lambda q: mez(mez(c['cuerpo'], c['cl'], (_h(q.i, q.j // 2, 0 * q.i, 5) > .55) * .8), c['punto'], ((q.pieza == 'body') & (q.i % 3 == 1) & (q.j % 3 == 1) & (q.z < -.2)) * .8), .14); N = capa(c['cuerpo'], .03, tipo='liso')

    def sup(s):
        def f(q):
            r, g, u, w = ovalo(q, s, 4.0, -2.1, 4.9, 2.9, -34); col = mez(c['a1'], c['a2'], suave(r, .55, .1)); col = mez(col, c['borde'], (r > .74) * 1.0); col = mez(col, c['borde'], ((np.abs(((g + 9) * 2.1) % 1 - .5) < .1) & (r > .2)) * (.95 if v == 1 else .3))
            if v == 2:
                col = mez(col, c['borde'], ((np.floor(u * .8 + 30) % 2 == 0) & (w < .4) & (u > -2)) * .95)
            col = mez(col, c['lunar'], ((r > .8) & (r < .93) & (np.abs(((g + 9) * 3) % 1 - .5) < .24)) * 1.0); return col, r < 1
        return f

    def inf(s):
        def f(q):
            r, g, u, w = ovalo(q, s, 2.7, 2.4, 3.3, 2.7, 42); cola = (v == 2) & (np.abs(s * q.x - 4.1) < .5) & (q.z > 3.5) & (q.z < 6.6); col = mez(c['baja'], c['a2'], suave(r, .6, .1)); col = mez(col, c['borde'], (r > .72) * 1.0); col = mez(col, c['borde'], ((np.abs(((g + 9) * 1.7) % 1 - .5) < .1) & (r > .25)) * (.95 if v == 1 else .25))
            col = mez(col, c['lunar'], ((r > .78) & (r < .93) & (np.abs(((g + 9) * 2.6) % 1 - .5) < .25)) * 1.0); return mez(col, c['borde'], cola * 1.0), (r < 1) | cola
        return f
    ant = lambda l, s: P(l + '_antenna', (s * .4, -.7, -1), (-42, -s * 24, 0), cajas=[BC(0, -.15, -3, .3, .3, 3.1, N), BC(0, -.3, -3.6, .6, .6, .75, N)])
    cab = P('head', (0, -.2, -1.6), cajas=[BC(0, -.8, -1.3, 1.6, 1.5, 1.5, con_ojos(M, 'ave', t['ojo'], t['linea'], 0, 0))], hijos=[ant('right', -1), ant('left', 1), P('trompa', (0, .5, -1.2), (30, 0, 0), cajas=[BC(0, 0, -.2, .3, 1.2, .3, N)])])
    al = [ala(l + '_wing', s, .5, -.8, -.4, (0, 0, -38), 8.6, -6.6, 9, sup(s)) for l, s in (('right', -1), ('left', 1))] + [ala(l + '_wing_low', s, .5, -.6, .2, (0, 0, -34), 6.4, -1.4, 8.2, inf(s)) for l, s in (('right', -1), ('left', 1))]
    cuerpo = P('body', (0, 21.4, 0), (-6, 0, 0), cajas=[BC(0, -.95, -1.75, 1.6, 1.75, 2.75, M)], hijos=[cab, P('tail', (0, 0, .8), (-6, 0, 0), cajas=[BC(0, -.6, 0, 1.2, 1.2, 4, M)])] + al + patas_art(3, .5, .5, -1.3, .7, [-34, 4, 34], [1.3, 1.4, 1.6], 24, 70, (.35, .3), N, None, 21.4))
    return P('root', hijos=[cuerpo])
