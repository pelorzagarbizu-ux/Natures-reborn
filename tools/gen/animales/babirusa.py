"""Babirusa: un cerdo con los colmillos puestos del revés."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a7468', lomo='6c584e', claro='a8948a', arruga='54443c', vientre='c0a8a0', pata='5a4a42', jeta='9a7c74', nariz='b88a84', ore='c09a92', diente='f0e2c0', diente_os='c0a474', cerda='3e322c', casco='2c2420', ojo='6a3a1c', linea='1a1210')
TIPOS = [{}, dict(piel='b08a70', lomo='8e6a52', claro='ccaa92', arruga='74543e', vientre='e0c4b0', pata='7a5a44', jeta='b88e76', nariz='d0a090', cerda='6a4c36'), dict(piel='5a5452', lomo='423d3c', claro='78706e', arruga='322e2d', vientre='948a86', pata='383332', jeta='6a605e', nariz='8a706c', ore='907874', cerda='201c1c'), dict(piel='dcb4a8', lomo='c49a8e', claro='ecccc2', arruga='aa8074', vientre='f6e0d8', pata='bc9084', jeta='e2b4a8', nariz='e89c98', ore='f0bcb4', cerda='c8a898', ojo='7a4a4a', linea='6a4640')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):         # pelado y lleno de pliegues
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + 1.3 * ruido(q.X * .5, 0, q.Z * .5, 3), 8, 11.5)); r = mez(r, c['claro'], (_h(q.i // 3, q.j // 2, 0 * q.i, 6) > .78) * .4); r = mez(r, c['vientre'], ((V > 17) & (q.pieza == 'body')) * .8)
        o = q.z + 1.2 * np.sin(q.y * .7); return mez(r, c['arruga'], ((np.abs((o + 40) % 3.5 - 1.75) < .28) & (q.cara in ('lado_a', 'lado_b', 'arriba')) & (_h(q.i // 4, q.j // 5, 0 * q.i, 8) > .35)) * .6)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 15.5, 19)); rostro = lambda q: mez(mez(mez(c['lomo'], c['piel'], suave(q.y, -3.5, -1.5)), c['claro'], ((q.y > 1) & (q.cara != 'arriba')) * .6), c['arruga'], ((q.cara == 'frente') & (q.j < 5) & (q.j % 2 == 1) & (np.abs(q.x) < 2)) * .5)

    def jeta(q):
        if q.cara == 'frente':
            return mez(c['nariz'], c['linea'], ((np.abs(np.abs(q.x) - .8) < .4) & (np.abs(q.b) < .5)) * .9)
        return mez(mez(c['jeta'], c['arruga'], ((q.j % 3 == 1) & (q.cara != 'abajo')) * .4), c['nariz'], (q.c < -.8) * .9)
    pc, pp, R, J = capa(cuero, .05, tipo='cuero'), capa(pierna, .04, tipo='cuero'), capa(rostro, .05, tipo='cuero'), capa(jeta, .04, tipo='cuero'); D = capa(lambda q: mez(c['diente'], c['diente_os'], (_h(q.i, q.j // 2, 0 * q.i, 5) > .7) * .4 + suave(q.b, .3, 1) * .4), .02, tipo='liso'); K_ = capa(c['cerda'], .14, dientes=1)
    # los de arriba salen por encima del morro y se curvan hacia los ojos
    sup = lambda n, s: P(n, (s * 1.35, -1.1, -6.6), (-14, 0, s * 8), cajas=[BC(0, -2.6, -.4, .75, 3, .8, D)], hijos=[P(n + '_mid', (0, -2.4, 0), (-46, 0, 0), cajas=[BC(0, -2.3, -.35, .65, 2.6, .7, D)], hijos=[P(n + '_tip', (0, -2.1, 0), (-52, 0, 0), cajas=[BC(0, -1.6, -.3, .55, 1.9, .55, D)])])])
    inf = lambda n, s: P(n, (s * 1.9, .3, -4.6), (-16, 0, s * 14), cajas=[BC(0, -2.9, -.35, .7, 3.1, .75, D)], hijos=[P(n + '_tip', (0, -2.7, 0), (-34, 0, 0), cajas=[BC(0, -1.6, -.3, .55, 1.9, .55, D)])])
    cuerpo = P('body', (0, 13, 1), cajas=[BC(0, -4.25, -8, 7.75, 8.75, 8.25, pc), BC(0, -4.5, 0, 8.25, 9, 7, pc)], hijos=[P('mane', (0, -4.3, -3), cajas=[BC(0, -.9, -4.5, 1, 1.25, 10, K_)]), P('tail', (0, -2, 6.75), (16, 0, 0), cajas=[BC(0, 0, -.35, .8, 4.75, .8, pp), BC(0, 4.4, -.5, 1.1, 1.4, 1, K_)])])
    ore = oreja(c['piel'], c['ore'], c['lomo'])
    cabeza = P('head', (0, 11.75, -6.6), (10, 0, 0), cajas=[BC(0, -3.4, -4.75, 6, 6.6, 5.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 3)), BC(0, -1.1, -9.25, 3.6, 3.75, 5, J), BC(0, -1.25, -9.9, 3.9, 2.9, 1.1, J)], hijos=orejas(2.4, -3, -.6, lambda l: [BC(0, -2, -.5, 1.75, 2.25, 1, ore)], 28) + [P('jaw', (0, 2.5, -4), cajas=[BC(0, -.1, -4.6, 2.75, 1.2, 5, boca(c['jeta']))], hijos=[inf('right_low_tusk', -1), inf('left_low_tusk', 1)]), sup('right_tusk', -1), sup('left_tusk', 1)])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 16.5, -4.25), cajas=[BC(0, -2.75, -1.75, 2.75, 5.25, 3.5, pc), BC(0, 2.4, -1, 1.9, 3.75, 2.1, pp), BC(0, 6, -1.5, 2.25, 1.5, 2.6, cas)])
    tras = lambda n, x: P(n, (x, 16.5, 5.4), cajas=[BC(0, -3, -2, 3, 5.75, 4.5, pc), BC(0, 2.6, -.6, 1.9, 3.5, 2.1, pp), BC(0, 6, -1.1, 2.25, 1.5, 2.6, cas)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.3, 2.3))
