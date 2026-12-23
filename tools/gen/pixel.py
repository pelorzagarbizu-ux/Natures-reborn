"""Motor de pixel art 32x32 (se dibuja en coordenadas 0..16, con medios pixeles) al estilo de Minecraft: se dibujan formas por zonas de color y el motor pone el volumen
(luz de arriba a la izquierda, sombra abajo a la derecha) y el contorno oscuro."""
import colorsys
import math

import numpy as np
from PIL import Image

N = 32
E = 2          # pixeles por unidad


def hx(h):
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))


def rampa(base):
    """7 tonos: 0 contorno, 1 sombra honda, 2 sombra, 3 base, 4 luz, 5 brillo, 6 destello. Sombras frias y luces calidas."""
    h, s, v = colorsys.rgb_to_hsv(*[c / 255.0 for c in hx(base)]); out = []
    for k, (mv, ds, giro) in enumerate(((.30, .12, .10), (.50, .10, .07), (.74, .05, .035), (1, 0, 0), (1.16, -.06, -.02), (1.32, -.14, -.035), (1.5, -.26, -.04))):
        vv = v * mv + (.05 if k > 3 else .02 if v < .2 else 0) * k
        if v < .22 and k > 3:
            vv = v + .085 * (k - 3)
        if v > .8 and k < 3:
            vv = v * (.34, .60, .82)[k]
        if vv > 1:
            s2 = max(0, s + ds - (vv - 1) * .6); vv = 1
        else:
            s2 = min(1, max(0, s + ds * (1 if s > .06 else .4)))
        hh = h
        if s > .05:
            meta = .72 if giro > 0 else .14; d = ((meta - h + .5) % 1) - .5; hh = (h + d * abs(giro) * (.6 if .08 < h < .2 and giro > 0 else 1)) % 1
            if giro > 0 and .05 < h < .2:       # los ocres se ensucian de verde si giran a azul: mejor hacia el rojo
                hh = h - .035 * giro / .1
        elif giro > 0:
            hh, s2 = .68, max(s2, .07)
        r = colorsys.hsv_to_rgb(hh % 1, s2, vv); out.append(tuple(int(round(c * 255)) for c in r))
    return out


class Dibujo:
    def __init__(self, *colores):
        self.col = list(colores); self.z = np.full((N, N), -1); self.t = np.zeros((N, N), int); self.fijo = {}; self.liso = set(); self.plano = set(); self.tope = {}; self.pin = {}

    def c(self, color):
        """Anade un color y devuelve su zona."""
        self.col.append(color); return len(self.col) - 1

    # ---- formas (coordenadas 0..16, el pixel (x, y) tiene el centro en x+.5, y+.5)
    def _pon(self, m, r):
        self.z[m] = r; self.t[m] = 0
        for p in [p for p in self.fijo if m[p[1], p[0]]]:
            del self.fijo[p]
        return self

    def borra(self, m=None, **k):
        return self._pon(m, -1)

    @staticmethod
    def malla():
        y, x = np.mgrid[0:N, 0:N]; return (x + .5) / E, (y + .5) / E

    def elipse(self, cx, cy, rx, ry, r=0, giro=0):
        x, y = self.malla(); a = math.radians(giro); u = (x - cx) * math.cos(a) + (y - cy) * math.sin(a); v = -(x - cx) * math.sin(a) + (y - cy) * math.cos(a)
        return self._pon((u / rx) ** 2 + (v / ry) ** 2 <= 1.0, r)

    def trazo(self, pts, w0, w1=None, r=0, wm=None):
        """Linea suave por esos puntos; w0 y w1 son el grosor en cada punta (wm, el de en medio)."""
        w1 = w0 if w1 is None else w1; P = [np.array(p, float) for p in pts]; x, y = self.malla(); m = np.zeros((N, N), bool); n = 160
        for i in range(n + 1):
            t = i / float(n)
            if len(P) == 2:
                q = P[0] + (P[1] - P[0]) * t
            else:
                Q = [2 * P[0] - P[1]] + P + [2 * P[-1] - P[-2]]; k = min(int(t * (len(P) - 1)), len(P) - 2); u = t * (len(P) - 1) - k; a, b, c, d = Q[k:k + 4]
                q = .5 * (2 * b + (c - a) * u + (2 * a - 5 * b + 4 * c - d) * u * u + (3 * b - a - 3 * c + d) * u ** 3)
            w = w0 + (w1 - w0) * t if wm is None else (w0 + (wm - w0) * t * 2 if t < .5 else wm + (w1 - wm) * (t * 2 - 1)); m |= (x - q[0]) ** 2 + (y - q[1]) ** 2 <= (w / 2.0) ** 2 + 1e-9
        return self._pon(m, r)

    def poli(self, pts, r=0):
        x, y = self.malla(); m = np.zeros((N, N), bool); j = len(pts) - 1
        for i in range(len(pts)):
            (xi, yi), (xj, yj) = pts[i], pts[j]
            with np.errstate(divide='ignore', invalid='ignore'):
                c = ((yi > y) != (yj > y)) & (x < (xj - xi) * (y - yi) / (yj - yi + 1e-12) + xi)
            m ^= c; j = i
        return self._pon(m, r)

    def caja(self, x0, y0, x1, y1, r=0):
        m = np.zeros((N, N), bool); m[int(y0 * E):int((y1 + 1) * E), int(x0 * E):int((x1 + 1) * E)] = True; return self._pon(m, r)

    def pix(self, filas, x=0, y=0, leyenda=None):
        """Dibujo a mano: 0-9 zona; '.' nada; '-' borra; letras segun leyenda {letra: color} (fijos) o + luz, # sombra del pixel que hay."""
        an = max([len(f) for f in filas] + [1]); g = [list(f.ljust(an, '.').replace(' ', '.')) for f in filas]; al = len(g); v = lambda j, i: g[j][i] if 0 <= j < al and 0 <= i < an else '.'
        for j in range(al):
            for i in range(an):
                c, a, b, l, d = v(j, i), v(j - 1, i), v(j + 1, i), v(j, i - 1), v(j, i + 1); q = [c] * 4
                if an * al > 24 and a != b and l != d:      # suaviza las esquinas de los dibujos grandes (Scale2x)
                    q = [l if l == a else c, d if d == a else c, l if l == b else c, d if d == b else c]
                for n, ch in enumerate(q):
                    self._px(ch, int((x + i) * E) + n % 2, int((y + j) * E) + n // 2, leyenda)
        return self

    def fino(self, filas, x=0, y=0, leyenda=None):
        """Como pix, pero cada letra es un pixel de los de verdad (32x32)."""
        for j, f in enumerate(filas):
            for i, c in enumerate(f):
                self._px(c, x + i, y + j, leyenda)
        return self

    def _px(self, c, a, b, leyenda):
        if c in '. ' or not (0 <= a < N and 0 <= b < N):
            return
        if c == '-':
            self.z[b, a] = -1; self.fijo.pop((a, b), None)
        elif c == '+':
            self.t[b, a] += 1
        elif c == '#':
            self.t[b, a] -= 1
        elif c.isdigit():
            self.z[b, a] = int(c); self.t[b, a] = 0; self.fijo.pop((a, b), None)
        else:
            self._fija(a, b, (leyenda or {}).get(c, {'e': '16121a', 'w': 'ffffff', 'k': '2a2024'}.get(c, 'ff00ff')))

    def punto(self, x, y, color):
        for k in range(4):
            self._fija(int(x * E) + k % 2, int(y * E) + k // 2, color)
        return self

    def _fija(self, x, y, color):
        if self.z[y, x] < 0:
            self.z[y, x] = 99
        self.fijo[(x, y)] = color; return self

    def toca(self, f, d, hd=False):
        """Sube o baja el tono donde f(x, y, zona) sea cierto."""
        for y in range(N):
            for x in range(N):
                if self.z[y, x] >= 0 and f(*((x, y) if hd else (x // E, y // E)), self.z[y, x]):
                    self.t[y, x] += d
        return self

    def tinta(self, f, r, hd=False):
        """Cambia de color (zona r, sin bordes nuevos) los pixeles donde f sea cierto: rayas, motas..."""
        for y in range(N):
            for x in range(N):
                if self.z[y, x] >= 0 and f(*((x, y) if hd else (x // E, y // E)), self.z[y, x]):
                    self.pin[(x, y)] = r
        return self

    # ---- acabado
    def _hondo(self, m):
        """Distancia de cada pixel al borde de su zona."""
        ys, xs = np.nonzero(~np.pad(m, 1)); d = np.zeros((N, N))
        for y, x in zip(*np.nonzero(m)):
            d[y, x] = np.sqrt(((ys - 1 - y) ** 2 + (xs - 1 - x) ** 2).min())
        return d

    def tonos(self, contorno=True):
        z = self.z; T = np.full((N, N), 3); lleno = z >= 0; V = lambda y, x: lleno[y, x] if 0 <= y < N and 0 <= x < N else False; Z = lambda y, x: z[y, x] if 0 <= y < N and 0 <= x < N else -1
        for r in set(z[lleno].tolist()):
            m = z == r; d = self._hondo(m); fino = d.max() < 1.6; h = np.pad(np.sqrt(np.minimum(d, self.tope.get(r, 8))), 1); s = h.copy(); s[1:-1, 1:-1] = (2 * h[1:-1, 1:-1] + h[:-2, 1:-1] + h[2:, 1:-1] + h[1:-1, :-2] + h[1:-1, 2:]) / 6.0
            gx, gy = (s[1:-1, 2:] - s[1:-1, :-2]) / 2, (s[2:, 1:-1] - s[:-2, 1:-1]) / 2; luz = (gx * .62 + gy * .78) / np.sqrt(gx ** 2 + gy ** 2 + .1)
            if r in self.plano:
                continue
            for y, x in zip(*np.nonzero(m)):
                T[y, x] = 3 + int(np.round(luz[y, x] * 2.3)) if not fino else (4 if Z(y - 1, x) != r or Z(y, x - 1) != r else 2)
        for y, x in zip(*np.nonzero(lleno)):
            r = z[y, x]; ar, ab, iz, de = V(y - 1, x), V(y + 1, x), V(y, x - 1), V(y, x + 1)
            if contorno and r not in self.liso and not (ar and ab and iz and de):
                T[y, x] = 0 if not ab or not de else 1
            elif r not in self.liso and r not in self.plano:
                if (Z(y - 1, x) > r and Z(y - 1, x) != 99) or (Z(y, x - 1) > r and Z(y, x - 1) != 99):
                    T[y, x] = min(T[y, x], 2) - (T[y, x] <= 2) * 0
        return np.clip(T + self.t, 0, 6)

    def imagen(self, contorno=True):
        T = self.tonos(contorno); R = [rampa(c) for c in self.col]; im = Image.new('RGBA', (N, N)); px = im.load()
        for y in range(N):
            for x in range(N):
                if (x, y) in self.fijo:
                    px[x, y] = hx(self.fijo[(x, y)]) + (255,)
                elif self.z[y, x] >= 0:
                    px[x, y] = R[self.pin.get((x, y), self.z[y, x])][T[y, x]] + (255,)
        return im


def hoja(ims, ruta, z=3, col=12):
    from PIL import ImageDraw
    w = N * z + 10; R = -(-len(ims) // col); S = Image.new('RGB', (col * w, R * (w + 10)), (139, 139, 139)); D = ImageDraw.Draw(S)
    for i, (n, im) in enumerate(ims):
        a = im.resize((N * z, N * z), 0); x, y = i % col * w + 5, i // col * (w + 10) + 4; S.paste(a, (x, y), a); D.text((x, y + N * z), n[:17], fill='white')
    S.save(ruta)
