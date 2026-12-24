"""Luciérnaga: un farolillo con patas."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
PIEZAS_LUZ = ('glow',)
BASE = dict(cuerpo='2a221e', cl='54463c', os='161110', escudo='f0a878', escudo_cl='ffd0a8', mancha='c8402a', filo='e8c890', ala='c8b898', vena='8a7a5e', panza_p='d8d09a', luz='c8ff4a', luz_cl='fbffd0', ojo='0a0808', linea='0a0606', pupila='0a0606', claro='e8c890')
TIPOS = [{}, dict(cuerpo='4a3222', cl='7a583e', os='2a1a10', escudo='f4d07a', escudo_cl='fff0b8', mancha='8a4a1a', filo='f4dca0', luz='ffd84a', luz_cl='fffbe0'), dict(cuerpo='1e2a2e', cl='3e545a', os='10181a', escudo='a8d8c8', escudo_cl='d8f8ec', mancha='2a7a6a', filo='a8e0d0', luz='5af4e0', luz_cl='f0fffc'), dict(cuerpo='d8ccc0', cl='f4ece4', os='b0a294', escudo='fce0e4', escudo_cl='ffffff', mancha='f08a9a', filo='ffffff', panza_p='f8f0e4', luz='ff9ad0', luz_cl='fff0f8', linea='7a5a5a', ojo='4a2a34')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'cuerpo', 'cl', 'os', .7); N = capa(Q, .03, tipo='liso')
    EL = capa(lambda q: mez(mez(Q(q), c['cl'], ((q.i % 2 == 0) & (q.cara == 'arriba')) * .35), c['filo'], (((q.i == 0) | (q.i == q.w - 1)) & (q.cara == 'arriba')) * .9 + ((q.cara not in ('arriba', 'abajo')) & (q.j == q.h - 1)) * .7), .03, tipo='liso')
    Es = capa(lambda q: mez(mez(c['escudo'], c['escudo_cl'], ((np.abs(q.a) > .75) | (q.c < -.7)) * .8), c['mancha'], ((np.hypot(q.a, q.c) < .45) & (q.cara == 'arriba')) * .95), .03, tipo='liso'); F = capa(c['panza_p'], .03, tipo='liso')
    luz = lambda q: (mez(c['luz'], c['luz_cl'], ((np.abs(q.a) < .55) & (np.abs(q.b) < .55)) * 1.0) + 0 * q.X[..., None], None)

    OJ_ = dibujo(["WK", "KK"], dict(W=hx('ffffff'), K=c['pupila']))

    def rostro(q):        # dos ojitos redondos sobre dos manchas claras
        img, a = N(q)
        if q.cara == 'frente':
            img = img.copy(); img[:3, :3] = c['claro']; img[:3, q.w - 3:] = c['claro']; pega(img, OJ_, 0, 1, espejo=True); pega(img, OJ_, q.w - 2, 1)
        return img, a
    ant = lambda l, s: P(l + '_antenna', (s * .7, -.9, -1), (-40, -s * 32, 0), cajas=[BC(0, -.15, -2.6, .35, .35, 2.7, N)])
    cab = P('head', (0, .1, -3), cajas=[BC(0, -.9, -1.5, 3, 1.9, 1.75, rostro)], hijos=[ant('right', -1), ant('left', 1)])
    eli = [P(l + '_elytron', (s * .1, -1.35, -1), cajas=[BC(s * .95, -.35, 0, 1.9, 1, 5.75, EL)]) for l, s in (('right', -1), ('left', 1))]
    al = [ala(l + '_wing', s, .4, -1, -.6, (0, -84, 0), 5.1, -1.4, 3.2, (lambda s: lambda q: (lambda o: (mez(c['ala'], c['vena'], (np.abs((o[1] * 3 + 30) % 1 - .5) < .12) * .8), o[0] < 1))(ovalo(q, s, 2.55, .2, 2.55, 1.5, 0)))(s)) for l, s in (('right', -1), ('left', 1))]
    rabo = P('tail', (0, .1, 1.4), (4, 0, 0), cajas=[BC(0, -.9, 0, 2.75, 1.75, 2, N), BC(0, -.75, 1.75, 2.4, 1.6, 2.25, F)], hijos=[P('glow', (0, 0, 2), cajas=[BC(0, -1, -.3, 2.95, 2.1, 2.6, luz)])])
    cuerpo = P('body', (0, 21.75, 0), cajas=[BC(0, -1.1, -1.5, 3, 2, 3.25, N), BC(0, -1.6, -3.4, 3.4, .9, 2.5, Es)], hijos=[cab, rabo] + eli + al + patas_art(3, 1.2, .5, -1.1, .95, [-34, 4, 36], [1.5, 1.6, 1.8], 28, 68, (.45, .35), N, None, 21.75))
    return P('root', hijos=[cuerpo])
