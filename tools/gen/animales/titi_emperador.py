"""Tití emperador: medio kilo de mono con el bigote de un general."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a8478', lomo='5e584e', claro='aea89a', naranja='c47a44', cara='2a2422', gris='c8c4bc', bigote='fbf9f4', bigote_os='d8d4cc', mano='1c1816', cola='b4602e', nariz='4a3a36', ojo='7a4a20', linea='0a0808', ore='2e2624')
TIPOS = [{}, dict(piel='4a4440', lomo='322e2c', claro='6a625c', naranja='8a4a2a', gris='8a857e', cola='7a3a1e'), dict(piel='c0a47c', lomo='9c8058', claro='d8c09a', naranja='e09a58', gris='ecdcc0', cola='d8843c', cara='5a4438'), dict(piel='ece4d6', lomo='d6ccba', claro='fbf6ec', naranja='f0c8a0', cara='e8b8a8', gris='ffffff', mano='e0b0a0', cola='f0d0a8', nariz='d89488', ojo='4a7ab0', linea='8a6458', ore='e8b4a4')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):        # jaspeado, con la panza anaranjada
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 17, 19)); r = mez(r, c['claro'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .62) * .6); r = mez(r, c['lomo'], (_h(q.i, q.j // 2, 0 * q.i, 9) > .8) * .5); return mez(r, c['naranja'], ((V > 20.3) & (q.pieza == 'body')) * .85)
    pierna = lambda q: mez(c['piel'], c['mano'], suave(q.Y, 20.5, 22))

    def rostro(q):
        x = np.abs(q.x); r = mez(c['gris'], c['piel'], ((q.cara != 'frente') & (q.z > -.5)) * .8)
        if q.cara == 'frente':
            r = mez(r, c['cara'], ((x < 1.75) & (q.y > -1.75)) * 1.0)
        return r
    cola = lambda q: mez(mez(c['cola'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .5), c['mano'], ((q.pieza == 'tail_tip') & (q.z > 3.5)) * .9)
    pc, pp, R, T = capa(pelaje, .16, dientes=.6), capa(pierna, .06), capa(rostro, .07), capa(cola, .12, dientes=.4); W = capa(lambda q: mez(c['bigote'], c['bigote_os'], (q.i % 2 == 0) * .6), .02, tipo='liso')

    def guia(n, s):       # el bigotazo: cae y se riza hacia fuera
        d = P(n + '_tip', (s * .6, 2.6, 0), (0, 0, -s * 46), cajas=[BC(0, 0, -.2, .75, 2.1, .4, W)])
        return P(n, (s * .55, .55, -3.4), (-12, 0, -s * 40), cajas=[BC(s * .3, -.3, -.25, 1.2, 3.1, .5, W)], hijos=[d])
    cuerpo = P('body', (0, 19.5, 0), (2, 0, 0), cajas=[BC(0, -1.9, -3.6, 3.4, 3.75, 3.75, pc), BC(0, -2, 0, 3.75, 4, 3.6, pc)], hijos=[P('tail', (0, -1.1, 3.25), (18, 0, 0), cajas=[BC(0, -.7, -.25, 1.4, 1.4, 4.75, T)], hijos=[P('tail_mid', (0, 0, 4.25), (-30, 0, 0), cajas=[BC(0, -.7, -.25, 1.4, 1.4, 4.75, T)], hijos=[P('tail_tip', (0, 0, 4.25), (-16, 0, 0), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 5, T)])])])])
    cabeza = P('head', (0, 17.5, -3.4), cajas=[BC(0, -2.75, -2.75, 3.75, 3.6, 3.4, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -3.5, 1.9, 1.4, 1, hocico(c['cara'], c['nariz'], c['linea'], .5, .5)), BC(0, .8, -3.3, .6, 1.25, .5, W)], hijos=[guia('right_whisker', -1), guia('left_whisker', 1), P('jaw', (0, .5, -2.2), cajas=[BC(0, 0, -.9, 1.3, .5, 1.3, boca(c['cara']))])] + orejas(1.9, -1.1, .2, lambda l: [BC(l * .3, -.9, -.3, 1.1, 1.5, .7, capa(c['ore'], .03, tipo='cuero'))], 20))
    H = lambda y, z: pie(y, 1.25, 1.9, z, .75, c['mano'], c['mano'] * .5, 3)
    del_ = lambda n, x: P(n, (x, 20.5, -2.5), cajas=[BC(0, -1.1, -.75, 1.3, 2.5, 1.6, pc), BC(0, 1.1, -.5, 1, 2, 1.1, pp), H(3.5, -1.1)])
    tras = lambda n, x: P(n, (x, 20.25, 2.25), cajas=[BC(0, -1.4, -1.2, 1.6, 3.1, 2.5, pc), BC(0, 1.4, -.4, 1.1, 2, 1.2, pp), H(3.75, -1)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.15, 1.3))
