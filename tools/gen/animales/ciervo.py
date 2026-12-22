"""Ciervo: cuello con melena oscura, escudo anal claro, patas finas y astas ramificadas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='965634', lomo='7a4226', claro='b87c52', crema='ecdcba', melena='5c3820', pata='6e4028', casco='2a1f1a', nariz='1c1412', ojo='4a2a16', linea='2a1810', asta='8a7052', asta_cl='e6d8bc')
TIPOS = [{}, dict(piel='a87850', lomo='8a5e3a', claro='c49a6e', melena='7a5636', pata='80583a'),
         dict(piel='6a4834', lomo='4e3322', claro='866248', crema='d0bc9c', melena='3a261a', pata='4a3224'),
         dict(piel='e8dcc6', lomo='d4c4a8', claro='f2eada', crema='fffaf0', melena='cab896', pata='d8c8ac', casco='8a7864', nariz='c08a80', linea='8a7460')]
ASTAS = ('antlers',)


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 4.5, 7)); r = mez(r, c['claro'], suave(V, 10, 12.5) * .8)
        r = mez(r, c['lomo'] * .8, ((np.abs(q.X) < .75) & (q.cara == 'arriba')) * .7)
        r = mez(r, c['crema'], (V > 12.4) * .8)
        return mez(r, c['crema'], ((q.cara == 'detras') & (q.Y > 6) & (np.abs(q.X) < 2.5) | (L > 8.4) & (V > 6) & (V < 11)) * 1.0)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 12, 16))
    cuello = lambda q: mez(mez(c['piel'], c['melena'], suave(q.y, -8, -3) * .9), c['melena'], (q.cara == 'frente') * .6)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1))
        if q.cara == 'frente':
            r = mez(r, c['claro'], (np.abs(q.x) > .9) * .5)
        return mez(r, c['crema'], (q.y > .9) * .8)
    asta = capa(lambda q: mez(c['asta'], c['asta_cl'], suave(q.b, .1, -1)), .1)
    A = lambda: BC(0, -4, -.5, 1, 4.25, 1, asta)

    def cuerno(l, s):
        return P('%s_antler' % l, (1.4 * s, -2.8, -1.2), (-24, 0, 26 * s), cajas=[BC(0, -7, -.5, 1, 8, 1, asta)], hijos=[
            P('%s_antler_t1' % l, (0, -1, 0), (62, 0, 0), cajas=[A()]), P('%s_antler_t2' % l, (0, -5, 0), (48, 0, 0), cajas=[A()]),
            P('%s_antler_up' % l, (0, -7, 0), (26, 0, -8 * s), cajas=[BC(0, -6, -.5, 1, 6.25, 1, asta)], hijos=[
                P('%s_antler_t3' % l, (0, -5, 0), (40, 0, -10 * s), cajas=[A()]), P('%s_antler_t4' % l, (0, -5, 0), (-15, 0, 35 * s), cajas=[A()])])])
    pc, pp, R = capa(pelaje, .07, dientes=.7), capa(pierna, .05, dientes=.6), capa(rostro, .05)
    cuerpo = P('body', (0, 9, 0), cajas=[BC(0, -4.5, -8.5, 7.5, 9, 8.5, pc), BC(0, -4, 0, 7, 8, 8.5, pc)], hijos=[
        P('tail', (0, -3, 8), (25, 0, 0), cajas=[BC(0, -.5, -.5, 2, 3.5, 1, capa(lambda q: c['lomo'] if q.cara == 'detras' else c['crema']))])])
    ore = oreja(c['piel'], c['crema'], c['lomo'])
    cabeza = P('head', (0, -9, 0), (-22, 0, 0), cajas=[
        BC(0, -3.5, -4, 5.5, 5.5, 6, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 3)),
        BC(0, -1, -8, 3.5, 3, 4.5, hocico(lambda q: mez(c['piel'], c['lomo'], .3) if q.cara == 'arriba' else mez(c['piel'], c['crema'], (q.b > .1) * .8), c['nariz'], c['linea'], 1.25, 1.25)),
    ], hijos=orejas(2.3, -2.4, .5, lambda l: [BC(0, -4, -.5, 2, 4.25, 1, ore)], 62, 15) + [P('antlers', (0, 0, 0), hijos=[cuerno('right', -1), cuerno('left', 1)])])
    nuca = P('neck', (0, 8, -6.5), (34, 0, 0), cajas=[BC(0, -10, -2, 4, 11.5, 4.5, capa(cuello, .1, dientes=1.0)), BC(0, -5.5, -3, 5, 7.5, 6, capa(cuello, .16, dientes=1.0))], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .5, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 12, -6), cajas=[BC(0, -3, -1.5, 3, 7, 3.5, pc), BC(0, 4, -1, 2, 6.5, 2, pp), BC(0, 10, -1.5, 2.5, 2, 3, cas)])
    tras = lambda n, x: P(n, (x, 12, 6), cajas=[BC(0, -4, -2.25, 3, 8, 4.5, pc), BC(0, 4, -.25, 2, 6.5, 2, pp), BC(0, 10, -.75, 2.5, 2, 3, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 2.3, 2.2))
