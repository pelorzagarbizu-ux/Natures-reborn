"""Molde comun de las serpientes: una cadena de tramos. 'body' es el tramo de apoyo; hacia delante n1, n2, n3 y la cabeza; hacia
atras s1..sN. En reposo esta recta: las curvas las ponen los movimientos y el juego."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401


def ofidio(c, t, N, L, grosor, alto, dibujo_, cabeza, panza, nf=3, extra=None, fin=None, lados=None):
    """grosor(u) y alto(u) en pixeles segun u (0 cuello, 1 punta). dibujo_(q, l): color del lomo con l = pixeles desde la nuca."""
    T = nf + 1 + N

    def mat(i0):
        def f(q):
            l = i0 + q.z; r = dibujo_(q, l); lado = q.cara in ('lado_a', 'lado_b')
            r = mez(r, r * .8, ((q.i + q.j) % 2 == 0) * .22); r = mez(r, mez(r, hx('ffffff'), .2), (_h(q.i, q.j, 0 * q.i, 6) > .9) * .7)
            v = mez(c['vientre'], c['vientre'] * .8, (np.floor(l * 2) % 2 == 0) * .5); return mez(r, v, (q.cara == 'abajo') * 1.0 + (lado & (q.j == q.h - 1)) * .85)
        return capa(f, .02, tipo='liso', vol=.8)
    G = lambda i: (grosor((i + .5) / T), alto((i + .5) / T)); y0 = 24 - alto((nf + .5) / T) / 2.0
    cy = lambda i: 24 - G(i)[1] / 2.0      # centro de cada tramo: la panza siempre a ras de suelo
    pieza = lambda n, i, piv, z, hijos: P(n, piv, cajas=[BC(0, -G(i)[1] / 2.0, z, G(i)[0], G(i)[1], L + .8, mat((i) * L if z >= 0 else (i + 1) * L))], hijos=hijos + (lados(n, i, z + L / 2.0, *G(i)) if lados else []))
    hijo = [fin] if fin else []
    for k in range(N, 0, -1):
        i = nf + k; hijo = [pieza('s%d' % k, i, (0, cy(i) - cy(i - 1), L), -.4 + .4, hijo)]
    cab = [cabeza]
    for k in range(nf, 0, -1):
        i = nf - k; ex = extra(k) if extra else []; dy = cy(i) - cy(i + 1); cab = [pieza('n%d' % k, i, (0, dy, 0 if k == 1 else -L), -L - .4, cab + ex)]
    return P('root', hijos=[pieza('body', nf, (0, y0, 0), 0, cab + hijo)])


def lengua(y, z, color='c8304a'):
    m = capa(hx(color), .01, tipo='liso'); return P('tongue', (0, y, z), cajas=[BC(0, -.2, -2.5, .5, .5, 2.5, m), BC(-.35, -.2, -3.5, .5, .5, 1.1, m), BC(.35, -.2, -3.5, .5, .5, 1.1, m)])
