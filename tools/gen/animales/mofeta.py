"""Mofeta: negra con dos franjas blancas y un plumero por cola."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='242328', lomo='1a191d', claro='34333a', blanco='f4f3ef', nariz='4a3438', ojo='1a1210', linea='0c0b0c', garra='cfc6b0', estilo=0)
TIPOS = [{}, dict(estilo=1), dict(estilo=2), dict(piel='5e4230', lomo='4a3222', claro='76563f', blanco='f2e6d2', nariz='a87e78', linea='2a1a12', garra='e6dac0')]


def modelo():
    t = dict(BASE, **TIPOS[SEMILLA[0] // 13]); c = {k: hx(v) for k, v in t.items() if k != 'estilo'}; e = t['estilo']

    def franja(q, x):
        if e == 1:
            return (_h(np.floor(q.X * 1.0 + 20), np.floor(q.Z / 1.5 + 30), 0 * q.i, 4) > .6) & (q.cara != 'abajo') & (np.abs(q.Z % 3 - 1.5) < 1.1)
        if e == 2:
            return (q.cara == 'arriba') | ((q.cara in ('lado_a', 'lado_b')) & (q.j < 2))
        return ((q.cara in ('arriba',)) & (x > .8) & (x < 2.3)) | ((q.cara in ('detras',)) & (x > .8) & (x < 2.3) & (q.b < 0))

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 17, 20)); r = mez(r, c['claro'], ((_h(q.i, q.j // 3, S * 0, 6) > .86)) * .6)
        return mez(r, c['blanco'], (franja(q, np.abs(q.X)) & (q.Y < 21)) * 1.0)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1))
        return mez(r, c['blanco'], (((q.cara == 'frente') & (x < .5) & (q.y < .4)) | ((q.cara == 'arriba') & (x < (.5 if q.z.mean() < -2 else 1.5)))) * 1.0)

    def cola(q):
        x = np.abs(q.x); lado = q.cara in ('lado_a', 'lado_b')
        r = mez(c['piel'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .8) * .6)
        w = lado & (np.abs(q.b) < .5) if e != 2 else (q.cara == 'arriba')
        return mez(r, c['blanco'], (w | ((q.pieza == 'tail_tip') & (q.z > 4))) * 1.0)
    pc, R, T, N = capa(pelaje, .15, dientes=.4), capa(rostro, .06), capa(cola, .2), capa(c['piel'], .08)
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -2.75, -4, 5.25, 5.25, 4, pc), BC(0, -3, -.25, 6.25, 5.75, 4.75, pc)], hijos=[
        P('tail', (0, -2, 4), (45, 0, 0), cajas=[BC(0, -2, -.25, 4, 4, 5.5, T)], hijos=[P('tail_tip', (0, 0, 5), (42, 0, 0), cajas=[BC(0, -2.5, -.25, 5, 5, 5.5, T)])])])
    ore = oreja(c['lomo'], c['claro'], c['lomo'])
    cabeza = P('head', (0, 19.5, -4), cajas=[BC(0, -2.5, -3.5, 5, 4.25, 4, con_ojos(R, 'dulce', t['ojo'], t['linea'], 0, 2)), BC(0, -.25, -5.25, 2.25, 1.75, 2, hocico(c['piel'], c['nariz'], c['linea'], .75, .75))],
               hijos=orejas(1.9, -2.1, -.8, lambda l: [BC(0, -1, -.5, 1.25, 1.25, 1, ore)], 18))
    del_ = lambda n, x: P(n, (x, 21.5, -2.5), cajas=[BC(0, -1.25, -1, 2.25, 2.25, 2.25, N), BC(0, 1, -.75, 1.75, 1, 1.75, N), pie(2.5, 2, 2.5, -1.5, .75, c['piel'], c['lomo'], 2, c['garra'])])
    tras = lambda n, x: P(n, (x, 21.5, 2.75), cajas=[BC(0, -1.5, -1.5, 2.75, 2.5, 3, pc), BC(0, 1, -.75, 1.75, 1, 1.75, N), pie(2.5, 2, 2.75, -1.5, .75, c['piel'], c['lomo'], 2, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.6, 1.8))
