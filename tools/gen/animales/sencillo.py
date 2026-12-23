"""Estilo sencillo y limpio: pocas cajas bien proporcionadas, colores casi planos con luz suave y algun mechon suelto,
ojos pequenos delante y el dibujo de cada especie (rayas, manchas, mascaras) bien legible."""
import copy

import escultor
from escultor import *  # noqa: F401,F403
from escultor import B, BC, P, hx, mez, suave, ruido, celdas, dibujo, pega, np, _h, redondeo


def capa(color, marcas=0.09, s=0, vol=1.0, tipo='pelo', dientes=0.0):
    """Color limpio con luz suave por escalones y textura: mechones cortos de tres tonos ('pelo'), arrugas y poros
    ('cuero') o casi nada ('liso'). dientes: cuanto se deshilachan en mechones los cambios de color hacia abajo."""
    def m(q):
        lado = q.cara not in ('arriba', 'abajo')
        k = int(abs(q.X.mean() * 7) + abs(q.Z.mean() * 3)) + s * 17 + len(q.cara)
        o = 0 * q.i
        if dientes and lado:
            q = copy.copy(q)
            d = (_h(q.i // 2, o, o, k + 40) - .5) * 2 * dientes + (_h(q.i, o, o, k + 41) - .5) * dientes
            q.Y = q.Y + d; q.y = q.y + d
        c = color(q) if callable(color) else color
        c = np.broadcast_to(c, q.X.shape + (3,)).astype(float)
        luz = np.round(redondeo(q, vol) / .035) * .035
        n = ruido(q.X * .55 + 50, q.Y * .55 + 50, q.Z * .55 + 50, s + 5)          # zonas algo mas claras u oscuras
        luz = luz * (1 + np.round((n - .5) * 5) * .028)
        if tipo == 'pelo':
            # dos capas de mechones al tresbolillo: unos largos y suaves, otros cortos con raiz oscura y punta clara
            v = q.j + np.floor(_h(q.i, o, o, k) * 10)
            g = _h(q.i, v // 5, o, k + 1); f = v % 5
            luz = luz * np.where(g < .22, .94, np.where(g > .80, 1.055, 1))
            v = q.j + np.floor(_h(q.i, o, o, k + 7) * 8)
            g = _h(q.i, v // 4, o, k + 8); f = v % 4
            hay = g < .34 + marcas
            luz = luz * np.where(hay & (f == 0), 1.075, 1) * np.where(hay & (f == 2), .93, 1) * np.where(hay & (f == 3), .885, 1)
            # borde de abajo deshilachado en sombra y filo de luz arriba
            if lado and q.h > 5:
                luz = luz * np.where(q.j >= q.h - 1 - (_h(q.i, o, o, k + 3) * 2.4).astype(int), .90, 1) * np.where(q.j == 0, 1.05, 1)
        elif tipo == 'cuero':
            w = q.Y * 1.1 + ruido(q.X * .4, q.Y * .2, q.Z * .4, 8) * 4
            fila = np.floor(w)
            arruga = ((w - fila) < .5) & (ruido(q.X * .5 + fila * 3, fila, q.Z * .5, 9) > .60)
            bajo = ((w - fila) >= .5) & (ruido(q.X * .5 + fila * 3, fila, q.Z * .5, 9) > .60)
            luz = luz * np.where(arruga, .86, 1) * np.where(bajo, 1.05, 1)                       # surco y su filo de luz
            u = q.Z * .8 + ruido(q.X * .3, q.Y * .5, q.Z * .3, 12) * 4 + q.X * .8
            luz = luz * np.where(((u % 3) < .5) & (ruido(q.X * .4, q.Y * .6, q.Z * .4, 14) > .62), .91, 1)   # grietas cruzadas
            luz = luz * np.where(_h(q.i, q.j, o, k) < .09, .94, 1) * np.where(_h(q.i, q.j, o, k + 2) > .93, 1.05, 1)
        return c * luz[..., None], None
    return m


def desplegar(q):
    """Piel desplegada: V baja por el costado, L va de cabeza a cola, S es el lado."""
    W = q.tam[0] / 2.0
    d = W - np.abs(q.x - (q.x.max() + q.x.min()) / 2.0) if q.cara in ('frente', 'detras', 'arriba', 'abajo') else 0 * q.x
    V, L = q.Y, q.Z
    if q.cara == 'arriba':
        V = V - d
    elif q.cara == 'abajo':
        V = V + d
    elif q.cara == 'frente':
        L = L - d
    elif q.cara == 'detras':
        L = L + d
    return V, L, np.where(q.X > 0, 1, 0)


OJO = {'cuenta': ('NW', 'NN', 'NN'), 
    'fiera': ["KKKK", "IWNK", "iiNK"],
    'dulce': ["KKK", "WNN", "NNN", "NNi"],
    'manso': ["KKKK", "NWNN", "NNNN", ".ii."],
    'sereno': ["www", "KKK", "WNN"],      # parpado caido (w) y medio ojo
    'ave': ["KK", "WN", "NI"],
    'bombilla': ["KIIK", "IWNI", "INNI", "KIIK"],
    'chico': ["KKK", "WNN", "iNN"],
}


def con_ojos(base, tipo, iris, linea, sep, fila, blanco='f6f0e0', extra=None):
    I = hx(iris)
    d = dibujo(OJO[tipo], dict(K=hx(linea), I=I, i=I * .75, N=hx('100c0a'), W=hx('ffffff'), w=hx(blanco)))

    def m(q):
        img, a = base(q)
        if q.cara == 'frente':
            img = img.copy(); n = d[1].shape[1]; c = q.w // 2
            pega(img, d, c - sep - n, fila); pega(img, d, q.w - (c - sep), fila, espejo=True)
        return img, a
    return m


def pie(y, ancho, largo, z, alto, color, dedo, dedos=3, garra=None):
    """Zarpa de una pieza con los dedos marcados por delante."""
    def f(q):
        c = np.broadcast_to(color(q) if callable(color) else color, q.X.shape + (3,)).astype(float)
        if q.cara == 'frente':
            paso = q.w / float(dedos)
            corte = (q.i % paso < 1) & (q.i >= 1) & (q.j >= q.h - 2)
            c = mez(c, dedo, corte * 1.0)
            if garra is not None:
                c = mez(c, garra, ((q.i % paso >= 1) & (q.i % paso < 2) & (q.j == q.h - 1)) * 1.0)
        return mez(c, dedo, (q.cara == 'abajo') * .6)
    return BC(0, y - alto, z, ancho, alto, largo, capa(f, .05))


def oreja(fuera, dentro, borde=None, marco=0.62, techo=-0.55):
    def f(q):
        if q.cara == 'frente':
            return mez(borde if borde is not None else fuera, dentro, ((np.abs(q.a) < marco) & (q.b > techo)) * 1.0)
        return fuera
    return capa(f, .04)


def orejas(x, y, z, forma, giro, abre=0):
    return [P('right_ear', (-x, y, z), (0, abre, -giro), cajas=forma(-1)), P('left_ear', (x, y, z), (0, -abre, giro), cajas=forma(1))]


def hocico(color, nariz, linea, ancho=1.0, alto=1.0, boca=True):
    """Morro con la nariz pintada arriba de la cara de delante y la raya de la boca."""
    def f(q):
        c = np.broadcast_to(color(q) if callable(color) else color, q.X.shape + (3,)).astype(float)
        r = np.abs(q.x)
        y = (q.j + .5) / escultor.K
        if q.cara == 'frente':
            c = mez(c, nariz, ((r < ancho) & (y < alto)) * 1.0)
            if boca:
                c = mez(c, linea, ((r < .5) & (y >= alto) & (q.j < q.h - 1)) * .22 + ((q.j == q.h - 1) & (np.abs(q.a) < .8)) * .42)
        elif q.cara == 'arriba':
            c = mez(c, nariz * 1.12, ((r < ancho) & (q.j == q.h - 1)) * 1.0)
        elif q.cara in ('lado_a', 'lado_b') and boca:
            c = mez(c, linea, ((q.j == q.h - 1) & (q.c < .3)) * .35)
        return c
    return capa(f, .04)


def boca(color):
    return capa(lambda q: hx('a8504e') if q.cara == 'arriba' else color, .04)


def articular(pata, corte=None):
    """Parte la pata en tres: el muslo se queda en la pieza de siempre, la cana cuelga de la rodilla ('shin') y el pie del
    tobillo ('foot'). La cana sube un pixel dentro del muslo para que no se abra hueco. En reposo la forma no cambia."""
    arriba, medio, pie_ = pata.cajas[0], pata.cajas[1:-1], pata.cajas[-1]
    ky = medio[0].origen[1]
    kz = medio[0].origen[2] + medio[0].tam[2] / 2.0
    cajas = []
    for n, c in enumerate(medio):
        x, y, z = c.origen; w, h, d = c.tam
        if n == 0:
            y -= 1; h += 1
        cajas.append(B((x, y - ky, z - kz), (w, h, d), c.mat, c.inflar))
    (x, y, z), t = pie_.origen, pie_.tam
    pata.cajas = [arriba]
    pata.hijos.append(P('shin', (0, ky, kz), cajas=cajas, hijos=[P('foot', (0, y - ky, 0), cajas=[B((x, 0, z - kz), t, pie_.mat, pie_.inflar)])]))
    return pata


def cuatro(del_, tras, xd, xt):
    return [articular(p) for p in (del_('right_front_leg', -xd), del_('left_front_leg', xd), tras('right_hind_leg', -xt), tras('left_hind_leg', xt))]


def paleta(base, tipos, semilla):
    t = dict(base, **tipos[semilla // 13])
    return t, {k: hx(v) for k, v in t.items()}
