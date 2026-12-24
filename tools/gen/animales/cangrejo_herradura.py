"""Cangrejo herradura: un casco con espada que lleva igual 445 millones de años."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='7a6440', cl='a08a5c', os='4e3e26', filo='3e3020', mota='5e4c30', pata='6a5236', vientre='a88a60', pua='3a2c1c', cola='4a3a24', cola_cl='7a6444', alga='6a8a4a', ojo='1a1410', linea='0e0a08')
TIPOS = [{}, dict(base='4e5a3a', cl='74825a', os='303a22', filo='242c1a', mota='3a4629', pata='46502f', vientre='8a9468', pua='222a18', cola='303a22', cola_cl='5a6844', alga='88a858'), dict(base='8a4a2c', cl='b47248', os='5a2c18', filo='441e10', mota='6e381f', pata='743e26', vientre='c08a62', pua='3e1c0e', cola='582c18', cola_cl='8e5434', alga='a86a3c'), dict(base='d8dce0', cl='f4f6f8', os='b0b8c0', filo='98a4ae', mota='c4ccd4', pata='ccd4da', vientre='f0f2f4', pua='90a0ac', cola='b4c0ca', cola_cl='e4eaee', alga='b8d4e4', ojo='2a5a9a', linea='6a7a88')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os', .8)

    def casco(q):         # quilla en medio, dos a los lados y algo de alga pegada
        r = mez(Q(q), c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 12) > .76) * .6); r = mez(r, c['cl'], ((q.cara == 'arriba') & ((np.abs(q.x) < .3) | (np.abs(np.abs(q.x) - 2.6) < .3))) * .7); r = mez(r, c['alga'], ((_h(q.i // 3, q.j // 3, 0 * q.i, 5) > .88) & (q.cara != 'abajo')) * .7); r = mez(r, c['filo'], ((q.cara not in ('arriba', 'abajo')) & (q.b > .55)) * .8); return mez(r, c['vientre'], (q.cara == 'abajo') * .8)
    M, Z = capa(casco, .03, tipo='liso'), capa(lambda q: mez(c['pata'], c['pua'], suave(np.abs(q.x), 1.2, 2.4) * .8), .03, tipo='liso'); U, K_ = capa(c['pua'], .02, tipo='liso'), capa(lambda q: mez(c['cola'], c['cola_cl'], ((q.cara == 'arriba') & (np.abs(q.a) < .5)) * .8), .03, tipo='liso')
    O = dibujo(["KKK", "KWK", "KKK"], dict(K=c['ojo'], W=hx('ffffff')))

    def cara(q):          # los dos ojos, en la frente del casco
        img, a = M(q)
        if q.cara == 'frente':
            img = img.copy(); pega(img, O, 2, 0); pega(img, O, q.w - 5, 0, espejo=True)
        return img, a
    puas = [B((-4.9 if s < 0 else 3.4, .3, 4.2 + 1.25 * k), (1.5, .5, .5), U) for s in (-1, 1) for k in range(4)]
    cola_ = P('tail', (0, .4, 8), (4, 0, 0), cajas=[BC(0, -.5, -.5, 1, 1, 5, K_)], hijos=[P('tail_tip', (0, 0, 4.25), cajas=[BC(0, -.35, -.25, .7, .7, 5, K_)])])
    abd = P('abdomen', (0, 0, 3), cajas=[], hijos=[])
    cab = P('head', (0, 0, 0), cajas=[BC(0, .75, -4.4, 2.5, .75, 1.5, capa(c['pata'], .03, tipo='liso'))])
    cuerpo = P('body', (0, 20.75, 0), cajas=[BC(0, -1.5, -4.75, 11.5, 2.9, 7.5, M), BC(0, -1.25, -6, 9, 2.5, 1.5, M), BC(0, -1, -6.75, 6, 2.1, 1, M), BC(0, -2.9, -3.9, 8.25, 1.75, 6.25, cara), BC(0, -3.6, -2.25, 4.5, 1, 4, M), BC(0, -1.4, 2.5, 8, 2.4, 3.25, M), BC(0, -1.1, 5.5, 6, 2, 2.75, M), BC(0, -2.1, 3, 2, 1, 4, M)] + puas, hijos=[cab, cola_, abd] + patas_art(4, 1.5, .9, -3, 1.5, [-24, -6, 12, 30], 2, 14, 64, (.7, .5), Z, None, 20.75))
    return P('root', hijos=[cuerpo])
