"""Escarabajo pelotero: anda de espaldas y nunca pierde la bola de vista."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(eli='2a3240', cl='5e7490', os='141a24', brillo_='4a8ab0', negro='1c2028', negro_cl='46505e', filo='c88a4a', pata='1e222a', pelo='b8743a', ala='c8a878', vena='7a5a36', ojo='060606', linea='05060a', bola='6e4e30', bola_cl='8e6a44', bola_os='4c341e', paja='c8a860', pupila='060606', claro='6e5a3e')
TIPOS = [{}, dict(eli='1e6a4a', cl='4ab88a', os='0e3a28', brillo_='8af0c0', negro='164834', negro_cl='3a8a68', filo='e8c84a'), dict(eli='8a3a1e', cl='d8743e', os='4e1e0e', brillo_='f8b060', negro='5a2814', negro_cl='9a5230', filo='f0c070', pata='3e1c10'), dict(eli='e8d06a', cl='fff4b8', os='b8983a', brillo_='ffffff', negro='d0b04a', negro_cl='f4e08a', filo='ffffff', pata='9a7a2a', pelo='fce8a0', linea='6a5418', ojo='4a3a10')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); N = capa(quitina(c, 'negro', 'negro_cl', 'os', .8), .03, tipo='liso'); Z = capa(quitina(c, 'pata', 'negro_cl', 'linea', .4), .03, tipo='liso'); Q = quitina(c, 'eli', 'cl', 'os', .8); H = capa(lambda q: mez(c['pelo'], c['negro'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .7) * .5), .08)
    EL = capa(lambda q: mez(mez(mez(Q(q), c['os'], ((q.i % 3 == 1) & (q.cara == 'arriba')) * .5), c['brillo_'], ((q.cara == 'arriba') & (np.hypot(q.a - .1, q.c + .4) < .3)) * .7), c['os'], ((q.i == (0 if np.mean(q.x) > 0 else q.w - 1)) & (q.cara == 'arriba')) * .9), .03, tipo='liso')

    def pala(q):          # el borde dentado de la cabeza, su pala
        r = quitina(c, 'negro', 'negro_cl', 'os', .8)(q); return mez(r, c['filo'], ((q.cara == 'arriba') & (q.c < -.6)) * .6), ((q.cara != 'arriba') | (q.c > -.7) | (q.i % 2 == 0)) * 1.0

    def mundo(q):         # bola de barro y paja, redondeada a capas
        r = mez(c['bola'], c['bola_cl'], suave(ruido(q.X * .7, q.Y * .7, q.Z * .7, 5), .45, .65) * .8); r = mez(r, c['bola_os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .78) * .7); return mez(r, c['paja'], (_h(q.i // 3, q.j, 0 * q.i, 6) > .92) * .9)

    OJ_ = dibujo(["WK", "KK"], dict(W=hx('ffffff'), K=c['pupila']))

    def rostro(q):        # dos ojitos redondos sobre dos manchas claras
        img, a = N(q)
        if q.cara == 'frente':
            img = img.copy(); img[:3, :3] = c['claro']; img[:3, q.w - 3:] = c['claro']; pega(img, OJ_, 0, 1, espejo=True); pega(img, OJ_, q.w - 2, 1)
        return img, a
    ant = lambda l, s: P(l + '_antenna', (s * 1.1, .2, -1.5), (8, -s * 40, 0), cajas=[BC(0, -.2, -1.1, .4, .4, 1.2, Z), BC(0, -.4, -1.7, .9, .8, .75, H)])
    cab = P('head', (0, .5, -3.6), (10, 0, 0), cajas=[BC(0, -1.1, -1.75, 3, 1.9, 2, rostro), BC(0, .2, -2.75, 3.6, .4, 1.75, pala)], hijos=[ant('right', -1), ant('left', 1)])
    torax = [BC(0, -2.1, -3.75, 5.5, 3.6, 3, N), BC(0, -2.6, -3.25, 4, .75, 2.25, N), BC(0, 1, -3.4, 4.5, .7, 5, H)]
    eli = [P(l + '_elytron', (s * .1, -2.2, -.8), cajas=[BC(s * 1.5, -.2, 0, 2.9, 2.9, 4.75, EL), BC(s * 1.25, -.75, .5, 2.2, .75, 3.4, EL)]) for l, s in (('right', -1), ('left', 1))]
    al = [ala(l + '_wing', s, .6, -1.6, -1.1, (0, -84, 0), 4.9, -1.7, 3.8, (lambda s: lambda q: (lambda o: (mez(c['ala'], c['vena'], (np.abs((o[1] * 3 + 30) % 1 - .5) < .12) * .8), o[0] < 1))(ovalo(q, s, 2.45, .2, 2.45, 1.8, 0)))(s)) for l, s in (('right', -1), ('left', 1))]
    r = 4.0; M_ = capa(mundo, .05, tipo='cuero'); bola = P('ball', (0, 24 - r, -7.5), cajas=[BC(0, -r + .75, -r + .75, 2 * r - 1.5, 2 * r - 1.5, 2 * r - 1.5, M_), BC(0, -r, -r + 1.6, 2 * r - 3.2, 2 * r, 2 * r - 3.2, M_), BC(0, -r + 1.6, -r, 2 * r - 3.2, 2 * r - 3.2, 2 * r, M_), BC(0, -r + 1.6, -r + 1.6, 2 * r, 2 * r - 3.2, 2 * r - 3.2, M_)])
    cuerpo = P('body', (0, 20.75, 0), cajas=[BC(0, -1.4, -.9, 5, 2.75, 5, N)] + torax, hijos=[cab] + eli + al + patas_art(3, 2.2, .6, -2.2, 1.9, [-38, 6, 44], [2.3, 2.4, 2.9], 28, 68, (1.0, .7), Z, None, 20.75))
    return P('root', hijos=[cuerpo, bola])
