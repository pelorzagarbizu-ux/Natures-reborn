"""Cebra: rayas limpias verticales en el tronco, inclinadas en la grupa, horizontales en las patas, y crin tiesa."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(claro='f4efe4', raya='2a2422', morro='38302d', casco='3e3835', ojo='3a2416', linea='1a1412', sombra='f4efe4')
TIPOS = [dict(paso='3', fin='13.6'), dict(paso='2', fin='12.4'), dict(paso='3.6', fin='13.6', sombra='c8a884'), dict(paso='3', fin='13', claro='f4e8d0', raya='a47c4c', morro='b08c68', linea='5a3a20')]


def modelo():
    tt = dict(TIPOS[SEMILLA[0] // 13]); paso, fin = float(tt.pop('paso')), float(tt.pop('fin'))
    t, c = paleta(BASE, [tt], 0)

    def banda(f, g=.5):
        return (f % 1.0) < g

    def cuerpo_(q):
        V, L, S = desplegar(q)
        k = suave(L, 0, 6) * 1.1
        f = (L + 40 - k * (V - 5) * .8 + (ruido(S * 5, V * .15, L * .15, 4) - .5) * 1.6)
        r = mez(c['claro'], c['raya'], (banda(f / paso, .5) & (V < fin) & (q.cara != 'abajo')) * 1.0)
        r = mez(r, c['linea'], ((V > 4.5) & (V < 6) & (np.abs(q.X) < .75)) * .8)
        return mez(r, c['sombra'], (~banda(f / paso, .5) & banda(f / paso + .27, .14) & (L > 0) & (V < fin)) * .7)
    cuello = lambda q: mez(c['claro'], c['raya'], banda((q.y + 40 + .25 * q.z) / max(1.9, paso * .75)) * 1.0)
    pierna = lambda q: mez(c['claro'], c['raya'], (banda((q.Y + .2 * q.Z) / (2.0 if paso > 2.5 else 1.5)) & (q.Y > 9)) * 1.0)

    def rostro(q):
        if q.cara == 'frente':
            m = (np.abs(q.x) < .5) | ((np.abs(q.x) > 1) & (np.abs(q.x) < 1.5) & (q.y < -3.5))
        elif q.cara == 'arriba':
            m = banda((np.abs(q.x) + .5) / 1.5, .4)
        else:
            m = banda((q.z + 20 + .5 * q.y) / 2.0)
        return mez(c['claro'], c['raya'], m * 1.0)

    def cana(q):
        m = banda((np.abs(q.x) + .5) / 1.5, .4) if q.cara == 'arriba' else banda((q.z + 20.5) / 2.0)
        return mez(mez(c['claro'], c['raya'], m * 1.0), c['morro'], (q.c < -.35) | (q.cara == 'frente'))
    pc, pn, pp, R = capa(cuerpo_, .05), capa(cuello, .05), capa(pierna, .05), capa(rostro, .03)
    crin = capa(lambda q: mez(c['claro'], c['raya'], banda((q.y + 40) / max(1.9, paso * .75)) | (q.b < -.94)), .05)
    ore = oreja(c['claro'], mez(c['morro'], c['claro'], .45), c['raya'])

    def morro(q):
        img = cana(q)
        if q.cara == 'frente':
            img = mez(img, c['linea'], ((np.abs(np.abs(q.x) - 1.25) < .5) & (q.j >= 1) & (q.j < 3)) * .9 + (q.j == q.h - 2) * .6)
        return img
    cabeza = P('head', (0, -9.3, -.3), (-10, 0, 0), cajas=[
        BC(0, -4.5, -4, 6.5, 7, 6.5, con_ojos(R, 'manso', t['ojo'], t['linea'], 2, 2)), BC(0, -1.5, -9.5, 4.5, 4, 6, capa(morro, .03)), BC(0, -6, -2, 1, 2, 4, crin),
    ], hijos=orejas(2.2, -4.1, .5, lambda l: [BC(0, -3.5, -.5, 2.5, 3.75, 1, ore), BC(0, -4.25, -.5, 1.5, 1, 1, capa(c['raya']))], 14, 8))
    cuello_p = P('neck', (0, 7, -7), (38, 0, 0), cajas=[BC(0, -10, -2.5, 4.5, 12, 5.5, pn), BC(0, -5, -3, 5, 8, 6.5, pn)], hijos=[P('mane', (0, 0, 0), cajas=[BC(0, -12.5, 2.5, 1, 13, 2.5, crin)]), cabeza])
    cuerpo = P('body', (0, 9, 0), cajas=[BC(0, -4.5, -9, 9, 10, 9.5, pc), BC(0, -4.75, .5, 9.5, 10, 9, pc)], hijos=[
        P('tail', (0, -4.5, 9.5), (28, 0, 0), cajas=[BC(0, -.5, -.5, 1, 6.5, 1, pn)], hijos=[P('tail_tip', (0, 5.5, 0), (-10, 0, 0), cajas=[BC(0, 0, -1, 2, 5.5, 2, capa(c['raya'], .1))])])])
    cas = capa(c['casco'], .05)
    del_ = lambda n, x: P(n, (x, 11, -6.5), cajas=[BC(0, -2, -1.75, 3.5, 7.5, 3.75, pp), BC(0, 5.5, -1.25, 2.5, 5.75, 2.5, pp), BC(0, 11, -1.75, 3, 2, 3.25, cas)])
    tras = lambda n, x: P(n, (x, 11, 7), cajas=[BC(0, -3, -2.5, 3.75, 8.5, 5, pp), BC(0, 5.5, -.5, 2.5, 5.75, 2.5, pp), BC(0, 11, -1, 3, 2, 3.25, cas)])
    return P('root', hijos=[cuerpo, cuello_p] + cuatro(del_, tras, 2.9, 2.9))
