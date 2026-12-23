"""Tiburón martillo: torpedo gris con un yunque por cabeza y un ojo en cada punta."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='7a7e78', cl='969a92', os='565a56', panza='f0f0ea', panza_os='d2d4cc', punta='3a3e3c', boca='c8787c', diente='f8f6ee', ojo='e8d890', linea='14181a', branq='484c4a')
TIPOS = [{}, dict(lomo='8a6e4c', cl='a88a64', os='644e34', panza='f0e6d2', panza_os='d6c8ac', punta='46341f', branq='54402a'), dict(lomo='4e6474', cl='68808f', os='364856', panza='e0e8ec', panza_os='c0ccd2', punta='22303a', branq='2e3e4a'), dict(lomo='c8c4ba', cl='dedad0', os='a8a498', panza='fbfaf5', panza_os='e4e2da', punta='8e8a7e', branq='948f84', ojo='c8605a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['cl'], suave(ruido(q.X * .3, q.Y * .3, q.Z * .3, 5), .52, .75) * .6); r = mez(r, c['os'], (V < 14) * .35 + (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .9) * .4); r = mez(r, mez(c['panza'], c['panza_os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .86) * .5), suave(V + .5 * np.sin(L * .7), 17.6, 18.2))
        return mez(r, c['branq'], ((q.pieza == 'body') & (q.cara in ('lado_a', 'lado_b')) & (q.Z < -4.2) & (q.Z > -7.2) & (np.floor(q.Z * 2) % 2 == 0) & (np.abs(q.Y - 17) < 1.75)) * .9)

    def martillo(q):
        r = mez(c['lomo'], c['cl'], (_h(q.i // 3, q.j // 2, 0 * q.i, 6) > .7) * .5); r = mez(r, c['panza'], ((q.cara == 'abajo') | ((q.b > .3) & (q.cara != 'arriba'))) * 1.0); return mez(r, c['os'], ((q.cara == 'frente') & (q.j == 0) & (q.i % 6 == 3)) * .8)

    def yema(q):          # el ojo, en la punta del martillo y mirando al frente
        r = martillo(q)
        if q.cara == 'frente':
            r = mez(r, c['linea'], ((q.i < 3) if np.mean(q.x) < 0 else (q.i >= q.w - 3)) * (q.j < 3) * 1.0); r = mez(r, c['ojo'], (((q.i == 1) if np.mean(q.x) < 0 else (q.i == q.w - 2)) & (q.j == 1)) * 1.0)
        return r
    aleta = lambda q: mez(mez(c['lomo'], c['os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .75) * .5), c['punta'], ((q.pieza in ('dorsal', 'right_fin', 'left_fin', 'tail_fin')) & (suave(np.maximum(np.abs(q.a), np.abs(q.b)), .8, 1) > .5) & (_h(q.i // 2, q.j // 2, 0 * q.i, 2) > .3)) * .6)
    M, F, H, Y = capa(piel, .03, tipo='liso'), capa(aleta, .03, tipo='liso'), capa(martillo, .03, tipo='liso'), capa(yema, .02, tipo='liso')
    fauce = capa(lambda q: mez(c['panza'], c['diente'], (q.j == 0) * (q.i % 2 == 0) * 1.0) if q.cara != 'arriba' else mez(c['boca'], c['diente'], ((q.j < 1) | (q.i == 0) | (q.i == q.w - 1)) * 1.0), .02, tipo='liso')
    cabeza = P('head', (0, -.25, -7.5), cajas=[BC(0, -1.75, -3.25, 5, 3.75, 4, M), BC(0, -1.25, -5.75, 8, 2.1, 3.25, H), BC(-5.4, -1.35, -5.4, 3.75, 2.3, 3, Y), BC(5.4, -1.35, -5.4, 3.75, 2.3, 3, Y)], hijos=[P('jaw', (0, 1.4, -1.25), cajas=[BC(0, -.2, -2.6, 3.6, 1.1, 3, fauce)])])
    dorsal = P('dorsal', (0, -2.9, -2.5), (-24, 0, 0), cajas=[BC(0, -3.75, -.5, 1, 4.25, 4, F), BC(0, -6.75, .75, .8, 3.5, 2.75, F)])
    caudal = P('tail_fin', (0, 0, 5), cajas=[], hijos=[P('lobe_up', (0, -.5, 0), (-38, 0, 0), cajas=[BC(0, -8, -.75, .8, 8.5, 2.75, F)]), P('lobe_down', (0, .5, 0), (36, 0, 0), cajas=[BC(0, -.5, -.75, .8, 4.75, 2.25, F)])])
    rabo = P('tail', (0, 0, 7), cajas=[BC(0, -2.25, -1, 4.25, 4.5, 6.25, M), BC(0, -3.5, 2.5, .75, 1.75, 1.75, F), BC(0, 1.75, 2, .75, 1.5, 1.75, F)], hijos=[P('tail_mid', (0, -.1, 4.75), cajas=[BC(0, -1.4, -.5, 2.4, 2.9, 5.75, M)], hijos=[caudal])])
    return P('root', hijos=[P('body', (0, 17, 0), cajas=[BC(0, -2.9, -8, 5.75, 5.75, 5, M), BC(0, -3.4, -3.25, 6.5, 6.75, 6, M), BC(0, -3, 2.25, 5.5, 5.9, 5.25, M)], hijos=[cabeza, dorsal, rabo] + aletas(2.75, 1.75, -3.75, 6, 3, .9, F, 24, 26, punta=(2.5, 2)))])
