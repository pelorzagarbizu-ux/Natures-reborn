"""Pulpo: cabezon, ocho brazos que van cada uno a lo suyo y mirada de listo."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='d8603c', cl='f49468', os='943420', verruga='f8b088', ventosa='fbdcc8', ojo='f0c848', linea='4a1a10', anillo='b84a2c')
TIPOS = [{}, dict(piel='a83c34', cl='d06a58', os='6a201e', verruga='dc8472', ventosa='f0c4b4', anillo='8a2c28', ojo='e0ac48'), dict(piel='dcbc68', cl='f6e09c', os='a4843c', verruga='f2d684', ventosa='fbf0cc', anillo='2a7cff', ojo='f8ec9c', linea='5a441a'),
         dict(piel='f0dcd2', cl='fff6f0', os='cca89e', verruga='ffffff', ventosa='fffaf6', anillo='e4bcb4', ojo='f49aae', linea='9a6a68')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); azul = SEMILLA[0] // 13 == 2

    def motas(q, u, v):
        if azul:
            d = np.sqrt((u % 4 - 2) ** 2 + (v % 4 - 2) ** 2); return ((d < 1.75) & (d > .8)) * 1.0
        return (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .84) * .7

    def manto(q):
        r = mez(c['piel'], c['cl'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 5), .48, .68) * .8); r = mez(r, c['os'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 11), .58, .7) * .6); u, v = (q.X, q.Z) if q.cara in ('arriba', 'abajo') else (q.X + q.Z, q.Y); return mez(r, c['anillo'], motas(q, u + 20, v))

    def brazo(q):
        r = mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .6) + 0 * q.X[..., None]; r = mez(r, c['anillo'], ((np.floor(q.z) % 4 == 0) & (q.cara == 'arriba')) * (.95 if azul else .5)); v = q.cara == 'abajo'
        return mez(mez(r, c['cl'], v * .7), c['ventosa'], (v & (np.floor(q.z) % 2 == 0)) * 1.0 + ((q.cara in ('lado_a', 'lado_b')) & (q.j == q.h - 1) & (np.floor(q.z) % 2 == 0)) * .9)
    M, Z = capa(manto, .05, tipo='cuero'), capa(brazo, .03, tipo='liso'); O = dibujo(["KKKK", "KWII", "NNNN", "KIIK"], dict(K=c['linea'], W=hx('ffffff'), I=c['ojo'], N=hx('0e0808'))); base_ = capa(manto, .05, tipo='cuero')

    def cara(q):
        img, a = base_(q)
        if q.cara == 'frente':
            img = img.copy(); pega(img, O, 2, 1); pega(img, O, q.w - 2, 1, espejo=True)
        return img, a
    brazos = []
    for k in range(8):
        a = 45 * k + 22.5; r = math.radians(a); x, z = math.sin(r), math.cos(r)
        p = P('armc%d' % k, (0, 0, 4.4), (22, 0, 0), cajas=[BC(0, -.45, -.3, .9, .9, 3.75, Z)]); p = P('armb%d' % k, (0, 0, 5.1), (26, 0, 0), cajas=[BC(0, -.7, -.4, 1.4, 1.4, 5, Z)], hijos=[p]); brazos.append(P('arm%d' % k, (2.4 * x, 2.4, 2.4 * z + .3), (-34, a, 0), cajas=[BC(0, -1.1, -.75, 2.2, 2.2, 6, Z)], hijos=[p]))
    bulbo = P('mantle', (0, -1.5, .75), (-24, 0, 0), cajas=[BC(0, -6.5, -2.75, 7, 6.75, 7, M), BC(0, -7.5, -1.75, 5.5, 1.5, 5, M), BC(0, -5.5, 3.75, 5.5, 5, 1.75, M)])
    cabeza = P('head', (0, -.25, -1.25), cajas=[BC(0, -2.75, -2.6, 6, 4, 5.25, cara), BC(-2, -3.5, -2.1, 2, 1.25, 2.25, M), BC(2, -3.5, -2.1, 2, 1.25, 2.25, M)], hijos=[P('siphon', (2.6, 1, 0), (0, -30, 0), cajas=[BC(0, -.75, -2.25, 1.5, 1.5, 2.5, capa(c['cl'], .04, tipo='liso'))])])
    return P('root', hijos=[P('body', (0, 18.75, 0), cajas=[BC(0, .4, -2.9, 5.5, 2.6, 5.75, M)], hijos=[bulbo, cabeza] + brazos)])
