"""Ñu: hombros altos y grupa baja, cara larga negra, barba, crin y cuernos de vaca."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='6e7278', lomo='565a60', claro='8a8e94', raya='34363a', negro='201d1d', barba='262222', cola='1c1919', pata='5e5a56', casco='16120f', nariz='0e0c0c', ojo='2e1c12', linea='0c0a0a', cuerno='3a342e', cuerno_cl='8c8474')
TIPOS = [{}, dict(piel='8a7866', lomo='6e5e4e', claro='a89682', raya='4a3e34', negro='30261f', barba='ece4d2', cola='261e18', pata='7a6856'), dict(piel='50382a', lomo='38261c', claro='6a4e3a', raya='261912', negro='1c1310', barba='1c1310', cola='efe8d8', pata='3e2c22')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 5, 8)); r = mez(r, c['claro'], suave(V, 11, 14) * .35)
        o = .7 * np.sin(V * .7 + 2)
        return mez(r, c['raya'], ((np.abs((L + o) % 2.4 - 1.2) < .42) & (L < -.5) & (V > 5) & (V < 13.5)) * .8)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 14, 18))
    cuello = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -4, 0)), c['raya'], ((np.abs((q.z + .5 * np.sin(q.y)) % 2.2 - 1.1) < .4) & (q.cara in ('lado_a', 'lado_b'))) * .8)
    rostro = lambda q: mez(c['negro'], c['piel'], ((q.cara in ('lado_a', 'lado_b')) & (q.c > .3)) * .45 + (_h(q.i, q.j // 3, 0 * q.i, 4) > .85) * .12)

    def bezo(q):
        r = mez(c['negro'], c['piel'], suave(q.c, 1.4, -1) * .3); x = np.abs(q.x)
        return mez(r, c['nariz'], ((q.cara == 'frente') & (np.abs(x - 1.5) < .6) & (np.abs(q.b + .3) < .3)) * 1.0)
    pc, pp, Cu, R, M, Ba = capa(pelaje, .1, dientes=.5), capa(pierna, .06), capa(cuello, .12, dientes=.4), capa(rostro, .07), capa(bezo, .04), capa(c['barba'], .2, dientes=1.0)
    cr, co = capa(c['negro'], .18), capa(c['cola'], .16, dientes=1.0)
    asta = capa(c['cuerno'], .04, tipo='liso'); punta = capa(lambda q: mez(c['cuerno_cl'], c['cuerno'], suave(q.b, -.6, .8)), .04, tipo='liso')

    def cuerno(n, s):
        return P(n, (s * 1.6, -3.5, -1.5), (0, s * 8, s * 100), cajas=[BC(0, -4.5, -.9, 1.75, 5, 1.75, asta)], hijos=[P(n + '_tip', (0, -4.2, 0), (0, 0, -s * 105), cajas=[BC(0, -3.75, -.6, 1.25, 4, 1.25, punta)])])
    cuerpo = P('body', (0, 9, 0), (-3, 0, 0), cajas=[BC(0, -5.75, -8.5, 8.75, 11, 8.5, pc), BC(0, -4.75, 0, 7.75, 8.75, 8.5, pc), BC(0, -6.5, -7.5, 4, 1, 7, cr)], hijos=[P('tail', (0, -3.5, 8.25), (16, 0, 0), cajas=[BC(0, 0, -.5, 1, 4, 1, pc), BC(0, 3.5, -.75, 2, 7.5, 1.75, co)])])
    ore = oreja(c['negro'], c['piel'], c['negro'])
    cabeza = P('head', (0, -6.5, 0), (-46, 0, 0), cajas=[BC(0, -3.5, -5, 5.5, 6, 6, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 1)), BC(0, -1, -10.5, 4.75, 4, 6, M), BC(0, 2, -5, 2, 4.5, 4, Ba)],
               hijos=orejas(2.4, -2.4, .4, lambda l: [BC(0, -3.5, -.5, 1.5, 3.75, 1, ore)], 74) + [cuerno('right_horn', -1), cuerno('left_horn', 1)])
    nuca = P('neck', (0, 6, -7), (72, 0, 0), cajas=[BC(0, -7.5, -2.75, 5, 9.5, 6, Cu), BC(0, -7.5, 3, 1.5, 9, 2, cr), BC(0, -6.5, -4.25, 2, 7, 2, Ba)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 13, -6), cajas=[BC(0, -4, -2, 3.25, 8, 4, pc), BC(0, 4, -1.25, 2.25, 5.5, 2.25, pp), BC(0, 9, -1.75, 2.75, 2, 3.25, cas)])
    tras = lambda n, x: P(n, (x, 13, 6.5), cajas=[BC(0, -4, -2.25, 3.25, 7.75, 4.75, pc), BC(0, 3.5, -.5, 2.25, 6, 2.25, pp), BC(0, 9, -1, 2.75, 2, 3.25, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 2.8, 2.5))
