"""León: cabeza ancha, melena en dos volúmenes, cuerpo recogido y borla en la cola."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='d2a05a', lomo='b98444', claro='e6c084', crema='f4e4c4', mel='6e4220', mel_os='4a2a14', mel_cl='94602e', nariz='7c4238', ojo='d89a24', linea='3a2414', garra='6a5440')
TIPOS = [{}, dict(piel='e2c080', lomo='caa060', claro='f0d8a8', crema='faf2e0', mel='b88644', mel_os='906430', mel_cl='d4a662'),
         dict(piel='c08c4c', lomo='9c6c36', claro='d6a86a', crema='ecd8b2', mel='2e1e16', mel_os='1a100c', mel_cl='4a3222'),
         dict(piel='eee4d0', lomo='dacaac', claro='f8f2e4', crema='fffcf4', mel='dccaa6', mel_os='bca880', mel_cl='f0e4c8', nariz='c88a80', ojo='6cb0d8', linea='8a7460', garra='b0a08c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 5.5, 8.5))
        r = mez(r, c['lomo'], ((np.abs(q.X) < 1) & (q.cara == 'arriba')) * .5)      # raya del espinazo
        r = mez(r, c['lomo'], (np.abs((L + .5 * V) % 7 - 3) < .6) * (V > 7) * (V < 12) * .16)       # costillas insinuadas
        return mez(r, c['claro'], suave(V, 12, 15.5) * .9 + (q.cara == 'abajo') * .1)
    pierna = lambda q: mez(c['piel'], c['claro'], suave(q.Y, 15, 21))

    def rostro(q):
        x_ = np.abs(q.x)
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2))
        if q.cara == 'frente':
            r = mez(r, c['claro'], suave(np.abs(q.x), 1.4, 2) * (q.y > -.6) * .8)
        r = mez(r, c['lomo'], ((x_ < .5) & (q.y < -1.5) & (q.cara == 'frente')) * .8 + ((np.abs(x_ - 1.5) < .3) & (q.y < -3) & (q.cara == 'frente')) * .5)
        return mez(r, c['claro'], suave(q.y, .8, 2.2) * .7)

    def melena(q):
        n = ruido(q.X * .7 + 9, q.Y * .22, q.Z * .7, 3)
        r = mez(c['mel'], c['mel_os'], (n > .62) * .8)
        hebra = _h(q.i, (q.j + 3 * (q.i % 4)) // 6, 0 * q.i, int(abs(q.X.mean() * 5 + q.Z.mean() * 3)) + len(q.cara))     # mechones largos
        r = mez(r, c['mel_cl'], (hebra > .78) * .65); r = mez(r, c['mel_os'], (hebra < .2) * .6)
        r = mez(r, c['mel_cl'], (n < .34) * .7)
        filo = (q.j >= q.h - 1 - (q.i % 3)) & (q.cara not in ('arriba', 'abajo'))
        r = mez(r, c['mel_cl'], suave(np.maximum(np.abs(q.x) * 1.0, np.abs(q.y)), 6, 4.5) * (q.cara == 'frente') * (q.pieza == 'mane') * .55)
        return mez(r, c['mel_os'], filo * .8)
    pc, pp, R, M = capa(cuero, dientes=.9), capa(pierna, dientes=.7), capa(rostro, .06), capa(melena, .1)
    pecho = capa(lambda q: mez(c['claro'], c['crema'], .6))
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -4, -10, 9, 9, 10, pc), BC(0, -3.5, 0, 8, 8, 7, pc), BC(0, -4, 6, 8.5, 8, 6, pc)], hijos=[
        P('mane_body', (0, 0, 0), cajas=[BC(0, -5, -11, 10.5, 10.5, 5, M), BC(0, -4.6, -6, 8, 3, 3, M)]),
        P('tail', (0, -3, 11.5), (-55, 0, 0), cajas=[BC(0, -.5, 0, 1, 1, 9, pc)], hijos=[
            P('tail_tip', (0, 0, 9), (25, 0, 0), cajas=[BC(0, -1, -.5, 2, 2, 3.5, capa(c['mel_os']))])])])
    ore = oreja(c['lomo'], c['crema'], c['piel'])
    cabeza = P('head', (0, 8, -10), cajas=[
        BC(0, -4, -5, 8, 7, 6, con_ojos(R, 'fiera', t['ojo'], t['linea'], 2, 4)),
        BC(0, -.5, -8, 4, 3.5, 3, hocico(lambda q: mez(c['claro'], c['crema'], suave(q.b, -.9, .2)) if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], 1.5, 1)),
    ], hijos=[P('jaw', (0, 3, -4), cajas=[BC(0, -.25, -3.5, 3, 1.25, 4, boca(c['crema']))]),
              P('mane', (0, 0, 0), cajas=[BC(0, -6, -3, 12, 12, 3.5, M), BC(0, -6.75, -2, 8, 1.5, 4, M), BC(-6.25, -4, -2, 1.5, 8.5, 4, M), BC(6.25, -4, -2, 1.5, 8.5, 4, M), BC(0, -5.5, .5, 11, 11, 3, M), BC(0, 5.5, -3.5, 8, 2.5, 4, M), BC(0, 7.5, -3, 4.5, 2, 3, M)])]
        + orejas(3, -3.8, -3.2, lambda l: [BC(0, -2, -.5, 2.5, 2.5, 1, ore)], 14))
    del_ = lambda n, x: P(n, (x, 15, -7), cajas=[BC(0, -3, -2, 4, 6, 4, pc), BC(0, 3, -1.5, 3, 4.5, 3, pp), pie(9, 4, 4.5, -2.75, 2, c['claro'], c['lomo'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 14, 9), cajas=[BC(0, -3, -2.5, 4, 7, 5, pc), BC(0, 4, -.75, 3, 4.5, 3, pp), pie(10, 4, 4.5, -2.25, 2, c['claro'], c['lomo'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.9, 2.6))
