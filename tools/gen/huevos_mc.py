"""Huevos generadores: cada huevo lleva los colores, el dibujo, la cara, las orejas, los cuernos o el pico de su animal."""
import math

import numpy as np

from datos import ANIMALES
from iconos_mc import H, rosetas
from peces_base import PECES
from pixel import Dibujo as D, E, N

MX, MY = D.malla()
HUEVO = ((MX - 8) / np.where(MY < 9, 5.5 - np.clip(9 - MY, 0, 9) * .10, 5.5)) ** 2 + ((MY - 9) / np.where(MY < 9, 7.1, 5.9)) ** 2 <= 1


class Huevo(D):
    def __init__(self, base):
        D.__init__(self, base); self.detras = []; self.delante = []; self.base = base
        self._pon(HUEVO, 0)

    # --- piezas que asoman por detras: se pintan solo fuera del huevo
    def _fuera(self, f):
        z, t, fj = self.z.copy(), self.t.copy(), dict(self.fijo); f(); dentro = HUEVO & (MY > 0); self.z = np.where(dentro, z, self.z); self.t = np.where(dentro, t, self.t); self.fijo = {**{k: v for k, v in self.fijo.items() if not HUEVO[k[1], k[0]]}, **fj}
        return self

    def dos(self, f):
        """Pinta lo mismo a los dos lados: f(lado) con lado = -1 (izquierda) o 1."""
        for s in (-1, 1):
            f(s)
        return self

    def orejas(self, tipo, color=None, dentro=None):
        c = self.c(color or self.base); i = self.c(dentro) if dentro else c
        def una(s):
            X = lambda v: 8 + s * v
            if tipo == 'redonda':
                self.elipse(X(4), 3.6, 1.9, 1.9, c).elipse(X(4), 3.8, 1, 1, i)
            elif tipo == 'grande':
                self.elipse(X(5), 3.8, 2.6, 2.6, c).elipse(X(5), 4, 1.6, 1.6, i)
            elif tipo == 'gato':
                self.poli([(X(1.6), 4), (X(4.6), .8), (X(5.4), 6)], c).poli([(X(2.8), 4), (X(4.4), 2), (X(4.8), 5.4)], i)
            elif tipo == 'pincel':
                self.trazo([(X(4.8), 2), (X(5.4), .2)], .8, .8, self.c('1a1412')).poli([(X(1.6), 4), (X(4.8), .9), (X(5.4), 6)], c).poli([(X(2.8), 4), (X(4.5), 2.2), (X(4.8), 5.4)], i)
            elif tipo == 'larga':
                self.trazo([(X(2.4), 5), (X(3.4), .8)], 2.4, 1.5, c).trazo([(X(2.6), 4), (X(3.3), 1.6)], 1, .8, i)
            elif tipo == 'lado':
                self.trazo([(X(3.6), 5.4), (X(7.2), 4.2)], 2.4, 1.2, c).trazo([(X(4.8), 5), (X(6.6), 4.4)], 1, .8, i)
            elif tipo == 'enorme':
                self.poli([(X(1.4), 4.4), (X(3.4), .2), (X(7.4), 2.4), (X(5.6), 7)], c).poli([(X(2.6), 4.4), (X(3.8), 1.6), (X(6.2), 3), (X(5.2), 6)], i)
            elif tipo == 'elefante':
                self.elipse(X(5.8), 8, 2.3, 3.7, c).elipse(X(5.9), 8.2, 1.4, 2.6, i)
        return self._fuera(lambda: self.dos(una))

    def cuernos(self, tipo, color='e8dcc0'):
        c = self.c(color)
        def uno(s):
            X = lambda v: 8 + s * v
            {'toro': lambda: self.trazo([(X(3.6), 5), (X(6.8), 4.6), (X(6.6), 1.4)], 2, .9, c), 'bufalo': lambda: self.trazo([(X(1.4), 2.8), (X(5), 4.4), (X(7.4), 3.6), (X(6.6), .8)], 2.6, .9, c),
             'alce': lambda: (self.poli([(X(2.6), 3.4), (X(4), 2.4), (X(4.4), .4), (X(5.2), 1.6), (X(6.2), .2), (X(6.4), 1.8), (X(7.8), 1.2), (X(7.2), 4), (X(4.6), 4.6)], c)),
             'ciervo': lambda: (self.trazo([(X(1.8), 3), (X(3.4), 2.2), (X(4.6), .2)], 1, .8, c), self.trazo([(X(3.4), 2.2), (X(6), 2.2)], .9, .8, c), self.trazo([(X(2.4), 2.8), (X(2), .4)], .9, .8, c)),
             'reno': lambda: (self.trazo([(X(2), 3), (X(5.4), 3), (X(6.8), .2)], 1.1, .8, c), self.trazo([(X(5), 3), (X(4.4), .4)], .9, .8, c), self.trazo([(X(5.8), 2.4), (X(7.8), 2)], .9, .8, c)),
             'recto': lambda: self.trazo([(X(1.6), 3.4), (X(2.4), 1.6), (X(1.9), 0)], 1.3, .8, c), 'cabra': lambda: (self.trazo([(X(1.6), 3), (X(3.2), .6), (X(6.4), 1.4), (X(7), 4.4)], 1.9, .9, c)),
             'botones': lambda: (self.trazo([(X(1.8), 3.6), (X(2.2), 1.2)], .9, .9, c), self.elipse(X(2.2), .9, .8, .7, self.c('3a2a1c')))}[tipo]()
        self._fuera(lambda: self.dos(uno)); return self.toca(lambda x, y, z: z == c and tipo in ('toro', 'bufalo', 'cabra', 'recto') and (x + y) % 3 == 0, -1, True)

    # --- cara
    def ojos(self, tipo='bueno', color='3a2418', dx=2.9, y=7.6):
        for s in (-1, 1):
            x0 = int(round((8 + s * dx) * E - 1.5)); y0 = int(round(y * E - 1.5)); W, O, C = 'ffffff', '14101a', color
            f = {'bueno': ["WO.", "OOO", "OCO"], 'chico': ["WO", "OO"], 'fiera': ["OOO", "WOC", "COC"], 'reptil': ["COC", "WOC", "COC"], 'buho': [".CCC.", "CWOCC", "COOOC", "CCOCC", ".CCC."], 'cansado': ["LLL", "WOO", ".OO"], 'ciego': [], 'raya': ["CCC", "WOO", "CCC"]}[tipo]
            if tipo == 'bueno':
                f = ["WOO", "OOO", "COO"]
            if tipo == 'buho':
                x0 -= 1; y0 -= 1
            for j, l in enumerate(f):
                for i, ch in enumerate(l if s < 0 or ch_fijo(tipo) else l[::-1] if tipo in ('fiera',) else l):
                    if ch != '.':
                        self._fija(x0 + i, y0 + j, {'W': W, 'O': O, 'C': C, 'L': _osc(self.base)}[ch])
        return self

    def zona(self, color, *formas):
        """Parches de color dentro del huevo: ('e', cx, cy, rx, ry), ('2', ...) a los dos lados, ('p', puntos)."""
        c = self.c(color); m = np.zeros((N, N), bool)
        for f in formas:
            if f[0] == 'p':
                k = D(color).poli(f[1], 0).z == 0
            else:
                k = np.zeros((N, N), bool)
                for s in ((-1, 1) if f[0] == '2' else (1,)):
                    cx = 8 + s * f[1] if f[0] == '2' else f[1]; k |= ((MX - cx) / f[3]) ** 2 + ((MY - f[2]) / f[4]) ** 2 <= 1
            m |= k
        m &= HUEVO & (self.z != -1)
        for y, x in zip(*np.nonzero(m)):
            self.pin[(x, y)] = c
        return self

    def dibujo(self, tipo, color, s=1):
        f = dict(rayas=lambda x, y, z: (y + abs(x - 15.5) * .4 + H(x // 3, y // 9, s)) % 4.6 < 1.5 and abs(x - 15.5) > 3 + 2 * H(0, y // 4, s), rosetas=lambda x, y, z: rosetas(x + s, y),
                 motas=lambda x, y, z: (x + s + (y // 4 % 2) * 2) % 5 < 2 and y % 4 < 2 and H((x + s) // 5, y // 4, s) > .25, pecas=lambda x, y, z: H(x // 2, y // 2, s) > .8, manchas=lambda x, y, z: H(x // 4, y // 4, s) + .4 * H(x // 2, y // 2, s) > .86,
                 jirafa=lambda x, y, z: not (((x + (y // 6 % 2) * 3) % 6 == 0) or y % 6 == 0), verticales=lambda x, y, z: (x + s) % 6 < 2, anillos=lambda x, y, z: (y + s) % 6 < 2, escamas=lambda x, y, z: (x + (y // 3 % 2) * 2) % 4 == 0 or y % 3 == 0 and (x + (y // 3 % 2) * 2) % 4 == 1,
                 puas=lambda x, y, z: (x + (y // 4) * 3) % 4 == 0 and y % 4 < 3, pelo=lambda x, y, z: H(x, y // 3, s) > .78, arriba=lambda x, y, z: y < 13 + 2 * H(x // 2, 1, s), rombos=lambda x, y, z: (abs(x - 15.5) + (y % 8 - 3.5).__abs__()) < 3.2, plumas=lambda x, y, z: (x + (y // 3 % 2) * 2) % 4 < 2 and y % 3 == 2)[tipo]
        c = self.c(color)
        for y in range(N):
            for x in range(N):
                if self.z[y, x] == 0 and f(x, y, 0):
                    self.pin[(x, y)] = c
        return self

    def textura(self, tipo, s=1):
        f = dict(pelo=lambda x, y, z: z == 0 and H(x, y // 3, s) > .8, arrugas=lambda x, y, z: z == 0 and y % 4 == 0 and H(x // 4, y, s) > .3, escamas=lambda x, y, z: z == 0 and (x + (y // 2 % 2) * 2) % 4 == 0, plumas=lambda x, y, z: z == 0 and (x + (y // 3 % 2) * 2) % 4 < 2 and y % 3 == 2)[tipo]
        return self.toca(f, -1, True)

    def morro(self, color, nariz='1c1418', ancho=2.6, alto=1.9, y=11, boca=True, nw=1.1):
        c = self.c(color); self.elipse(8, y, ancho, alto, c); n = self.c(nariz); self.elipse(8, y - alto * .55, nw, .75, n)
        if boca:
            o = _osc(color, .45); yy = int(y * E); self._fija(15, yy + 1, o); self._fija(16, yy + 1, o)
            for i in (13, 14, 17, 18):
                self._fija(i, yy + 2, o)
        return self

    def pico(self, tipo, color, color2=None):
        c = self.c(color); c2 = self.c(color2) if color2 else c
        if tipo == 'gancho':
            self.poli([(6.6, 8.6), (9.4, 8.6), (9.2, 11), (8, 13), (6.8, 11)], c).poli([(6.8, 11.2), (9.2, 11.2), (8, 13.2)], c2)
        elif tipo == 'corto':
            self.poli([(6.4, 9.2), (9.6, 9.2), (8, 11.8)], c)
        elif tipo == 'pato':
            self.poli([(5.8, 9.4), (10.2, 9.4), (11.4, 12), (4.6, 12)], c).elipse(8, 11.8, 3.6, 1.2, c); self.punto(7, 10, '2a1a14')
        elif tipo == 'largo':
            self.trazo([(8, 8.8), (8, 15.2)], 2.2, 1.1, c)
        elif tipo == 'curvo':
            self.trazo([(8, 8.8), (8.4, 12), (10.6, 14.6)], 2, .9, c)
        elif tipo == 'tucan':
            self.trazo([(7, 9.6), (11, 9.8), (14.2, 12.6)], 4.4, 2, c).trazo([(13.6, 12), (14.6, 13.6)], 1.8, 1.4, c2)
        elif tipo == 'pelicano':
            self.poli([(5.6, 8.8), (10.4, 8.8), (9.4, 14.6), (8, 15.4), (6.6, 14.6)], c2).trazo([(8, 8.8), (8, 14.8)], 1.8, 1.2, c)
        elif tipo == 'frailecillo':
            self.poli([(5.6, 9), (10.4, 9), (8, 13.4)], c).poli([(5.6, 9), (10.4, 9), (9.8, 10.2), (6.2, 10.2)], c2)
        return self

    def colmillos(self, color='f4ead2', dx=1.9, y=11.6, largo=2.4, w=1.1, fuera=.3):
        c = self.c(color); return self.dos(lambda s: self.trazo([(8 + s * dx, y), (8 + s * (dx + fuera), y + largo)], w, .8, c))


def ch_fijo(t):
    return t in ('bueno', 'chico', 'buho', 'reptil', 'raya', 'cansado')


def _osc(c, k=.62):
    return ''.join('%02x' % int(int(c[i:i + 2], 16) * k) for i in (0, 2, 4))


def V(d, c):        # vientre y cara claros
    return d.zona(c, ('e', 8, 13.4, 3.6, 3.4))


Hv = Huevo
FELINO = lambda b, cl, ojo='d8b040', nar='c87a72', or_=None: Hv(b).orejas('redonda', or_ or b, '3a2420').zona(cl, ('e', 8, 13.6, 3.8, 3.2), ('2', 2.9, 6.2, 1, .8)).ojos('fiera', ojo).morro(cl, nar, 2.4, 1.6, 11)
MURC = lambda b, cl, n: Hv(b).orejas('enorme', b, cl).textura('pelo').zona(cl, ('e', 8, 13.6, 3, 2.6)).ojos('chico', dx=2.3).morro(cl, n, 1.6, 1.3, 10.4, nw=1)
UNGU = lambda b, m, n='1c1418': Hv(b).textura('pelo').orejas('lado', b, 'd8a898').ojos('bueno', dx=3.2, y=7.2).morro(m, n, 2.8, 2.3, 12, nw=1.7)
CETA = lambda b, v: Hv(b).zona(v, ('e', 8, 14.6, 5, 4)).ojos('chico', dx=3.7, y=9)
REPT = lambda b, v, ojo='e0b83c': Hv(b).textura('escamas').zona(v, ('e', 8, 14.2, 3.8, 2.8)).ojos('reptil', ojo, 3.2, 6.6)
RANA = lambda b, v, ojo: Hv(b)._fuera(lambda: None).zona(v, ('e', 8, 13.8, 4.4, 3.2)).ojos('raya', ojo, 3.3, 5.6)


def boca_ancha(d, color, y=11, w=4):
    o = _osc(color, .5); yy = int(y * E)
    for i in range(int((8 - w) * E), int((8 + w) * E)):
        k = abs(i - 15.5) / (w * E); j = yy - int(k * k * 3)
        if d.z[j, i] >= 0:
            d._fija(i, j, o)
    return d


def dientes(d, y=11, w=3.4):
    for i in range(int((8 - w) * E), int((8 + w) * E)):
        if i % 3 == 0:
            j = int(y * E) + 1 - int((abs(i - 15.5) / (w * E)) ** 2 * 3); d._fija(i, j, 'f8f4e6')
    return d


def espinas(d, color, punta):       # puas por fuera, alrededor de la parte de arriba
    c, p = d.c(color), d.c(punta)
    def f():
        for k in range(11):
            a = math.radians(200 + k * 14); x, y = 8 + 5 * math.cos(a), 8.6 + 6.2 * math.sin(a); d.trazo([(x, y), (x + 2.2 * math.cos(a), y + 2.2 * math.sin(a))], 1.2, .8, c if k % 2 else p)
    return d._fuera(f)


def cresta(d, color, pts, w0=1.6, w1=.9):
    c = d.c(color); return d._fuera(lambda: [d.trazo(p, w0, w1, c) for p in pts])


def A(d, *f):
    for g in f:
        d = g(d) or d
    return d


HUEVOS = {
    # --- felinos
    'tigre': lambda: FELINO('e8821f', 'f8ecd4').dibujo('rayas', '1c1410'), 'leon': lambda: (lambda d: d.orejas('redonda', 'd8a45c', '7a4a28').zona('d8a45c', ('e', 8, 9.4, 4, 4.6)).zona('f0dcb4', ('e', 8, 13, 2.4, 2)).textura('pelo').ojos('fiera', 'e0a030', 2.6, 7.8).morro('f4e4c4', '4a2a20', 2.2, 1.5, 10.8))(Hv('8a5222')),
    'leopardo_nieves': lambda: FELINO('dcd9d0', 'f8f6f0', '8ab8a8').dibujo('rosetas', '4a4a50'), 'jaguar': lambda: FELINO('e0a032', 'f6ead0').dibujo('rosetas', '1c120a'), 'leopardo': lambda: FELINO('dcb458', 'f6eed8', '9ab050').dibujo('rosetas', '3a2614', 2),
    'guepardo': lambda: FELINO('e2b45c', 'f8f0de').dibujo('motas', '1a120e').zona('1a120e', ('2', 1.9, 9.8, .32, 1.4)), 'lince': lambda: FELINO('b88a52', 'f2ebdc', 'c8c050', or_='b88a52').orejas('pincel', 'b88a52', 'f0dcc0').dibujo('pecas', '4a3420'),
    'puma': lambda: FELINO('b88a5a', 'f0e6d8', 'a8b860'), 'caracal': lambda: FELINO('b87a4a', 'f0dcc4', '8ab070').orejas('pincel', '2a1c18', 'e0b890'), 'serval': lambda: FELINO('dcaa4c', 'f8f0dc').orejas('larga', 'dcaa4c', '2a1c14').dibujo('motas', '2a1c14', 2),
    # --- canidos y parecidos
    'lobo_artico': lambda: Hv('f0f0ec').orejas('gato', 'f0f0ec', 'c8b8b4').textura('pelo').ojos('fiera', 'e0b040').morro('ffffff', '1c1418'), 'lobo_iberico': lambda: Hv('8a7a64').orejas('gato', '6a5a48', 'c8a890').textura('pelo').zona('e8dcc8', ('e', 8, 13.4, 3.8, 3)).ojos('fiera', 'd8a030').morro('ece2d0'),
    'lobo_crin': lambda: Hv('c0642c').orejas('larga', 'c0642c', 'f0dcc8').zona('2a1e18', ('e', 8, 3, 1.6, 2.6)).zona('f4e8d8', ('e', 8, 14, 3, 2.4)).ojos().morro('3a2a22', '141014'), 'perro_salvaje': lambda: Hv('b8742c').orejas('grande', '2a201c', '6a4a38').dibujo('manchas', '1c1612').zona('f0e4cc', ('e', 6, 13.4, 1.6, 1.8)).ojos().morro('241a16', '100c0e'),
    'hiena': lambda: Hv('b8a07a').orejas('redonda', '8a7454', 'd8b8a0').dibujo('motas', '4a3a2a').ojos().morro('4a3a30', '181214'), 'fenec': lambda: Hv('eccf9e').orejas('enorme', 'eccf9e', 'f8d8cc').zona('fbf4e6', ('e', 8, 13, 3.6, 3)).ojos().morro('fbf4e6', '1c1418', 1.8, 1.3, 10.8),
    # --- osos y mustelidos
    'oso_pardo': lambda: Hv('6a4428').orejas('redonda', '6a4428', '3a2414').textura('pelo').ojos('chico').morro('a87c50'), 'oso_polar': lambda: Hv('f4f1e6').orejas('redonda', 'f4f1e6', 'd0c4b0').textura('pelo').ojos('chico').morro('ffffff', '141214'), 'oso_negro': lambda: Hv('2e2624').orejas('redonda', '2e2624', '4a3c34').textura('pelo').ojos('chico').morro('b08858'),
    'panda_rojo': lambda: Hv('c85c22').orejas('gato', 'f4ece0', '5a2a18').zona('f8f0e6', ('2', 3.1, 5.6, 1.2, .9), ('2', 3.6, 9.6, 1.5, 1.6)).zona('2a1814', ('e', 8, 15, 4, 1.8)).ojos().morro('f8f0e6', '1c1014', 2.1, 1.5, 11), 'mapache': lambda: Hv('8c8884').orejas('gato', '8c8884', 'e0dcd4').zona('f0ece4', ('2', 2.9, 6, 1.8, .8), ('e', 8, 13.4, 3.4, 2.6)).zona('1e1a1c', ('2', 3.1, 7.8, 2, 1.3)).ojos().morro('f4f0ea', '141014', 1.9, 1.5, 11),
    'tejon': lambda: Hv('f0f0ee').orejas('redonda', '2a2a2a', 'f0f0ee').zona('242426', ('2', 2.9, 7, 1.2, 5)).zona('5a5a5c', ('e', 8, 15, 4.4, 1.8)).ojos('chico').morro('f8f8f6', '141014', 1.9, 1.5, 11.4), 'tejon_miel': lambda: Hv('1c1a1c').zona('dcd8d0', ('e', 8, 3, 6, 3.6)).textura('pelo').ojos('chico').morro('2c2828', '0c0a0c'),
    'mofeta': lambda: Hv('202024').orejas('redonda', '202024').zona('f4f4f2', ('p', [(7.2, 5.6), (8.8, 5.6), (10.6, 1), (5.4, 1)]), ('2', 4.6, 12, 1.2, 3)).ojos().morro('2c2c30', 'd89a94', 1.7, 1.3, 11), 'huron': lambda: Hv('4c3c2e').orejas('redonda', '4c3c2e', 'ecdcc0').zona('ecdfc4', ('e', 8, 8.4, 4.4, 4)).zona('3a2c22', ('2', 2.9, 7.6, 1.6, 1.1)).ojos('chico').morro('f4ead8', 'c8827a', 1.6, 1.3, 10.6),
    'nutria': lambda: Hv('6e4e32').orejas('redonda', '6e4e32', '4a3420').textura('pelo').zona('c9a27c', ('e', 8, 13.6, 3.8, 3)).ojos().morro('d8b890', '2a1c18', 2.5, 1.6, 11), 'demonio_tasmania': lambda: dientes(Hv('1e1a1c').orejas('redonda', '1e1a1c', 'd88a88').zona('f4f0e8', ('e', 8, 14.8, 2.8, .9)).ojos('chico').morro('3a3032', 'c87a7a'), 11.6, 1.8),
    'numbat': lambda: Hv('a4623a').orejas('gato', 'a4623a', 'e8c8a8').dibujo('anillos', 'f0e4cc').zona('2a1a14', ('2', 3, 7.8, 2, .6)).ojos('chico').morro('c89a72', '1c1214', 1.5, 1.6, 11.4), 'coati': lambda: Hv('7e5432').orejas('redonda', '7e5432', 'e8d4b4').zona('e8d4b4', ('2', 2.9, 6.2, 1.2, .7)).ojos().morro('d8c098', '1c1418', 1.6, 2.2, 11.8), 'suricata': lambda: Hv('c4a87c').orejas('lado', '3a2a20').zona('ecdcbc', ('e', 8, 13.6, 3.4, 3)).zona('3a2a20', ('2', 2.9, 7.6, 1.7, 1.4)).ojos().morro('ecdcbc', '1c1418', 1.5, 1.4, 10.8),
    # --- roedores y pequenos
    'erizo': lambda: espinas(Hv('d8b48a').textura('pelo').orejas('redonda', 'c0946a', 'd89a88'), '6a4e38', 'f2e4c8').dibujo('arriba', '5a4030').ojos().morro('ecd0a8', '2a1c18', 1.8, 1.5, 11), 'equidna': lambda: espinas(Hv('4a3a2a').textura('pelo'), '2a2018', 'ecdca4').dibujo('puas', 'ecdca4').ojos('chico', y=9).pico('largo', '3a2e26'),
    'puercoespin': lambda: espinas(Hv('2a2422').textura('pelo'), 'f0ece4', '1e1a18').ojos('chico').morro('4a3e38', '141012'), 'ardilla': lambda: Hv('b8501e').orejas('larga', 'b8501e', '6a2a10').zona('f4e8d0', ('e', 8, 13.4, 3.4, 3.2)).ojos().morro('f4e8d0', '2a1814', 1.5, 1.2, 10.8), 'castor': lambda: Hv('70492f').orejas('redonda', '4a3020').textura('pelo').ojos('chico').morro('a87850', '1c1214', 2.4, 1.6, 10.8, False).colmillos('f08a26', .55, 12, 1.6, 1.2, 0),
    'marmota': lambda: Hv('8a6e50').orejas('redonda', '6a523a').textura('pelo').zona('d8ccb8', ('e', 8, 13.6, 3.4, 2.8)).ojos('chico').morro('d8ccb8', '1c1418', 2, 1.4, 10.8, False).colmillos('f8f0dc', .5, 12, 1, 1, 0), 'capibara': lambda: Hv('9a6a40').orejas('redonda', '7a5030').textura('pelo').ojos('cansado', y=6.8).morro('7e5534', '3a2820', 3, 2.6, 11.6, nw=1.8), 'liebre_artica': lambda: Hv('f6f4f0').orejas('larga', 'f6f4f0', 'f0c8c4').textura('pelo').ojos().morro('ffffff', 'd88a88', 1.6, 1.3, 10.8),
    'rata_monte': lambda: Hv('8e7a68').orejas('grande', '8e7a68', 'e0a8a0').zona('e8e0d4', ('e', 8, 13.6, 3.4, 2.8)).ojos().morro('e8e0d4', 'd88a88', 1.5, 1.4, 11), 'musarana_cueva': lambda: Hv('62626c').orejas('redonda', '62626c', 'd8a0a0').textura('pelo').ojos('chico').morro('8a8a94', 'e89aa0', 1.4, 2.2, 12), 'rata_topo_desnuda': lambda: Hv('e4aca4').textura('arrugas').ojos('chico', dx=3.4, y=6.8).morro('f0c4bc', 'c07a78', 2, 1.6, 10.6, False).colmillos('f4e8b0', .6, 11.6, 2.4, 1.2, 0),
    'topo_nariz_estrellada': lambda: A(Hv('3e322e').textura('pelo').ojos('chico', dx=3.4, y=6.6), lambda d: [d.trazo([(8, 10.6), (8 + 3 * math.cos(math.radians(k * 36)), 10.6 + 3 * math.sin(math.radians(k * 36)))], 1, .9, d.c('f0a0a8')) for k in range(10)] and None, lambda d: d.elipse(8, 10.6, 1.2, 1.2, d.c('c86a74'))), 'wombat': lambda: Hv('7e6c5a').orejas('redonda', '7e6c5a', 'b89a88').textura('pelo').ojos('chico').morro('94826e', '2a2020', 2.8, 1.9, 11, nw=1.7),
    'koala': lambda: Hv('9a9ea4').orejas('grande', '9a9ea4', 'f0e8e4').textura('pelo').zona('f0eeea', ('e', 8, 14.4, 3.2, 2.2)).ojos('chico', dx=3).morro('9a9ea4', '1e1a20', 1.9, 2.2, 9.8, False, 1.5), 'perezoso': lambda: Hv('8b7d68').textura('pelo').zona('ecdfc6', ('e', 8, 8.8, 4, 3.6)).zona('4a3a2c', ('2', 2.9, 8, 1.9, 1)).ojos('chico', y=7.9).morro('f0e6d2', '1c1418', 1.7, 1.4, 10.8), 'pangolin': lambda: Hv('8c6c42').dibujo('escamas', '5a4428').zona('dcc0a8', ('e', 8, 11, 3, 3.6)).ojos('chico', dx=2.2, y=9).morro('e4ccb4', '3a2820', 1.2, 1.5, 12.4),
    # --- monos
    'gorila': lambda: Hv('26242a').textura('pelo').zona('4a4448', ('e', 8, 9.4, 4, 3.8)).ojos('chico', '6a3a1c', 2, 7.6).morro('5a5256', '16121a', 2.9, 1.7, 11, nw=1.5), 'chimpance': lambda: Hv('26201e').orejas('elefante', 'c8a08a').textura('pelo').zona('d0a890', ('e', 8, 9.6, 3.9, 3.8)).ojos('chico', dx=2, y=7.8).morro('e0bca4', '6a463a', 2.6, 1.8, 11.2, nw=1), 'orangutan': lambda: Hv('b8561e').textura('pelo').zona('5a4640', ('e', 8, 8.8, 4.6, 3.8)).zona('7a625a', ('e', 8, 8.6, 2.8, 2.8)).ojos('chico', dx=1.7, y=7.6).morro('9a8074', '3a2a26', 2.4, 1.7, 11, nw=1),
    'gibon': lambda: Hv('282422').textura('pelo').zona('f4f0e6', ('e', 8, 8.4, 4.2, 3.6)).zona('2c2624', ('e', 8, 8.8, 3.1, 2.8)).ojos('chico', dx=1.8, y=7.8).morro('4a403c', '14100e', 1.8, 1.2, 10.8, nw=.8), 'lemur': lambda: Hv('8e8a86').orejas('gato', 'f0eee8', '3a3436').zona('f6f4ee', ('e', 8, 9, 4.4, 4)).zona('1c1a1c', ('2', 2.6, 7.6, 1.7, 1.6)).ojos('buho', 'f0941e', 2.7, 7.6).morro('2a2628', '0c0a0c', 1.5, 1.4, 11), 'mandril': lambda: Hv('5e5034').textura('pelo').zona('e8c050', ('e', 8, 14.6, 3, 1.8)).ojos('chico', dx=2.4, y=6.4).zona('4a7ad0', ('2', 2, 10, 1.3, 2.2)).zona('d8202a', ('e', 8, 9.8, .9, 3), ('e', 8, 12, 1.6, .9)),
    # --- grandes herbivoros
    'elefante': lambda: A(Hv('908b86').orejas('elefante', '908b86', 'c8a09a').textura('arrugas').ojos('chico', dx=2.8, y=7), lambda d: d.colmillos('f4ead2', 2.6, 10.6, 3, 1.3, .4), lambda d: d.trazo([(8, 8), (8, 13), (9.4, 15)], 2.6, 1.6, d.c('9e9892')).toca(lambda x, y, z: z == len(d.col) - 1 and y % 3 == 0, -1, True)), 'rinoceronte': lambda: A(Hv('85807a').orejas('larga', '85807a', 'b8a098').textura('arrugas').ojos('chico', dx=3.4, y=7.6), lambda d: d.elipse(8, 11.6, 3.2, 2.6, d.c('9a958e')).poli([(6.8, 11), (9.2, 11), (8, 4.6)], d.c('e4d8bc')).elipse(6.6, 12.6, .5, .5, d.c('2a2624')).elipse(9.4, 12.6, .5, .5, d.c('2a2624'))),
    'hipopotamo': lambda: A(Hv('86727a').orejas('redonda', '86727a', 'd99a9c').ojos('chico', dx=3, y=6.4), lambda d: d.elipse(8, 11.8, 4.2, 2.9, d.c('a88a90')).elipse(6.2, 10.4, .7, .6, d.c('3a2a30')).elipse(9.8, 10.4, .7, .6, d.c('3a2a30')), lambda d: d.colmillos('f4ecd8', 2.2, 13, 1.2, 1, 0)), 'jirafa': lambda: Hv('eec878').orejas('lado', 'eec878', 'f0d8b8').cuernos('botones', 'e2b65c').dibujo('jirafa', 'a4602c').ojos(dx=3.2, y=7).morro('f4dca8', '6a4028', 2.6, 2.1, 12, nw=1.3),
    'cebra': lambda: UNGU('f4f2ec', '2a2628', '0c0a0c').dibujo('rayas', '1d1a1c').zona('1d1a1c', ('e', 8, 3, .8, 2)), 'okapi': lambda: UNGU('5a2e1e', 'd8c4b4', '2a1c1a').zona('f0e8dc', ('2', 4, 9.4, 1.6, 2.2)).cuernos('botones', '5a2e1e'), 'alce': lambda: UNGU('5a4030', '8a6a50').cuernos('alce', 'd8c092'), 'ciervo': lambda: UNGU('9a5630', 'e0cca8').cuernos('ciervo', 'b89468'), 'reno': lambda: UNGU('7e6852', 'e8e2d4', '5a3a34').zona('f0ece2', ('e', 8, 15, 4, 1.8)).cuernos('reno', 'd0bc92'),
    'gacela': lambda: UNGU('cc9254', 'f4e8d4').zona('faf4e8', ('2', 2.8, 8.6, .8, 2.4)).cuernos('recto', '3a2e2a'), 'nu': lambda: UNGU('727278', '2a2628', '0c0a0c').dibujo('verticales', '4a4a52', 2).cuernos('toro', '3a3432'), 'bufalo': lambda: UNGU('322c2a', '4a403c', '0c0a0c').cuernos('bufalo', '9a8c7c'), 'bisonte': lambda: Hv('4e3222').textura('pelo').zona('7a4e30', ('e', 8, 3, 4.6, 3)).cuernos('toro', '3a3230').ojos('chico', dx=3.2).morro('2a1a14', '0c080a', 2.6, 2, 11.6, nw=1.5),
    'yak': lambda: Hv('322824').textura('pelo').cuernos('toro', 'e8e0cc').zona('4a3c34', ('e', 8, 3.4, 3, 2.6)).ojos('chico', dx=3.2).morro('e0d8cc', '3a2c2a', 2.4, 1.8, 12, nw=1.4), 'cabra_montes': lambda: UNGU('8e785c', '4a3a2e').cuernos('cabra', 'a8946c').zona('2e2420', ('e', 8, 15.2, 1.4, 1.8)), 'tapir': lambda: Hv('242226').zona('ece8e2', ('e', 8, 15, 6, 3.4)).orejas('redonda', '242226', 'f0ece6').ojos('chico').morro('34303a', '141016', 1.7, 2.6, 11.8, False), 'jabali': lambda: Hv('4e4034').orejas('gato', '4e4034', '7a5a50').textura('pelo').ojos('chico').morro('8a6a5c', '3a2420', 2.4, 1.6, 11.6, False, 1.6).colmillos('f4ead2', 2.4, 12.4, -2.4, 1.1, .5),
    'cerdo_hormiguero': lambda: Hv('b8a694').orejas('larga', 'b8a694', 'e0b8b0').textura('arrugas').ojos('chico').morro('ccb8a8', '7a5a58', 1.7, 2.6, 12, nw=1.2), 'oso_hormiguero': lambda: Hv('8a8070').orejas('redonda', '6a6254').textura('pelo').zona('1c1814', ('p', [(2, 9), (14, 13.4), (14, 16), (2, 12)])).ojos('chico', dx=2.4, y=6.8).pico('largo', '5a5248', '1c1814'),
    # --- mar
    'foca': lambda: Hv('8a8e96').dibujo('pecas', '5a5e68').ojos('bueno', dx=3).morro('d4d8dc', '1c1a20', 2.5, 1.6, 10.8), 'leon_marino': lambda: Hv('70503a').orejas('redonda', '5a3e2a').ojos('bueno', dx=3).morro('9a7656', '1c1418', 2.4, 1.7, 10.8), 'morsa': lambda: Hv('b88a6c').textura('arrugas').ojos('chico', dx=2.8, y=6.8).morro('d8b094', '3a2622', 3.1, 1.8, 10.2, False, 1).colmillos('f8f0da', 1.5, 11.4, 4, 1.4, .3), 'manati': lambda: Hv('96948e').textura('arrugas').ojos('chico', dx=3.3, y=7).morro('b4b0a4', '5a5650', 3, 2.2, 11.4, nw=1.4),
    'orca': lambda: CETA('16161c', 'f6f6f4').zona('f6f6f4', ('2', 3.4, 6.6, 1.5, 1)), 'ballena': lambda: CETA('36424e', 'dfe0dc').toca(lambda x, y, z: y > 21 and x % 3 == 0, -1, True), 'narval': lambda: cresta(CETA('7a8088', 'e4e6e4').dibujo('pecas', '4a4e56'), 'f2ead6', [[(8, 4), (8.6, 0)]], 1.8, .9), 'tiburon': lambda: dientes(boca_ancha(CETA('74828e', 'f0f2f0'), '3a2a2e', 12, 3.6), 12, 3.4), 'manta_raya': lambda: boca_ancha(CETA('28303e', 'eef0f0'), '5a5e68', 11, 3).zona('eef0f0', ('2', 3.6, 6, 1.1, .7)),
    'calamar_gigante': lambda: A(Hv('ac3a30').dibujo('pecas', '6e1c1a').ojos('buho', 'f0d060', 3, 7.4), lambda d: [d.trazo([(8 + k * 1.7, 11), (8 + k * 2.1, 15.4)], 1.4, 1, d.c('e08a74' if k % 2 else 'c85a48')) for k in (-2, -1, 0, 1, 2)] and None), 'pulpo': lambda: A(Hv('d0603e').dibujo('pecas', 'e88a60').ojos('raya', 'f0c850', 2.6, 7), lambda d: [d.trazo([(8 + s * a, 11), (8 + s * (a + 1.4), 13.6), (8 + s * (a + .2), 15.2)], 1.6, .9, d.c('b84a30' if a > 2 else 'd87050')) for a in (3, .9) for s in (-1, 1)] and None),
    'medusa': lambda: A(Hv('b8c4f4'), lambda d: d.zona('d8e0ff', ('e', 6.4, 5, 2, 1.6)).zona('f0a8d4', ('2', 1.6, 6.4, 1.1, .9), ('2', 1.6, 8.4, 1.1, .9)), lambda d: d.borra(HUEVO & (MY > 11)), lambda d: [d.trazo([(4 + k * 1.6, 10.8), (4 + k * 1.6 + (k % 2) * .6, 15.6 - k % 3)], 1.1, .8, d.c('ee9ccc' if k % 2 else '9aa8ec')) for k in range(6)] and None), 'cangrejo': lambda: A(Hv('d2502c').zona('f0a884', ('e', 8, 14.4, 3.6, 1.8)), lambda d: d.dos(lambda s: d.trazo([(8 + s * 2, 4), (8 + s * 2.2, 1.4)], 1, 1, d.c('b83e20')).elipse(8 + s * 2.2, 1.6, 1.1, 1.2, d.c('1c1418')).trazo([(8 + s * 5, 10), (8 + s * 7, 8)], 1.8, 2.8, d.c('e8683e'))), lambda d: boca_ancha(d, '8a2a16', 10, 1.8)),
    # --- aves
    'aguila': lambda: Hv('5e4228').textura('plumas').zona('f4f0e6', ('e', 8, 5, 6, 4.6)).ojos('fiera', 'f0c040').pico('gancho', 'f0b830', '8a6a20'), 'buho': lambda: Hv('8e6238').orejas('gato', '6a4626').dibujo('plumas', '5a3a20').zona('e0bc84', ('2', 2.6, 7.6, 2.8, 3)).ojos('buho', 'f0941e', 2.6, 7.4).pico('corto', '3a2e28'), 'condor': lambda: Hv('1e1c22').textura('plumas').zona('d88a80', ('e', 8, 5.6, 4.4, 4)).zona('f4f2ee', ('e', 8, 11, 5.4, 1.2)).ojos('chico', dx=2.4, y=6).pico('gancho', 'f0e4cc', 'c8b48a'), 'flamenco': lambda: Hv('f48aa4').textura('plumas').ojos('chico', dx=2.6, y=7).pico('curvo', 'f8dcd4').zona('241c22', ('e', 10.6, 14.4, 1.4, 1.4)),
    'tucan': lambda: Hv('1c1c22').zona('f8f4e8', ('e', 6.4, 11.6, 3.6, 3.6)).ojos('buho', '4a90d8', 2.6, 6.6).pico('tucan', 'f08a1e', '1c1418'), 'pavo_real': lambda: cresta(Hv('1e56b8').textura('plumas').zona('f4f4f4', ('2', 2.7, 6.2, 1.4, .5), ('2', 2.7, 9, 1.4, .5)).zona('2a9a5a', ('e', 8, 15, 5, 2.4)), '2ab8a0', [[(8, 3), (8 + k * 1.6, .6)] for k in (-2, -1, 0, 1, 2)], .8, 1.1).ojos('chico').pico('corto', 'c8bca8'), 'pinguino': lambda: Hv('20242e').zona('f8f8f4', ('e', 8, 13.4, 4.2, 4)).zona('f4c040', ('2', 4.2, 8.6, 1.1, 1.8)).ojos('chico', dx=2.4, y=6.6).pico('corto', 'f0882a'),
    'pinguino_macaroni': lambda: cresta(Hv('1c1e26').zona('f8f8f4', ('e', 8, 13.4, 4.2, 4)), 'f6c028', [[(8 - 2, 3.4), (8 - 5, 2), (8 - 7.4, 3.6)], [(10, 3.4), (13, 2), (15.4, 3.6)]], 1.5, .9).zona('f6c028', ('2', 2.8, 4.8, 2.4, .7)).ojos('chico', 'c83a2a', 2.6, 7).pico('corto', 'd8602a'), 'avestruz': lambda: Hv('1e1c1e').textura('plumas').zona('f4f2ec', ('2', 4.6, 13, 1.8, 2.4)).zona('e4b0a0', ('e', 8, 6, 4.6, 4.6)).ojos('bueno', dx=2.7, y=6.4).pico('pato', 'd8987c'), 'casuario': lambda: cresta(Hv('1a181c').textura('plumas').zona('2a78d8', ('e', 8, 7.6, 4.6, 4)).zona('d83a2a', ('2', 1, 14.4, .8, 1.8)), '9a7a52', [[(8, 4), (8, .8)]], 3.4, 2).ojos('chico', 'd8902a', 2.6, 7).pico('corto', '2a2628'),
    'pelicano': lambda: Hv('f8f2ec').textura('plumas').ojos('chico', dx=2.8, y=6.8).pico('pelicano', 'e8d090', 'f0a040'), 'ciguena': lambda: Hv('faf8f4').textura('plumas').zona('1e1c20', ('2', 5, 13.4, 2.4, 2.6)).ojos('chico', dx=2.4, y=6.8).pico('largo', 'e0402c'), 'cisne': lambda: Hv('fdfdfb').textura('plumas').ojos('chico', dx=2.8, y=6.6).zona('1c1a1e', ('e', 8, 8.6, 1.6, .9)).pico('pato', 'f0882e'), 'frailecillo': lambda: Hv('1e1c22').zona('f8f8f4', ('2', 2.6, 7.4, 2.4, 2.6), ('e', 8, 14.4, 3.8, 2.6)).ojos('chico', 'd83a20', 2.7, 6.8).pico('frailecillo', 'ec4e24', '4a5a72'),
    'colibri': lambda: Hv('2a9a52').dibujo('plumas', '1a6a3a').zona('ec2440', ('e', 8, 12, 3, 2.2)).zona('f0ece4', ('e', 8, 15, 3, 1.4)).ojos('chico').pico('largo', '241e22'), 'martin_pescador': lambda: Hv('1e90c0').dibujo('pecas', '6ad0f0').zona('f0842e', ('e', 8, 14, 4.2, 3), ('2', 4, 8.2, 1.2, 1)).zona('f8f4ec', ('e', 8, 10.8, 2.4, 1.2)).ojos('chico', dx=2.4, y=7).pico('largo', '241e22'), 'salangana': lambda: Hv('52463e').textura('plumas').zona('a89c90', ('e', 8, 13.6, 3.6, 2.8)).ojos('bueno', dx=2.8, y=7.4).pico('corto', '1e1a1c'), 'guacharo': lambda: Hv('965e3a').textura('plumas').dibujo('pecas', 'f4ead6', 3).ojos('buho', '6a2a1c', 2.8, 7.2).pico('gancho', 'e0c8a0', '9a7a54'), 'kiwi': lambda: Hv('7e6042').textura('pelo').ojos('chico', dx=2.6, y=6.8).pico('largo', 'e8d8bc'),
    # --- reptiles y anfibios
    'cocodrilo': lambda: dientes(boca_ancha(REPT('667a3e', 'd8cc98'), '3a4a22', 11.4, 4.2), 11.4, 4), 'komodo': lambda: boca_ancha(REPT('6a6650', 'a8a07a'), '3a3628', 11.4, 3.8), 'iguana_marina': lambda: cresta(boca_ancha(REPT('36363c', '9a4434'), '141418', 11, 3.2), '8a8a90', [[(8 + k * 1.6, 3), (8 + k * 1.9, .8)] for k in (-1, 0, 1)], 1.3, .8), 'camaleon': lambda: cresta(boca_ancha(REPT('86c450', 'e6efd6').dibujo('anillos', '4a9a3a').zona('b8e08a', ('2', 3.2, 6.6, 2.2, 2)).ojos('chico', dx=3.2, y=6.6), '3a6a24', 11, 3.4), '5aa038', [[(6, 4), (8, .6), (10, 4)]], 2, 2),
    'serpiente': lambda: A(REPT('b89c68', 'ecdcb4').dibujo('rombos', '5a4026'), lambda d: boca_ancha(d, '5a4026', 11, 3).trazo([(8, 11.4), (8, 14)], .9, .8, d.c('d8303a'))), 'anaconda': lambda: boca_ancha(REPT('566a30', 'c8c078').dibujo('manchas', '1a200c'), '1a200c', 11, 3), 'cobra': lambda: A(Hv('6a5e3a').orejas('elefante', '6a5e3a', '4a4026').textura('escamas').zona('ecdca8', ('e', 8, 13, 3, 3.6)).ojos('reptil', 'e0903c', 2.4, 6.6), lambda d: boca_ancha(d, '3a3018', 9.8, 2.2).trazo([(8, 10.2), (8, 12.8)], .9, .8, d.c('d8303a'))), 'culebra_cuevas': lambda: A(REPT('4a3a2e', 'e8d8a8').zona('d8c890', ('e', 8, 4, .9, 4)), lambda d: boca_ancha(d, '1c140e', 11, 2.8).trazo([(8, 11.4), (8, 13.8)], .9, .8, d.c('d8303a'))),
    'geco_leopardo': lambda: boca_ancha(Hv('e4c44e').dibujo('pecas', '3a2a1a').zona('faf2dc', ('e', 8, 14, 3.8, 2.4)).ojos('reptil', 'c8c8b0', 3.1, 6.6), '8a6a24', 11, 3.4), 'geco_tokay': lambda: boca_ancha(Hv('6e90aa').dibujo('pecas', 'ee7a30').ojos('reptil', 'f0e04a', 3.1, 6.6), '2e4a60', 11, 3.4), 'geco_cueva': lambda: boca_ancha(Hv('d0be9c').dibujo('anillos', '9a784e').ojos('reptil', 'd8604a', 3.1, 6.6), '6a5030', 11, 3.4), 'chuckwalla': lambda: boca_ancha(REPT('3e342e', 'b87a50').zona('b87a50', ('e', 8, 14, 5, 3)), '1c1614', 11, 3.4), 'monstruo_gila': lambda: boca_ancha(Hv('1e1a18').dibujo('manchas', 'f08c50').ojos('chico', dx=3.1, y=6.6), '0c0a0a', 11, 3.4), 'varano_roca': lambda: boca_ancha(REPT('726c5e', 'd0c4a0').dibujo('pecas', 'd0c4a0'), '3a3428', 11, 3.6),
    'buey_almizclero': lambda: Hv('4e3828').textura('pelo').cuernos('bufalo', 'c4b08c').ojos('chico', dx=3.2).morro('e0d2bc', '1a1412', 2.4, 1.8, 12, nw=1.4), 'facoquero': lambda: Hv('86766a').orejas('gato', '86766a', '6a4c48').zona('6a3c22', ('e', 8, 2, 2.4, 2.4)).ojos('chico', y=6.4).morro('a08a7c', '3a2420', 2.6, 1.8, 11.6, False, 1.6).colmillos('f4ead2', 3, 12.6, -3.4, 1.8, .6),
    'gloton': lambda: Hv('3c281c').orejas('redonda', '241610', 'a88a66').zona('b8946a', ('e', 8, 4.4, 4.4, 1.6)).textura('pelo').ojos('chico').morro('1e1410', '0a0808', 1.9, 1.6, 11.4), 'manul': lambda: FELINO('aaa08e', 'f0e8d8', 'c8c84a').orejas('lado', 'b8a894', 'ece4d4').dibujo('pecas', '4a4238'),
    'gineta': lambda: Hv('c4ae8a').orejas('gato', 'c4ae8a', 'e8c8b4').dibujo('motas', '2a1e16').zona('f0e6d0', ('2', 2.2, 5.2, 1.1, .8)).ojos().morro('4a382a', '1c1214', 1.6, 1.6, 11.6), 'orix': lambda: UNGU('b4a698', 'f6f2ea', '1a1414').zona('1c1614', ('e', 8, 6.4, 1.3, 3), ('2', 3, 8.4, .8, 3)).cuernos('recto', '2e2622'),
    'tarsio': lambda: Hv('9e8064').orejas('gato', '9e8064', 'e0b8a8').zona('4a3426', ('2', 2.8, 7.6, 2.3, 2.3)).ojos('buho', 'e8861c', 2.8, 7.6).morro('c0a284', '7a4a40', 1.3, 1.2, 11.4), 'lagarto_gorguera': lambda: boca_ancha(cresta(REPT('a08a6e', 'd4c4a8'), 'd8642c', [[(8 + s * 4.6, 11.4), (8 + s * 6, 7), (8 + s * 4.6, 2.6)] for s in (-1, 1)], 4, 3.4), '4a3a2c', 11, 3),
    'dragon_barbudo': lambda: boca_ancha(cresta(REPT('caa06a', 'f0e0bc').zona('5a4a3c', ('e', 8, 14.8, 4.4, 1.8)), 'ecd8a8', [[(8 + s * 5.6, 5 + k * 3), (8 + s * 7.6, 4 + k * 3)] for s in (-1, 1) for k in range(3)], 1.1, .5), '4a3420', 11, 3.4), 'tortuga_caiman': lambda: boca_ancha(Hv('6e6248').dibujo('escamas', '3a3222').zona('a8966c', ('e', 8, 10.6, 3, 3)).ojos('chico', dx=2.6, y=7), '241e14', 11.6, 2.6),
    'picozapato': lambda: Hv('7c8a98').textura('plumas').ojos('chico', 'f0e08a', 2.8, 6).pico('pato', 'd4b088', '6a5442'), 'secretario': lambda: cresta(Hv('d2d8dc').textura('plumas').zona('f08a2c', ('2', 2.8, 7.4, 2.4, 2.2)), '1e1c20', [[(8 + k, 3), (8 + k * 2.6, -.2)] for k in (-2, -1, 0, 1, 2)], 1, 1.2).ojos('chico', dx=2.8, y=7.2).pico('gancho', '8a949e', '4a5460'),
    'correcaminos': lambda: cresta(Hv('7a6044').textura('plumas').dibujo('pecas', '3a2a1c').zona('eee0c2', ('e', 8, 14.4, 4, 2.4)).zona('4a8ad0', ('2', 4.6, 6.4, 1.2, .5)).zona('e0582c', ('2', 6, 6.8, .8, .5)), '3c3240', [[(8, 3), (9.6, .4)], [(9, 3), (12, 1)]], 1.6, .8).ojos('chico', 'e0a030', 2.7, 7).pico('largo', '6a6258'),
    'pajaro_carpintero': lambda: cresta(Hv('1e1e24').textura('plumas').zona('d8281e', ('e', 8, 3.6, 4.6, 2.8)).zona('f4f0e4', ('2', 3, 10.4, 2.4, 1)), 'd8281e', [[(8, 3), (9.6, 0)], [(9, 3), (12.4, .8)]], 1.8, .9).ojos('chico', 'f0d870', 2.7, 7.2).pico('largo', 'c8bca0'), 'gaviota': lambda: Hv('f8f8f6').textura('plumas').zona('98a4b0', ('2', 5.4, 13, 2.2, 3)).ojos('chico', 'f0dc80', 2.8, 6.8).pico('gancho', 'f2bc2c', 'dc3a22'),
    'cuervo': lambda: Hv('1c1c26').textura('plumas').dibujo('pecas', '3e3e78').ojos('chico', dx=2.8, y=6.8).pico('largo', '34343e'), 'elefante_marino': lambda: Hv('8a7668').textura('arrugas').ojos('chico', dx=3, y=5.8).morro('a08a78', '3a2c28', 2.6, 3, 10.8, False, 1.6),
    'beluga': lambda: CETA('f0f2f2', 'fbfcfb'), 'tiburon_martillo': lambda: dientes(boca_ancha(cresta(CETA('7a7e78', 'f0f0ea'), '7a7e78', [[(5, 7), (-.6, 7)], [(11, 7), (16.6, 7)]], 3, 3).zona('14181a', ('2', 7.4, 7, .7, .9)), '3a2a2e', 12, 3), 12, 2.8),
    'cangrejo_ermitano': lambda: A(cresta(Hv('e8d4b0').dibujo('anillos', 'b08c5e'), 'f0a068', [[(6, 9), (5, 5)], [(10, 9), (11, 5)]], .8, .8).zona('6a4028', ('e', 8, 12.4, 5, 3.4)).zona('d8683a', ('e', 8, 13.2, 3.8, 2.6))).ojos('chico', dx=2, y=11.6),
    'mariposa': lambda: cresta(Hv('e87a1c').zona('f6b84a', ('2', 3, 9, 1.8, 3)).zona('1a1416', ('e', 8, 9, 1.1, 8), ('2', 5.8, 12.4, 1.2, 2)).zona('fbf6ea', ('2', 5.2, 5.4, .6, .6), ('2', 5.8, 8.4, .6, .6), ('2', 3.6, 14, .6, .6)), '1a1416', [[(7.4, 3), (4.8, .3)], [(8.6, 3), (11.2, .3)]], .9, .9).ojos('chico', dx=2.4, y=7),
    'libelula': lambda: cresta(Hv('2a9ad0').dibujo('anillos', '14587e').zona('1e8a72', ('2', 2.8, 6.4, 2.6, 2.6)), 'c4dce6', [[(12, 7), (16, 4.6)], [(12, 9), (16, 9)], [(4, 7), (0, 4.6)], [(4, 9), (0, 9)]], 1.6, 1.2).ojos('chico', dx=2.8, y=6.4),
    'mantis': lambda: A(cresta(Hv('6aa83c').textura('pelo').zona('c8e08a', ('2', 4, 5.6, 2, 2.2)), '6a7a3a', [[(7, 3), (5, .2)], [(9, 3), (11, .2)]], .8, .7).ojos('chico', '1a2a0e', 4, 5.8), lambda d: d.dos(lambda s: d.trazo([(8 + s * 4.6, 13.4), (8 + s * 2.6, 9.8), (8 + s * 1, 12.6)], 1.8, 1, d.c('8cc850')))),
    'escarabajo_hercules': lambda: A(Hv('a8a04a').dibujo('pecas', '1e1a12').zona('1a1614', ('e', 8, 5, 6, 3.4), ('e', 8, 11, .5, 6)).ojos('chico', dx=2.8, y=6), lambda d: d.trazo([(8, 4), (8, .4), (10.4, .2)], 2, 1, d.c('2e2824'))),
    'caracol_gigante': lambda: A(cresta(Hv('8a5a30').textura('arrugas'), 'c8b494', [[(6.4, 4), (5, .8)], [(9.6, 4), (11, .8)]], 1.2, 1.6), lambda d: d.trazo([(8, 9.4), (9.4, 8.2), (10.8, 10), (8.6, 12.6), (5.2, 11), (5.2, 7), (8.6, 5), (12, 7)], 1.1, 1.1, d.c('e8cc94'))),
    'quokka': lambda: Hv('8a6a48').orejas('redonda', '7a5c3e', 'c89a82').textura('pelo').zona('b08c62', ('e', 8, 12, 3.8, 3)).ojos('bueno', dx=2.9, y=7).morro('c09a70', '241814', 2.8, 2, 11.2, nw=1.2),
    'chinchilla': lambda: Hv('9aa0aa').orejas('grande', '7e8088', 'd0a8a8').textura('pelo').zona('f0f2f2', ('e', 8, 14, 3.8, 2.6)).ojos('bueno', '140e0e', 2.8, 7.6).morro('c8ccd2', 'c08a8a', 1.6, 1.3, 11, nw=.8),
    'jerbo': lambda: Hv('d0a468').orejas('larga', 'c89a64', 'eebca0').zona('fdf8ec', ('e', 8, 13.4, 3.6, 3)).ojos('bueno', '120c0a', 2.8, 7.6).morro('fdf8ec', 'c07a6a', 1.5, 1.2, 10.8, nw=.8),
    'aye_aye': lambda: Hv('3a302c').orejas('enorme', '1e1816', '4a3a38').textura('pelo').zona('a8968a', ('e', 8, 10.4, 4, 3.4)).ojos('buho', 'f0a024', 2.7, 7.6).morro('b8a69a', 'c08a80', 1.5, 1.3, 11.6, nw=.8),
    'fosa': lambda: Hv('8a4e2c').orejas('redonda', '7a4426', 'c88a6a').textura('pelo').zona('d8a878', ('e', 8, 14, 3.2, 2.4), ('2', 2.9, 5.6, .9, .7)).ojos('fiera', 'd8902a').morro('b87a50', '2a1a16', 2.2, 1.7, 11.2),
    'saiga': lambda: UNGU('c8a070', 'dcb890', '4a342a').cuernos('recto', 'e0b070').morro('c49c72', '4a342a', 3.4, 3, 11.8, False, 2),
    'binturong': lambda: Hv('2c2624').orejas('pincel', '2c2624', 'd8d0c8').textura('pelo').zona('a2968c', ('e', 8, 9.6, 3.8, 3.4)).ojos('chico', 'c0702a').morro('4a403c', '141010', 1.9, 1.5, 11.2),
    'babirusa': lambda: Hv('8a7468').orejas('gato', '7a665a', 'c09a92').textura('arrugas').ojos('chico', dx=3.2, y=6.6).morro('b88a84', '4a2c2c', 2.8, 2.2, 11.6, False, 1.4).colmillos('f0e2c0', 2.1, 7.4, 3.6, 1.1, 0),
    'lechuza': lambda: Hv('d8a458').textura('plumas').dibujo('pecas', '8a8a92').zona('b0743a', ('2', 2.1, 7.4, 2.9, 3.4), ('e', 8, 10, 2.6, 2.8)).zona('fffaf2', ('2', 2.1, 7.4, 2.3, 2.8), ('e', 8, 10, 2, 2.2)).ojos('chico', dx=2.4, y=7.4).pico('corto', 'ecd8c0'),
    'abubilla': lambda: cresta(Hv('e09a5c').textura('plumas').zona('221c1e', ('e', 8, 12.6, 6, .6), ('e', 8, 14.6, 5, .6)).zona('fbf4e8', ('e', 8, 13.6, 6, .5)), '221c1e', [[(8 + k * .8, 3), (8 + k * 2.6, -.2 + abs(k) * .5)] for k in (-2, -1, 0, 1, 2)], 1.6, 1).ojos('chico', dx=2.8, y=7).pico('largo', '4a403e'),
    'grulla_coronada': lambda: cresta(Hv('8a929c').textura('plumas').zona('1c1c22', ('e', 8, 5, 5, 3.4)).zona('f8f6f2', ('2', 3.6, 8.4, 1.4, 1.4)).zona('d8282c', ('e', 8, 13.6, 1, 1.6)), 'e8b83c', [[(8 + k * .8, 3), (8 + k * 2.2, -.4 + abs(k) * .4)] for k in (-2, -1, 0, 1, 2)], .9, .8).ojos('chico', 'c8dcf0', 2.8, 6.4).pico('corto', '5a5c64'),
    'quetzal': lambda: cresta(Hv('1f9a5a').textura('plumas').dibujo('pecas', '4ad88a').zona('d8262e', ('e', 8, 14, 4.4, 2.8)), '2ab070', [[(8, 3), (8.6, .4)], [(9, 3), (10.8, 1)]], 1.8, 1).ojos('chico', dx=2.8, y=7).pico('corto', 'f2d038'),
    'caballito_mar': lambda: cresta(Hv('f0b030').dibujo('anillos', 'c07c18'), 'a8661a', [[(7, 3), (6, .6)], [(9, 3), (10, .6)], [(8, 3), (8, .2)]], 1, .8).ojos('chico', dx=2.8, y=6.8).morro('fcd870', '8a4c12', 1.4, 2.4, 11.6, False, .8),
    'sepia': lambda: A(Hv('b88a5a').dibujo('rayas', '5e3e26').zona('f4e6d0', ('e', 8, 14.6, 4.6, 2.2)).ojos('raya', 'e8c060', 3.2, 7.6), lambda d: d.dos(lambda s: [d.trazo([(8 + s * k, 11.4), (8 + s * (k + .5), 14.6)], .9, .7, d.c('e2bc8a')) for k in (.7, 2.2)])),
    'bogavante': lambda: A(cresta(Hv('2c4a7a').dibujo('pecas', '5a86c0'), 'd8502c', [[(6.6, 3), (3.4, -.2)], [(9.4, 3), (12.6, -.2)]], .8, .7).ojos('chico', dx=2, y=6.2), lambda d: d.dos(lambda s: [d.trazo([(8 + s * 4.4, 13.6), (8 + s * 4.4, 10.6), (8 + s * 1.8, 9.8)], 2.4, 1.4, d.c('4a74b0')), d.trazo([(8 + s * 2.2, 11), (8 + s * 1.2, 10.4)], 1, .8, d.c('f8ecd8'))])),
    'kudu': lambda: UNGU('9c8a78', 'b8a896', '2a1e1a').dibujo('verticales', 'f2ece0', 2).cuernos('recto', '5a4636'),
    'dik_dik': lambda: Hv('b08a62').orejas('grande', 'b08a62', 'f0d0bc').zona('7a4a28', ('e', 8, 3.4, 2.6, 1.8)).zona('f8f0e0', ('2', 2.8, 7.6, 1.9, 2.1)).ojos('bueno', '140c0a', 2.8, 7.6).morro('c8a47c', '1e1614', 1.7, 1.7, 11.4),
    'ciervo_almizclero': lambda: Hv('5e4838').orejas('larga', '5e4838', 'c8b09c').dibujo('motas', 'b89a78').ojos('chico').morro('846a52', '140e0c', 2, 1.7, 11).colmillos('fffaec', 1.5, 11.8, 3.6, .9, 0),
    'mono_narigudo': lambda: Hv('b8683a').textura('pelo').zona('ead2ac', ('e', 8, 13.6, 5, 2.4)).zona('e0a488', ('e', 8, 8.6, 4.2, 3.6)).ojos('chico', dx=2.6, y=7).zona('c4735c', ('e', 8, 10.6, 2, 3.2)).zona('e8a488', ('e', 8, 10.2, 1.7, 2.9)),
    'titi_emperador': lambda: A(Hv('8a8478').textura('pelo').zona('c8c4bc', ('e', 8, 5, 4.6, 3)).zona('2a2422', ('e', 8, 8.6, 3.6, 3)).ojos('chico', '7a4a20', 2, 7.8), lambda d: d.dos(lambda s: [d.trazo([(8 + s * .6, 10.4), (8 + s * 3, 12.6), (8 + s * 5.4, 11.4)], 1.7, .7, d.c('fbf9f4'))])),
    'tamandua': lambda: Hv('dcb47c').orejas('redonda', 'd8b080', 'c08c70').textura('pelo').zona('2a2220', ('p', [(2, 11.4), (14, 11.4), (13, 16), (3, 16)])).ojos('chico', dx=2.4, y=6.8).pico('largo', 'c8a070', '1c1412'),
    'marta': lambda: Hv('6a442a').orejas('redonda', '6a442a', 'ecd8b4').textura('pelo').zona('f0d088', ('e', 8, 14.4, 4, 2.8)).ojos('chico').morro('9a7450', '241614', 1.9, 1.5, 10.8),
    'liron': lambda: Hv('a89078').orejas('grande', 'a88c74', 'e0a898').textura('pelo').zona('2a2020', ('2', 2.9, 7.6, 2.5, 1.7)).zona('f8f0e0', ('e', 8, 13.6, 4, 3)).ojos('chico', dx=2.8, y=7.6).morro('f8f0e0', 'd08c84', 1.5, 1.2, 10.8, nw=.8),
    'musarana_elefante': lambda: Hv('a8683a').orejas('grande', '6a4430', 'd8a08c').zona('e0a830', ('e', 8, 15, 4.6, 2.4)).zona('fbf2e2', ('2', 2.8, 7.4, 1.8, 1.9)).ojos('bueno', '0c0808', 2.8, 7.4).pico('largo', '4a3a38', '2e2422'),
    'zorro_volador': lambda: MURC('4a342a', '7a5248', '241a1a').zona('e09a3c', ('e', 8, 13.6, 4, 2.6)).morro('6a4c3c', '120c0c', 1.6, 1.5, 10.8),
    'emu': lambda: Hv('6a5846').textura('pelo').zona('7a9cb0', ('e', 8, 7.6, 4.6, 4.4)).zona('2a2422', ('e', 8, 3, 4, 1.8)).ojos('chico', 'c8702a', 2.8, 6.8).pico('corto', '3a3a40'),
    'calao': lambda: Hv('1e1c22').textura('plumas').zona('f0dca0', ('e', 8, 5, 5.4, 3.6)).zona('f6f2e6', ('e', 8, 14.6, 4.6, 1.8)).zona('f6cc48', ('e', 8, 3.6, 2.6, 2.2)).ojos('chico', 'c8301e', 3, 6.6).pico('largo', 'f2b428', 'e8842a'),
    'urraca': lambda: Hv('1a1a22').textura('plumas').dibujo('pecas', '2a5ab0').zona('f8f8f4', ('e', 8, 13.6, 4.8, 2.8)).ojos('chico', 'e8d8b0', 2.8, 7).pico('corto', '2a2a30'),
    'ave_paraiso': lambda: cresta(Hv('6e3a26').textura('plumas').zona('f2c83a', ('e', 8, 5, 5, 3.6)).zona('1f8a4a', ('e', 8, 10, 3.6, 2.2)), 'e8622a', [[(8 + k * 1.2, 3), (8 + k * 3, .2 + abs(k) * .5)] for k in (-2, -1, 0, 1, 2)], 1.6, .8).ojos('chico', 'f0d84a', 2.8, 6.6).pico('corto', '8ab0c8'),
    'aguila_arpia': lambda: cresta(Hv('4a4c56').textura('plumas').zona('a8acb4', ('e', 8, 6.6, 5, 4)).zona('24242a', ('e', 8, 12.6, 5.6, 1.2)).zona('f2f2ee', ('e', 8, 15, 4.6, 1.6)), '3a3c46', [[(8 + k * 1.4, 3), (8 + k * 2.8, -.2)] for k in (-1, 0, 1)], 2, 1.2).ojos('fiera', 'e8d8b0').pico('corto', '2a2a30'),
    'kakapo': lambda: Hv('7a9a3a').textura('plumas').dibujo('pecas', '2e3a1c').zona('c4a868', ('e', 8, 8.8, 4.8, 3.6)).ojos('chico', dx=3, y=7.2).pico('corto', 'b8b4a4'),
    'garza_real': lambda: Hv('8a98a8').textura('plumas').zona('f8f8f6', ('e', 8, 7.4, 5, 4.4)).zona('22242c', ('2', 3.4, 3.8, 2.2, 1)).ojos('chico', 'f0d040', 2.8, 7).pico('largo', 'e8a838'),
    'basilisco': lambda: cresta(Hv('3aa04a').dibujo('pecas', 'a0ecd8').zona('b8e08a', ('e', 8, 14, 4, 2.6)), '46b45a', [[(7, 3), (6.4, .6)], [(8, 3), (8, -.4)], [(9, 3), (9.6, .6)]], 2, 1.4).ojos('raya', 'f0b030', 3.2, 7),
    'gavial': lambda: Hv('7a7a56').dibujo('rayas', '4e4e34').textura('arrugas').ojos('raya', 'c8d07a', 3.4, 5.6).morro('8c8c66', '3a3a28', 1.5, 3, 12, False, 1.6).colmillos('fbf6e4', 1.2, 10, 1.2, .7, 0).colmillos('fbf6e4', 1.2, 12, 1.2, .7, 0),
    'dragon_volador': lambda: Hv('8a7a62').dibujo('pecas', '5a4c3a').zona('e8842a', ('2', 5.4, 11, 1.8, 3.2)).zona('f4d83a', ('e', 8, 13.6, 1.8, 2.4)).ojos('raya', 'e0a040', 3, 7),
    'cachalote': lambda: CETA('5a5854', 'b0aca4').dibujo('pecas', '77746e').toca(lambda x, y, z: y > 21 and x % 2 == 0, 10, True),
    'tiburon_ballena': lambda: CETA('3e5a72', 'f4f4ee').dibujo('pecas', 'eef6f4', 2),
    'rape_abisal': lambda: cresta(Hv('3a2c2e').textura('arrugas').ojos('chico', 'c8e8e0', 3, 6), '8af8e8', [[(8, 2.6), (8, .4)]], 1, 2.4).colmillos('e8f0e8', 3.4, 10.4, 1.4, 2.6, 0).colmillos('e8f0e8', 1.2, 10.4, 1.4, 3.2, 0),
    'morena': lambda: Hv('d8a838').dibujo('pecas', '4a2e14', 2).ojos('raya', 'f8f0c8', 3, 6.4).colmillos('fffbee', 1.6, 10.6, 1, 1.4, 0),
    'gamba_mantis': lambda: A(cresta(Hv('2e9a5a').dibujo('rayas', '2a7ae0').zona('e0402a', ('e', 8, 14.6, 4.6, 2)), 'c888e8', [[(6.4, 3), (5, .4)], [(9.6, 3), (11, .4)]], 1.4, 2).ojos('chico', dx=2.4, y=6.6), lambda d: d.dos(lambda s: [d.trazo([(8 + s * 4.6, 13), (8 + s * 3.2, 10.6)], 2.4, 2.8, d.c('e84a30'))] and None)),
    'nutria_marina': lambda: Hv('5a3e2c').orejas('redonda', 'b8986e', '5a3e2c').textura('pelo').zona('e0c8a4', ('e', 8, 7.6, 4.8, 4.2)).ojos().morro('f0dcbc', '1a1210', 2.6, 1.7, 10.4),
    'cangrejo_arana': lambda: A(Hv('d85a2e').dibujo('pecas', 'f8d8b8').ojos('chico', dx=2, y=7), lambda d: d.dos(lambda s: [d.trazo([(8 + s * 3, 9 + k * 1.6), (8 + s * 6.4, 7.4 + k * 1.8), (8 + s * 7, 12 + k * 1.4)], .9, .7, d.c('fbe0c4' if k % 2 else 'e07038')) for k in range(3)] and None)),
    'cangrejo_herradura': lambda: cresta(Hv('7a6440').textura('arrugas').dibujo('pecas', '6a8a4a').zona('a08a5c', ('2', 2.6, 5, .8, 4)), '4a3a24', [[(8, 3), (8, -.6)]], 1.2, .7).ojos('chico', dx=3.2, y=7),
    'pulpo_dumbo': lambda: Hv('f0a080').orejas('lado', 'f4b098', 'ffd8c8').zona('ffc8b0', ('e', 8, 4.4, 4, 2)).ojos('bueno', '3a4a7a', 3, 8),
    'estrella_mar': lambda: Hv('c04c18').zona('f07830', ('e', 8, 9, 3, 3), ('e', 8, 4.6, 1.5, 3.4), ('e', 3.8, 8, 3.2, 1.5), ('e', 12.2, 8, 3.2, 1.5), ('e', 5.4, 13, 1.7, 2.8), ('e', 10.6, 13, 1.7, 2.8)).dibujo('pecas', 'ffd8a0'),
    'tarantula': lambda: A(cresta(Hv('3a2a26').textura('pelo').zona('5e463e', ('e', 8, 5, 4, 2.4)), 'e8782a', [[(4, 6), (2.4, 2.4)], [(12, 6), (13.6, 2.4)]], 2, 1.6).ojos('chico', dx=2, y=8), lambda d: d.dos(lambda s: [d.trazo([(8 + s * 4.4, 9 + k * 2), (8 + s * 6.8, 7.4 + k * 2.2)], 1.5, 1.2, d.c('e8782a' if k == 0 else '5e463e')) for k in range(3)] and None)),
    'luciernaga': lambda: Hv('2a221e').zona('c8ff4a', ('e', 8, 14, 4.4, 2.6)).zona('f0a878', ('e', 8, 3.6, 3, 1.8)).zona('c8402a', ('e', 8, 3.6, 1, .9)).ojos('chico', dx=2.6, y=7),
    'hormiga_cortahojas': lambda: A(cresta(Hv('a8482a').textura('arrugas').ojos('chico', dx=2.6, y=7.6), '6e2a16', [[(6.6, 3), (4.6, .2)], [(9.4, 3), (11.4, .2)]], .9, .7), lambda d: d.trazo([(5, 13.4), (8, 11.6), (11, 13.4)], 3, 2.4, d.c('5aa83a'))),
    'escarabajo_pelotero': lambda: Hv('6e4e30').dibujo('pecas', 'c8a860').zona('2a3240', ('e', 8, 4, 4.6, 3)).zona('5e7490', ('2', 1.6, 3, 1, 1.2)).ojos('chico', dx=2, y=6.2),
    'insecto_palo': lambda: A(cresta(Hv('8a6642').dibujo('verticales', '5a3e24').zona('7a9a4a', ('2', 3, 12, 1, .8)), 'a8c86a', [[(9, 3), (11, .4)]], 1.2, .8).ojos('chico', dx=2.2, y=7), lambda d: d.dos(lambda s: d.trazo([(8 + s * 5, 10), (8 + s * 7.2, 6)], .9, .7, d.c('5a3e24')))),
    'polilla_luna': lambda: cresta(Hv('a8e0a0').zona('8a4a6a', ('e', 8, 3, 5, .8)).zona('5a2a3a', ('2', 3.4, 10.6, 1.7, 1.7)).zona('f8d060', ('2', 3.4, 10.6, 1.1, 1.1)), 'c8a04a', [[(7, 3), (4.4, .4)], [(9, 3), (11.6, .4)]], 1.4, 1).ojos('chico', dx=2, y=6.4),
    'mariquita': lambda: Hv('d8281e').zona('1c181a', ('e', 8, 3, 4.4, 2.4), ('e', 8, 11, .5, 6)).zona('1a1414', ('2', 3, 9.4, 1.2, 1.2), ('2', 4.4, 13, 1, 1)).zona('f8f4ec', ('2', 3.2, 4, .8, .8)).ojos('chico', dx=1.8, y=6),
    'rana_dardo': lambda: boca_ancha(RANA('1e6af0', '5aa4ff', '0c0a0a').dibujo('pecas', '0c1020', 2), '0c1020', 10.6, 4),
    'salamandra_fuego': lambda: boca_ancha(Hv('1c1a20').zona('f8c81e', ('2', 3.4, 4.4, 1.7, 1.6), ('e', 9, 13.4, 2, 1.4), ('e', 3.6, 11, 1.3, 1.6), ('e', 12.6, 11.4, 1.2, 1.4)).ojos('chico', dx=3, y=7.4), 'f8c81e', 10.8, 3.4),
    'tuatara': lambda: cresta(boca_ancha(REPT('7a8060', 'c8c4a0'), '3a3828', 11.2, 3.4), 'f0ecd4', [[(6 + k * 2, 3), (6 + k * 2, .6)] for k in range(3)], 1.2, .7),
    'tortuga_gigante': lambda: boca_ancha(Hv('7a6a44').dibujo('escamas', '4a3e26').zona('8e8862', ('e', 8, 10, 3.6, 3.6)).ojos('chico', dx=2, y=8.8), '4a4630', 11.6, 1.8), 'rana_cueva': lambda: boca_ancha(RANA('dcc8bc', 'f4e8e0', 'd8485a'), 'a07a80', 10.6, 4), 'sapo_partero': lambda: boca_ancha(RANA('8e785a', 'ece0b0', 'e0a83a').dibujo('pecas', '5a4a34'), '4a3a28', 10.6, 4), 'olm': lambda: boca_ancha(cresta(Hv('f2d8cc'), 'e0485a', [[(8 + s * 4.4, 8), (8 + s * 7.4, 6 + k * 1.8)] for s in (-1, 1) for k in range(3)], 1.1, .8), 'c89a94', 11, 2.8), 'salamandra_cueva': lambda: boca_ancha(Hv('ee7e2c').dibujo('manchas', '1a1210', 2).ojos('bueno', dx=3.1, y=6.8), '8a3a10', 11, 3.4), 'salamandra_china': lambda: boca_ancha(Hv('6e5e48').dibujo('manchas', '3a2e1e').ojos('chico', dx=3.8, y=6), '2a2016', 11.4, 4.6), 'cecilia': lambda: boca_ancha(Hv('5e5e84').dibujo('anillos', '8a8ab0').ojos('chico', dx=2.4, y=6.8), '2a2a44', 10.4, 2),
    # --- bichos y murcielagos
    'escorpion': lambda: A(Hv('d8a048').dibujo('anillos', 'a8722c').ojos('chico', dx=1.6, y=6.6), lambda d: d.dos(lambda s: d.trazo([(8 + s * 3, 11), (8 + s * 6, 12.6), (8 + s * 6.8, 9.6)], 1.8, 1.4, d.c('b87e34'))), lambda d: d.trazo([(8, 3), (8.4, .8), (10.6, .8), (11, 2.6)], 1.4, .9, d.c('8a5a22'))), 'arana_ciega': lambda: A(Hv('dcd2ba').textura('pelo'), lambda d: d.dos(lambda s: [d.trazo([(8 + s * 4, 7 + k * 1.8), (8 + s * 7, 5.4 + k * 2.4), (8 + s * 7.6, 8 + k * 2.6)], 1.1, .8, d.c('a8987a')) for k in range(3)]), lambda d: d.dos(lambda s: d.trazo([(8 + s * 1.1, 10.4), (8 + s * .9, 13.4)], 1.8, .9, d.c('9a5230')))), 'grillo_cueva': lambda: cresta(Hv('b48e60').dibujo('anillos', '7a5a3a').ojos('bueno', dx=3, y=6.8), '6a4e34', [[(6.4, 3), (4.6, 1.2), (1, .8)], [(9.6, 3), (11.4, 1.2), (15, .8)]], .9, .8).morro('d8b88a', '4a3422', 1.6, 1.1, 11, False),
    'ciempies_gigante': lambda: A(cresta(Hv('b04a2e').dibujo('anillos', '6a2416'), 'f0b84a', [[(8 + s * 4, y), (8 + s * 7.2, y + 1)] for s in (-1, 1) for y in (6, 8.6, 11.2)] + [[(8 + s * 1.6, 3), (8 + s * 4, .6)] for s in (-1, 1)], 1.1, .8).ojos('chico', dx=2.2, y=6), lambda d: d.colmillos('2a1814', 1.6, 9.4, 1.8, 1.2, -.7)),
    'murcielago_orejudo': lambda: MURC('8e806e', 'd8a8a0', '4a3a34'), 'murcielago_pescador': lambda: MURC('dc9c52', 'f4e2c0', '6a4028'), 'murcielago_vampiro': lambda: MURC('5e5456', 'b87876', '3a2628').colmillos('ffffff', .7, 11.4, 1.4, .9, 0), 'murcielago_herradura': lambda: MURC('6e5e50', 'c49690', '8a5450').zona('d8a49c', ('e', 8, 8.8, 1.2, 1.6)),
    'ornitorrinco': lambda: Hv('6e4e36').textura('pelo').zona('c8a47c', ('e', 8, 15, 4, 1.6)).ojos('chico', dx=2.8, y=7).pico('pato', '566070'),
}


def pez_huevo(i):
    """Huevo de pez: lomo oscuro, costado, vientre claro, su dibujo, ojo grande a cada lado y aletas."""
    n, dims, forma, dor, fla, vie, ale, pat, ext = PECES[i]; d = Hv(fla); c = d.c(ale)
    d._fuera(lambda: (d.poli([(5, 4), (8, .2), (11, 4)] if 'dorsal_alta' not in ext else [(5, 4), (6.4, 0), (11, 1), (11, 4)], c), d.dos(lambda s: d.poli([(8 + s * 4.6, 9), (8 + s * 7.6, 8), (8 + s * 7, 12.4)], c))))
    if 'espinas' in ext:
        espinas(d, dor, fla)
    d.zona(dor, ('e', 8, 3, 6.4, 3.8)).zona(vie, ('e', 8, 14.6, 5, 3))
    D_ = {'manchas': ('manchas', dor), 'manchas_suaves': ('manchas', vie), 'trucha': ('pecas', '3a2e22'), 'puntos': ('pecas', dor), 'manchas_claras': ('pecas', 'c8c87a'), 'tuberculos': ('pecas', '4a3e2a'), 'rayas_v': ('verticales', '2a2e1c' if i == 'perca' else '2a2a34'), 'rayas_tenues': ('verticales', dor), 'ondas': ('verticales', dor),
          'payaso': ('payaso', 'ffffff'), 'leon': ('verticales', 'a03a1c'), 'escamas': ('escamas', dor), 'placas': ('anillos', 'd8d4c0'), 'koi': ('manchas', 'e85a1c'), 'cirujano': ('manchas', '141430'), 'mariposa': ('verticales', 'c8b890'), 'napoleon': ('escamas', '8ae0c0'), 'puntos_azules': ('pecas', '2a6ae0')}.get(pat)
    if D_ and D_[0] == 'payaso':
        d.zona('201410', ('e', 8, 9.6, 6, 1.9)).zona('ffffff', ('e', 8, 9.6, 6, 1.4)).zona('201410', ('e', 8, 15, 6, 1.2)).zona('ffffff', ('e', 8, 15.2, 6, .9))
    elif D_:
        d.dibujo(*D_)
    if pat == 'neon':
        d.zona('2ad0f0', ('e', 8, 9.6, 6, .8)).zona('e8302a', ('e', 8, 11.6, 6, 1))
    if pat == 'franja_amarilla':
        d.zona('f0c03a', ('e', 8, 10, 6, .7))
    if pat == 'dorada':
        d.zona('f0c040', ('e', 8, 5.4, 2, .8))
    if pat == 'cirujano':
        d.zona('f0c81e', ('e', 8, 15, 3, 1.4))
    if pat == 'mariposa':
        d.zona('1a1a1a', ('2', 3.4, 7, 1, 3))
    if 'joroba' in ext:
        d.zona(vie, ('e', 8, 4, 1.4, 1))
    if i == 'pez_ciego':
        pass
    elif i == 'gamba_ciega':
        cresta(d, 'e0a898', [[(6.4, 3), (4.4, .8), (1, 1.4)], [(9.6, 3), (11.6, .8), (15, 1.4)]], .9, .8)
    else:
        d.ojos('raya' if forma != 'plano' else 'reptil', 'f4f0e0' if forma != 'plano' else 'e8c85a', 3.5, 7.4)
    w = 3.4 if 'bocazas' in ext else 1.6; boca_ancha(d, dor, 11.6, w)
    if 'dientes' in ext:
        dientes(d, 11.6, max(w, 2.2))
    if 'pico' in ext:
        d.trazo([(8, 10), (8, 15.6)], 1.6, .8, d.c('3a3a5a'))
    if 'pico_loro' in ext:
        d.pico('corto', 'f2e6d4')
    if 'hocico_largo' in ext:
        d.trazo([(8, 10), (8, 13.4)], 2.4, 1.2, d.c(dor))
    if 'bigotes' in ext:
        b = d.c('c8b490'); d.dos(lambda s: d.trazo([(8 + s * 1.4, 11.8), (8 + s * 2.8, 14.2)], .9, .8, b))
    if 'senuelo' in ext:
        d._fuera(lambda: d.trazo([(8, 3), (9, .8), (11, .6)], .9, .8, d.c('8a7a56'))).elipse(11.6, 1, 1, 1, d.c('b8f0c0'))
    return d


def huevo(i):
    d = pez_huevo(i) if i in PECES else HUEVOS[i](); d.tope[0] = 6; return d.imagen()


if __name__ == '__main__':
    import sys
    from pixel import hoja
    faltan = [i for i in ANIMALES if i not in HUEVOS and i not in PECES]; print('faltan', faltan)
    hoja([(i, huevo(i)) for i in sorted(HUEVOS)], sys.argv[1], 3, 14); hoja([(i, huevo(i)) for i in PECES], sys.argv[2], 3, 14)
