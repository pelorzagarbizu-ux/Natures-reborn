"""Molde comun de los murcielagos: peluche con alas de paraguas. Cada especie pone sus orejas, su hocico y sus colores."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401


def murcielago(c, t, talla=1.0, orejas_=None, nariz=None, ancho=6.0, alto=5.75, cabezon=1.0, extra=()):
    """orejas_(lado, material) -> cajas de la oreja; nariz(c, pelo) -> cajas del hocico."""
    def pelo(q):
        r = mez(c['pelo'], c['pelo_cl'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .62) * .7); r = mez(r, c['pelo_os'], ((_h(q.i, q.j // 3, 0 * q.i, 8) > .72) & (q.j % 3 == 2)) * .8)
        b = (q.cara in ('abajo', 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .35)); return mez(r, mez(c['panza'], c['panza_os'], (_h(q.i, q.j // 2, 0 * q.i, 3) > .66) * .7), b * (q.pieza != 'head'))

    def rostro(q):
        r = pelo(q); return mez(r, c['panza'], ((q.cara == 'frente') & (q.b > .35)) * .7 + (q.cara == 'abajo') * .8)

    def membrana(q):
        if q.cara not in ('lado_a', 'lado_b'):
            return np.broadcast_to(c['hueso'], q.X.shape + (3,)).astype(float)
        r = mez(c['memb'], c['memb_os'], suave(q.b, -.2, 1) * .6 + (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .8) * .3)
        dedo = (np.abs(q.c + .75 - .5 * (q.b + 1) * .1) < .09) | (np.abs(q.c - (-.75 + .45 * (q.b + 1))) < .1) | (np.abs(q.c - (-.75 + .85 * (q.b + 1))) < .1) | (q.j == 0)
        return mez(r, mez(c['hueso'], hx('ffffff'), .12), dedo * 1.0)

    def borde(q):      # el filo del ala hace ondas entre dedo y dedo
        img, a = base_(q)
        if q.cara in ('lado_a', 'lado_b'):
            f = np.minimum(np.abs(q.b - .2), np.minimum(np.abs(q.b - 1), np.abs(q.b + .8))); a = 1.0 - ((q.c > .62) & (f > .22) & ('tip' in q.pieza))
        elif q.cara == 'detras':
            a = 0 * q.X if 'tip' in q.pieza else a
        return img, a
    base_ = capa(membrana, .03, tipo='cuero'); M = capa(pelo, .12); R = capa(rostro, .1)
    s_ = talla
    cuerpo = P('body', (0, 19.25, .25), (-58, 0, 0), cajas=[BC(0, -1.9 * s_, -2.75 * s_, 4 * s_, 3.75 * s_, 2.75 * s_, M), BC(0, -1.6 * s_, -.25, 3.5 * s_, 3.25 * s_, 3 * s_, M)],
               hijos=[P('tail', (0, 0, 2.5 * s_), (30, 0, 0), cajas=[BC(0, -.25, -.25, 2.5 * s_, .5, 2, base_)])] + alas(2.0 * s_, -1.75 * s_, -2.5 * s_, ancho, alto, borde, punta=1.3, grueso=.5))
    k = cabezon; ore = lambda n, s: P(n, (s * 1.2 * k, -2.9 * k, -.2), (-8, 0, s * 10), cajas=orejas_(s, oreja(c['oreja'], c['dentro'], c['oreja'])))
    cabeza = P('head', (0, 16.9, -1), cajas=[BC(0, -3.1 * k, -1.75 * k, 3.75 * k, 3.4 * k, 3.25 * k, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1))] + nariz(c, R),
               hijos=[ore('right_ear', -1), ore('left_ear', 1), P('jaw', (0, -.4 * k, -1.5 * k), cajas=[BC(0, 0, -1.1, 1.75, .6, 1.5, boca(c['panza']))])] + list(extra))
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(.9 * s_, 21.6, .9, (1.2, 1.1, 1.2), (.6, .6), (1.25, 1.4, .5), M, c['hueso'] * .9))
