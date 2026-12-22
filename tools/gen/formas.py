"""Formas rehechas animal por animal con el aire de león y elefante: cuerpo hondo, patas gordas con buen pie, cabeza
grande y pelo que sobresale en capas. Se conservan los nombres de las piezas y sus pivotes para las animaciones."""
from modelo import C, Caja

PATAS = ('right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')


def _p(raiz, n):
    try:
        return raiz.buscar(n)
    except KeyError:
        return None


def _caja(c, origen, tam):
    c.origen = tuple(float(v) for v in origen)
    c.tam = tuple(int(v) for v in tam)


def patas(raiz, mas, pie=0):
    """Engorda las patas `mas` píxeles y, si se pide, añade un pie que sobresale por delante sin bajar del suelo."""
    for n in PATAS:
        p = _p(raiz, n)
        if p is None:
            continue
        abajo = max(p.cajas, key=lambda c: c.origen[1] + c.tam[1])
        for c in p.cajas:
            (ox, oy, oz), (w, h, d) = c.origen, c.tam
            if w <= 1:
                _caja(c, (ox, oy, oz - mas / 2), (w, h, d))
                continue
            _caja(c, (ox - mas / 2, oy, oz - mas / 2), (w + mas, h, d + mas))
        p.pivote = (p.pivote[0] + (0.4 * mas if p.pivote[0] > 0 else -0.4 * mas),) + tuple(p.pivote[1:])
        if pie:
            (ox, oy, oz), (w, h, d) = abajo.origen, abajo.tam
            p.cajas.append(C((ox - 0.5, oy + h - pie, oz - 1), (w + 1, pie, d + 1), abajo.pintar, inflar=0.03, clave='pie_f'))


def cuerpo(raiz, dw, dh, nombre='body'):
    b = _p(raiz, nombre)
    (ox, oy, oz), (W, H, L) = b.cajas[0].origen, b.cajas[0].tam
    for c in b.cajas:
        (x, y, z), (w, h, d) = c.origen, c.tam
        if w >= W - 3:                              # capas del tronco: crecen con él
            _caja(c, (x - dw / 2, y - dh / 2, z), (w + dw, h + (dh if h >= H - 2 else 0), d))
        elif abs(x + w / 2) > W / 2 - 1.5:          # adornos de los costados: hacia fuera
            _caja(c, (x + (dw / 2 if x + w / 2 > 0 else -dw / 2), y, z), (w, h, d))
        elif y <= oy + 0.5:                         # lo de encima sube
            _caja(c, (x, y - dh / 2, z), (w, h, d))


def cabeza(raiz, dw, dh, morro=1):
    """Cabeza más grande: la caja de la cara crece y lo que va pegado (orejas, cuernos, mejillas) se aparta."""
    h_ = _p(raiz, 'head')
    cara = h_.cajas[0]
    (ox, oy, oz), (W, H, L) = cara.origen, cara.tam
    for c in h_.cajas[1:]:
        (x, y, z), (w, h, d) = c.origen, c.tam
        cx = x + w / 2
        if abs(cx) > W / 2 - 1.6:
            x += dw / 2 if cx > 0 else -dw / 2
        elif z < oz and w < W and morro:            # hocico y lo que lleva delante
            x, w = x - morro / 2, w + morro
        if y <= oy + 1:
            y -= dh
        _caja(c, (x, y, z), (w, h, d))
    _caja(cara, (ox - dw / 2, oy - dh, oz), (W + dw, H + dh, L))
    for hijo in h_.hijos:
        x, y, z = hijo.pivote
        if abs(x) > W / 2 - 2:
            x += dw / 2 if x > 0 else -dw / 2
        if y <= oy + 1.5:
            y -= dh
        hijo.pivote = (x, y, z)


def gorguera(raiz, sobra=1, fondo=2, baja=1):
    """Collar de pelo alrededor de la cabeza, por detrás de la cara, con dos patillas que caen."""
    h_ = _p(raiz, 'head')
    (ox, oy, oz), (W, H, L) = h_.cajas[0].origen, h_.cajas[0].tam
    pelo = _p(raiz, 'body').cajas[0].pintar
    z = oz + L - fondo
    h_.cajas.append(C((ox - sobra, oy + 1, z), (W + 2 * sobra, H - 1 + baja, fondo), pelo, inflar=0.05, clave='gorguera'))
    for x in (ox - sobra - 0.4, ox + W + sobra - 1.6):
        h_.cajas.append(C((x, oy + H - 3, z - 2), (2, 4, 2), pelo, clave='patilla_g'))


def joroba(raiz, ancho, alto, largo, z):
    b = _p(raiz, 'body')
    (ox, oy, oz), (W, H, L) = b.cajas[0].origen, b.cajas[0].tam
    b.cajas.append(C((-ancho / 2, oy - alto, z), (ancho, alto + 1, largo), b.cajas[0].pintar, clave='joroba_f'))


def cuello(raiz, mas, nombres=('neck',)):
    for n in nombres:
        p = _p(raiz, n)
        for c in p.cajas:
            (x, y, z), (w, h, d) = c.origen, c.tam
            if w >= 2:
                _caja(c, (x - mas / 2, y, z - mas / 2), (w + mas, h, d + mas))


def orejas(raiz, mas):
    for n in ('right_ear', 'left_ear'):
        p = _p(raiz, n)
        for c in (p.cajas if p else []):
            (x, y, z), (w, h, d) = c.origen, c.tam
            _caja(c, (x - mas / 2, y - mas, z), (w + mas, h + mas, d))


def cervido(r, pecho=True):
    cuerpo(r, 2, 1); patas(r, 1); cuello(r, 1); cabeza(r, 1, 1); orejas(r, 1)


def lobo(r):
    cuerpo(r, 1, 1); patas(r, 1, 2); cabeza(r, 1, 1); gorguera(r, 1, 2); orejas(r, 1)


def ciervo(r):
    cervido(r)


def lobo_artico(r):
    lobo(r)


def lobo_iberico(r):
    lobo(r)


def oso_pardo(r):
    cuerpo(r, 1, 1); patas(r, 1, 3); cabeza(r, 2, 1); orejas(r, 1); gorguera(r, 1, 3, 1); joroba(r, 9, 2, 7, -7)


def oso_polar(r):
    cuerpo(r, 1, 1); patas(r, 1, 3); cabeza(r, 2, 1); orejas(r, 1); gorguera(r, 1, 3, 1); joroba(r, 10, 1, 8, 1)


def oso_negro(r):
    cuerpo(r, 1, 1); patas(r, 1); cabeza(r, 2, 1); orejas(r, 1); joroba(r, 7, 1, 6, -5)


def tigre(r):
    cuerpo(r, 1, 1); patas(r, 1, 3); cabeza(r, 1, 0); orejas(r, 1); gorguera(r, 1, 3, 1); joroba(r, 7, 1, 6, -9)


def jirafa(r):
    cuerpo(r, 1, 0); patas(r, 1); cuello(r, 1, ('neck', 'neck_upper')); cabeza(r, 1, 1); orejas(r, 1)


def cebra(r):
    cuerpo(r, 1, 0); patas(r, 1); cuello(r, 1); cabeza(r, 1, 1)


def jabali(r):
    cuerpo(r, 2, 1); patas(r, 1, 2); cabeza(r, 2, 1); orejas(r, 1); joroba(r, 8, 2, 7, -8)


def hipopotamo(r):
    cuerpo(r, 1, 1); patas(r, 1, 2); cabeza(r, 1, 1, 2); orejas(r, 1)


def rinoceronte(r):
    cuerpo(r, 1, 1); patas(r, 1, 3); cabeza(r, 2, 1); orejas(r, 1); joroba(r, 9, 2, 8, -9)


TANDA = {f.__name__: f for f in (ciervo, lobo_artico, lobo_iberico, oso_pardo, oso_polar, oso_negro, tigre, jirafa,
                                 cebra, jabali, hipopotamo, rinoceronte)}
