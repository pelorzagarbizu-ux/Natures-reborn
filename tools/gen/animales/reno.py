"""Reno: collar de pelo claro, morro ancho, calcetines blancos y astas largas hacia atrás."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='7a624c', lomo='5a4636', claro='a08a70', crema='eee8da', collar='e2dac8', pata='54402f', casco='2a221e', nariz='2a201c', ojo='3a2416', linea='1c1410', asta='b0966c', asta_cl='ece0c4')
TIPOS = [{}, dict(nariz='e0302c'), dict(piel='4c3626', lomo='32221a', claro='6e5442', crema='c4b49e', collar='a8977f', pata='30221a'), dict(piel='c2b498', lomo='a4967c', claro='dad0ba', crema='faf7ee', collar='f2ede0', pata='8a7862', asta='c4ae86')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 6.5, 9)); r = mez(r, c['claro'], ((V > 12) & (V < 13.6) & (q.pieza == 'body')) * .8); r = mez(r, c['lomo'], ((V > 13.6) & (q.pieza == 'body')) * .6)
        r = mez(r, c['crema'], ((V > 15.2) & (q.pieza == 'body')) * .8)
        return mez(r, c['crema'], ((q.cara == 'detras') & (np.abs(q.X) < 2.4) & (q.Y > 8) | (L > 8.4) & (V > 8) & (V < 12)) * 1.0)
    pierna = lambda q: mez(mez(c['piel'], c['pata'], suave(q.Y, 13, 17)), c['crema'], (q.Y > 20.2) * .9)
    cuello = lambda q: mez(c['piel'], c['collar'], suave(q.y + (q.cara == 'frente') * 3 - (q.cara == 'detras') * 3, -7.5, -4.5))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1)); x = np.abs(q.x)
        return mez(r, c['lomo'], (q.cara == 'frente') * (x < .8) * .6)
    asta = capa(lambda q: mez(c['asta'], c['asta_cl'], suave(q.Y, -14, -24) * .5 + (ruido(q.X, q.Y, q.Z, 3) > .62) * .25), .08)
    punta = capa(c['asta_cl'], .06)

    def cuerno(n, s):       # viga hacia atras que sube, candiles delanteros y pala sobre la frente
        return P(n, (s * 1.6, -3, -1.2), (-10, 0, s * 22), cajas=[
            BC(0, -7, -.5, 1.25, 8, 1.25, asta), BC(0, -8, -.5, 1.25, 1.25, 5.5, asta), BC(0, -14, 4, 1.25, 7, 1.25, asta), BC(0, -15, -.5, 1.25, 1.25, 5.75, asta),
            BC(0, -17.5, -.5, 1, 3, 1, punta), BC(0, -17, 2, 1, 2.5, 1, punta), BC(0, -11.5, 1.5, 1, 1, 3, asta), BC(0, -13.5, 1.5, 1, 2.25, 1, punta), BC(0, -10, 5, 1, 1, 2, punta),
            BC(0, -4.5, -3.5, 1, 1, 3.25, asta), BC(0, -7, -4.25, 1, 3.5, 1.5, punta)])
    pc, pp, R, Cu = capa(pelaje, .1, dientes=.8), capa(pierna, .06, dientes=.4), capa(rostro, .06), capa(cuello, .18, dientes=1.0)
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -4.75, -9, 8, 9.5, 9, pc), BC(0, -4.25, 0, 7.75, 8.75, 8.5, pc), BC(0, -5.5, -8, 5, 1, 6, pc)], hijos=[
        P('tail', (0, -3, 8), (25, 0, 0), cajas=[BC(0, -.5, -.5, 2, 3, 1.25, capa(lambda q: c['lomo'] if q.cara == 'detras' else c['crema']))])])
    ore = oreja(c['piel'], c['crema'], c['lomo'])

    def morro(q):
        r = mez(c['claro'], c['crema'], (q.b > .1) * .9) if q.cara != 'arriba' else mez(c['piel'], c['claro'], .4)
        return mez(r, c['crema'], (q.c < -.5) * .5)
    cabeza = P('head', (0, -8.5, 0), (-24, 0, 0), cajas=[
        BC(0, -3.5, -4.25, 6, 5.75, 6, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 3)),
        BC(0, -1.25, -8.75, 4.5, 3.75, 5, hocico(morro, c['nariz'], c['linea'], 1.5, 1.5)),
    ], hijos=orejas(2.5, -2.4, .3, lambda l: [BC(0, -3, -.5, 2, 3.25, 1, ore)], 58, 10) + [cuerno('right_antler', -1), cuerno('left_antler', 1)])
    nuca = P('neck', (0, 9, -7.5), (40, 0, 0), cajas=[BC(0, -9.5, -2.25, 5, 11, 5, Cu), BC(0, -5.5, -4, 6, 8, 7, Cu)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .5, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 14, -6.5), cajas=[BC(0, -3, -1.75, 3.25, 6.5, 3.75, pc), BC(0, 3.5, -1.25, 2.5, 5, 2.5, pp), BC(0, 8, -2, 3.25, 2, 3.75, cas)])
    tras = lambda n, x: P(n, (x, 14, 5.5), cajas=[BC(0, -3.5, -2.25, 3.25, 7, 4.75, pc), BC(0, 3.5, -.5, 2.5, 5, 2.5, pp), BC(0, 8, -1.25, 3.25, 2, 3.75, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 2.5, 2.4))
