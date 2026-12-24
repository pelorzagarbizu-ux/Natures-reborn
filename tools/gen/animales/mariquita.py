"""Mariquita: media canica roja con siete lunares y ocho patas menos dos."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(eli='d8281e', cl='ff6a4a', os='8e1410', lunar='1a1414', brillo_='ffb8a0', negro='1c181a', negro_cl='4a4246', blanco='f8f4ec', ala='e0c8a0', vena='8a6a4a', ojo='f4f0ea', linea='0a0808', vientre='2a2224', pupila='0a0808', claro='8a8286')
TIPOS = [{}, dict(eli='f0a820', cl='ffd05a', os='a86a10', brillo_='fff0b8'), dict(eli='1e1a1c', cl='4e464a', os='0c0a0a', lunar='e0301e', brillo_='8a8088', negro='161214'), dict(eli='f8d0d8', cl='ffffff', os='d898a8', lunar='c05a78', brillo_='ffffff', negro='8a4a60', negro_cl='b87a90', vientre='a8687e', linea='4a2030', claro='f4c4d4')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); N = capa(quitina(c, 'negro', 'negro_cl', 'linea', .6), .03, tipo='liso'); Q = quitina(c, 'eli', 'cl', 'os', .6)
    PUNTOS = [(0, -1.3, .9), (2.4, -.5, .8), (1.6, 1.5, .75), (2.9, 2.4, .6), (1.3, 3.7, .7)]

    def media(q):         # lunares redondos que siguen de una caja a la siguiente
        r = Q(q); x = np.abs(q.X)
        for a, z, d in PUNTOS:
            r = mez(r, c['lunar'], ((np.hypot(x - a, q.Z - z) < d) & (q.cara != 'abajo') & (q.Y < 19.4)) * 1.0)
        for z, y, d in ((.4, 20.8, .8), (2.9, 20.9, .75)):
            r = mez(r, c['lunar'], ((np.hypot(q.Z - z, q.Y - y) < d) & (q.cara in ('lado_a', 'lado_b'))) * 1.0)
        r = mez(r, c['brillo_'], ((q.cara == 'arriba') & (np.hypot(x - 1.2, q.Z + 1.3) < .5)) * .8); return mez(r, c['os'], ((x < .3) & (q.cara == 'arriba')) * .9)
    EL = capa(media, .03, tipo='liso')

    def nuca(q):          # el escudo negro con dos mejillas blancas
        r = quitina(c, 'negro', 'negro_cl', 'linea', .6)(q); return mez(r, c['blanco'], ((np.abs(q.a) > .62) & (q.cara in ('arriba', 'frente'))) * 1.0 + (q.cara in ('lado_a', 'lado_b')) * .9)

    OJ_ = dibujo(["WK", "KK"], dict(W=hx('ffffff'), K=c['pupila']))

    def rostro(q):        # dos ojitos redondos sobre dos manchas claras
        img, a = N(q)
        if q.cara == 'frente':
            img = img.copy(); img[:3, :3] = c['claro']; img[:3, q.w - 3:] = c['claro']; pega(img, OJ_, 0, 1, espejo=True); pega(img, OJ_, q.w - 2, 1)
        return img, a
    ant = lambda l, s: P(l + '_antenna', (s * .8, -.9, -.8), (-48, -s * 36, 0), cajas=[BC(0, -.15, -1.4, .3, .3, 1.5, N), BC(0, -.3, -1.9, .6, .6, .6, N)])
    cab = P('head', (0, .3, -3.6), cajas=[BC(0, -1, -1.4, 3, 2, 1.75, rostro)], hijos=[ant('right', -1), ant('left', 1)])
    eli = [P(l + '_elytron', (s * .02, -2.5, -2), cajas=[BC(s * 1.75, .1, 0, 3.5, 2.9, 6, EL), BC(s * 1.45, -.7, .7, 2.9, .9, 4.5, EL), BC(s * .95, -1.25, 1.5, 1.9, .7, 2.75, EL), BC(s * 1.4, .6, 5.75, 2.75, 2.2, .7, EL)]) for l, s in (('right', -1), ('left', 1))]
    al = [ala(l + '_wing', s, .6, -1.7, -.6, (0, -82, 0), 6.4, -1.8, 4, (lambda s: lambda q: (lambda o: (mez(c['ala'], c['vena'], (np.abs((o[1] * 3 + 30) % 1 - .5) < .12) * .8), o[0] < 1))(ovalo(q, s, 3.2, .2, 3.2, 1.9, 0)))(s)) for l, s in (('right', -1), ('left', 1))]
    cuerpo = P('body', (0, 21.5, 0), cajas=[BC(0, -1.6, -1.9, 5.9, 2.4, 5.75, capa(c['vientre'], .03, tipo='liso')), BC(0, -2, -3.75, 4.75, 2.6, 2.1, capa(nuca, .03, tipo='liso'))], hijos=[cab] + eli + al + patas_art(3, 2.4, .4, -1.9, 1.7, [-32, 4, 36], [1.5, 1.6, 1.7], 18, 68, (.6, .45), N, None, 21.5))
    return P('root', hijos=[cuerpo])
