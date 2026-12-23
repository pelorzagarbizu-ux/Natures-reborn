"""Tortuga caimán: caparazón de montañas, pico de halcón, cola de cocodrilo y un gusanito rosa en la lengua."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(cap='4e4430', cap_l='2a2418', cap_cl='7a6c4c', piel='6a5e46', piel_os='463e2e', piel_cl='8c7e60', una='2e2618', pico='9a8a62', barriga='a89868', alga='5a6a34', ojo='d8b040', linea='120e0a', lengua='f07a88')
TIPOS = [{}, dict(cap='5a4a3a', cap_l='30261c', cap_cl='8c745a', piel='8a7054', piel_os='5e4a36', piel_cl='ac9070', pico='c0a478', alga='6a5a3a'), dict(cap='34362e', cap_l='1a1c18', cap_cl='565a4a', piel='484a40', piel_os='2e302a', piel_cl='666a5a', pico='7a7a62', alga='3a6a3c'), dict(cap='c8b48a', cap_l='94805a', cap_cl='e4d4b0', piel='d8c4a0', piel_os='b09a74', piel_cl='ecdcbe', pico='ecdcb4', barriga='f0e4c4', alga='b8ac6a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def placas(q):
        r = mez(c['cap'], c['cap_l'], ((q.j % 5 == 4) | ((q.i + (q.j // 5 % 2) * 4) % 8 == 7)) * .7); r = mez(r, c['cap_cl'], (((q.j % 5 == 0)) & (_h(q.i // 4, q.j // 5, 0 * q.i, 3) > .3)) * .6)
        return mez(r, c['alga'], ((ruido(q.X * .7, q.Y, q.Z * .7, 7) > .62) & (q.cara == 'arriba')) * .75)

    def arruga(q):
        r = mez(c['piel'], c['piel_os'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 4) > .66) | (q.j % 4 == 3)) * .5); return mez(r, c['piel_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .78) * .6)
    cono = capa(lambda q: mez(c['cap'], c['cap_cl'], ((q.b < -.3) | (q.cara == 'arriba')) * .8), .04, tipo='liso'); S_, A = capa(placas, .04, tipo='liso'), capa(arruga, .06, tipo='cuero')

    def borde(q):        # filo aserrado
        r = mez(c['cap_l'], c['cap_cl'], (q.i % 5 < 3) * .5); return r, None

    def pico(q):
        r = mez(c['pico'], c['piel'], ((q.cara == 'arriba') | (q.b < -.5)) * .6); return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .5) < .27) & (q.j == 1)) * .9 + ((q.j == q.h - 1) & (q.cara != 'arriba')) * .5)
    pin = lambda x, y, z, w, h, l: P('k%d_%d' % (int(x * 4) + 40, int(z * 4) + 80), (x, y, z), (-14, 0, 0), cajas=[BC(0, -h * .55, -l / 2.0, w, h * .55 + 1.25, l, cono), BC(0, -h, -l * .1, w * .55, h * .5, l * .5, cono)])
    crestas = [pin(x, y - .3 * abs(k - 1.2), -4.6 + k * 3.1, 2.4, 1.9 if x else 2.3, 2.75) for x, y in ((-3.6, -3.4), (0, -4.5), (3.6, -3.4)) for k in range(4)]
    cuerpo = P('body', (0, 18.5, 0), cajas=[BC(0, -1, -7.25, 13, 2.25, 14.5, capa(lambda q: borde(q)[0], .04, tipo='liso')), BC(0, -3.4, -6.25, 11, 2.75, 12.5, S_), BC(0, -4.5, -5, 6.5, 1.25, 10, S_), BC(0, 1, -5.5, 8.5, 1.6, 11, capa(c['barriga'], .05, tipo='cuero'))],
               hijos=crestas + [P('tail', (0, .3, 6.75), (-8, 0, 0), cajas=[BC(0, -1.25, -.4, 3, 2.5, 4.5, A), BC(0, -2, .5, 1, 1, 1.25, cono), BC(0, -2, 2.5, 1, 1, 1.25, cono)], hijos=[P('tail_mid', (0, .1, 3.75), cajas=[BC(0, -.9, -.25, 2, 1.9, 4, A), BC(0, -1.6, .75, .75, .9, 1, cono), BC(0, -1.6, 2.5, .75, .9, 1, cono)], hijos=[P('tail_tip', (0, .1, 3.4), cajas=[BC(0, -.5, -.25, 1.1, 1.1, 4, A)])])])])

    def cara(q):
        r = arruga(q); return mez(r, c['piel_cl'], ((q.y > 1) & (q.cara != 'arriba')) * .4)
    R = capa(cara, .05, tipo='cuero'); K_ = capa(pico, .03, tipo='liso')
    cabeza = P('head', (0, -.3, -3.4), cajas=[BC(0, -2.6, -4.5, 6.5, 4.4, 5.25, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 1)), BC(0, -.7, -6.75, 4, 2.4, 2.75, K_), BC(0, 1.2, -7.1, 1.5, 1.4, 1.25, K_), BC(-3.2, -2.2, -1.75, .6, 1, 1, cono), BC(3.2, -2.2, -1.75, .6, 1, 1, cono)],
               hijos=[P('jaw', (0, 1.7, -.5), cajas=[BC(0, -.1, -5.9, 4.25, 1.5, 6.1, boca(c['pico']))], hijos=[P('lure', (0, -.1, -3.4), cajas=[BC(0, -.8, -.4, .8, .8, .8, capa(hx(t['lengua']), .02, tipo='liso')), BC(-.7, -.6, -.3, .8, .5, .5, capa(hx(t['lengua']), .02, tipo='liso')), BC(.7, -.6, -.3, .8, .5, .5, capa(hx(t['lengua']), .02, tipo='liso'))])])])
    cuello = P('neck', (0, 18, -5.5), cajas=[BC(0, -1.9, -3.5, 5, 4, 4.75, A)], hijos=[cabeza])
    D_, T = pata(arruga, c['piel_os'], c['una'], 2.6, 1.6, 3.4, 3.2, 1.0), pata(arruga, c['piel_os'], c['una'], 2.6, 1.5, 3.4, 3.2, 1.0)
    return P('root', hijos=[cuerpo, cuello] + patas((D_, 4.2, 19, -4), (T, 4.2, 19, 4.25)))
