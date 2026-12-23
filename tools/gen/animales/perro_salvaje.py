"""Perro salvaje africano: manchas negras, fuego y blancas, orejas redondas y punta de cola blanca."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c07c34', lomo='9a5e24', claro='e0b070', negro='241a14', blanco='ece0c8', hocico='1c1612', nariz='0c0806', ojo='8a5220', linea='100a06', oreja='d8b098', garra='6a5a48', punta='f6f0e4')
TIPOS = [{}, dict(piel='74522c', lomo='54381c', claro='9a7448', negro='1a120c', blanco='d0c098'), dict(piel='d8a45a', lomo='b8823e', claro='ecc888', negro='3a2a1a', blanco='f6ecd0'),
         dict(piel='ecdcc0', lomo='d4bf9c', claro='f8f0e0', negro='8a7a68', blanco='ffffff', hocico='6a5a4c', nariz='3a2e28')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manta(q, base):
        V, L, S = desplegar(q); a, b = ruido(V * .42 + S * 9, L * .42, S * 4, 5), ruido(V * .45 + 30, L * .45 + S * 11, S * 4, 17)
        r = mez(base, c['negro'], (a > .55) * 1.0)
        return mez(r, c['blanco'], (b > .66) * 1.0)
    cuerpo_ = lambda q: manta(q, mez(c['lomo'], c['piel'], suave(q.Y, 7, 10)))
    pierna = lambda q: manta(q, mez(c['piel'], c['claro'], suave(q.Y, 14, 20)))

    def rostro(q):
        r = mez(c['piel'], c['claro'], suave(q.y, -3, 0)); x = np.abs(q.x)
        if q.cara in ('frente', 'arriba'):
            r = mez(r, c['negro'], (x < .4) * .95)
        return mez(r, c['hocico'], ((q.y > .5) & (q.cara != 'arriba')) * .9)

    def cola(q):
        if q.pieza == 'tail':
            return mez(c['piel'], c['negro'], suave(q.y, 1.5, 3))
        return mez(c['negro'], c['punta'], suave(q.y, 1.2, 2))
    pc, pp, R, T = capa(cuerpo_, .07, dientes=.4), capa(pierna, .05), capa(rostro, .05), capa(cola, .13, dientes=.8)
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -3.25, -6, 5.25, 7, 6.25, pc), BC(0, -2.75, 0, 4.75, 5.75, 6, pc)], hijos=[
        P('tail', (0, -1.75, 5.75), (30, 0, 0), cajas=[BC(0, -.25, -1, 1.75, 4, 1.75, T)], hijos=[P('tail_tip', (0, 3.25, 0), (-6, 0, 0), cajas=[BC(0, 0, -1.25, 2.5, 4.75, 2.5, T)])])])
    ore = capa(lambda q: mez(c['negro'], c['oreja'], ((np.abs(q.a) < .6) & (q.b > -.6)) * 1.0) if q.cara == 'frente' else mez(c['piel'], c['negro'], .7), .04)
    cabeza = P('head', (0, 8, -5.5), cajas=[BC(0, -1.75, -.75, 3.75, 4.25, 2.5, pc), BC(0, -3, -4.25, 5, 4.75, 4.25, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 3)), BC(0, -.5, -7.25, 2.5, 2.1, 3.5, hocico(c['hocico'], c['nariz'], c['linea'], .75, .75, False))],
               hijos=[P('jaw', (0, 1.25, -3.25), cajas=[BC(0, .3, -3.5, 2, 1, 4, boca(c['hocico']))])] + orejas(2.1, -2.4, -1.4, lambda l: [BC(0, -3, -.5, 3, 3.25, 1, ore), BC(0, -3.75, -.5, 2, .75, 1, capa(c['negro'], .04))], 26))
    del_ = lambda n, x: P(n, (x, 12.5, -4.25), cajas=[BC(0, -2.5, -1.4, 2.4, 6, 3, pc), BC(0, 3.25, -.9, 1.9, 6.75, 1.9, pp), pie(11.5, 2.4, 3, -1.75, 1.25, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 12.5, 4.25), cajas=[BC(0, -2.75, -1.75, 2.5, 6.5, 3.75, pc), BC(0, 3.5, -.6, 1.9, 6.5, 1.9, pp), pie(11.5, 2.4, 3, -1.4, 1.25, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.5, 1.4))
