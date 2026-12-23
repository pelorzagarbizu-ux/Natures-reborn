"""Casuario: dinosaurio con falda de pelo negro, casco de hueso y barbas rojas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pluma='1a181a', cl='38353a', os='0c0b0c', azul='2a6ac8', azul_cl='58a0f0', azul_os='1a4590', rojo='d42c2a', rojo_cl='f05a3a', casco='b08c60', casco_os='74522f', pico='262222', ojo='d89428', pata='8e8c70', pata_os='64624c', una='2a2620', linea='080808')
TIPOS = [{}, dict(azul='6a4ac0', azul_cl='9a7cf0', azul_os='3a2a88', rojo='e8b828', rojo_cl='f6dc5a', casco='b8946a', casco_os='7a5a38'), dict(azul='1a4aa0', azul_cl='3a72cc', azul_os='0e2a68', rojo='e87a20', rojo_cl='f0a044', casco='9a7a58', casco_os='5a4028', pata='8a8670'),
         dict(pluma='8e6c44', cl='c09c68', os='4a3624', azul='b89a6a', azul_cl='d8be8e', azul_os='8a6e48', rojo='a8683a', rojo_cl='c88a58', casco='b89870', casco_os='8a6a48', pico='3a3228', ojo='7a5424')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); cria = SEMILLA[0] // 13 == 3

    def falda(q):
        V, L, S = desplegar(q)
        g = _h(q.i, (q.j + 3 * (q.i % 4)) // 7, S, 6); r = mez(c['pluma'], c['cl'], (g > .72) * .8); r = mez(r, c['os'], (g < .22) * .8)
        return mez(r, c['os'], ((np.abs((V + 30) % 3.5 - 1.7) < .6) & cria) * .95)

    def cuello(q):
        r = mez(c['azul'], c['azul_cl'], suave(q.Y, 5, -1) * .7); r = mez(r, c['azul_os'], ((q.j % 3 == 2) & (_h(q.i, q.j, 0 * q.i, 3) > .3)) * .6)
        r = mez(r, c['rojo'], ((q.cara == 'detras') | ((q.cara in ('lado_a', 'lado_b')) & (q.c > .45))) * .85); return mez(r, c['pluma'], (q.Y > 4.4) * .9)
    rostro = lambda q: mez(mez(c['azul_cl'], c['azul'], suave(q.y, -2.5, 0)), c['azul_os'], (q.cara == 'arriba') * .5)
    casco = lambda q: mez(mez(c['casco'], c['casco_os'], suave(q.b, .9, -.6) * .5), c['casco_os'], (q.j % 3 == 2) * .4)
    barba = lambda q: mez(c['rojo'], c['rojo_cl'], (_h(q.i, q.j, 0 * q.i, 4) > .6) * .7)
    zanca = lambda q: mez(c['pata'], c['pata_os'], ((q.j % 2 == 1) & (_h(q.i, q.j, 0 * q.i, 4) > .35)) * .6)
    M, N, R, K_, W_ = capa(falda, .22, dientes=2.2), capa(cuello, .05, tipo='cuero'), capa(rostro, .05, tipo='cuero'), capa(casco, .04, tipo='liso'), capa(barba, .05, tipo='cuero')
    cuerpo = P('body', (0, 9, 0), (-8, 0, 0), cajas=[BC(0, -3.5, -6, 7, 7.5, 4.5, M), BC(0, -4.5, -2.25, 9, 10, 6.25, M), BC(0, -3.25, 3.5, 7.5, 8, 3.25, M)], hijos=[P('tail', (0, 0, 6.25), (-18, 0, 0), cajas=[BC(0, -1.5, -.5, 5, 5, 1.75, M)])] + alas(4.4, -2.5, -2.5, 4.5, 4, M, con_punta=False, grueso=.9))
    cabeza = P('head', (0, -4.5, 0), (0, 0, 0), cajas=[BC(0, -2.75, -2, 4, 3.75, 4, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1, -4.75, 2, 1, 2.9, capa(c['pico'], .04, tipo='liso')), BC(0, -5.25, -1.25, 1.75, 2.75, 3.5, K_), BC(0, -6.4, -.25, 1.4, 1.4, 2.25, K_)],
               hijos=[P('jaw', (0, 0, -1.75), cajas=[BC(0, -.1, -2.75, 1.75, .75, 2.75, boca(c['pico']))])])
    n = P('neck', (0, 6.5, -5.25), (22, 0, 0), cajas=[BC(0, -1.75, -1.75, 4, 3, 3.75, M), BC(0, -5.25, -1.25, 2.75, 4.5, 2.75, N)], hijos=[
        P('wattle', (0, -3.25, -1.25), (-18, 0, 0), cajas=[BC(-.7, 0, -.5, .9, 3.25, .75, W_), BC(.7, 0, -.5, .9, 2.75, .75, W_)]),
        P('neck_up', (0, -4.75, 0), (-20, 0, 0), cajas=[BC(0, -4.75, -1.1, 2.4, 5.25, 2.4, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(2.5, 13, .75, (3.5, 4.5, 3.75), (1.9, 2), (3, 4.25, 1), M, zanca, c['una']))
