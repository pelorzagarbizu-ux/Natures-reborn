"""Equidna: cojín de púas crema con punta oscura, pico de tubo y uñas de cavador."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='4a3a2a', lomo='34281c', claro='66523c', pua='e8d8a0', pua_os='c8b070', punta='241a12', pico='3a302a', nariz='141010', ojo='3a2414', linea='0e0a08', garra='a8987c')
TIPOS = [{}, dict(piel='5a4430', lomo='423020', claro='7a6048', pua='c0a26a', pua_os='9a7e4c', punta='3a2a1a'), dict(piel='241d18', lomo='16110e', claro='362c24', pua='948872', pua_os='6a604e', punta='100c0a', pico='2a2420', garra='6a6050'),
         dict(piel='d0c4b0', lomo='b4a690', claro='e4dccc', pua='fff4d8', pua_os='f0e0bc', punta='e0b0a0', pico='e0b8b0', nariz='d08088', ojo='9a1c24', linea='8a5a54', garra='c4b69e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    pelaje = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.Y, 15, 18)), c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, 0 * q.i, 6) > .72) * .6)

    def pua(q):
        z = q.z if q.cara in ('arriba', 'abajo', 'lado_a', 'lado_b') else np.where(q.cara == 'detras', 9, 0) + 0 * q.x
        return mez(mez(c['pua_os'], c['pua'], suave(z, 0, 1.2)), c['punta'], (z > 2.6) * 1.0)
    U = capa(pua, .03, tipo='liso'); pc, R, N = capa(pelaje, .16, dientes=.5), capa(pelaje, .07), capa(lambda q: mez(c['lomo'], c['piel'], .5), .07)
    H = []
    for k, (z, y, an) in enumerate(((-3.6, -2.6, 40), (-1.4, -3.4, 34), (1, -3.4, 26), (3.2, -2.6, 14))):
        n = 5 if k in (1, 2) else 4; w = 5.2 if k in (1, 2) else 4.4
        H.append(P('quills%d' % k, (0, y, z), (an, 0, 0), cajas=[BC(-w / 2 + w * i / (n - 1), .5 * abs(i - (n - 1) / 2.0), 0, .75, .75, 3.6 + .5 * ((i + k) % 2), U) for i in range(n)]))
    for n, s in (('right', -1), ('left', 1)):
        H.append(P(n + '_quills', (s * 2.9, -1.2, -2.2), (14, s * 38, 0), cajas=[BC(0, y, z, .75, .75, 3.6, U) for y, z in ((-.6, 0), (.6, .4), (1.7, 0))]))
        H.append(P(n + '_quills2', (s * 3, -1.2, .8), (10, s * 34, 0), cajas=[BC(0, y, z, .75, .75, 3.6, U) for y, z in ((-.7, .2), (.5, 0), (1.6, .3))]))
    cuerpo = P('body', (0, 18.5, 0), cajas=[BC(0, -2.75, -4.5, 5.5, 5.5, 4.75, pc), BC(0, -3.25, 0, 6.25, 6.25, 4.5, pc)], hijos=H)

    def pico(q):
        return mez(c['pico'], c['nariz'], (q.cara == 'frente') * .8 + ((q.cara == 'arriba') & (q.z < -6.2)) * .6)
    cabeza = P('head', (0, 18.25, -4.25), (6, 0, 0), cajas=[BC(0, -2, -3, 4, 3.75, 3.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.25, -4.5, 2, 1.75, 2, capa(pico, .04)), BC(0, .1, -7.25, 1.25, 1.1, 3.25, capa(pico, .03, tipo='liso'))],
               hijos=[P('tongue', (0, .7, -7), cajas=[BC(0, 0, -3, .4, .3, 3.5, capa(hx('d88a90'), .02, tipo='liso'))])])
    del_ = lambda n, x: P(n, (x, 20.25, -2.75), cajas=[BC(0, -1.25, -1, 2.2, 2.75, 2.25, N), BC(0, 1.25, -.8, 1.9, 1.5, 1.9, N), pie(3.75, 2.4, 3.1, -1.9, 1.25, c['piel'], c['garra'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 20.25, 2.75), cajas=[BC(0, -1.5, -1.25, 2.4, 3, 2.75, N), BC(0, 1.25, -.8, 1.9, 1.5, 1.9, N), pie(3.75, 2.4, 3.1, -1, 1.25, c['piel'], c['garra'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.3, 2.5))
