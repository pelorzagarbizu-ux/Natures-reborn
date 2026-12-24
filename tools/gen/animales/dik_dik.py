"""Dik-dik: un antílope de bolsillo con flequillo."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b08a62', lomo='8a7a6c', claro='c8a47c', blanco='f4ead8', tupe='7a4a28', nariz='1e1614', pata='c89a6c', casco='241c18', cuerno='2a2220', ojo='140c0a', linea='100a08', ore='f0d0bc', aro='f8f0e0')
TIPOS = [{}, dict(piel='c87c48', lomo='a06438', claro='dc9a68', tupe='6a3418', pata='d48c58'), dict(piel='8e8478', lomo='6e665e', claro='aca294', tupe='4a423c', pata='a49886'), dict(piel='ecdcc4', lomo='d8c6aa', claro='f8eedc', tupe='c8a880', pata='f0e2ca', cuerno='9a8670', nariz='b88078', linea='7a6048', blanco='ffffff')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 14, 16.5)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .74) * .5); return mez(r, c['blanco'], ((V > 18.4) | ((q.cara == 'detras') & (np.abs(q.X) < 1.3))) * .95)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 18, 20))

    def rostro(q):        # el aro claro del ojo
        r = mez(c['lomo'], c['piel'], suave(q.y, -2, -.6)); x = np.abs(q.x); return mez(r, c['aro'], ((q.cara == 'frente') & (x > .2) & (q.j < 7)) * .55 + (q.y > .8) * .6)
    pc, pp, R, Cu = capa(pelaje, .1, dientes=.5), capa(pierna, .05), capa(rostro, .05), capa(lambda q: mez(c['piel'], c['blanco'], ((q.cara == 'frente') & (q.b < .4)) * .8), .1); Tu = capa(c['tupe'], .16, dientes=1); As = capa(lambda q: mez(c['cuerno'], c['cuerno'] * 1.6, (q.j % 2 == 0) * .4), .02, tipo='liso')
    cuerpo = P('body', (0, 16, 0), cajas=[BC(0, -2.4, -4.25, 4, 4.9, 4.4, pc), BC(0, -2.75, 0, 4.25, 5.25, 4.25, pc)], hijos=[P('tail', (0, -1.4, 4), (24, 0, 0), cajas=[BC(0, -.2, -.3, 1, 1.5, .75, pc)])])
    ore = oreja(c['piel'], c['ore'], c['lomo'])
    trompa = lambda q: mez(c['tupe'], c['piel'], .5)
    cabeza = P('head', (0, -4, -.2), cajas=[BC(0, -2.6, -2.9, 3.5, 3.6, 3.75, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 1)), BC(0, -.75, -4.9, 1.9, 1.75, 2.25, hocico(c['claro'], c['nariz'], c['linea'], .75, .75)), BC(0, -1.1, -5.4, 1.4, 1.1, 1.4, capa(trompa, .04)), BC(0, -1.2, -5.6, 1.2, .7, .5, capa(c['nariz'], .02, tipo='liso')), BC(0, -3.4, -1.9, 1.75, 1.25, 2.25, Tu)],
               hijos=[P('jaw', (0, .7, -2.4), cajas=[BC(0, 0, -2, 1.4, .6, 2.4, boca(c['blanco']))])] + [P(n, (s * .85, -2.5, -.4), (-22, 0, s * 8), cajas=[BC(0, -1.75, -.3, .6, 2, .6, As)]) for n, s in (('right_horn', -1), ('left_horn', 1))] + orejas(1.5, -1.9, .3, lambda l: [BC(0, -2.75, -.4, 1.75, 3, .8, ore)], 42, 12))
    nuca = P('neck', (0, 14.75, -3.4), (24, 0, 0), cajas=[BC(0, -4.25, -1.1, 2.1, 5.5, 2.5, Cu)], hijos=[cabeza])
    cas = capa(c['casco'], .04)
    del_ = lambda n, x: P(n, (x, 17.5, -2.9), cajas=[BC(0, -1.5, -1, 1.6, 3.5, 2.1, pc), BC(0, 1.75, -.5, .95, 4.1, 1.1, pp), BC(0, 5.6, -.8, 1.2, .9, 1.5, cas)])
    tras = lambda n, x: P(n, (x, 17.5, 2.9), cajas=[BC(0, -1.9, -1.4, 1.8, 4, 3, pc), BC(0, 1.75, -.1, .95, 4.1, 1.1, pp), BC(0, 5.6, -.4, 1.2, .9, 1.5, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 1.15, 1.15))
