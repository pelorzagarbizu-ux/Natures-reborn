"""Aye-aye: el duende de la selva, con un dedo de alambre y ojos de bombilla."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='3a302c', lomo='241d1b', claro='5c4e48', cana='d8d0c4', cara='a8968a', antifaz='2e2422', ore='1e1816', ore_d='4a3a38', nariz='c08a80', mano='1e1816', ojo='f0a024', linea='100a08', diente='f0e8d0')
TIPOS = [{}, dict(piel='6a4a34', lomo='4a3222', claro='8e6a4c', cana='ecdcc0', cara='c8aa8c', antifaz='4a3020', ore='38261c', ore_d='7a5444', mano='38261c', ojo='e8c83a'), dict(piel='5e5e60', lomo='424244', claro='848486', cana='f0f0ee', cara='bcb4ae', antifaz='343234', ore='2c2a2c', ore_d='6a5a5c', mano='2c2a2c', ojo='e87a2a'), dict(piel='e4ddd2', lomo='cfc6b8', claro='f4f0e8', cana='ffffff', cara='f4e2d8', antifaz='b8a698', ore='d8c4b8', ore_d='f0c8bc', mano='e0c8bc', ojo='d84a4a', linea='7a6a60')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def grena(q):         # pelo largo con puntas canosas
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 14, 17)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .7) * .7); return mez(r, c['cana'], (_h(q.i, q.j // 3, 0 * q.i, 14) > .88) * .8)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['cara'], c['piel'], ((q.y < -2.2) | (q.cara == 'arriba') | ((q.cara != 'frente') & (q.z > -1))) * 1.0); return mez(r, c['antifaz'], ((q.cara == 'frente') & (x > .3) & (x < 2.4) & (q.y > -2) & (q.y < .4)) * .9)
    pc, R, N = capa(grena, .22, dientes=1), capa(rostro, .08), capa(lambda q: mez(c['piel'], c['mano'], suave(q.Y, 19, 21)), .1); T = capa(lambda q: mez(c['lomo'], c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .66) * .8), .26, dientes=1); D = capa(c['mano'], .03, tipo='liso')
    cuerpo = P('body', (0, 17, 0), (2, 0, 0), cajas=[BC(0, -2.6, -4.75, 4.6, 5, 5, pc), BC(0, -3, 0, 5.25, 5.6, 4.75, pc)], hijos=[P('tail', (0, -1.5, 4.25), (20, 0, 0), cajas=[BC(0, -1.4, -.25, 2.75, 2.75, 4.75, T)], hijos=[P('tail_mid', (0, 0, 4.25), (-24, 0, 0), cajas=[BC(0, -1.75, -.25, 3.4, 3.4, 5.25, T)], hijos=[P('tail_tip', (0, 0, 4.75), (-14, 0, 0), cajas=[BC(0, -1.6, -.25, 3.1, 3.1, 5, T)])])])])
    ore = capa(lambda q: mez(c['ore'], c['ore_d'], ((q.cara == 'frente') & (np.abs(q.a) < .55) & (q.b > -.6)) * 1.0), .03, tipo='liso')
    cabeza = P('head', (0, 15, -4.5), cajas=[BC(0, -3.1, -3.25, 5, 4.6, 4.25, con_ojos(R, 'bombilla', t['ojo'], t['linea'], 1, 1)), BC(0, -.7, -4.9, 2.4, 2, 2, hocico(c['cara'], c['nariz'], c['linea'], .75, .5)), BC(0, 1.2, -4.95, 1, .7, .3, capa(c['diente'], .03, tipo='liso'))], hijos=orejas(2.1, -2.2, -.4, lambda l: [BC(l * .5, -3.75, -.4, 3, 4.25, .8, ore)], 36, 6) + [P('jaw', (0, 1.1, -2.4), cajas=[BC(0, .1, -2, 1.75, .7, 2.4, boca(c['cara']))])])
    H = lambda y, z, l: pie(y, 1.75, l, z, .9, c['mano'], c['mano'] * .5, 4)

    def del_(n, x):
        p = P(n, (x, 18, -3.4), cajas=[BC(0, -1.6, -1, 1.75, 3.9, 2.25, pc), BC(0, 2, -.75, 1.4, 3.25, 1.5, N), H(6, -1.75, 2.75)]); return p
    tras = lambda n, x: P(n, (x, 17.5, 3), cajas=[BC(0, -1.75, -1.6, 2.2, 4.6, 3.4, pc), BC(0, 2.5, -.5, 1.4, 3.25, 1.5, N), H(6.5, -1.5, 2.9)])
    pa = cuatro(del_, tras, 1.6, 1.75)
    for p in pa[:2]:       # los dedos larguisimos: uno fino como un alambre
        s = np.sign(p.pivote[0]); mano = p.hijos[0].hijos[0]; y0 = mano.cajas[0].origen[1] + .35; z0 = mano.cajas[0].origen[2]
        mano.hijos.append(P(('right' if s < 0 else 'left') + '_finger', (0, y0, z0 + .2), cajas=[BC(s * .1, 0, -2.6, .3, .3, 2.7, D), BC(-.6, .1, -1.5, .4, .35, 1.6, D), BC(.75, .1, -1.5, .4, .35, 1.6, D)]))
    return P('root', hijos=[cuerpo, cabeza] + pa)
