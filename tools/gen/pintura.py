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
