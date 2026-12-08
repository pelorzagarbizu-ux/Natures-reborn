"""Pinceles para texturas de animales al estilo Minecraft (píxel a píxel, con patrones limpios)."""
import random


def hx(h):
    h = h.lstrip('#')
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4)) + (255,)


def mezcla(c, d, t):
    return tuple(int(c[i] * (1 - t) + d[i] * t) for i in range(3)) + (255,)


def aclarar(c, t):
    return mezcla(c, (255, 255, 255, 255), t)


def oscurecer(c, t):
    return mezcla(c, (0, 0, 0, 255), t)


TRANSP = (0, 0, 0, 0)


class Pincel:
    """Pinta una cara rectangular. `cara` es arriba/abajo/frente/detras/lado_a/lado_b."""

    def __init__(self, img, rng):
        self.img, self.rng = img, rng

    def put(self, x, y, c):
        if 0 <= x < self.img.width and 0 <= y < self.img.height:
            self.img.putpixel((x, y), c)

    # ---- patrones base ----
    def pelo(self, r, cara, base, claro=None, oscuro=None, ruido=0.16):
        """Pelaje: fondo con mechones cortos verticales algo más claros u oscuros."""
        u, v, w, h = r
        claro = claro or aclarar(base, 0.10)
        oscuro = oscuro or oscurecer(base, 0.12)
        if cara == 'arriba':
            base = aclarar(base, 0.05)
        elif cara == 'abajo':
            base = oscurecer(base, 0.10)
        for x in range(u, u + w):
            for y in range(v, v + h):
                self.put(x, y, base)
        n = int(w * h * ruido * 0.9) + 1
        for _ in range(n):
            x, y = u + self.rng.randrange(w), v + self.rng.randrange(h)
            c = claro if self.rng.random() < 0.5 else oscuro
            for k in range(self.rng.randrange(1, 4)):
                if y + k < v + h:
                    self.put(x, y + k, c)
        if cara in ('frente', 'detras', 'lado_a', 'lado_b') and h >= 4:
            for x in range(u, u + w):
                if self.rng.random() < 0.7:
                    self.put(x, v + h - 1, oscurecer(base, 0.12))

    def liso(self, r, cara, base, *_):
        self.pelo(r, cara, base, base, oscurecer(base, 0.08), ruido=0.05)

    def degradado(self, r, cara, arriba, abajo):
        u, v, w, h = r
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            c = mezcla(arriba, abajo, t)
            for x in range(u, u + w):
                self.put(x, y, c if self.rng.random() > 0.1 else oscurecer(c, 0.06))

    def rayas(self, r, cara, base, raya, claro=None):
        self.pelo(r, cara, base, claro)
        u, v, w, h = r
        if cara == 'abajo':
            return
        paso = 3
        for x0 in range(u + self.rng.randrange(2), u + w, paso):
            largo = h if cara == 'arriba' else self.rng.randrange(max(2, h // 2), h + 1)
            desv = 0
            for k in range(largo):
                if self.rng.random() < 0.3:
                    desv += self.rng.choice((-1, 1))
                desv = max(-1, min(1, desv))
                self.put(x0 + desv, v + k, raya)
                if self.rng.random() < 0.35:
                    self.put(x0 + desv + 1, v + k, raya)

    def manchas(self, r, cara, base, mancha, centro=None):
        """Rosetas (leopardo) o manchas sueltas."""
        self.pelo(r, cara, base)
        u, v, w, h = r
        if cara == 'abajo':
            return
        n = max(1, (w * h) // 9)
        for _ in range(n):
            cx, cy = u + self.rng.randrange(w), v + self.rng.randrange(h)
            for dx, dy in ((0, 0), (1, 0), (0, 1), (1, 1)) if centro is None else ((-1, 0), (1, 0), (0, -1), (0, 1)):
                if u <= cx + dx < u + w and v <= cy + dy < v + h:
                    self.put(cx + dx, cy + dy, mancha)
            if centro is not None:
                self.put(cx, cy, centro)

    def escamas(self, r, cara, base, oscuro, claro=None):
        u, v, w, h = r
        claro = claro or aclarar(base, 0.15)
        for x in range(u, u + w):
            for y in range(v, v + h):
                fila = (y - v) % 2
                c = oscuro if (x - u + fila) % 2 == 0 and self.rng.random() < 0.7 else base
                if self.rng.random() < 0.08:
                    c = claro
                self.put(x, y, c)

    def plumas(self, r, cara, base, borde, claro=None):
        u, v, w, h = r
        claro = claro or aclarar(base, 0.12)
        for x in range(u, u + w):
            for y in range(v, v + h):
                fila = (y - v) // 2
                c = borde if (y - v) % 2 == 1 and (x - u + fila) % 3 != 0 else base
                if self.rng.random() < 0.08:
                    c = claro
                self.put(x, y, c)

    def puas(self, r, cara, base, punta, medio=None):
        u, v, w, h = r
        medio = medio or aclarar(base, 0.25)
        trazo = (punta, medio, base, oscurecer(base, 0.3))
        for x in range(u, u + w):
            d = ((x - u) * 2 + (1 if (x - u) % 3 == 0 else 0)) % 4
            for y in range(v, v + h):
                self.put(x, y, trazo[(y - v + d) % 4])

    def caparazon(self, r, cara, base, linea, claro=None):
        u, v, w, h = r
        claro = claro or aclarar(base, 0.2)
        for x in range(u, u + w):
            for y in range(v, v + h):
                bx, by = (x - u) % 4, (y - v) % 4
                c = linea if bx == 0 or by == 0 else (claro if bx == 2 and by == 2 else base)
                self.put(x, y, c)

    def ventosas(self, r, cara, base, ventosa):
        self.pelo(r, cara, base, ruido=0.08)
        u, v, w, h = r
        if cara in ('detras', 'abajo'):
            for x in range(u, u + w, 2):
                for y in range(v + 1, v + h, 2):
                    self.put(x, y, ventosa)


def pintar_ojo(p, x, y, iris, grande=False, brillo=True):
    p.put(x, y, iris)
    if grande:
        p.put(x + 1, y, iris)
    if brillo and grande:
        p.put(x, y, (240, 236, 228, 255))


def parches_pincel(p, r, cara, fondo, parche, tam=4, semilla=0):
    """Manchas poligonales separadas por líneas claras (jirafa)."""
    u, v, w, h = r
    rnd = random.Random(semilla + u * 7 + v * 13)
    for x in range(u, u + w):
        for y in range(v, v + h):
            cx, cy = (x + (y // tam) % 2 * (tam // 2)) // tam, y // tam
            lx, ly = (x + (y // tam) % 2 * (tam // 2)) % tam, y % tam
            borde = lx == 0 or ly == 0
            c = fondo if borde else parche
            if not borde and rnd.random() < 0.12:
                c = oscurecer(parche, 0.12)
            p.put(x, y, c)


# ---------------------------------------------------------------- pinceles de detalle (v2)
def pelaje(p, r, cara, arriba, abajo=None, mechon=0.10, densidad=0.22, direccion='v'):
    """Pelaje con degradado de arriba a abajo (lomo más oscuro o más claro que el vientre)
    y mechones cortos orientados. Para la cara 'arriba' usa el color de arriba, para 'abajo' el de abajo."""
    u, v, w, h = r
    abajo = abajo or arriba
    for y in range(v, v + h):
        t = (y - v) / max(1, h - 1)
        if cara == 'arriba':
            base = arriba
        elif cara == 'abajo':
            base = abajo
        else:
            base = mezcla(arriba, abajo, t)
        for x in range(u, u + w):
            p.put(x, y, base)
    n = int(w * h * densidad) + 1
    for _ in range(n):
        x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
        if cara in ('arriba', 'abajo'):
            base = arriba if cara == 'arriba' else abajo
        else:
            base = mezcla(arriba, abajo, (y - v) / max(1, h - 1))
        c = aclarar(base, mechon) if p.rng.random() < 0.5 else oscurecer(base, mechon * 1.2)
        largo = p.rng.randrange(1, 4)
        for k in range(largo):
            if direccion == 'v' and y + k < v + h:
                p.put(x, y + k, c)
            elif direccion == 'h' and x + k < u + w:
                p.put(x + k, y, c)


def borde_inferior(p, r, color, filas=1, prob=0.85):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v + h - filas, v + h):
            if p.rng.random() < prob:
                p.put(x, y, color)


def franja_vientre(p, r, cara, color, filas):
    """Pinta las últimas filas de una cara lateral con el color del vientre, con borde irregular."""
    if cara not in ('lado_a', 'lado_b', 'frente', 'detras'):
        return
    u, v, w, h = r
    for x in range(u, u + w):
        f = filas + (1 if p.rng.random() < 0.35 else 0) - (1 if p.rng.random() < 0.2 else 0)
        for y in range(max(v, v + h - f), v + h):
            p.put(x, y, color if p.rng.random() > 0.1 else oscurecer(color, 0.06))


def rayas_tigre(p, r, cara, raya, separacion=3, alto_max=1.0, sesgo=0, frente_derecha=None, semilla=0):
    """Rayas de tigre: bandas verticales que se afinan hacia abajo, a veces con horquilla o doble línea.
    En la cara 'arriba' cruzan de lado a lado (perpendiculares al lomo)."""
    u, v, w, h = r
    rnd = random.Random(semilla + u * 31 + v * 17)
    if cara == 'abajo':
        return
    if cara == 'arriba':
        # en el lomo: bandas transversales (a lo ancho, eje x) repartidas a lo largo (eje y de la cara = z del modelo)
        y = v + rnd.randrange(0, separacion)
        while y < v + h:
            grosor = 1 + (rnd.random() < 0.4)
            hueco = rnd.randrange(1, max(2, w // 3))   # las bandas de ambos lados casi se tocan en la columna
            for x in range(u, u + w):
                centro = abs((x - u) - (w - 1) / 2)
                if centro < hueco / 2 and rnd.random() < 0.6:
                    continue
                for k in range(grosor):
                    if y + k < v + h:
                        p.put(x, y + k, raya)
            y += separacion + rnd.randrange(0, 2)
        return
    x = u + rnd.randrange(0, separacion)
    while x < u + w:
        largo = int(h * (0.45 + rnd.random() * 0.55) * alto_max)
        ancho0 = 2 if rnd.random() < 0.55 else 1
        dx = 0
        horquilla = rnd.random() < 0.3
        for k in range(largo):
            y = v + k
            ancho = ancho0 if k < largo * 0.6 else 1
            if rnd.random() < 0.28:
                dx += rnd.choice((-1, 1)) if sesgo == 0 else sesgo
            dx = max(-2, min(2, dx))
            for a in range(ancho):
                if u <= x + dx + a < u + w:
                    p.put(x + dx + a, y, raya)
            if horquilla and k > largo * 0.5 and u <= x + dx + 2 < u + w:
                p.put(x + dx + 2, y, raya)
        x += separacion + rnd.randrange(0, 2)


def rosetas(p, r, cara, borde, centro, densidad=8, semilla=0, mancha_simple=None, paso=5):
    """Rosetas de leopardo: anillos abiertos de 3x3 con el centro más oscuro que el fondo,
    colocadas en una rejilla desplazada para que no se amontonen."""
    u, v, w, h = r
    rnd = random.Random(semilla + u * 13 + v * 29)
    if cara == 'abajo':
        return
    anillo = [(-1, -1), (0, -1), (1, -1), (1, 0), (1, 1), (0, 1), (-1, 1), (-1, 0)]
    fila = 0
    y0 = v + rnd.randrange(paso)
    while y0 < v + h + 1:
        x0 = u + (paso // 2 if fila % 2 else 0) + rnd.randrange(2)
        while x0 < u + w + 1:
            cx, cy = x0 + rnd.randrange(-1, 2), y0 + rnd.randrange(-1, 2)
            if mancha_simple and rnd.random() < 0.25:
                for dx, dy in ((0, 0), (1, 0), (0, 1)):
                    if u <= cx + dx < u + w and v <= cy + dy < v + h and rnd.random() < 0.8:
                        p.put(cx + dx, cy + dy, mancha_simple)
            else:
                huecos = {rnd.randrange(8)}
                if rnd.random() < 0.4:
                    huecos.add(rnd.randrange(8))
                for i, (dx, dy) in enumerate(anillo):
                    if i in huecos:
                        continue
                    if u <= cx + dx < u + w and v <= cy + dy < v + h:
                        p.put(cx + dx, cy + dy, borde)
                if u <= cx < u + w and v <= cy < v + h:
                    p.put(cx, cy, centro)
            x0 += paso
        y0 += paso - 1
        fila += 1


def voronoi(p, r, cara, fondo, colores, tam=4.5, borde=1, semilla=0):
    """Manchas poligonales irregulares (jirafa reticulada) separadas por líneas del color de fondo."""
    u, v, w, h = r
    rnd = random.Random(semilla + u * 7 + v * 11)
    semillas = []
    yy = -tam
    while yy < h + tam:
        xx = -tam + (rnd.random() * tam if int(yy) % 2 else 0)
        while xx < w + tam:
            semillas.append((xx + rnd.uniform(-tam * 0.35, tam * 0.35), yy + rnd.uniform(-tam * 0.35, tam * 0.35),
                             colores[rnd.randrange(len(colores))]))
            xx += tam
        yy += tam * 0.9
    for x in range(w):
        for y in range(h):
            d = sorted(((sx - x) ** 2 + (sy - y) ** 2, c) for sx, sy, c in semillas)
            d1, c1 = d[0]
            d2 = d[1][0]
            if d2 ** 0.5 - d1 ** 0.5 < borde:
                col = fondo
            else:
                col = c1 if rnd.random() > 0.1 else oscurecer(c1, 0.1)
            p.put(u + x, v + y, col)
