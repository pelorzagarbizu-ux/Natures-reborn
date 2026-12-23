"""Binturong: mitad oso, mitad gato, con cinco manos si cuentas la cola."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='2c2624', lomo='1c1816', claro='5a4e46', cana='a8a09a', cara='a2968c', hocico='4a403c', ore='d8d0c8', nariz='141010', bigote='f6f2ec', ojo='c0702a', linea='0a0808', pata='1c1716', garra='c8bca8')
TIPOS = [{}, dict(piel='5e4430', lomo='44301f', claro='8a6a4c', cana='c8aa84', cara='a88a68', hocico='6a4e38', pata='3a281a', ojo='d8a040'), dict(piel='6e6a68', lomo='545050', claro='908c8a', cana='d8d4d0', cara='b4b0ac', hocico='6e6866', pata='45403e', ojo='c87a30'), dict(piel='dccfb8', lomo='c4b49a', claro='ece2d0', cana='fbf6ec', cara='f2eada', hocico='d8b8a0', pata='b8a688', nariz='c08078', ore='fffaf0', ojo='b84a40', linea='7a6850')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def grena(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 12, 15.5)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .72) * .7); return mez(r, c['cana'], (_h(q.i, q.j // 3, 0 * q.i, 14) > .9) * .8)
    rostro = lambda q: mez(mez(c['piel'], c['cara'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .35) * .75), c['piel'], ((q.y < -2.6) | (q.cara == 'arriba')) * .7)
    pc, R, N = capa(grena, .24, dientes=1), capa(rostro, .12, dientes=.4), capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 19, 21)), .12); T = capa(lambda q: mez(mez(c['lomo'], c['piel'], .5), c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .7) * .7), .24, dientes=1); W = capa(c['bigote'], .01, tipo='liso')
    cuerpo = P('body', (0, 16.5, 0), cajas=[BC(0, -3, -6.5, 6.5, 6.4, 6.75, pc), BC(0, -3.5, 0, 7.25, 7, 6.75, pc)], hijos=[P('tail', (0, -1.6, 6.25), (-16, 0, 0), cajas=[BC(0, -1.75, -.4, 3.5, 3.5, 6.25, T)], hijos=[P('tail_mid', (0, 0, 5.6), (10, 0, 0), cajas=[BC(0, -1.4, -.3, 2.8, 2.8, 6, T)], hijos=[P('tail_tip', (0, 0, 5.4), (24, 0, 0), cajas=[BC(0, -1.1, -.3, 2.2, 2.2, 5.5, T)])])])])
    bigotes = [B((-4.6 if s < 0 else 1.5, .3 + .7 * k, -5.2), (3.1, .15, .15), W) for s in (-1, 1) for k in (0, 1)]
    oj = lambda l: [BC(0, -1.4, -.5, 1.9, 1.75, 1, oreja(c['piel'], c['ore'], c['ore'], .5, -.4)), BC(l * .75, -2.6, -.3, .7, 2, .6, capa(c['piel'], .12, dientes=1)), BC(l * 1.1, -1.8, -.25, .6, 1.6, .5, capa(c['claro'], .1, dientes=1))]
    cabeza = P('head', (0, 14.75, -6), cajas=[BC(0, -3.1, -4.25, 5.6, 5, 5, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 2)), BC(0, -.4, -6, 2.8, 2.2, 2.25, hocico(c['hocico'], c['nariz'], c['linea'], .75, .75))] + bigotes, hijos=[P('jaw', (0, 1.4, -3.2), cajas=[BC(0, .2, -2.5, 2.25, .8, 2.9, boca(c['cara']))])] + orejas(2.2, -2.5, -.8, oj, 24))
    del_ = lambda n, x: P(n, (x, 18, -4.6), cajas=[BC(0, -1.6, -1.4, 2.5, 4.1, 2.9, pc), BC(0, 2.2, -1, 2, 2.9, 2.1, N), pie(6, 2.5, 3.1, -1.9, 1.25, c['pata'], c['pata'] * .55, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 18, 4.5), cajas=[BC(0, -2, -1.9, 2.75, 4.75, 4, pc), BC(0, 2.4, -.6, 2, 2.75, 2.1, N), pie(6, 2.5, 3.5, -1.9, 1.25, c['pata'], c['pata'] * .55, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.2, 2.4))
