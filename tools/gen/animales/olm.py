"""Proteo: fideo rosado de las cuevas, casi sin ojos y con branquias de pluma roja."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='f0d4c8', lomo2='dcb8ac', vientre='fcf0ea', mota='d89c94', branquia='d83a48', branquia2='f07a80', ojo='a8787c', linea='b8807c')
TIPOS = [{}, dict(lomo='ece6de', lomo2='d4ccc2', vientre='fcf8f2', mota='c0b8ae', branquia='e04858', ojo='8a8080', linea='a89c94'), dict(lomo='e0bcac', lomo2='c8a090', vientre='f4dccf', mota='b07c6c', branquia='c8303e', ojo='7a504a', linea='a06c60'), dict(lomo='3e3c40', lomo2='2c2a2e', vientre='605c62', mota='1a181c', branquia='a82a3a', branquia2='d0525c', ojo='0c0a0c', linea='141214')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], suave(ruido(q.X * .5, q.Y * .5, q.Z * .5, 5), .45, .7) * .5); r = mez(r, c['vientre'], suave(V, 21.8, 22.8) * .8)
        if q.pieza in ('body', 'tail'):
            r = mez(r, c['mota'], (((L + 40) % 1.5 < .45) & (V > 20.6)) * .5)      # costillas
        return mez(r, c['mota'], ((q.cara == 'arriba') & (np.abs(q.x) < .3)) * .4)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .7) * .4); r = mez(r, c['linea'], ((q.cara not in ('arriba', 'abajo')) & (q.j == q.h - 2)) * .5)
        if q.cara == 'frente':
            r = mez(r, c['ojo'], ((np.abs(x - 1.25) < .26) & (q.j == 0)) * 1.0); r = mez(r, c['linea'], ((np.abs(x - .5) < .26) & (q.j == 1)) * .6)
        return r

    def pluma(q):
        u = q.z if q.cara in ('arriba', 'abajo', 'lado_a', 'lado_b') else q.x
        return mez(c['branquia'], c['branquia2'], ((q.i + q.j) % 2 == 0) * .8)
    M_, R, G = capa(piel, .02, tipo='liso'), capa(rostro, .02, tipo='liso'), capa(pluma, .02, tipo='liso')

    def br(n, s):
        k = lambda y, l, z: [BC(s * l / 2.0, y, z, l, .6, .6, G), BC(s * l * .65, y - .5, z + .1, l * .6, 1.6, .5, G)]
        return P(n, (s * 1.4, -.3, -.4), (0, s * -34, s * -14), cajas=k(-1, 2.1, 0) + k(.1, 2.4, .7) + k(1.1, 1.9, 1.4))
    cuerpo = P('body', (0, 21.4, 0), cajas=[BC(0, -1.1, -6, 2.6, 2.4, 4.5, M_), BC(0, -1.25, -1.75, 2.9, 2.6, 4, M_), BC(0, -1.1, 2, 2.6, 2.4, 4, M_)], hijos=[
        P('tail', (0, 0, 5.75), cajas=[BC(0, -1.25, -.4, 1.75, 2.5, 3.75, M_)], hijos=[P('tail_mid', (0, 0, 3.1), cajas=[BC(0, -1.4, -.25, 1.1, 2.75, 3.75, M_)], hijos=[P('tail_tip', (0, 0, 3.25), cajas=[BC(0, -1.1, -.25, .7, 2.2, 3.5, M_)])])])])
    cabeza = P('head', (0, 21.4, -5.75), cajas=[BC(0, -1.1, -2.5, 3, 1.9, 3, R), BC(0, -.75, -4.5, 2.6, 1.5, 2.25, R)], hijos=[P('jaw', (0, .75, -.5), cajas=[BC(0, -.05, -3.75, 2.4, .7, 3.9, boca(c['vientre']))]), br('right_gill', -1), br('left_gill', 1)])
    D, T = pata(piel, c['lomo2'], c['vientre'], .75, .8, 1.25, 1.25, .5, 3), pata(piel, c['lomo2'], c['vientre'], .75, .8, 1.25, 1.25, .5, 2)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 1.1, 21.75, -4.25), (T, 1.1, 21.75, 4.75)))
