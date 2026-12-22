"""Jirafa: cuello largo con crin, manchas grandes de borde limpio y osiconos."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(fondo='f2e2bc', fondo_os='e2cd9e', mancha='b8692e', mancha2='a4571f', crin='6a3818', casco='3a2c22', morro='d8c096', nariz='6a5238', ojo='4a2c16', linea='3a2414', oscuro='4a2c18')
TIPOS = [{}, dict(mancha='9a5a30', mancha2='7e4522', fondo='e8d4a8', fondo_os='d4bc8a'), dict(mancha='7c4220', mancha2='64331a', fondo='f6ead0', fondo_os='e6d4ac')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manchas(paso, hasta=99, local=False):
        def f(q):
            V, L, S = desplegar(q)
            if local:
                V = q.y; L = q.z + np.where(q.cara == 'frente', -1, 1) * (0 if q.cara in ('lado_a', 'lado_b') else 1) * (q.tam[0] / 2.0 - np.abs(q.x))
            d1, d2, z = celdas(S * 5 + .5, V / paso, L / paso, 3 + int(paso * 10), .75)
            r = mez(c['fondo'], c['fondo_os'], (q.cara == 'abajo') * .6)
            m = mez(c['mancha'], c['mancha2'], (z > .5) * .6 + (d1 < .28) * .4)                  # centro mas oscuro
            m = mez(m, c['oscuro'], ((d2 - d1 < .26)) * .22)                                  # filo tostado de la mancha
            return mez(r, m, ((d2 - d1 > .16) & (q.Y < hasta) & (q.cara != 'abajo')) * 1.0)
        return f
    pc, pn, pp = capa(manchas(4.2, 11), .05), capa(manchas(3.4, 99, True), .05), capa(manchas(2.6, 15), .05)

    def rostro(q):
        r = mez(c['fondo'], c['mancha'], ((q.cara == 'arriba') | (q.y < -2.2)) * .55)
        if q.cara in ('lado_a', 'lado_b'):
            d, _, z = celdas(.5 + 0 * q.x, q.y / 2.0, q.z / 2.0, 4, .5)
            r = mez(r, c['mancha'], ((d < .3) & (z > .3)) * .9)
        return r
    R, crin = capa(rostro, .04), capa(lambda q: mez(c['crin'], c['mancha'], (q.i % 3 == 0) * .3), .1)
    ore = oreja(c['fondo_os'], c['fondo'], c['mancha'])
    cabeza = P('head', (0, -11.5, 0), (-30, 0, 0), cajas=[
        BC(0, -4.5, -4, 5.5, 5.5, 5.5, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 2)),
        BC(0, -1.5, -9, 4, 3, 5, hocico(lambda q: mez(c['fondo'], c['morro'], suave(q.c, .4, -.4)), c['morro'], c['linea'], .1, .1, True)),
        BC(-1.5, -7, -1.5, 1, 3, 1, capa(lambda q: mez(c['mancha'], c['oscuro'], (q.b < -.3) * 1.0))), BC(1.5, -7, -1.5, 1, 3, 1, capa(lambda q: mez(c['mancha'], c['oscuro'], (q.b < -.3) * 1.0))),
        BC(-1, -1, -9.25, .5, .5, .5, capa(c['nariz'])), BC(1, -1, -9.25, .5, .5, .5, capa(c['nariz'])),
    ], hijos=[P('jaw', (0, 1, -6), cajas=[BC(0, 0, -2.75, 3, 1.25, 4, boca(c['morro']))], hijos=[P('tongue', (0, 0, -.5), cajas=[BC(0, -.4, -4, 1, 1, 4, capa(hx('4a3458')))])])]
        + orejas(2.4, -2.8, .4, lambda l: [BC(0, -3.5, -.5, 1.5, 3.75, 1, ore)], 72, 10))
    cuerpo = P('body', (0, 2.5, 0), (-9, 0, 0), cajas=[BC(0, -5.5, -8.5, 9, 10.5, 8.5, pc), BC(0, -4.75, 0, 8, 9.5, 8.5, pc)], hijos=[
        P('neck', (0, -4, -6.5), (22, 0, 0), cajas=[BC(0, -11, -2.5, 5, 13, 5.5, pn), BC(0, -11, 3, 1, 12, 1, crin)], hijos=[
            P('neck_upper', (0, -10.5, 0), cajas=[BC(0, -12, -2, 4, 12.5, 4.5, pn), BC(0, -13, 2.5, 1, 13, 1, crin)], hijos=[cabeza])]),
        P('tail', (0, -3.5, 8), (18, 0, 0), cajas=[BC(0, -.5, -.5, 1, 9.5, 1, capa(c['fondo_os'])), BC(0, 8.5, -1, 2, 5, 2, capa(c['crin']))])])
    cas = capa(c['casco'], .05)
    del_ = lambda n, x: P(n, (x, 6, -5.5), cajas=[BC(0, -3, -1.75, 3.5, 9, 4, pp), BC(0, 6, -1.25, 2.5, 10, 2.5, pp), BC(0, 16, -1.5, 3, 2, 3, cas)])
    tras = lambda n, x: P(n, (x, 7.5, 5.5), cajas=[BC(0, -3.5, -2, 3.5, 9.5, 4.5, pp), BC(0, 6, -.75, 2.5, 8.5, 2.5, pp), BC(0, 14.5, -1, 3, 2, 3, cas)])
    return P('root', hijos=[cuerpo] + cuatro(del_, tras, 2.6, 2.3))
