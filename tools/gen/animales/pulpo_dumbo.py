"""Pulpo dumbo: un fantasmita que nada con las orejas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='f0a080', cl='ffc8b0', os='c87058', dentro='f8d8cc', oreja='f4b098', oreja_cl='ffd8c8', ventosa='fff0e8', mota='e08870', ojo='3a4a7a', linea='2a1414')
TIPOS = [{}, dict(piel='a088d8', cl='c8b4f4', os='7058a8', dentro='dcd0f8', oreja='b09ae4', oreja_cl='dccef8', ventosa='f4ecff', mota='8c72c8', ojo='2a2a5a', linea='1c1430'), dict(piel='f0d070', cl='fcec a8'.replace(' ', ''), os='c8a040', dentro='fcf4d0', oreja='f4dc88', oreja_cl='fff6c8', ventosa='fffcec', mota='e0b850', ojo='5a4a2a', linea='2e2410'), dict(piel='e8f0f8', cl='ffffff', os='b8ccdc', dentro='ffffff', oreja='f0f6fc', oreja_cl='ffffff', ventosa='ffffff', mota='ccdcea', ojo='6ab0e8', linea='5a6e84')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def campana(q):
        r = mez(c['piel'], c['cl'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 5), .48, .7) * .8); r = mez(r, c['cl'], suave(-q.Y, -11, -8) * .5); return mez(r, c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .88) * .8)

    def orejon(q):
        r = mez(c['oreja'], c['oreja_cl'], suave(np.abs(q.a), .2, 1) * .8); r = mez(r, c['os'], ((q.j % 4 == 0) & (np.abs(q.a) < .8)) * .3); d = np.hypot(q.a * .9, q.c * .95); return r, ((d < 1.08) | (q.cara not in ('arriba', 'abajo'))) * 1.0

    def tela(q):          # la membrana entre los brazos, con el borde festoneado
        u = np.abs(q.a); r = mez(c['piel'], c['dentro'], (q.cara == 'detras') * .8 + suave(q.b, .2, 1) * .4); return r, (q.b < 1.0 - .55 * (1 - u ** 2)) * 1.0

    def brazo(q):
        r = mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .6); return mez(r, c['ventosa'], ((q.cara == 'detras') & (q.j % 2 == 0)) * 1.0)
    M, E, Z = capa(campana, .03, tipo='liso'), orejon, capa(brazo, .03, tipo='liso'); O = dibujo(["KKKK", "KWNK", "KNNK", "KIIK"], dict(K=c['linea'], W=hx('ffffff'), I=c['ojo'], N=c['ojo'] * .5))

    def cara(q):
        img, a = M(q)
        if q.cara == 'frente':
            img = img.copy(); pega(img, O, 1, 6); pega(img, O, q.w - 5, 6, espejo=True)
        return img, a
    brazos = []
    for k in range(8):
        a = 45 * k + 22.5; r = math.radians(a); x, z = math.sin(r), math.cos(r)     # la cara 'detras' mira hacia dentro
        punta = P('armb%d' % k, (0, 3.6, 0), (14, 0, 0), cajas=[BC(0, -.2, -.4, .8, 3, .8, Z), BC(0, -.2, .1, 2.5, 1.6, .4, tela)])
        brazos.append(P('arm%d' % k, (2.6 * x, 2.6, 2.6 * z), (-24, a + 180, 0), cajas=[BC(0, -.4, -.5, 1.1, 4.25, 1, Z), BC(0, -.2, .1, 3.1, 4, .4, tela)], hijos=[punta]))
    ore = lambda l, s: P(l + '_ear', (s * 3, -4.4, .4), (0, 0, s * -14), cajas=[B((0 if s > 0 else -5.25, -.25, -2.25), (5.25, .5, 4.5), E)])
    cabeza = P('head', (0, 0, 0), cajas=[BC(0, .6, -4.1, 1.4, 1, .9, capa(c['cl'], .03, tipo='liso'))], hijos=[])
    cuerpo = P('body', (0, 15, 0), cajas=[BC(0, -4.5, -3.5, 7.25, 7.5, 7, cara), BC(0, -6, -2.75, 5.75, 1.75, 5.5, M), BC(0, 2.75, -3, 6.25, 1, 6, M)], hijos=[cabeza, ore('right', -1), ore('left', 1)] + brazos)
    return P('root', hijos=[cuerpo])
