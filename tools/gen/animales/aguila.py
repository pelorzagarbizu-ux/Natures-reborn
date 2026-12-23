"""Aguila: pecho erguido, ceja de pocos amigos, capa dorada en la nuca y pantalones de plumas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pardo='5e4028', cl='7c583a', os='3e2818', capa='c8944a', capa_cl='e4b868', cara='8a6038', cola='4a3220', cola_b='a08a6c', remera='2c1d13', remera_cl='4a3424', hombro='6c4a30', calzon='6e4c30', pico='3a3a40', cera='f0c030', pata='f0c030', pata_os='c0921c', una='1c1816', ojo='e0901c', linea='1c100a', ceja='4a3018')
TIPOS = [{}, dict(pardo='3e2a1c', cl='583e2a', os='281a10', capa='f4f1e8', capa_cl='ffffff', cara='f4f1e8', cola='f4f1e8', cola_b='dcd6c8', remera='22160e', remera_cl='3a281a', hombro='4a3424', calzon='3e2a1c', pico='f2b820', cera='f8cc3c', ojo='f0d040', linea='4a3a20', ceja='dcd6c8'),
         dict(pardo='2c1e14', cl='42301f', os='1a110a', capa='d8b878', capa_cl='ecd8a4', cara='c8a468', cola='6a5844', cola_b='2a1e14', remera='150e08', remera_cl='2c2014', hombro='f2eee4', calzon='32231a', ceja='a88850', ojo='c8a040'),
         dict(pardo='76593c', cl='957550', os='523c26', capa='c0a67e', capa_cl='d8c4a0', cara='c8b08a', cola='f4f1e8', cola_b='e0dacc', remera='3a2a1c', remera_cl='584230', hombro='866846', calzon='6a5036', pico='f0c838', cera='f6d860', ojo='ecd050', ceja='a08660')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    vario = lambda q, a, b, k: mez(a, b, (_h(q.i // 2, q.j // 2, 0 * q.i, k) > .6) * .6)

    def pecho(q):
        r = plumas(q, vario(q, c['pardo'], c['cl'], 6), c['os'], c['cl'], 3, .7); r = mez(r, c['os'], ((q.cara == 'frente') & (_h(q.i // 2, q.j // 4, 0 * q.i, 2) > .7)) * .5); return mez(r, c['capa'], ((q.pieza == 'body') & (q.Z < -3.2) & (q.cara == 'arriba')) * .7)

    def ala(q):
        r = plumas(q, vario(q, c['pardo'], c['cl'], 7), c['os'], c['cl'], 2, .7); r = mez(r, c['hombro'], suave(q.b + .5 * q.c, -.55, -.8) * 1.0); n = remeras(q, c['remera'] + 0 * q.X[..., None], c['remera'] * .6, c['remera_cl'])
        r = mez(r, c['cl'], (np.abs(q.b - .02) < .13) * .6); return mez(r, n, ((q.b > .15) | ('tip' in q.pieza)) * 1.0)
    capucha = lambda q: plumas(q, vario(q, c['capa'], c['capa_cl'], 5), mez(c['capa'], c['cara'], .8), c['capa_cl'], 2, .8)
    rostro = lambda q: mez(capucha(q), c['cara'], ((q.cara == 'frente') * .7 + ((q.cara in ('lado_a', 'lado_b')) & (q.c < -.2)) * .6))
    rabo = lambda q: mez(mez(c['cola'], c['cola_b'], (q.j // 2 % 3 == 1) * .7 * (q.cara in ('arriba', 'abajo'))), c['remera'], ((q.c > .72) & (q.cara != 'frente')) * (.9 if SEMILLA[0] // 13 not in (1, 3) else 0) + (q.i % 3 == 0) * .15)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, N, F = capa(pecho, .07), capa(ala, .04, tipo='liso'), capa(capucha, .06), capa(rabo, .03, tipo='liso'); K = capa(lambda q: mez(c['cera'], c['pico'], suave(q.Z, -7.4, -8.0)), .03, tipo='liso'); G = capa(c['pico'], .03, tipo='liso')
    cuerpo = P('body', (0, 15.75, 0), (-30, 0, 0), cajas=[BC(0, -3.1, -4.75, 5.75, 6.5, 4, M), BC(0, -3.4, -1.25, 6.75, 7, 5.25, M), BC(0, -2.5, 3.5, 5, 5, 2.5, M)],
               hijos=[P('tail', (0, -1, 5.25), (16, 0, 0), cajas=[BC(0, -.6, -.5, 4, 1.25, 3.5, F), BC(0, -.45, 2.5, 5, .9, 4.25, F)])] + alas(3.4, -3.4, -4, 11, 6.5, A, cuerda=.82, grueso=1, punta=1.15))
    frente = capa(lambda q: c['ceja'], .06)
    cabeza = P('head', (0, -2.6, -.4), (4, 0, 0), cajas=[BC(0, -3.25, -2.4, 4, 3.9, 4.5, con_ojos(capa(rostro, .05), 'ave', t['ojo'], t['linea'], 1, 2)), BC(-1.4, -3.4, -2.8, 1.5, .75, 3, frente), BC(1.4, -3.4, -2.8, 1.5, .75, 3, frente), BC(0, -1.25, -4.1, 1.5, 1.4, 2, K), BC(0, -1, -4.9, 1, 1.25, 1, G), BC(0, 0, -4.85, .75, 1, .75, G), BC(0, -2.25, 1.5, 3, 3.5, 1.5, N)],
               hijos=[P('jaw', (0, .1, -2.2), cajas=[BC(0, -.05, -1.75, 1.1, .5, 2, boca(c['cera'] * .9))])])
    n = P('neck', (0, 12.9, -3.1), (12, 0, 0), cajas=[BC(0, -3, -2, 4.25, 4.75, 4.25, N)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.9, 18, .75, (2.75, 3.25, 3.25), (1.25, 1.25), (2.9, 3.75, .75), capa(lambda q: plumas(q, c['calzon'], c['os'], c['cl'], 2, .6), .09, dientes=.8), zanca, c['una']))
