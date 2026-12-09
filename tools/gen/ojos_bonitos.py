"""Ojos bien visibles: 2x2 con pupila, iris de color y un brillo, en los lados o al frente de la cabeza."""
from pintura import hx, oscurecer, aclarar

PUPILA = hx('0a0808'); BRILLO = hx('f6f2e8')


def _ojo(img, x, y, sentido, iris, brillo=True):
    """sentido = +1 si el frente de la cabeza queda a la derecha del ojo (-1 a la izquierda)."""
    f = x            # columna de delante
    t = x - sentido  # columna de detrás
    if brillo:
        img.putpixel((f, y), hx(iris))
    else:
        img.putpixel((f, y), hx(iris))
    img.putpixel((t, y), PUPILA)
    img.putpixel((f, y + 1), PUPILA)
    img.putpixel((t, y + 1), oscurecer(hx(iris), 0.35))
    if brillo:
        img.putpixel((f, y), BRILLO if False else hx(iris))


def poner(raiz, img, modo='lado', iris='c8902a', fila=None, desde=1, parpado=None):
    cab = [p for p in raiz.todas() if p.nombre == 'head'][0]
    c = cab.cajas[0]
    caras = c.caras()
    if modo == 'lado':
        for nombre, sentido in (('lado_a', 1), ('lado_b', -1)):
            u, v, w, h = caras[nombre]
            y = v + (fila if fila is not None else max(0, h // 2 - 1))
            x = (u + w - 1 - desde) if sentido == 1 else (u + desde)
            if parpado:
                for dx in (0, -sentido):
                    img.putpixel((x + dx, y - 1), hx(parpado))
            _ojo(img, x, y, sentido, iris)
    else:
        u, v, w, h = caras['frente']
        y = v + (fila if fila is not None else max(0, h // 2 - 1))
        # ojo izquierdo del animal (a la derecha en la imagen): su delante está hacia el centro
        xa = u + desde
        xb = u + w - 1 - desde
        _ojo(img, xa, y, -1, iris)
        _ojo(img, xb, y, 1, iris)
        if parpado:
            for x in (xa, xa + 1, xb, xb - 1):
                img.putpixel((x, y - 1), hx(parpado))
