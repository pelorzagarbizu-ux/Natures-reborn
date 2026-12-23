"""Oso hormiguero: trompa de tubo, banda negra con filo blanco y cola como una bandera."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a8072', lomo='635a4e', claro='a89e8e', negro='241e1a', blanco='ece6d8', pata='d8d0be', cola='5a5044', cola_cl='7e7262', nariz='14100e', ojo='3a2416', linea='0e0a08', garra='4a4036', oreja='b0a494')
TIPOS = [{}, dict(piel='5c5246', lomo='3e362c', claro='7a6e5e', blanco='bcb3a0', pata='a89c86', cola='362e26', cola_cl='554a3e'), dict(piel='b0a898', lomo='8a8274', claro='ccc4b2', blanco='f4eede', negro='3a322a', pata='e4dcc8', cola='7a7264', cola_cl='a49a88'),
         dict(piel='d0ae78', lomo='ac8c5a', claro='e4c896', blanco='e8d0a0', negro='241c14', pata='dcc08c', cola='8a6a40', cola_cl='b8945c', oreja='c89a70')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 7.5, 11)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 5, S * 0, 6) > .78) * .5)
        if q.pieza == 'body':
            u = L + 7.5 - (17.5 - V) * .95 * 1.0; banda = (np.abs(u) < 1.6) & (V > 9)
            r = mez(r, c['blanco'], ((np.abs(u) < 2.3) & (V > 8.6)) * 1.0); r = mez(r, c['negro'], (banda | ((V > 16) & (L < 0)) | (q.cara == 'frente')) * 1.0)
        return r

    def patad(q):
        r = mez(c['pata'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .8) * .4)
        return mez(r, c['negro'], (((q.Y > 18.3) & (q.Y < 20)) | (q.Y > 22.6)) * 1.0)
    patat = lambda q: mez(c['piel'], c['negro'], suave(q.Y, 14, 18) * .85)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2, -.5)), c['blanco'], ((q.cara in ('lado_a', 'lado_b')) & (q.y > .3)) * .5)

    def trompa(q):
        r = mez(c['piel'], c['claro'], suave(q.c, .5, -.8) * .8); x = np.abs(q.x)
        if q.cara == 'frente':
            return mez(c['nariz'], c['piel'], (q.b > .3) * .6)
        return mez(r, c['nariz'], (q.z < -9.6) * .9 + ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.b - .3) < .15) & (q.z < -7)) * .5)

    def cola(q):
        r = mez(c['cola'], c['cola_cl'], (_h(q.i, (q.j + 3 * (q.i % 3)) // 7, 0 * q.i, 6) > .55) * .7)
        return mez(r, c['lomo'], (q.cara == 'arriba') * .6)
    pc, pd, pt, R, T = capa(pelaje, .13, dientes=.6), capa(patad, .08), capa(patat, .09), capa(rostro, .05), capa(cola, .24, dientes=1.5)
    cuerpo = P('body', (0, 12, 0), cajas=[BC(0, -3.75, -7, 6.5, 8.25, 7.25, pc), BC(0, -4.25, 0, 6.75, 8.5, 7, pc), BC(0, -5, -5.5, 2, 1.25, 11, capa(lambda q: mez(c['lomo'], c['negro'], .4), .2, dientes=.6))], hijos=[
        P('tail', (0, -2, 6.75), (-16, 0, 0), cajas=[BC(0, -1.25, -.25, 2.5, 7, 6.25, T)], hijos=[P('tail_tip', (0, 0, 5.75), (-8, 0, 0), cajas=[BC(0, -1.5, -.25, 2.75, 7.5, 8, T)])])])
    ore = oreja(c['oreja'], c['negro'], c['oreja'], .3, 0)
    cabeza = P('head', (0, 10.5, -6.75), (14, 0, 0), cajas=[BC(0, -2, -4, 4.25, 4, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.6, -7.5, 2.75, 2.6, 4, capa(trompa, .05)), BC(0, -.1, -11, 2, 2, 4, capa(trompa, .04))],
               hijos=orejas(1.8, -1.6, .2, lambda l: [BC(0, -1.25, -.5, 1.25, 1.4, .9, ore)], 24) + [P('tongue', (0, 1.1, -10.5), cajas=[BC(0, 0, -4.5, .5, .4, 5, capa(hx('d07a80'), .02, tipo='liso'))])])
    del_ = lambda n, x: P(n, (x, 14, -4.75), cajas=[BC(0, -2.5, -1.75, 3, 6.25, 3.5, pd), BC(0, 3.25, -1.4, 2.75, 4.75, 2.9, pd), pie(10, 2.9, 3.75, -1.9, 2.5, c['negro'], c['garra'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 14, 4.5), cajas=[BC(0, -2.75, -2, 3, 6.75, 4.25, pt), BC(0, 3.5, -1.1, 2.6, 4.75, 2.75, pt), pie(10, 2.75, 3.75, -1.6, 2, c['negro'], c['garra'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.1, 2))
