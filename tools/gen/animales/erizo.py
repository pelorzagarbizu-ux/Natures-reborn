"""Erizo: medio kilo de puas con un hocico que no para."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(cara='d8b48a', cara_cl='ecd0a8', cara_os='a8825c', pua='6a4e38', pua_cl='f2e4c8', pua_os='38261a', vientre='e2c8a2', nariz='2a1c18', ojo='1c120e', linea='140c08', pata='9a7452', oreja='c0946a', rosa='d89a88')
TIPOS = [{}, dict(cara='f4ece0', cara_cl='ffffff', cara_os='d0c0ac', pua='b8a48c', pua_cl='fffaf0', pua_os='8a7660', vientre='fbf6ec', nariz='c07a78', pata='e0c0b0', oreja='ecd8c8', ojo='2a1214'),
         dict(cara='7a6450', cara_cl='98806a', cara_os='54422f', pua='3a2e28', pua_cl='b8a890', pua_os='1c1412', vientre='9a8670', pata='54402f', oreja='6a5442')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); no = lambda q: np.zeros(q.X.shape)

    def puas(q):     # cada pua: raiz oscura, cuerpo pardo y punta clara
        k = _h(q.i, q.j // 3, 0 * q.i, 5); f = (q.j + (k * 3).astype(int)) % 3; r = mez(c['pua'], c['pua_os'], (f == 2) * .8) + 0 * q.X[..., None]; r = mez(r, c['pua_cl'], ((f == 0) & (k > .3)) * .9); return mez(r, c['pua_os'], (_h(q.i, q.j, 0 * q.i, 7) > .85) * .6)

    def fila(q):     # hilera de puas sueltas, con huecos entre ellas
        if q.cara not in ('frente', 'detras'):
            return np.zeros(q.X.shape + (3,)), no(q)
        al = (_h(q.i, 0 * q.i, 0 * q.i, 11) * 1.6).astype(int); r = mez(c['pua'], c['pua_cl'], suave(-q.j / float(q.h), -.55, -.25)); return mez(r, c['pua_os'], (q.j == q.h - 1) * .7), ((q.i % 2 == 0) & (q.j >= al)).astype(float)
    pelo = lambda q: mez(mez(c['cara'], c['cara_cl'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .65) * .6), c['vientre'], ((q.pieza == 'body') | (q.y > 1)) * .5)
    rostro = lambda q: mez(pelo(q), c['cara_os'], ((q.cara == 'arriba') * .5 + ((q.cara in ('lado_a', 'lado_b')) & (q.c < .1) & (np.abs(q.b + .1) < .3)) * .55))
    K, H, R = capa(puas, .05, tipo='liso'), capa(pelo, .1, dientes=.4), capa(rostro, .06)

    def crestas(filas, tam):
        return [P('quills%s%d' % (tam, n), (0, y, z), (rx, 0, 0), cajas=[BC(0, -1.75, -.25, a, 2.25, .5, fila)]) for n, (y, z, a, rx) in enumerate(filas)]
    cuerpo = P('body', (0, 18.75, 0), cajas=[BC(0, -.75, -4, 6.25, 3.75, 8.25, H), BC(0, -3.75, -3.5, 7.75, 4.75, 8.5, K), BC(0, -4.75, -2.25, 6, 1.5, 6.25, K), BC(0, -2.75, 4.5, 5.75, 3.75, 1.5, K)],
               hijos=crestas([(-3.6, -3.4, 7, 18), (-4.6, -1.8, 6, -22), (-4.7, .4, 6, -34), (-4.5, 2.6, 6, -46), (-3.5, 4.8, 6, -62), (-1.6, 5.9, 5.5, -80)], ''))
    ore = oreja(c['oreja'], c['rosa'], c['oreja'], .5, -.4)
    cabeza = P('head', (0, 19.25, -3.75), cajas=[BC(0, -2.5, -2.4, 4.75, 3.9, 3.25, con_ojos(R, 'cuenta', t['ojo'], t['linea'], 2, 2)), BC(0, -3.1, -.9, 5.25, 2.5, 2, K), BC(0, -.75, -4.1, 2.5, 2, 2, R), BC(0, -.6, -5.4, 1.6, 1.4, 1.5, R), BC(0, -1.1, -6, 1.25, 1.1, 1, capa(c['nariz'], .03, tipo='liso'))],
               hijos=orejas(2, -2.1, -1, lambda l: [BC(0, -1.4, -.35, 1.6, 1.6, .7, ore)], 30) + [P('jaw', (0, .9, -2.2), cajas=[BC(0, 0, -2.75, 1.5, .6, 2.9, boca(c['cara_cl']))])])
    N = capa(c['pata'], .05); pz = lambda y, z: pie(y, 1.5, 1.9, z, .75, c['pata'], c['pata'] * .6, 3, hx('3a2a20'))
    del_ = lambda n, x: P(n, (x, 20.75, -2.6), cajas=[BC(0, -.75, -.75, 1.6, 1.75, 1.5, H), BC(0, .75, -.5, 1.1, 1.75, 1.1, N), pz(3.25, -1.25)]); tras = lambda n, x: P(n, (x, 20.75, 2.6), cajas=[BC(0, -.75, -.9, 1.75, 1.75, 1.75, H), BC(0, .75, -.5, 1.1, 1.75, 1.1, N), pz(3.25, -1.25)])
    bola = P('ball', (0, 19.75, 0), cajas=[BC(0, -3.75, -3.75, 7.5, 7.5, 7.5, K), BC(0, -4.25, -2.75, 5.5, 8.5, 5.5, K), BC(0, -2.75, -4.25, 5.5, 5.5, 8.5, K), BC(0, -2.75, -2.75, 8.5, 5.5, 5.5, K)],
             hijos=[P('quillsb%d' % n, (0, 0, 0), (r, 0, 0), cajas=[BC(0, -5.9, -.25, 6, 2.25, .5, fila)]) for n, r in enumerate(range(-150, 180, 30))] + [P('snout', (0, 1.25, -4), (24, 0, 0), cajas=[BC(0, -.75, -.9, 1.75, 1.5, 1.5, R), BC(0, -1, -1.5, 1.25, 1.1, 1, capa(c['nariz'], .03, tipo='liso'))])])
    return P('root', hijos=[cuerpo, cabeza, bola] + cuatro(del_, tras, 1.9, 2.1))


def _gira(q):
    """Para las hileras de los costados: las caras de lado hacen de frente."""
    import copy
    q = copy.copy(q); q.cara = {'lado_a': 'frente', 'lado_b': 'detras'}.get(q.cara, 'arriba'); return q
