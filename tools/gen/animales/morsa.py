"""Morsa: tonel de arrugas con bigotón de cepillo y dos sables de marfil."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b48469', lomo='96694f', arruga='7a5240', claro='cfa085', bigote='ecdfc2', marfil='f2e8d0', marfil_os='cbbb98', aleta='6e4c3c', ojo='2a1812', linea='1a0e0a', nariz='4a3028')
TIPOS = [{}, dict(piel='c89a86', lomo='ac7a68', arruga='905e4e', claro='e4b8a2', bigote='f0e4cc', marfil='f4ecd4', marfil_os='d4c4a0', aleta='8a5a4a'), dict(piel='8a6448', lomo='6c4a32', arruga='523624', claro='a88060', bigote='d8caa8', marfil='e4d8b8', marfil_os='bcab88', aleta='503426'),
         dict(piel='a89484', lomo='8a7868', arruga='6c5c4e', claro='c8b8a6', bigote='ece4d4', marfil='f0eada', marfil_os='d0c8b0', aleta='6a5c50')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 2 * ruido(q.X * .3, 0, q.Z * .3, 3), 11, 15)); n = ruido(q.X * .3, q.Y * .3, q.Z * .3, 12); r = mez(r, c['claro'], suave(n, .55, .75) * .6)
        o = 1.1 * np.sin(V * .55 + S * 2) + .6 * np.sin(V * 1.4); g = (L + o + 60) % 3.0
        r = mez(r, c['arruga'], ((g < .5) & (_h(np.floor((L + o + 60) / 3), np.floor(V / 2.5), S, 4) > .25)) * .7); r = mez(r, c['claro'], ((g > .5) & (g < 1)) * .3)
        return mez(r, c['claro'], (_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .93) * .7)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -1.5)); r = mez(r, c['arruga'], ((q.cara == 'arriba') & (q.j % 4 == 0)) * .5 + ((q.cara in ('lado_a', 'lado_b')) & ((q.i + q.j // 2) % 5 == 0)) * .4); return mez(r, c['claro'], (_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .85) * .4)

    def cepillo(q):
        if q.cara == 'arriba':
            return c['piel'] + 0 * q.X[..., None]
        r = mez(c['claro'], c['piel'], .4); r = mez(r, c['bigote'], ((q.i % 2 == 0) & (q.j % 3 != 2)) * .95); return mez(r, c['arruga'], ((q.i % 2 == 1) & (q.j % 3 == 1)) * .5)

    def nar(q):
        return mez(c['piel'], c['nariz'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .6) < .3) & (q.j > 0)) * 1.0)
    sable = lambda q: mez(c['marfil'], c['marfil_os'], (q.i % 2 == 0) * .35 + suave(q.b, -.4, -1) * .5)
    aleta = lambda q: mez(c['aleta'], c['piel'], suave(q.Y, 21, 17) * .7 + ((q.i % 4 == 0) & (q.cara in ('arriba', 'frente'))) * .3)
    pc, R, A, K_, X_ = capa(cuero, .06, tipo='cuero'), capa(rostro, .05, tipo='cuero'), capa(aleta, .05, tipo='cuero'), capa(cepillo, .03, tipo='liso'), capa(sable, .02, tipo='liso')
    cuerpo = P('body', (0, 16, 0), cajas=[BC(0, -5, -7.5, 11.5, 11.5, 6.5, pc), BC(0, -5.75, -1.5, 13, 13.25, 7, pc), BC(0, -3.75, 5, 11, 11.25, 4.5, pc), BC(0, -1, 9, 8, 8, 2.75, pc)], hijos=[P('tail', (0, 5.25, 11.25), cajas=[BC(0, -.6, -.5, 2, 1.25, 1.5, pc)])])
    col = lambda n, s: P(n, (s * 1.75, 3.25, -5.1), (6, 0, s * -4), cajas=[BC(0, -.75, -.6, 1.25, 4.5, 1.25, X_), BC(0, 3.5, -.45, .9, 4, .9, X_)])
    cabeza = P('head', (0, 12.75, -7), cajas=[BC(0, -3.25, -2.5, 8.5, 8, 4, pc), BC(0, -4, -4.5, 7, 6.25, 5, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 2)), BC(-1.75, .4, -6.25, 3.4, 3.4, 2.75, K_), BC(1.75, .4, -6.25, 3.4, 3.4, 2.75, K_), BC(0, -.4, -6, 2.75, 1.4, 2, capa(nar, .03, tipo='cuero'))],
               hijos=[col('right_tusk', -1), col('left_tusk', 1), P('jaw', (0, 3, -1.5), cajas=[BC(0, -.25, -3.4, 3.4, 1.5, 3.5, boca(c['piel']))])])

    def del_(n, x):
        s = np.sign(x); return P(n, (x, 17, -4), cajas=[BC(s * .5, -2.5, -2.25, 2.75, 5.25, 4.5, pc), BC(s * 1.1, 2.25, -1.9, 2.1, 3.75, 3.75, A), BC(s * 2.25, 5.75, -2.75, 4.75, 1.25, 5, A)])

    def tras(n, x):
        s = np.sign(x); return P(n, (x, 20.5, 8.25), cajas=[BC(s * .2, -2, -2, 2.75, 3.25, 4, pc), BC(s * .6, 1, -1.4, 2.25, 1.6, 3, A), BC(s * 1.5, 2.4, -3.5, 4, 1.1, 6, A)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 5, 3.75))
