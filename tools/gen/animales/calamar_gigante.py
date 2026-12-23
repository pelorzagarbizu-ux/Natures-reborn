"""Calamar gigante: ojos como platos, ocho brazos y dos latigos."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b03a30', cl='dc6a54', os='6e1e1c', vientre='e8a08c', ventosa='f8d4c0', aleta='9a2e28', iris='e8d48a', ojo='e8d48a', linea='3a0e10', punto='74201c')
TIPOS = [{}, dict(piel='d4a096', cl='f0c8bc', os='a4706a', vientre='fbe4da', ventosa='fff4ec', aleta='c08a82', iris='a8d0e4', punto='b47c74', linea='5a3430'), dict(piel='d43a2a', cl='fa7050', os='901c14', vientre='ffb49a', ventosa='ffe4d0', aleta='bc2c20', punto='fff0e4'),
         dict(piel='4a2438', cl='6e3c56', os='281020', vientre='8a5a78', ventosa='d8a8c4', aleta='38182a', iris='6cc8fa', punto='70e0ff', linea='14060e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manto(q):
        V, L, S = desplegar(q); r = mez(c['piel'], c['cl'], suave(ruido(q.X * .35, q.Y * .35, q.Z * .35, 5), .5, .7) * .7); r = mez(r, c['os'], suave(V, 11, 8) * .45); r = mez(r, c['punto'], (_h(q.i // 2, q.j // 2, 0 * q.i, 7) > .9) * .85); return mez(r, c['vientre'], suave(V, 17, 19.5) * .85)
    aleta = lambda q: mez(mez(c['aleta'], c['cl'], suave(np.abs(q.a), .5, 1) * .5), c['os'], ((q.j % 3 == 0) * .35))

    def brazo(q):
        r = mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .6) + 0 * q.X[..., None]; v = q.cara == 'abajo'; r = mez(r, c['vientre'], v * .8); return mez(r, c['ventosa'], (v & (np.floor(q.z * 1.0) % 2 == 0)) * 1.0)
    M, F, Z = capa(manto, .04, tipo='cuero'), capa(aleta, .03, tipo='liso'), capa(brazo, .03, tipo='liso'); O = dibujo(["KKKKK", "KWIIK", "KINIK", "KINIK", "KKKKK"], dict(K=c['linea'], W=hx('ffffff'), I=c['iris'], N=hx('0a0608'))); base_ = capa(manto, .04, tipo='cuero')

    def cara(q):
        img, a = base_(q)
        if q.cara == 'frente':
            img = img.copy(); pega(img, O, 0, 0) if q.x.mean() < 0 else pega(img, O, q.w - 5, 0, espejo=True)
        return img, a
    brazos = []
    for k in range(8):       # la cara con ventosas mira siempre al centro
        a = math.radians(45 * k + 22.5); x, y = math.cos(a), math.sin(a); g = 45 * k + 22.5 - 90 + 180
        punta = P('tip%d' % k, (0, 0, -7.6), (0, 0, 0), cajas=[BC(0, -.6, -4.25, 1.25, 1.25, 4.5, Z)], hijos=[P('end%d' % k, (0, 0, -4), cajas=[BC(0, -.4, -4, .85, .85, 4.25, Z)])])
        brazos.append(P('arm%d' % k, (2.1 * x, 2.1 * y + .6, -4.6), (0, 0, g), cajas=[BC(0, -.9, -8, 1.75, 1.75, 8.5, Z)], hijos=[punta]))
    lat = lambda l, s: P(l + '_tentacle', (s * .9, .6, -4.8), (0, -s * 5, 0), cajas=[BC(0, -.4, -11, .8, .8, 15, Z)], hijos=[P(l + '_tentacle_mid', (0, 0, -10.75), cajas=[BC(0, -.35, -9, .7, .7, 9.25, Z)], hijos=[P(l + '_club', (0, 0, -8.75), cajas=[BC(0, -.55, -4.75, 2.25, 1.1, 5, Z)])])])
    cabeza = P('head', (0, .4, -4.75), cajas=[BC(0, -3, -4.75, 6.5, 6, 5.25, M), BC(-4, -2.4, -4.25, 2.5, 2.5, 3.5, cara), BC(4, -2.4, -4.25, 2.5, 2.5, 3.5, cara)], hijos=brazos + [lat('right', -1), lat('left', 1)])
    al = lambda l, s: P(l + '_fin', (s * 2.2, -.75, 10), cajas=[B((0 if s > 0 else -5.5, -.4, -1), (5.5, .8, 6), F), B((0 if s > 0 else -3.75, -.35, 4.5), (3.75, .7, 3.25), F), B((0 if s > 0 else -3.5, -.35, -2.75), (3.5, .7, 2), F)])
    return P('root', hijos=[P('body', (0, 16.5, 0), cajas=[BC(0, -4.4, -4.5, 9, 9, 9, M), BC(0, -3.75, 4.25, 7.5, 7.5, 6.5, M), BC(0, -2.6, 10.25, 5, 5.25, 5, M), BC(0, -1.4, 15, 2.75, 3, 3, M)], hijos=[cabeza, al('right', -1), al('left', 1), P('siphon', (0, 3.6, -4.2), (12, 0, 0), cajas=[BC(0, -1, -2.25, 2.5, 2, 2.75, capa(c['vientre'], .04, tipo='liso'))])])])
