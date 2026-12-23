"""Tortuga gigante: caparazón en cúpula con placas talladas, cuello de abuelo y patas de elefante."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(cap='5a4630', cap_l='30241a', cap_cl='7e6646', piel='6e6a60', piel_os='48453e', piel_cl='8c877a', una='9a9080', pico='b0a070', barriga='a89868', estrella='5a4630', ojo='3a2814', linea='14100c')
TIPOS = [{}, dict(cap='4a4a48', cap_l='262626', cap_cl='6e6e6a', piel='5a5850', piel_os='3a3832', piel_cl='76736a', barriga='8a8470', estrella='4a4a48'),
         dict(cap='b89a5a', cap_l='765e30', cap_cl='d8be80', piel='b09c74', piel_os='867250', piel_cl='ccb88e', pico='c8b484', barriga='d8c890', estrella='b89a5a'),
         dict(cap='2a2418', cap_l='14100a', cap_cl='3e3626', piel='8a7a56', piel_os='605238', piel_cl='a8966c', estrella='e8c838', barriga='a89868')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); est = SEMILLA[0] // 13 == 3 or t['estrella'] == 'e8c838'

    def placas(q):
        u, v = (q.x, q.z) if q.cara == 'arriba' else (q.z, q.y * 1.15) if q.cara in ('lado_a', 'lado_b') else (q.x, q.y * 1.15)
        a = (u + 40) % 4.0 - 2; b = (v + 41.5) % 4.0 - 2; m = np.maximum(np.abs(a), np.abs(b))
        r = mez(c['cap'], c['cap_cl'], (m < .8) * .85); r = mez(r, c['cap_cl'], ((m > 1.2) & (m < 1.55)) * .3)
        if est:
            r = mez(r, c['estrella'], ((np.abs(np.abs(a) - np.abs(b)) < .32) & (m > .45)) * .95)
            r = mez(r, c['estrella'], (m < .5) * .8)
        return mez(r, c['cap_l'], (m > 1.6) * .85)

    def borde(q):
        u = q.z if q.cara in ('lado_a', 'lado_b') else q.x
        r = mez(c['cap'], c['cap_cl'], (q.j < 2) * .5); r = mez(r, c['estrella'], (np.abs((u + 41) % 2.0 - 1) < .3) * (.9 if est else 0)); return mez(r, c['cap_l'], ((u + 40) % 2.0 < .5) * .8 + (q.j == q.h - 1) * .5)

    def arruga(q):
        r = mez(c['piel'], c['piel_os'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 4) > .7) | (q.j % 4 == 3)) * .45); return mez(r, c['piel_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .78) * .5)

    def cara(q):
        r = arruga(q); return mez(r, c['pico'], ((q.y > .2) & (q.z < -2.2) & (q.cara != 'arriba')) * .5)

    def pico(q):
        r = mez(c['pico'], c['piel'], (q.cara == 'arriba') * .5); r = mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .5) < .25) & (q.j == 1)) * .9); return mez(r, c['linea'], ((q.j == q.h - 1) & (q.cara != 'abajo') & (q.cara != 'arriba')) * .5)
    K_, B_, A, R = capa(placas, .03, tipo='liso'), capa(borde, .03, tipo='liso'), capa(arruga, .06, tipo='cuero'), capa(cara, .05, tipo='cuero')
    cuerpo = P('body', (0, 15, 0), cajas=[BC(0, -1.25, -7.5, 13, 3, 15, B_), BC(0, -4.75, -6.5, 11.75, 3.75, 13, K_), BC(0, -7, -5.25, 9.75, 2.5, 10.5, K_), BC(0, -8.25, -3.5, 6.75, 1.5, 7, K_), BC(0, 1.5, -6.25, 10, 1.75, 12.5, capa(lambda q: mez(c['barriga'], c['cap_l'], (np.abs(q.x) < .3) * .5 + ((q.z + 40) % 3 < .4) * .4), .04, tipo='liso'))],
               hijos=[P('tail', (0, .5, 7), (-34, 0, 0), cajas=[BC(0, -.75, -.5, 1.75, 1.75, 3, A)])])
    cabeza = P('head', (0, -.4, -5.4), (-2, 0, 0), cajas=[BC(0, -2, -3.25, 4.25, 4, 4, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 2)), BC(0, .1, -4.25, 3, 2.1, 1.5, capa(pico, .03, tipo='liso'))], hijos=[P('jaw', (0, 1.6, -.75), cajas=[BC(0, -.1, -2.75, 3, .9, 3, boca(c['pico']))])])
    cuello = P('neck', (0, 14.75, -5.25), (-14, 0, 0), cajas=[BC(0, -1.6, -3.25, 3.75, 3.6, 5, A), BC(0, -1.4, -5.75, 3.1, 3, 3.25, A)], hijos=[cabeza])
    leg = lambda z0: (lambda n, x: P(n, (x, 17, z0), cajas=[BC(0, -1.5, -2, 4, 4.25, 4, A), BC(0, 2.5, -1.9, 3.75, 3, 3.8, A), pie(7, 4.25, 4.5, -2.4, 2.5, arruga, c['piel_os'], 4, c['una'])]))
    return P('root', hijos=[cuerpo, cuello] + cuatro(leg(-4.5), leg(4.5), 4.1, 4.1))
