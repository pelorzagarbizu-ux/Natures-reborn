"""Iguana marina: cara chata con peluca de sal, cresta de púas y cola de remo."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='34343a', os='1e1e24', cl='50505a', vientre='4a4a48', m1='7a3028', m2='4a6a44', pata_='2a2a2e', espina='9a9a94', sal='f0eee6', ojo='c89a3a', linea='0c0c10', garra='1a1a1e')
TIPOS = [{}, dict(piel='3a4a34', os='22301c', cl='5a6c4c', vientre='5a5a42', m1='c0342c', m2='5aa04a', pata_='8a2e26', espina='c8c0a0'), dict(piel='5e6062', os='424446', cl='7e8084', vientre='6c6a64', m1='34363a', m2='8c8e90', pata_='54565a', espina='a8a8a0'),
         dict(piel='6e6438', os='4e4524', cl='928654', vientre='8e7e52', m1='3a3018', m2='b0a05c', pata_='60552e', espina='d0c8a0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['piel'], c['cl'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 5), .42, .68) * .7)
        if 'leg' not in q.pieza and q.pieza not in ('shin', 'foot'):
            r = mez(r, c['m1'], manchas(q, 3, .4, 3) * .75); r = mez(r, c['m2'], manchas(q, 3.4, .36, 11) * .7); r = mez(r, c['vientre'], suave(V, 21.4, 22.4) * .8)
        else:
            r = mez(r, c['pata_'], .75)
        return esc(q, r, c['os'], c['cl'], 2, .3)

    def rostro(q):
        r = piel(q); bulto = _h(q.i // 2, q.j // 2, 0 * q.i, 8); r = mez(r, c['cl'], (bulto > .6) * .5)
        return mez(r, c['sal'], ((q.cara == 'arriba') & (bulto > .25)) * .95 + ((q.cara != 'arriba') & (q.j < 1) & (bulto > .45)) * .85)

    def morro(q):
        r = mez(piel(q), c['cl'], .3); x = np.abs(q.x); r = mez(r, c['sal'], ((q.cara == 'arriba') & (_h(q.i, q.j, 0 * q.i, 8) > .55)) * .8)
        return mez(r, c['linea'], ((q.cara == 'frente') & (((np.abs(x - .75) < .26) & (q.j == 1)) | ((q.j == q.h - 2) & (x < 1.6)))) * .85)
    M, R, H = capa(piel, .04, tipo='cuero'), capa(rostro, .04, tipo='cuero'), capa(morro, .04, tipo='cuero'); E_ = capa(lambda q: mez(c['espina'], c['os'], suave(q.b, 0, 1) * .5), .04)
    esp = lambda y, z0, n, h, paso=1.5: [BC(0, y - h * (1 if i % 2 else .8), z0 + i * paso, .5, h + .5, .9, E_) for i in range(n)]
    cuerpo = P('body', (0, 19.75, 0), cajas=[BC(0, -2.1, -4.75, 4.75, 4.5, 4, M), BC(0, -2.4, -1, 5.75, 5, 4, M), BC(0, -2, 2.75, 4.75, 4.25, 2.5, M)] + esp(-2.2, -4.5, 7, 1.9), hijos=[
        P('tail', (0, -.1, 5), (-4, 0, 0), cajas=[BC(0, -1.6, -.4, 3, 3.25, 4.25, M)] + esp(-1.5, .2, 3, 1.3), hijos=[P('tail_mid', (0, .1, 3.6), cajas=[BC(0, -1.4, -.25, 1.9, 2.9, 4.5, M)] + esp(-1.3, .2, 3, 1.1), hijos=[P('tail_tip', (0, .1, 4), cajas=[BC(0, -1.2, -.25, 1.1, 2.5, 4.5, M)] + esp(-1.1, .2, 3, .8))])])])
    cabeza = P('head', (0, 18.75, -4.5), (4, 0, 0), cajas=[BC(0, -2.5, -3, 4.5, 4.1, 3.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -.6, -4.1, 3.75, 2.2, 1.5, H), BC(0, -3.1, -2.6, 3, .9, 2.4, R)] + [BC(0, -4.2, -1.4 + 1.3 * i, .5, 1.75, .9, E_) for i in range(2)],
               hijos=[P('jaw', (0, 1.4, -.5), cajas=[BC(0, 0, -3.25, 3.5, .9, 3.25, boca(c['vientre']))])])
    D, T = pata(piel, c['os'], c['garra'], 1.6, 1.2, 2.75, 2.25), pata(piel, c['os'], c['garra'], 1.8, 1.2, 3, 2.4)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 2, 20, -3), (T, 2.1, 20, 3.4)))
