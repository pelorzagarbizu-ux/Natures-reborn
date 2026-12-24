"""Salamandra de fuego: charol negro con llamas amarillas. Solo sale si llueve."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='1c1a20', cl='423e4a', os='0e0c10', llama='f8c81e', llama_cl='ffe87a', vientre='3a3640', ojo='060608', linea='040406', garra='5a5460')
TIPOS = [{}, dict(llama='f07a1e', llama_cl='ffb060'), dict(piel='f0c01e', cl='ffe06a', os='b88a0e', llama='1c1a20', llama_cl='3a3640', vientre='f8dc7a', garra='6a5010'), dict(piel='f4e8dc', cl='ffffff', os='d8c4b4', llama='f8a85a', llama_cl='ffd4a0', vientre='fff8f0', ojo='c03a4a', linea='8a5a50', garra='e8c8b0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):          # charol mojado con manchones en dos filas
        V, L, S = desplegar(q); r = mez(c['piel'], c['cl'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 5), .55, .75) * .5); r = mez(r, c['cl'], ((q.cara == 'arriba') & (np.abs(q.a) > .35) & (np.abs(q.a) < .55) & (_h(q.i, q.j // 3, 0 * q.i, 4) > .5)) * .5); m = manchas(q, 3.2, .42, 7, .85); r = mez(r, c['llama'], m * (V < 22) * 1.0); r = mez(r, c['llama_cl'], m * (V < 22) * (_h(q.i, q.j, 0 * q.i, 9) > .72) * .8)
        r = mez(r, c['os'], ((q.pieza in ('body',)) & (q.cara in ('lado_a', 'lado_b')) & (np.floor(q.Z * 2) % 4 == 0)) * .5); return mez(r, c['vientre'], suave(V, 22, 23) * (q.pieza not in ('shin', 'foot')) * .7)

    def rostro(q):        # las dos mejillas (glandulas de veneno) siempre de color
        x = np.abs(q.x); r = piel(q); r = mez(r, c['llama'], ((q.cara == 'arriba') & (x > 1.0) & (q.z > -2)) * 1.0); r = mez(r, c['linea'], ((q.cara not in ('arriba', 'abajo')) & (q.j == q.h - 1)) * .6); return r
    M_, R = capa(piel, .03, tipo='liso'), capa(rostro, .03, tipo='liso')

    def ojo(q):
        r = np.broadcast_to(c['ojo'], q.X.shape + (3,)).astype(float); return mez(r, hx('ffffff'), ((q.i == (0 if np.mean(q.X) > 0 else q.w - 1)) & (q.j == 0)) * 1.0) if q.cara == 'frente' else mez(r, c['llama'], (q.cara == 'arriba') * 1.0)
    O = capa(ojo, .02, tipo='liso')
    cuerpo = P('body', (0, 21, 0), cajas=[BC(0, -1.75, -5, 4.4, 3.6, 4.5, M_), BC(0, -2, -.75, 4.9, 4, 4, M_), BC(0, -1.7, 3, 4, 3.4, 2.5, M_)], hijos=[P('tail', (0, 0, 5.25), cajas=[BC(0, -1.4, -.4, 2.75, 2.75, 4, M_)], hijos=[P('tail_mid', (0, .1, 3.4), cajas=[BC(0, -1.1, -.25, 2.1, 2.1, 4, M_)], hijos=[P('tail_tip', (0, .1, 3.5), cajas=[BC(0, -.8, -.25, 1.4, 1.5, 3.75, M_)])])])])
    cabeza = P('head', (0, 20.6, -4.75), cajas=[BC(0, -1.6, -3.6, 4.6, 2.4, 4, R), BC(0, -1.25, -4.4, 3.4, 1.9, 1.1, R), BC(-1.6, -2.3, -3.25, 1.5, 1.5, 1.75, O), BC(1.6, -2.3, -3.25, 1.5, 1.5, 1.75, O)], hijos=[P('jaw', (0, .75, -.4), cajas=[BC(0, 0, -3.75, 4, 1, 3.9, boca(c['vientre']))])])
    D, T = pata(piel, c['piel'], c['garra'], 1.4, 1.2, 2.1, 2, .7, 4), pata(piel, c['piel'], c['garra'], 1.5, 1.2, 2.2, 2.1, .7, 5)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 1.9, 21, -3.4), (T, 1.9, 21, 3.6)))
