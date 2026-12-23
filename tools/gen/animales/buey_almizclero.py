"""Buey almizclero: una manta de pelo hasta los tobillos, silla clara en el lomo y cuernos como una raya en medio."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='4a3426', lomo='38261b', claro='684a34', silla='a88a64', falda='2c1e16', pata='cdbb9c', casco='1c1614', morro='5a4436', blanco='d8ccb8', nariz='141010', ojo='2a1810', linea='0e0a08', cuerno='b8a482', cuerno_os='6a5842', punta='241c18')
TIPOS = [{}, dict(piel='7a5e44', lomo='644a34', claro='947656', silla='cdb48c', falda='523c2a', morro='846a52', cuerno='cdbb98'), dict(piel='2c2320', lomo='1e1816', claro='403430', silla='7e6a54', falda='16110f', morro='3a2e2a', pata='a89a82', cuerno='9a8868'),
         dict(piel='e4dac8', lomo='d2c4ac', claro='f4eee0', silla='f8f4ea', falda='c0b098', morro='ecE4d4'.lower(), blanco='faf6ee', pata='e8dfcc', cuerno='c8b490')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manto(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + 1.6 * ruido(q.X * .5, 0, q.Z * .5, 3), 4, 9)); r = mez(r, c['claro'], (_h(q.i, q.j // 5, 0 * q.i, 6) > .8) * .6)
        r = mez(r, c['silla'], ((V < 5.2 + ruido(q.X, 0, q.Z, 5)) & (np.abs(L - 2.5) < 4.5)) * .85); return mez(r, c['falda'], suave(V, 13, 18) * .8)

    def flecos(q):        # la manta cuelga en mechones hasta casi el suelo
        rgb, _ = pc(q); l = q.h - (_h(q.i // 2, 0 * q.i, 0 * q.i, 21) * 5 + _h(q.i, 0 * q.i, 0 * q.i, 22) * 2.5); rgb = rgb * np.where(q.i % 4 == 0, .84, 1)[..., None]
        return rgb, ((q.j < l) & (q.cara not in ('arriba', 'abajo'))).astype(float)
    pc = capa(manto, .16, dientes=.8); pp = capa(lambda q: mez(c['falda'], c['pata'], suave(q.Y, 17.5, 19)), .1)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .5) * .7); return mez(r, c['claro'], ((q.cara == 'frente') & (np.abs(q.x) < 1.2)) * .4)

    def bezo(q):
        x = np.abs(q.x); r = mez(c['morro'], c['blanco'], ((q.b > .15) & (q.cara != 'arriba')) * .9); return mez(r, c['nariz'], ((q.cara == 'frente') & (q.b < .1) & (x < 1.7)) * .95)
    R, M = capa(rostro, .14, dientes=.5), capa(bezo, .06)
    boss = capa(lambda q: mez(mez(c['cuerno'], c['cuerno_os'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .6) * .4), c['cuerno_os'] * .5, (np.abs(q.x) < .3) * .9), .05, tipo='liso'); asta = capa(lambda q: mez(c['cuerno'], c['cuerno_os'], (q.j % 4 == 3) * .4), .04, tipo='liso'); pun = capa(c['punta'], .05, tipo='liso')

    def cuerno(n, s):        # baja pegado a la cara y se riza hacia fuera
        return P(n, (s * 3.9, -4.4, -2.6), (0, 0, -s * 10), cajas=[BC(0, -.4, -1.25, 2, 6, 2.4, asta)], hijos=[P(n + '_mid', (0, 5.2, 0), (-30, 0, -s * 22), cajas=[BC(0, -.4, -.9, 1.5, 3.4, 1.6, asta)], hijos=[P(n + '_tip', (0, 2.8, 0), (-52, 0, -s * 20), cajas=[BC(0, -.3, -.55, 1, 3, 1, pun)])])])
    cuerpo = P('body', (0, 10, 0), cajas=[BC(0, -7.5, -10, 13, 13, 11, pc), BC(0, -6, .5, 12.25, 11.5, 11, pc), BC(0, -8.75, -8, 8.5, 1.75, 7.5, pc)],
               hijos=[P('falda', (0, 4.5, 0), cajas=[BC(0, 0, -9.75, 13.6, 7.6, 21, capa_a(flecos))]), P('tail', (0, -2, 11.25), (12, 0, 0), cajas=[BC(0, 0, -.5, 2, 4, 1.25, pc)])])
    ore = oreja(c['piel'], c['claro'], c['lomo'])
    cabeza = P('head', (0, 8.5, -10.5), (14, 0, 0), cajas=[BC(0, -4.25, -5.5, 7.75, 8, 7, con_ojos(R, 'chico', t['ojo'], t['linea'], 3, 4)), BC(0, -.25, -9.5, 5.5, 4.5, 4.75, M), BC(0, -5.6, -5.25, 8.75, 2.4, 4.25, boss), BC(0, 3, -3.5, 5, 4, 3.5, capa(c['falda'], .18, dientes=1))],
               hijos=[P('jaw', (0, 3.6, -4), cajas=[BC(0, 0, -5, 4.25, 1.25, 5.5, boca(c['morro']))]), cuerno('right_horn', -1), cuerno('left_horn', 1)] + orejas(3.9, -2.2, 0, lambda l: [BC(0, -2.75, -.5, 2, 3, 1, ore)], 104))
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 15, -6), cajas=[BC(0, -3, -2.25, 4.5, 6, 4.75, pc), BC(0, 3, -1.75, 3.5, 4.25, 3.5, pp), BC(0, 7, -2.25, 4.25, 2, 4.5, cas)])
    tras = lambda n, x: P(n, (x, 15, 7.5), cajas=[BC(0, -3, -2.5, 4.5, 6, 5.25, pc), BC(0, 3, -1.25, 3.5, 4.25, 3.5, pp), BC(0, 7, -1.75, 4.25, 2, 4.5, cas)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.7, 3.5))


def capa_a(f):
    return f
