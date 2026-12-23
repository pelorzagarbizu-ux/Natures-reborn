"""Kiwi: coco con patas, pelillos en vez de plumas y pico de aguja de punto."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pluma='7e6040', cl='9c7c52', os='56402a', vientre='907252', cabeza='6e543a', pico='dccdb2', pico_os='a89478', nariz='3a2a1e', ojo='2a180c', pata='94867a', una='4a4038', linea='0e0806', bigote='2e241a')
TIPOS = [{}, dict(pluma='8a8478', cl='aaa498', os='5e5a52', vientre='a09a8e', cabeza='7a746a', pico='cfc4b0', pata='94887a', bigote='3a352e'), dict(pluma='8e5c3a', cl='b07c4e', os='5a3420', vientre='986846', cabeza='7a4c30', pico='d0b898', pata='8a6e58', bigote='34200f'),
         dict(pluma='f0ece4', cl='fdfaf4', os='d4cdc0', vientre='f4f0e8', cabeza='e8e2d8', pico='ecdcc8', pico_os='c8b8a2', nariz='a87868', ojo='8a1c24', pata='e0b8a8', una='b88a7c', linea='8a5a54', bigote='c8bca8')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelillo(q):
        V, L, S = desplegar(q)
        r = mez(c['pluma'], c['vientre'], suave(V, 20, 22) * .7); g = _h(q.i, (q.j + 3 * (q.i % 3)) // 5, S, 6); r = mez(r, c['cl'], (g > .7) * .75); return mez(r, c['os'], (g < .24) * .7)
    rostro = lambda q: mez(mez(c['cabeza'], c['cl'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .74) * .5), c['os'], suave(q.y, -.6, -1.6) * .4)
    pico = lambda q: mez(mez(c['pico'], c['pico_os'], (q.b > .1) * .6 + suave(q.z, -4, -7) * .4), c['nariz'], ((q.cara == 'frente')) * .8)
    M, R, K_ = capa(pelillo, .2, dientes=1.4), capa(rostro, .1), capa(pico, .03, tipo='liso'); G = capa(c['bigote'], .02, tipo='liso')
    cuerpo = P('body', (0, 18, 0), (8, 0, 0), cajas=[BC(0, -2.5, -4, 5, 5, 3, M), BC(0, -3.25, -1.75, 6.25, 6.25, 4.75, M), BC(0, -2.75, 2.5, 5, 5, 1.75, M)], hijos=[P('tail', (0, 0, 4), cajas=[BC(0, -1.25, -.25, 3, 2.75, .75, M)])])
    cabeza = P('head', (0, 17.25, -3.75), (8, 0, 0), cajas=[BC(0, -1.75, -2.75, 3.75, 3.25, 3.75, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, .1, -4.25, 1.4, 1.1, 1.75, K_), BC(0, .3, -7.75, .9, .75, 3.75, K_)] + [BC(s * 1.4, .4 + .5 * k, -3.6, 1.1, .2, .2, G) for s in (-1, 1) for k in (0, 1)])
    zanca = lambda q: mez(c['pata'], c['una'], (q.j % 2 == 1) * .3)
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.6, 20.25, .4, (2.1, 1.75, 2.4), (1.25, 1.25), (2.5, 3.1, .75), M, zanca, c['una']))
