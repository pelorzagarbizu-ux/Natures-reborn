"""Mantis: reza antes de comer."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(cuerpo='6aa83c', cl='a4d85e', os='3e7022', ala='5a9a34', vena='88c050', ojos='c8e08a', pinza='78b844', pua='3a5a1e', vientre='c8d88a', ojo='1a2a0e', linea='24340f', antena='6a7a3a')
TIPOS = [{}, dict(cuerpo='a87c4a', cl='d4aa74', os='6e4c28', ala='94683a', vena='c09a64', ojos='e4cc9a', pinza='b48852', pua='5a3c1e', vientre='d8bc8a', ojo='2a1a0e', linea='3a2614', antena='7a5a34'), dict(cuerpo='f2d0dc', cl='fff0f4', os='d090a8', ala='f8e0e8', vena='e4a8bc', ojos='f0b0c8', pinza='fae4ec', pua='c06a8a', vientre='fff6f8', ojo='6a2a44', linea='8a4a62', antena='c890a4'),
         dict(cuerpo='3e4438', cl='6a7260', os='22261e', ala='30362c', vena='7a8a6a', ojos='a8b48a', pinza='4a5242', pua='14180f', vientre='5e6654', antena='2a2e24')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); M, Z = capa(quitina(c, 'cuerpo', 'cl', 'os', .6), .04, tipo='liso'), capa(quitina(c, 'pinza', 'cl', 'os', .6), .03, tipo='liso'); A = capa(lambda q: mez(mez(c['ala'], c['vena'], ((q.i % 3 == 0) | (_h(q.i // 2, q.j // 3, 0 * q.i, 4) > .85)) * .6), c['os'], (q.j == q.h - 1) * .5), .04, tipo='liso'); G = capa(c['pua'], .02, tipo='liso'); Y = capa(quitina(c, 'cuerpo', 'cl', 'os', .3), .03, tipo='liso')

    def pata(l, s):       # brazo de navaja: coxa, muslo con puas y cana plegada
        cana = P(l + '_pincer', (0, .2, -4.3), (152, 0, 0), cajas=[BC(0, -.45, -3.6, .7, .8, 3.8, Z), BC(0, -.3, -4.2, .4, .5, .75, G)] + [BC(0, -.75, -.9 - k, .3, .5, .4, G) for k in range(3)])
        muslo = P(l + '_hand', (0, 3.6, 0), (-4, 0, 0), cajas=[BC(0, -.75, -4.5, 1.1, 1.5, 5, Z)] + [BC(0, .6, -.9 - 1.0 * k, .35, .5, .5, G) for k in range(4)], hijos=[cana])
        return P(l + '_claw', (s * 1.15, .3, -4.4), (-14, -s * 10, -s * 6), cajas=[BC(0, -.4, -.5, .95, 4.3, 1, Z)], hijos=[muslo])
    globo = lambda q: (np.broadcast_to(c['ojos'], q.X.shape + (3,)).astype(float) if q.cara != 'frente' else mez(mez(c['ojos'], c['ojo'], ((q.i > 0) & (q.i < q.w - 1) & (q.j > 0) & (q.j < q.h - 1)) * 1.0), hx('ffffff'), ((q.i == 1) & (q.j == 1)) * 1.0), None)
    ant = lambda l, s: P(l + '_antenna', (s * .5, -1.6, -.9), (-58, -s * 16, 0), cajas=[BC(0, -.12, -4.5, .25, .25, 4.6, capa(c['antena'], .02, tipo='liso'))])
    cab = P('head', (0, -1.9, -5.6), (22, 0, 0), cajas=[BC(0, -1.6, -1.6, 2.5, 1.6, 1.7, M), BC(0, -.1, -1.4, 1.4, 1.2, 1.4, M), BC(-1.6, -2.0, -1.7, 1.5, 1.75, 1.6, globo), BC(1.6, -2.0, -1.7, 1.5, 1.75, 1.6, globo)], hijos=[ant('right', -1), ant('left', 1), P('jaw', (0, 1, -.8), cajas=[BC(0, 0, -.4, .9, .5, .8, G)])])
    torax = BC(0, -.9, -5.6, 1.7, 1.7, 5.4, M)
    al = [P(l + '_elytron', (s * .7, -1.1, .4), (0, 0, s * 6), cajas=[BC(s * .55, -.3, 0, 1.75, .5, 8.75, A)]) for l, s in (('right', -1), ('left', 1))] + [ala(l + '_wing', s, .5, -.9, 1, (0, -80, 0), 7.5, -1.8, 4.2, (lambda s: lambda q: (lambda o: (mez(mez(c['vientre'], c['cl'], .4), c['os'], ((np.abs((o[1] * 3 + 30) % 1 - .5) < .12)) * .7), o[0] < 1))(ovalo(q, s, 3.7, .3, 3.7, 1.9, 0)))(s)) for l, s in (('right', -1), ('left', 1))]
    cuerpo = P('body', (0, 15.1, 0), (-20, 0, 0), cajas=[torax, BC(0, -.9, -.4, 2, 1.9, 2.4, M)], hijos=[cab, pata('right', -1), pata('left', 1), P('tail', (0, 0, 1.6), (8, 0, 0), cajas=[BC(0, -.7, 0, 2.75, 2, 7.25, capa(lambda q: mez(quitina(c, 'vientre', 'cl', 'os', .4)(q), c['os'], ((q.z + 20) % 1.5 < .4) * .5), .04, tipo='liso'))])] + al + patas_art(2, .8, .9, -.2, 1.6, [-22, 30], [3.8, 4.2], 34, 66, .6, Y, None, 16.6))
    return P('root', hijos=[cuerpo])
