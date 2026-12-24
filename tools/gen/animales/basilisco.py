"""Basilisco: tres velas en el lomo y zapatos de andar sobre el agua."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='3aa04a', cl='6ad070', os='1f6a34', vientre='b8e08a', mota='a0ecd8', azul='4ac0c0', vela='46b45a', vela_cl='8ae88a', ojo='f0b030', linea='0e2414', garra='2a3a24')
TIPOS = [{}, dict(piel='7a5a34', cl='a07c4c', os='523a20', vientre='e0cc94', mota='f0e0a0', azul='c8a050', vela='8a6438', vela_cl='c89a5c', ojo='e87a2a', linea='1c120a', garra='3a2a1c'), dict(piel='2a8a9a', cl='54bccc', os='185a68', vientre='a8e4dc', mota='e8f8a8', azul='7a9af0', vela='2aa0b8', vela_cl='84e4f0', linea='0a2228'), dict(piel='ecdc98', cl='fcf4c8', os='c8b468', vientre='fffbe0', mota='ffffff', azul='f0b8a0', vela='f4cc88', vela_cl='fff0c0', ojo='d04a5a', linea='7a6434', garra='b8a070')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['piel'], c['cl'], suave(ruido(q.X * .5, q.Y * .5, q.Z * .5, 5), .45, .7) * .7); r = mez(r, c['mota'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 15) > .86) & (V > 17.4) & (q.pieza == 'body')) * .9); r = mez(r, c['os'], ((q.z + 40) % 2.6 < .7) * .7) if 'tail' in q.pieza else r; r = mez(r, c['vientre'], suave(V, 20.4, 21.2) * (q.pieza == 'body') * .9); return esc(q, r, c['os'], c['cl'], 2, .22)

    def rostro(q):
        r = mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .6); r = mez(r, c['mota'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.b - .2) < .2)) * .8); return mez(r, c['vientre'], (q.y > .6) * .8)

    def vela(q):         # varillas y borde ondulado
        if q.cara in ('arriba', 'abajo'):
            return c['os'] + 0 * q.X[..., None], np.zeros(q.X.shape)
        u = (q.c + 1) / 2 if q.cara in ('lado_a', 'lado_b') else 0 * q.c; top = 1 - np.sqrt(np.clip(1 - (2 * u - 1) ** 2, 0, 1)); r = mez(c['vela'], c['vela_cl'], suave(q.b, .8, -.8)); r = mez(r, c['os'], (q.i % 3 == 0) * .45); r = mez(r, c['azul'], ((q.i % 3 == 1) & (q.b > .1)) * .5); return r, ((q.b + 1) / 2 > top * .8 + (q.i % 3 == 1) * .08) * 1.0
    M, R = capa(piel, .04, tipo='cuero'), capa(rostro, .04, tipo='cuero')
    cuerpo = P('body', (0, 18.75, 0), cajas=[BC(0, -1.6, -4, 3.25, 3.5, 4.25, M), BC(0, -1.6, 0, 3.4, 3.6, 4, M), BC(0, -5, -3.25, .35, 3.6, 7, vela)], hijos=[P('tail', (0, -.2, 3.75), (-3, 0, 0), cajas=[BC(0, -1, -.25, 2, 2.1, 5, M), BC(0, -3.75, .25, .35, 3, 5.5, vela)], hijos=[P('tail_mid', (0, .1, 4.5), cajas=[BC(0, -.7, -.25, 1.4, 1.4, 5.5, M)], hijos=[P('tail_tip', (0, .1, 5), cajas=[BC(0, -.45, -.25, .9, .9, 7, M)])])])])
    cabeza = P('head', (0, 17.25, -4), cajas=[BC(0, -1.75, -3, 3.1, 2.9, 3.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.6, -4.75, 2, 1.6, 2, R), BC(0, -4.75, -1.75, .35, 3.25, 4.25, vela)], hijos=[P('jaw', (0, .9, -.5), cajas=[BC(0, .1, -4, 2.1, .8, 4.25, boca(c['vientre']))])])
    D_, T = pata(piel, c['os'], c['garra'], 1.15, .8, 2.2, 1.9), pata(piel, c['os'], c['garra'], 1.5, .9, 4, 2.6)
    return P('root', hijos=[cuerpo, cabeza] + patas((D_, 1.4, 19.25, -2.75), (T, 1.4, 19.25, 2.75)))
