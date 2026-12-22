"""Alce: gigante de patas altas, joroba, morro caído, papada y astas de pala."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='4e3626', lomo='32221a', claro='6a4c36', pata='a4947c', casco='241c18', morro='6e5644', nariz='2a1e18', ojo='2e1c12', linea='140e0a', asta='c6b086', asta_cl='ece0c2')
TIPOS = [{}, dict(piel='382518', lomo='22160f', claro='503828', pata='8e7e66', morro='54402f'), dict(piel='746252', lomo='54463a', claro='8e7a68', pata='c0b4a4', morro='8a7666'),
         dict(piel='ece5d6', lomo='dad1c0', claro='f7f2e8', pata='e4dcca', casco='8a7c6a', morro='e2d8c6', nariz='b08c80', linea='6a5c4e', asta='d8c8a6')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 2 * ruido(q.X * .4, 0, q.Z * .4, 3), -3, 1))
        r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 5, S * 0, 6) > .86) & (V < 5)) * .5)
        return mez(r, c['lomo'], suave(V, 5, 9) * .6)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 11, 13.5))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -1))
        return mez(r, c['claro'], (q.cara == 'frente') * (np.abs(q.x) > 1.2) * .4)
    asta = capa(lambda q: mez(c['asta'], c['asta_cl'], (ruido(q.X * .8, q.Y, q.Z * .8, 3) > .55) * .45), .08)
    punta = capa(c['asta_cl'], .06)

    def cuerno(n, s):       # pala ancha y ahuecada con puntas en el borde
        X = lambda x, w: x if s > 0 else -x - w
        b = lambda x, y, z, w, h, d, m: B((X(x, w), y, z), (w, h, d), m)
        return P(n, (s * 3, -3, -2.5), (-26, 0, s * 12), cajas=[
            b(-.5, -.75, -.25, 5, 1.5, 1.5, asta), b(3, -1.5, -3, 5, 1, 7.5, asta), b(8, -2.75, -3.5, 5, 1, 9, asta), b(12.5, -4.5, -2.5, 1.5, 2.5, 7.5, asta),
            b(13, -7, -2.25, 1, 2.75, 1.25, punta), b(13, -7.5, .25, 1, 3.25, 1.25, punta), b(13, -7, 2.75, 1, 2.75, 1.25, punta),
            b(4, -2, -5.5, 1.25, 1, 3, punta), b(7, -3, -6, 1.25, 1, 3, punta), b(9, -5, -3.75, 1, 2.5, 1, punta), b(9, -4.75, 4.75, 1, 2.25, 1, punta)])
    pc, pp, R = capa(pelaje, .16, dientes=1.3), capa(pierna, .07, dientes=1.0), capa(rostro, .07)
    cuerpo = P('body', (0, 2, 0), cajas=[BC(0, -6, -12, 10, 12.5, 12, pc), BC(0, -5, 0, 9.5, 10.5, 12.5, pc), BC(0, -9, -11, 7, 3.5, 9, pc), BC(0, -10, -9, 4.5, 1.25, 5, pc)], hijos=[
        P('tail', (0, -3.5, 12), (20, 0, 0), cajas=[BC(0, 0, -.5, 2, 3, 1.25, pc)])])
    ore = oreja(c['piel'], c['claro'], c['lomo'])

    def bezo(q):            # hocico largo y caido con ollares grandes
        r = mez(c['piel'], c['morro'], suave(q.c, .3, -.4)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((np.abs(x - 1.5) < .75) & (q.b > -.75) & (q.b < -.1)) * 1.0); r = mez(r, c['linea'], ((q.j == q.h - 3) & (x < 2)) * .5)
        return r
    cabeza = P('head', (0, -7.5, 0), (-52, 0, 0), cajas=[
        BC(0, -4, -5, 6.5, 7, 6.5, con_ojos(R, 'manso', t['ojo'], t['linea'], 2, 3)),
        BC(0, -1.75, -10, 5, 5, 5.5, capa(rostro, .06)), BC(0, -1.25, -12.5, 5.75, 6.25, 3.5, capa(bezo, .05)),
        BC(0, 2.5, -4.5, 1.25, 6, 3, capa(lambda q: mez(c['piel'], c['lomo'], suave(q.b, -.5, .8)), .16)),          # papada
    ], hijos=orejas(2.9, -3.2, 0, lambda l: [BC(0, -4, -.5, 2.25, 4.25, 1, ore)], 58, 10) + [cuerno('right_antler', -1), cuerno('left_antler', 1)])
    nuca = P('neck', (0, 0, -10), (74, 0, 0), cajas=[BC(0, -8, -3.5, 6, 10, 7.5, pc), BC(0, -4, -4.5, 7, 6, 9, pc)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .5, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 7, -8.5), cajas=[BC(0, -3, -2.25, 4, 9, 4.75, pc), BC(0, 6, -1.5, 3, 9.5, 3, pp), BC(0, 15, -2, 3.5, 2, 4, cas)])
    tras = lambda n, x: P(n, (x, 7, 8.5), cajas=[BC(0, -4, -2.75, 4, 10, 5.75, pc), BC(0, 6, -.75, 3, 9.5, 3, pp), BC(0, 15, -1.5, 3.5, 2, 4, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 3.2, 3))
