"""Iconos del inventario (32x32, estilo Minecraft) de los objetos: cada uno con su forma. Los huevos estan en huevos_mc.py y los peces en peces_mc.py."""
import math

from pixel import Dibujo as D
from escultor import _h
import numpy as np

H = lambda x, y, s=0: float(_h(np.array(x), np.array(y), np.array(0), s))
ICONOS = {}


def ico(*n):
    def d(f):
        for i in n:
            ICONOS[i] = f
        return f
    return d


# ---------------------------------------------------------------- carnes
CARNES = {  # cruda, grasa, cocinada, grasa cocinada
    'bisonte': ('b03a38', 'f2d8cc', '7e4428', 'd8a870'), 'alce': ('a23438', 'ecd0c8', '6e3a26', 'cc9a66'), 'reno': ('a83c3c', 'efd4c8', '784026', 'd2a26c'),
    'ciervo': ('9c2c34', 'e8c4bc', '6a3422', 'c89058'), 'jabali': ('d0706c', 'f6e0d4', '9a5a30', 'e2b878'), 'cocodrilo': ('e8b8a8', 'faece2', 'b8804e', 'ecd0a0'), 'avestruz': ('b04048', 'f0ccc4', '8a4a28', 'dcac70')}


def carne(o):
    c = o.endswith('_cocinada'); i = o[6:].replace('_cocinada', ''); a, g, a2, g2 = CARNES[i]; a, g = (a2, g2) if c else (a, g); hueso = 'f0e8d4'
    if i == 'bisonte':      # chuleton con hueso en T
        d = D(g, a, hueso).elipse(8.2, 8, 7, 5.6, 0, -25).elipse(8.3, 7.8, 5.6, 4.2, 1, -25).pix(["22....", ".222..", "..2.22", "..2..."], 6, 6)
    elif i == 'alce':       # filete grande con el borde de grasa
        d = D(g, a).poli([(2, 9), (3, 4.5), (8, 2), (13, 3), (14.6, 7), (13, 12), (8, 14.4), (3, 13.4)], 0).poli([(3.3, 9), (4.4, 5.4), (8, 3.4), (12.2, 4.2), (13, 7), (11, 10.6), (7, 12), (4, 11.6)], 1).pix(["..0", ".0.", "0.."], 6, 6).pix([".0", "0."], 10, 7)
    elif i == 'reno':       # chuleta de palo
        d = D(a, g, hueso).trazo([(15, 1), (9, 7)], 2.4, 2.4, 2).elipse(6.4, 9.6, 5.4, 4.9, 1, -40).elipse(6.6, 9.4, 4.1, 3.6, 0, -40).pix(["1..", ".1."], 5, 9)
    elif i == 'ciervo':     # dos medallones
        d = D(g, a, a).elipse(10, 6, 4.9, 4.4, 0).elipse(10, 6, 3.6, 3.1, 1).elipse(6, 10, 5, 4.6, 0).elipse(6, 10, 3.7, 3.3, 2).pix(["0"], 6, 9).pix(["0"], 11, 5)
    elif i == 'jabali':     # costillar
        d = D(a, hueso, g).poli([(3, 4), (13.6, 2), (14.4, 9), (4, 12.6)], 0).pix(["22222222222"], 3, 3)
        d = D(a, g, hueso).trazo([(3, 5.5), (13, 3.5)], 4.6, 4.6, 1)
        for k in range(4):
            x = 3.2 + k * 3.1; d.trazo([(x, 6 - k * .6), (x + 1, 13.8 - k * .8)], 2.1, 2.1, 2)
        d.poli([(1.6, 4.4), (13.8, 1.8), (14.8, 7.6), (2.6, 10.8)], 0).pix(["1..1..1"], 4, 5).toca(lambda x, y, z: z == 0 and y == 4 and x % 3 == 1, 1)
    elif i == 'cocodrilo':  # rodaja de cola con el borde de escamas
        piel = '5c6a3a' if not c else '5a4a2c'; d = D(piel, a, g, hueso).elipse(8, 8.4, 6.6, 5.9, 0).elipse(8, 8.4, 5, 4.4, 2).elipse(8, 8.4, 4.2, 3.6, 1).pix(["33", "33"], 7, 7)
    else:                   # muslo de avestruz
        d = D(a, g, hueso).trazo([(9, 9), (14, 14)], 2.2, 2.2, 2).pix(["2", "."], 14, 12).pix(["22"], 13, 14).elipse(6.6, 6.4, 5.6, 4.6, 0, 42).pix(["1.", ".1"], 5, 7)
    if c:                   # marcas de la plancha
        d.toca(lambda x, y, z: z in ((1,) if i in ('bisonte', 'alce', 'cocodrilo') else (1, 2) if i == 'ciervo' else (0,)) and (x + y) % 4 == 0, -1)
    return d


for _i in CARNES:
    ico('carne_' + _i, 'carne_' + _i + '_cocinada')(carne)


@ico('carne_cangrejo', 'carne_cangrejo_cocinada')
def _(o):       # pata de cangrejo abierta
    c = o.endswith('a') and 'cocinada' in o; cas, car = ('ee6a30', 'fbe6cc') if c else ('c84a2a', 'f4d8d0')
    return D(cas, car).trazo([(2.4, 13.4), (6, 8.6)], 3, 3.4, 0).trazo([(6, 9), (9.6, 6), (13.6, 2.6)], 4.4, 2.4, 1, 4.2).pix(["0.0"], 5, 7).trazo([(9.6, 8.4), (13.4, 5.2)], 1.6, 1.4, 0)


@ico('tentaculo_calamar', 'tentaculo_calamar_cocinado')
def _(o):
    a, b = ('c8783e', 'f6d49a') if 'cocinado' in o else ('b5463c', 'f4beae')
    return D(a, b).trazo([(3, 13.4), (4.6, 7), (9, 7.6), (11.4, 4.4), (9.6, 2.2)], 4.6, 1.8, 0).trazo([(4.8, 12), (6.4, 8.8), (9.6, 9), (12, 6)], 1.1, 1.0, 1).toca(lambda x, y, z: z == 1 and (x + y) % 2 == 0, 1)


@ico('grillo')
def _(o):
    d = D('7a5e2e', 'a8884a', '4a3818').pix(["2...........0...", ".2.........00...", "..2..2....010...", "...2.2...0110...", "...22...0110.2..", "..0000001110.2..", ".000000111100.2.", ".00000000000002.", ".0000000000000.2", "..00.000000.0..2", "...2..2..2.....2", "..2..2..2......2", "..2..2...2....22"], 0, 2)
    d.liso.add(2); d.plano.add(2); return d.punto(2, 8, 'f4ecd0').punto(2, 9, '16121a').toca(lambda x, y, z: z == 0 and x in (6, 9) and y > 6, -1)


@ico('gusano')
def _(o):
    return D('d98a8a', 'f0b8ae').trazo([(2.6, 12.8), (3.6, 8), (7.4, 9.4), (9, 12.6), (12.4, 11), (12.4, 6), (10.4, 3.4)], 2.8, 2.6, 0, 3.4).trazo([(8.4, 11.6), (9.2, 12.6), (10.4, 12.6)], 2.4, 2.4, 1).toca(lambda x, y, z: z == 0 and (x + 2 * y) % 4 == 0, -1)


@ico('huevo_avestruz')
def _(o):
    return D('f2e8d2', 'cdbb98').elipse(8, 8.6, 5.4, 6.2, 0).elipse(8, 7, 4.4, 5.6, 0).tinta(lambda x, y, z: (x, y) in ((6, 9), (9, 5), (10, 10), (7, 12), (5, 6), (11, 7), (9, 12)), 1)


@ico('tortilla_avestruz')
def _(o):       # en su sarten
    return D('3a3a42', 'f4cc4c', '7a5232', 'fff0b0').trazo([(10.6, 10.6), (14.6, 14.6)], 2.2, 2.2, 2).elipse(7, 7, 6.2, 6.2, 0).elipse(7, 7, 4.8, 4.8, 1).pix(["33..", "3...", "...3"], 5, 5).toca(lambda x, y, z: z == 1 and H(x, y, 3) > .82, -1)


@ico('bellota')
def _(o):
    return D('b8803c', '6a4526', '4a3018').trazo([(8.4, 4), (9.6, 1.2)], 1.3, 1.1, 2).elipse(8, 9, 4.2, 5.6, 0).pix(["0"], 7, 14).poli([(2.6, 7.4), (3.4, 4.6), (6, 3), (10, 3), (12.6, 4.6), (13.4, 7.4)], 1).toca(lambda x, y, z: z == 1 and (x + y) % 2 == 0 and 3 < x < 12, -1)


# ---------------------------------------------------------------- lo que sueltan
PIEL = [
    "..00........00..",
    ".0000..00..0000.",
    ".00000000000000.",
    "..000000000000..",
    "...0000000000...",
    "...0000000000...",
    "...0000000000...",
    "...0000000000...",
    "...0000000000...",
    "...0000000000...",
    "..000000000000..",
    ".00000000000000.",
    ".00000.00.00000.",
    "..000..00..000..",
    ".......00.......",
    ".......0........"]
PIELES = {  # color, claro, oscuro, dibujo
    'tigre': ('e8821f', 'f8e8cc', '1c1410', 'rayas'), 'cebra': ('f1eee6', 'ffffff', '1d1a1a', 'rayas'), 'leopardo': ('dcd8cc', 'f8f6f0', '46464a', 'rosetas'),
    'jaguar': ('e0a032', 'f6ead0', '1c120a', 'rosetas'), 'guepardo': ('e2b45c', 'f6eedc', '1a120e', 'motas'), 'hiena': ('b8a07a', 'd8caaa', '4a3a2a', 'motas'),
    'lince': ('b88a52', 'f2ebdc', '3a2a1c', 'pecas'), 'leon': ('cf9f58', 'ecd9b0', '7a4a1c', 'melena'), 'oso': ('6a4428', '8a6038', '3a2414', 'pelo'), 'oso_polar': ('f2eee2', 'ffffff', 'd0c6a8', 'pelo'),
    'lobo': ('dde2e2', 'ffffff', '9aa6ac', 'lomo'), 'puma': ('b88a5a', 'f0e6d8', '8a5e36', 'pelo'), 'elefante': ('8a8580', 'a39e98', '5a5550', 'arrugas'),
    'rinoceronte': ('7d7872', '9a958d', '4c4743', 'placas'), 'morsa': ('b48469', 'd8b096', '84543e', 'arrugas'), 'serpiente': ('cbb584', 'eadcb4', '6a5030', 'rombos')}


def rosetas(x, y, w=6, h=6, llena=False):
    """Aros rotos en tresbolillo (coordenadas finas)."""
    f = y // h; u, v = (x + (f % 2) * (w // 2)) % w, y % h; n = H((x + (f % 2) * (w // 2)) // w, f, 21)
    aro = (u in (0, 3) and v in (1, 2)) or (v in (0, 3) and u in (1, 2)); return aro and not (u == int(n * 4) and v in (0, 3))


def piel(o):
    k = o[5:]; c, cl, os_, dib = PIELES[k]; d = D(c, cl, os_)
    if k == 'serpiente':    # muda en ese
        d.trazo([(12.6, 2.6), (6, 3), (4, 6.4), (8, 8), (12, 9.6), (10.4, 13), (3.4, 13.4)], 4.2, 1.2, 0, 4.2).tinta(lambda x, y, z: (x + y) % 8 < 2 and (x - y) % 6 in (0, 1, 2), 2, True).toca(lambda x, y, z: (x + y) % 2 == 0 and (x - y) % 4 == 0, -1, True); return d.punto(12, 2, '16121a')
    d.pix(PIEL); d.tope[0] = 2.2; pelo = lambda s: (lambda x, y, z: H(x, y // 3, s) > .8)
    f = dict(rayas=lambda x, y, z: (y + abs(x - 15.5) * .35 + H(x // 3, y // 9, 4)) % 5.2 < 1.7 and abs(x - 15.5) > 1.2 and H(x // 5, y // 5, 7) > .12, rosetas=lambda x, y, z: rosetas(x, y) and 3 < y < 28,
             motas=lambda x, y, z: (x + (y // 4 % 2) * 2) % 5 < 2 - (H(x // 5, y // 4, 3) > .6) and y % 4 < 2 and H(x // 5, y // 4, 5) > .15 and 3 < y < 28, pecas=lambda x, y, z: H(x, y, 5) > .88,
             melena=lambda x, y, z: y < 9 + 3 * H(x, 1, 2), lomo=lambda x, y, z: abs(x - 15.5) < 2 + 2 * H(1, y // 2, 4), pelo=lambda x, y, z: False, arrugas=lambda x, y, z: False, placas=lambda x, y, z: False)[dib]
    d.tinta(f, 2, True)
    if dib == 'arrugas':
        d.toca(lambda x, y, z: (y + int(2.5 * H(x // 4, y // 5, 3))) % 4 == 0 and H(x // 3, y, 6) > .2, -1, True).toca(lambda x, y, z: x % 5 == 0 and H(x, y // 4, 2) > .7, -1, True)
    elif dib == 'placas':
        d.toca(lambda x, y, z: (y in (10, 11, 21) or x in (15,)) or ((x + y) % 5 == 0 and (x - y) % 5 == 0), -1, True).toca(lambda x, y, z: y in (12, 22) or x == 16, 1, True)
    else:
        d.toca(pelo(8), -1, True).toca(pelo(9), 1, True)
        if dib in ('pelo', 'melena', 'lomo'):
            d.toca(lambda x, y, z: 13 <= x <= 18 and 7 < y < 24 and H(x, y // 2, 3) > .5, -1, True)
    return d


for _i in PIELES:
    ico('piel_' + _i)(piel)


@ico('piel_curtida_polar', 'piel_curtida_sabana', 'escamas_curtidas', 'piel_curtida_gruesa')
def _(o):       # rollo de cuero atado
    c, cu, dib = {'piel_curtida_polar': ('e6ecee', '7a4e28', 'pelo'), 'piel_curtida_sabana': ('dba85c', '7a3a1c', 'motas'), 'escamas_curtidas': ('667a3e', '4a3018', 'escamas'), 'piel_curtida_gruesa': ('8f877e', '3e342c', 'placas')}[o]
    d = D(c, cu, c).poli([(1.4, 6), (11, 2), (14.8, 8), (5, 13.6)], 0).elipse(4, 9.6, 3.1, 4.1, 2, -20).pix(["#.", ".#", "#."], 3, 8).pix(["-"], 0, 0)
    d.toca({'pelo': lambda x, y, z: z == 0 and H(x, y, 3) > .7, 'motas': lambda x, y, z: z == 0 and H(x, y, 9) > .8, 'escamas': lambda x, y, z: z == 0 and (x + (y % 2) * 2) % 3 == 0, 'placas': lambda x, y, z: z == 0 and (x + y) % 4 == 0}[dib], -1)
    return d.trazo([(8.6, 2.6), (11.4, 10.6)], 1.5, 1.5, 1).pix(["1"], 12, 10)


PLUMAS = dict(aguila=('6e4c2c', 'f1ead8', 'banda'), avestruz=('f4f0e8', 'cfc8bc', 'rizada'), buho=('a8763e', '5a3a20', 'barras'), cisne=('fbfbf8', 'c8ccd2', 'liso'), condor=('24222a', 'eceae4', 'punta'),
              flamenco=('f48aa4', 'c84a6e', 'punta_osc'), tucan=('1c1c22', 'ee7d1d', 'base'), pavo_real=('2f9a5a', '1a50c0', 'ojo'))


def pluma(o):
    c, c2, m = PLUMAS[o[6:]]; can = 'e8dcc0' if m != 'liso' else 'c8b48a'
    if m == 'ojo':
        d = D(c, 'e0b03c', c2, '1c8a86').trazo([(1.6, 14.6), (9, 7)], 1.1, 1.1, 1).trazo([(5, 11), (10, 6)], 3.4, 5, 0).elipse(11, 5, 4.4, 4.4, 0).elipse(11.2, 4.8, 3.2, 3.2, 1).elipse(11.5, 4.6, 2.3, 2.3, 3).pix(["22", "22"], 11, 4)
        return d.toca(lambda x, y, z: z == 0 and (x - y) % 3 == 0, -1)
    ancho = 5.6 if m == 'rizada' else 4.6
    d = D(c, c2, can).trazo([(1.4, 14.6), (6, 10)], 1.2, 1.2, 2)
    if m == 'rizada':
        d.trazo([(4.6, 11.4), (8, 6.4), (12.6, 4), (13.4, 7.4)], 3.4, 2.6, 0, 6).toca(lambda x, y, z: z == 0 and (x + y) % 3 == 0, -1)
    else:
        d.trazo([(4, 12), (8, 7), (13.2, 2.6)], 2.4, 2.6, 0, 5.6)
    d.toca(lambda x, y, z: z == 0 and (x + y) in (30, 31) and False, 0, True)
    d.toca(lambda x, y, z: z == 0 and (x if x + y < 31 else y) % 3 == 0, -1, True).toca(lambda x, y, z: z == 0 and x + y in (30, 31) and m != 'rizada', 2, True)
    if m != 'rizada':
        for x, y in ((13, 11), (12, 11), (21, 16), (21, 17)):      # dos cortes en las barbas
            d.z[y, x] = -1
    f = dict(banda=lambda x, y: x - y > 8 and False or (x - y) in (6, 7), rizada=lambda x, y: False, barras=lambda x, y: (x - y) % 4 == 0, liso=lambda x, y: False, punta=lambda x, y: x - y < -3, punta_osc=lambda x, y: x - y > 7, base=lambda x, y: x - y < -4)[m]
    if m == 'banda':
        f = lambda x, y: x - y < -1
    return d.tinta(lambda x, y, z: z == 0 and f(x, y), 1)


for _i in PLUMAS:
    ico('pluma_' + _i)(pluma)


@ico('colmillo_jabali')
def _(o):
    return D('f0e4c6', 'a88a5a').trazo([(4, 13.4), (10.4, 12), (13, 7), (11.6, 2)], 4.6, 1, 0, 3.6).tinta(lambda x, y, z: x < 5, 1)


@ico('colmillo_morsa')
def _(o):
    return D('f2e8d0', 'b89a70').trazo([(11.6, 2.8), (10, 7.6), (4, 14.2)], 4.8, 1.2, 0, 3.6).tinta(lambda x, y, z: y < 4, 1).toca(lambda x, y, z: x + y == 14, -1)


@ico('colmillo_narval')
def _(o):
    return D('f2ead6', 'b8a888').trazo([(2.6, 13.4), (14.4, 1.6)], 4.2, 1, 0).toca(lambda x, y, z: (2 * x - y) % 7 in (0, 1), -2, True).toca(lambda x, y, z: (2 * x - y) % 7 == 2, 1, True)


@ico('garra_oso_hormiguero')
def _(o):
    return D('4a423a', '8a7a62').trazo([(4, 3.6), (9.6, 4), (12.4, 8), (10.6, 14)], 5.4, 1, 0, 3.8).tinta(lambda x, y, z: x < 5, 1).toca(lambda x, y, z: z == 0 and x + 1 == y + 5, 1)


@ico('diente_castor')
def _(o):
    return D('ec8a26', 'f8ecd2').poli([(4.6, 1.6), (10.6, 2), (11.4, 8), (9, 14.6), (6.4, 14), (5, 8)], 0).tinta(lambda x, y, z: x >= 9 and y > 3, 1).toca(lambda x, y, z: x == 6 and 3 < y < 10, 1)


@ico('diente_tiburon')
def _(o):
    return D('f6f4ee', '8e8a84').poli([(8, 14.8), (2.6, 5.6), (13.6, 5.6)], 0).poli([(1.6, 2), (6, 2), (8, 3.6), (10, 2), (14.4, 2), (13.4, 6.4), (2.6, 6.4)], 1).toca(lambda x, y, z: z == 0 and x in (4, 11) and y % 2 == 0, -1)


@ico('asta_alce')
def _(o):       # palmeada, como una mano abierta
    return D('d8c092', '8a6a44').pix(["................", "..0....0...0....", "..00..00..00..0.", "0..0..00..00.00.", "00.00.000.00.00.", ".0.000000000000.", ".00.0000000000..", "..0000000000000.", "..000000000000..", "...0000000000...", "....00000000....", "....0000000.....", "...0000.........", "..000...........", ".111............", ".11............."]).toca(lambda x, y, z: z == 0 and 5 < y < 10 and (x - y) % 4 == 0, -1)


@ico('asta_ciervo')
def _(o):       # percha con puntas
    return D('8e6c46', 'ece0c6').trazo([(4, 14.6), (6.4, 9), (11, 6.4), (12.4, 1.4)], 2.4, 1.2, 0, 2.2).trazo([(5.4, 11), (1.8, 8.4)], 1.7, 1, 0).trazo([(7.4, 8.4), (5.4, 3.4)], 1.7, 1, 0).trazo([(11, 6.4), (15, 4.6)], 1.6, 1, 0).tinta(lambda x, y, z: (x, y) in ((1, 8), (2, 8), (5, 3), (5, 4), (12, 1), (12, 2), (14, 4), (15, 4), (14, 5)), 1)


@ico('asta_reno')
def _(o):       # larga y curvada hacia delante, con la pala abajo
    return D('d0bc92', '8a7048').pix(["................", "........0000....", ".....00000000.0.", "....000.....000.", "...000..0....00.", "...00..00.......", "..000.00........", "..00000.........", "..000....00.....", "..00...000......", "..00..00........", "..0000000..00...", "..00000000000...", "...00..000000...", "..11............", "..11............"])


@ico('escama_cocodrilo', 'escama_komodo')
def _(o):       # cocodrilo: una placa con quilla; komodo: trozo de piel granulada
    if 'coco' in o:
        d = D('66803a', '94a858', '3a4a20').poli([(1.4, 4), (6, 1.4), (14, 2.4), (14.8, 9), (12, 14), (4, 14.6), (1.6, 10)], 2)
        for cx, cy in ((4.6, 5), (8.4, 4.4), (12.2, 5), (4.2, 8.8), (8, 8.6), (11.8, 9), (5.6, 12.2), (9.4, 12.4)):
            d.poli([(cx - 1.7, cy - 1.5), (cx + 1.7, cy - 1.5), (cx + 1.6, cy + 1.6), (cx - 1.6, cy + 1.6)], 0).trazo([(cx, cy - 1), (cx, cy + 1)], .9, .9, 1)
        return d
    d = D('7e785e', 'a49e80', '4a4636').pix(["..22222222......", ".2110211022.....", ".20020020022....", "221102110211022.", "200200200200202.", ".21102110211022.", ".200200200200202", ".22110211021102.", "..2002002002002.", "..221102110211022", "...20020020020022", "...2211021102112", "....2220022002.", "......22.22.22.."], 0, 1)
    d.plano = {0, 1, 2}; d.liso = {2}; return d


@ico('escama_pangolin')
def _(o):       # como hoja de alcachofa
    return D('8c6c42', 'c09a62').poli([(8, 14.8), (3, 11), (1.8, 6), (4.6, 2), (11.4, 2), (14.2, 6), (13, 11)], 0).tinta(lambda x, y, z: y > 11, 1).toca(lambda x, y, z: x in (5, 8, 10) and 3 < y < 11, -1)


@ico('trozo_caparazon')
def _(o):
    d = D('8a7040', 'c0a468', '40321e').poli([(1.4, 7), (4, 3), (9, 1.4), (14, 4), (15, 9), (12.6, 11), (12, 14), (8.4, 12.8), (5, 14.4), (3, 11)], 2)
    for cx, cy, r in ((8, 7.6, 3), (4, 5.6, 2), (3.9, 9.8, 1.8), (8, 3, 1.9), (12, 5, 2), (12.2, 9, 1.7), (9.6, 11.6, 1.5), (6, 12.2, 1.3)):
        d.poli([(cx + r * math.cos(a * math.pi / 3), cy + r * .92 * math.sin(a * math.pi / 3)) for a in range(6)], 0).elipse(cx, cy, r * .42, r * .42, 1)
    return d


@ico('quitina')
def _(o):       # caparazon de insecto partido
    return D('7e4224', 'b87a48').elipse(8, 8, 6.6, 5.4, 0, -30).toca(lambda x, y, z: x + y == 15, -2).toca(lambda x, y, z: x + y in (11, 19), -1).pix(["1", "11"], 5, 5).pix(["1"], 9, 5).pix(["--", "-"], 1, 1)


@ico('puas_erizo')
def _(o):
    d = D('6a4a30', 'f4e8cc', '8a6a48')
    for x0, x1, y1 in ((5, 1, 6), (11, 15, 6), (6, 4.4, 2), (10, 11.6, 2), (8, 8, .6)):
        d.trazo([(x0, 12), (x1, y1)], 2.6, 1.1, 1)
    d.tinta(lambda x, y, z: y > 6, 2).tinta(lambda x, y, z: y in (5, 6) and False, 0).elipse(8, 12, 5.6, 2.9, 0); return d.toca(lambda x, y, z: z == 0 and (x + y) % 3 == 0, -1)


@ico('pua_puercoespin')
def _(o):
    return D('f2ece2', '342c2a').trazo([(1.8, 14.2), (14.6, 1.4)], 2.9, 1, 0, 2.9).tinta(lambda x, y, z: (x - y + 16) // 4 % 2 == 0, 1)


@ico('bigote_nutria')
def _(o):       # manojo atado con un cordel
    d = D('f0e8d6', 'b0603a')
    for a, b, c in (((2, 2), (6, 9), (7, 15)), ((5.4, .8), (7.4, 8), (7.6, 15)), ((9, .8), (8.6, 8), (8.4, 15)), ((12.4, 1.6), (9.6, 8.4), (9, 15)), ((15, 4), (10.4, 9.4), (9.6, 15))):
        d.trazo([a, b, c], 1, 1, 0)
    return d.caja(6, 9, 10, 11, 1)


@ico('aguijon_escorpion')
def _(o):
    return D('dc9a3c', '2a1c10', 'f4cc74').elipse(5.4, 10.4, 4.2, 4, 0).elipse(8.6, 7.4, 3, 2.8, 0).trazo([(9.4, 6.6), (13, 6), (13.6, 1.8)], 3, 1, 1).pix(["2", "2"], 3, 9)


@ico('gelatina_medusa')
def _(o):
    d = D('b8c4f4', 'ee9ccc').trazo([(5, 9), (4.4, 14.6)], 1.4, 1, 1).trazo([(8, 9), (8.6, 14)], 1.6, 1, 1).trazo([(11, 9), (11.4, 14.8)], 1.4, 1, 1).poli([(1.6, 9.6), (2, 6), (4.6, 2.6), (8, 1.6), (11.4, 2.6), (14, 6), (14.4, 9.6)], 0)
    return d.toca(lambda x, y, z: z == 0 and y == 8 and x % 2 == 0, -1).pix(["w"], 5, 4).elipse(7, 6.6, 1.1, .8, 1).elipse(9.4, 6.6, 1.1, .8, 1).elipse(8.2, 5.2, 1.1, .8, 1)


@ico('pinza_cangrejo')
def _(o):
    return D('d24e2a', '2a1614', 'f0a07a').trazo([(2.4, 14), (5.4, 11)], 3, 3, 0).elipse(7, 8.6, 4.6, 4.2, 0).trazo([(6, 6), (8, 2.4), (13, 1.8)], 4, 1.2, 0).trazo([(10, 9.4), (13.6, 7.8), (13.8, 4.4)], 3.4, 1.1, 0).tinta(lambda x, y, z: (x > 11 and y < 4) or (x > 12 and y < 6), 1).pix(["2", "2"], 5, 7)


@ico('caca_wombat')
def _(o):       # si: es un cubo
    d = D('94704a', '6e5034', '4e3824').pix([
        "................", "......0000......", "....00000000....", "..000000000000..", ".00000000000000.", ".11000000000022.", ".11110000002222.", ".11111100222222.",
        ".11111112222222.", ".11111112222222.", ".11111112222222.", ".11111112222222.", "..111111222222..", "....11112222....", "......1122......"])
    d.plano = {0, 1, 2}; return d.toca(lambda x, y, z: H(x, y, 7) > .84, -1).toca(lambda x, y, z: H(x, y, 17) > .88, 1)


@ico('guano')
def _(o):
    return D('6e5a46', 'd8d0bc').elipse(8, 11.6, 6.6, 2.9, 0).elipse(7.6, 8.8, 4.6, 2.8, 0).elipse(8.4, 6, 2.6, 2.6, 0).pix(["1"], 9, 3).tinta(lambda x, y, z: H(x, y, 12) > .84, 1).toca(lambda x, y, z: y in (8, 11) and H(x, y, 2) > .3, -1)


@ico('lana_yak')
def _(o):       # mechon largo atado arriba
    d = D('5e483a', 'c89a5a').pix(["......0000......", ".....000000.....", "......0000......", "......1111......", ".....000000.....", "....00000000....", "...0000000000...", "..000000000000..", "..0000000000000.", ".00000000000000.", ".00000000000000.", ".00.00000000.00.", ".0..000.0000..0.", "....00...00.....", "....0....0......"])
    return d.toca(lambda x, y, z: z == 0 and y > 4 and (x + y // 4) % 3 == 0, -1).toca(lambda x, y, z: z == 0 and y > 4 and (x + y // 4) % 3 == 1 and x < 9, 1)


@ico('seda_cueva')
def _(o):       # madeja
    d = D('f0ece2', 'c8c0ac').elipse(8, 7.4, 6.2, 5, 0, -20).trazo([(12, 10), (14, 13.4), (10, 14.4)], 1.2, 1.1, 0)
    return d.toca(lambda x, y, z: (x + 2 * y) % 5 == 0 and y < 12, -1).toca(lambda x, y, z: (2 * x - y) % 7 == 0 and x > 7 and y < 12, -1)


@ico('nido_salangana')
def _(o):       # cuenco blanquecino
    return D('ece0c6', 'a8946c', 'c8b48e').poli([(1.4, 6.6), (14.6, 6.6), (12.8, 11.6), (9.6, 14), (6.4, 14), (3.2, 11.6)], 0).elipse(8, 6.6, 6.8, 2.6, 2).elipse(8, 6.8, 5, 1.6, 1).toca(lambda x, y, z: z == 0 and (y + x // 3) % 2 == 0, -1)


@ico('tinta_pulpo')
def _(o):       # frasco
    return D('c8dce4', '2a2440', 'a8743e').elipse(8, 10, 5.4, 4.9, 0).caja(6, 3, 9, 6, 0).elipse(8, 10.4, 4.2, 3.6, 1).caja(6, 1, 9, 2, 2).pix(["w", "w"], 5, 8).toca(lambda x, y, z: z == 1 and y == 8, 2)


# ---------------------------------------------------------------- armas y herramientas
PALO = '7a5230'


@ico('hacha_castor')
def _(o):       # dos incisivos naranjas atados a un palo
    return D(PALO, 'f08a22', 'c8b088').trazo([(2, 14), (11.4, 4.6)], 2.1, 2.1, 0).poli([(6.4, 4.4), (9.4, 1), (14.6, 1.8), (15, 6.8), (11.6, 9.6), (10, 7)], 1).tinta(lambda x, y, z: z == 1 and (x > 13 or y < 2), 1).pix(["2", ".2", "..2"], 8, 4).toca(lambda x, y, z: z == 1 and x + y == 14, -1)


@ico('daga_tiburon')
def _(o):       # hoja con dientes a los lados
    d = D('5e4630', 'c8d2da', 'fbf8f0', 'd0a040').trazo([(6, 10), (14.4, 1.6)], 2.9, 1.6, 1)
    for k in range(5):
        a = 12.6 + k * 3; d.fino(["222", ".22", "..2"], int(a) + 1, int(27 - a) - 7).fino(["2..", "22.", "222"], int(a) + 1, int(32 - a))
    d.liso.add(2); d.plano.add(2); return d.trazo([(1.6, 14.4), (5, 11)], 2.1, 2.1, 0).trazo([(3, 8.6), (7.6, 13.2)], 1.7, 1.7, 3)


@ico('arpon_morsa')
def _(o):       # punta de colmillo con lengueta y cuerda
    return D(PALO, 'f2e8d0', 'b0482e').trazo([(1.6, 14.4), (10.4, 5.6)], 1.9, 1.9, 0).trazo([(9.4, 6.6), (14.8, 1.2)], 3.6, 1, 1).trazo([(11, 7), (13.4, 8.6)], 1.8, 1, 1).trazo([(9, 5), (7.4, 2.6)], 1.8, 1, 1).pix(["2.", ".2"], 7, 7).pix(["2"], 6, 9)


@ico('cana_nutria', 'cana_nutria_lanzada')
def _(o):
    d = D(PALO, 'eeeade', 'c8b088', '9aa2aa').trazo([(1.8, 14.4), (13.6, 2.4)], 2, 1.2, 0).pix(["2.", ".2"], 3, 11); d.liso.add(1)
    if o.endswith('lanzada'):
        return d
    return d.trazo([(14.4, 2.6), (14.4, 10)], 1, 1, 1).pix([".3", ".3", "3."], 13, 10).pix(["3"], 12, 11)


@ico('flecha_aguila')
def _(o):
    d = D(PALO, 'b4bcc4', '7a5632', 'f6f0e0').trazo([(2.6, 13.4), (12, 4)], 1.1, 1.1, 0).poli([(15.4, .6), (9.4, 3.4), (11.4, 4.6), (12.6, 6.6)], 1)
    return d.poli([(1, 12), (3.6, 9.4), (6, 9.4), (4, 12)], 2).poli([(4, 15), (6.6, 12.4), (6.6, 10), (4, 12)], 2).tinta(lambda x, y, z: z == 2 and x - y < -10 and x + y < 28 or z == 2 and x + y > 30 and y > 27, 3, True).toca(lambda x, y, z: z == 2 and (x if x + y < 31 else y) % 2 == 0, -1, True)


@ico('escudo_caparazon')
def _(o):
    d = D('5c4a2c', 'a88a50', 'c8aa6a').poli([(8, .8), (13.4, 3), (14.8, 8), (13, 12.6), (8, 15.4), (3, 12.6), (1.2, 8), (2.6, 3)], 0)
    d.pix(["..111..", ".11111.", ".12211.", ".11111.", "..111.."], 4, 5).pix(["111", "11."], 4, 2).pix(["111", ".11"], 9, 2).pix(["1", "1", "1"], 2, 6).pix(["1", "1", "1"], 13, 6).pix(["11.", "111"], 4, 11).pix([".11", "111"], 9, 11)
    return d


@ico('silbato')
def _(o):
    return D('d8ac44', '4a3420', 'b03a2e').trazo([(12.6, 6), (14.6, 11), (12, 14)], 1.1, 1.1, 2).poli([(1.2, 4), (10, 4), (10, 7.6), (1.2, 7.6)], 0).elipse(10, 8.4, 4.6, 4.6, 0).elipse(10, 8.6, 1.8, 1.8, 1).pix(["11"], 5, 4)


@ico('collar')
def _(o):
    d = D('b83a2c', 'f0c440', '5a4a4a').elipse(8, 6.8, 6.6, 5.2, 0); x, y = D.malla(); d.borra(((x - 8) / 4.6) ** 2 + ((y - 6.2) / 3.2) ** 2 <= 1)
    return d.pix(["2"], 3, 9).pix(["2"], 12, 9).elipse(8, 12.6, 2.4, 2.6, 1).punto(8, 13, '5a3a10')


@ico('jaula')
def _(o):
    d = D('9298a2', '8a5e36', '565c68').trazo([(6.4, 2.4), (8, .8), (9.6, 2.4)], 1.1, 1.1, 0).poli([(2.4, 6.6), (4, 3.4), (8, 1.8), (12, 3.4), (13.6, 6.6)], 0).caja(2, 6, 13, 12, 2).caja(1, 13, 14, 14, 1).pix(["0..0..0..0..0"[:12]], 2, 6)
    for x in (2, 5, 8, 11, 13):
        d.caja(x, 6, x, 12, 0)
    for x in (3, 4, 6, 7, 9, 10, 12):
        d.caja(x, 7, x, 11, -1)
    return d.caja(2, 9, 13, 9, 0)


@ico('prismaticos')
def _(o):
    d = D('44444e', '9adcf0', 'c88a40', '2c2c34').trazo([(2.6, 13), (6.4, 4.4)], 4.6, 3.4, 0).trazo([(13.4, 13), (9.6, 4.4)], 4.6, 3.4, 0).caja(6, 6, 9, 8, 0).pix(["2222", "2222"], 4, 1).pix(["2222", "2222"], 8, 1).pix(["--"], 7, 1).pix(["--"], 7, 2)
    return d.elipse(3, 12.4, 2.9, 2.9, 3).elipse(13, 12.4, 2.9, 2.9, 3).elipse(3, 12.4, 1.9, 1.9, 1).elipse(13, 12.4, 1.9, 1.9, 1).pix(["w"], 2, 11).pix(["w"], 12, 11).pix(["22"], 7, 7)


@ico('guante_cetreria')
def _(o):
    d = D('94602e', '5e3a1e', 'd8b078').trazo([(5, 7.6), (4.4, 2.6)], 2.3, 2, 0).trazo([(7.2, 7), (7.2, 1.4)], 2.3, 2, 0).trazo([(9.4, 7), (9.8, 2)], 2.3, 2, 0).trazo([(11, 9.6), (14, 6)], 2.8, 2.2, 0).poli([(3.4, 6), (11, 6), (12, 10), (10.6, 12), (4, 12)], 0).poli([(3, 11), (11.6, 11), (12.4, 15), (2.4, 15)], 1)
    return d.pix(["2.2.2.2"], 4, 12).toca(lambda x, y, z: z == 0 and x in (6, 8) and 2 < y < 8, -1)


@ico('cuaderno')
def _(o):       # tapa verde con una huella
    d = D('3c8a44', 'f2ead4', 'c8963c', 'efe0b4').poli([(3, 13), (13.6, 13), (13.6, 15), (3, 15)], 1).caja(12, 3, 13, 14, 1).poli([(2, 1), (12, 1), (12, 13.4), (2, 13.4)], 0).caja(2, 1, 3, 13, 0).toca(lambda x, y, z: z == 0 and x == 3, -1).pix(["2", "2", "2"], 12, 6)
    return d.pix([".3.3.", "3...3", ".333.", ".333."], 5, 4).pix(["22"], 6, 10)


# ---------------------------------------------------------------- armaduras (a juego con las de armaduras_hd)
CASCO = ["................", "................", "................", "....00000000....", "...0000000000...", "..000000000000..", "..000000000000..", "..000000000000..", "..000......000..", "..000......000..", "..00........00..", "................"]
PETO = ["................", "..000......000..", ".00000....00000.", "0000000..0000000", "0000000000000000", "0000000000000000", "00.0000000000.00", "...0000000000...", "...0000000000...", "...0000000000...", "...0000000000...", "...0000000000...", "...0000000000...", "....00000000....", "................"]
PANTALON = ["................", "...0000000000...", "...0000000000...", "...0000000000...", "...0000000000...", "...0000000000...", "...0000..0000...", "...0000..0000...", "...000....000...", "...000....000...", "...000....000...", "...000....000...", "...000....000...", "...000....000...", "................"]
BOTAS = ["................", "................", "................", "...000....000...", "...000....000...", "...000....000...", "...000....000...", "...000....000...", "...000....000...", "..0000....0000..", ".00000....00000.", ".00000....00000.", ".11111....11111.", "................"]


@ico('casco_polar', 'peto_polar', 'pantalon_polar', 'botas_polar')
def _(o):       # craneo de oso polar y piel blanca con cuero
    p = o.split('_')[0]; d = D('f0f4f4', '8a5a34', '2a2430', 'e4b8ae', 'c8d4da')
    if p == 'casco':
        d.elipse(3.6, 3.6, 2.4, 2.4, 0).elipse(12.4, 3.6, 2.4, 2.4, 0).pix(["3"], 3, 3).pix(["3"], 12, 3).poli([(1.6, 8), (3, 4), (8, 2.4), (13, 4), (14.4, 8), (14.4, 13), (11, 13), (11, 10), (5, 10), (5, 13), (1.6, 13)], 0).pix(["e", "e"], 5, 5).pix(["e", "e"], 10, 5)
        return d.elipse(8, 8.4, 2.9, 2.4, 4).pix(["ee"], 7, 6).pix(["w.w", ], 7, 10).pix(["w"], 6, 10).pix(["1", "1"], 2, 11).pix(["1", "1"], 13, 11)
    d.pix({'peto': PETO, 'pantalon': PANTALON, 'botas': BOTAS}[p]); d.tope[0] = 3; d.toca(lambda x, y, z: H(x, y // 2, 3) > .74, -1)
    if p == 'peto':
        return d.pix(["444444", ".4444."], 5, 3).pix(["1111111111"], 3, 10).pix(["2"], 8, 10).pix(["1", "1", "1"], 8, 6)
    if p == 'pantalon':
        return d.pix(["1111111111"], 3, 2).pix(["2"], 8, 2).pix(["444"], 3, 12).pix(["444"], 10, 12)
    return d.pix(["4444", "4444"], 2, 3).pix(["4444", "4444"], 10, 3).pix(["111"], 3, 7).pix(["111"], 10, 7)


@ico('casco_sabana', 'peto_sabana', 'pantalon_sabana', 'botas_sabana')
def _(o):       # leon: melena, piel moteada y colmillos
    p = o.split('_')[0]; d = D('e0ac58', '7a4420', '2a1a14', 'f6ecd4', 'a8622a')
    if p == 'casco':
        d.elipse(8, 7.6, 7.6, 7, 1).toca(lambda x, y, z: (x * 3 + y * 2) % 5 == 0, 1).toca(lambda x, y, z: (x * 3 + y * 2) % 5 == 2, -1).pix(["00"], 3, 2).pix(["00"], 11, 2).poli([(3.4, 7), (5, 3.6), (11, 3.6), (12.6, 7), (12.2, 13.6), (10.6, 13.6), (10.6, 10), (5.4, 10), (5.4, 13.6), (3.8, 13.6)], 0)
        return d.pix(["e", "e"], 5, 6).pix(["e", "e"], 10, 6).pix(["3333", ".22."], 6, 7).pix(["w..w", "w..w"], 6, 9).borra((lambda a: a)(np.array([[y > 21 and 11 < x < 20 for x in range(32)] for y in range(32)])))
    d.pix({'peto': PETO, 'pantalon': PANTALON, 'botas': BOTAS}[p]); d.tope[0] = 3;  d.tinta(lambda x, y, z: z == 0 and (x * 3 + y * 5) % 8 == 0 and y > 4, 2)
    if p == 'peto':
        return d.pix(["111", "1111"], 2, 1).pix([".111", "1111"], 10, 1).pix(["w.ww.w", "..ww.."], 5, 5).pix(["4444444444"], 3, 11).pix(["3"], 7, 11)
    if p == 'pantalon':
        return d.pix(["4444444444"], 3, 1).pix(["33"], 7, 1).pix(["444"], 3, 9).pix(["444"], 10, 9)
    return d.pix(["1111", "1111"], 2, 3).pix(["1111", "1111"], 10, 3).pix(["3.3"], 1, 11).pix(["3.3"], 10, 11)


@ico('casco_escamas', 'peto_escamas', 'pantalon_escamas', 'botas_escamas')
def _(o):       # cocodrilo
    p = o.split('_')[0]; d = D('66803a', 'd8cc98', '2a2a1c', 'f6f2e0', 'e0b83c', '4a5e2a'); esc = lambda x, y, z: z == 0 and (x + (y // 2 % 2) * 2) % 4 == 0
    if p == 'casco':
        d.poli([(1.6, 9), (2.6, 4.6), (8, 2.8), (13.4, 4.6), (14.4, 9), (14.4, 14), (11, 14), (11, 10), (5, 10), (5, 14), (1.6, 14)], 0).toca(esc, -1).elipse(4.6, 3.8, 1.8, 1.8, 0).elipse(11.4, 3.8, 1.8, 1.8, 0).pix(["4e"], 4, 3).pix(["e4"], 10, 3).pix(["5", "5"], 7, 1).pix(["5"], 8, 1)
        return d.poli([(4.6, 6), (11.4, 6), (12, 9.6), (4, 9.6)], 0).pix(["e..e"], 6, 6).pix(["w.w.w.w"], 5, 9).pix([".w.w.w"], 5, 10)
    d.pix({'peto': PETO, 'pantalon': PANTALON, 'botas': BOTAS}[p]); d.tope[0] = 3; d.toca(esc, -1)
    if p == 'peto':
        d.pix(["111111", "111111", "111111", "111111", "111111", ".1111."], 5, 6).toca(lambda x, y, z: z == 1 and y % 2 == 0, -1); return d.pix(["5"], 1, 1).pix(["5"], 14, 1).pix(["3"], 0, 3).pix(["3"], 15, 3)
    if p == 'pantalon':
        return d.pix(["1111", "1111"], 6, 3).pix(["5555555555"], 3, 1).pix(["4"], 7, 1)
    return d.pix(["111", "111"], 3, 5).pix(["111", "111"], 10, 5).pix(["3.3.3"], 1, 12).pix(["3.3.3"], 10, 12)


@ico('casco_coloso', 'peto_coloso', 'pantalon_coloso', 'botas_coloso')
def _(o):       # rinoceronte y elefante
    p = o.split('_')[0]; d = D('8c8780', 'f2e8d0', '4a4640', 'c89a3c', '6a655e')
    if p == 'casco':
        d.poli([(1.6, 9), (2.8, 5), (8, 3.4), (13.2, 5), (14.4, 9), (14.4, 14.4), (10.6, 14.4), (10.6, 10.4), (5.4, 10.4), (5.4, 14.4), (1.6, 14.4)], 0).pix(["2", "2", "2"], 4, 11).pix(["2", "2", "2"], 11, 11).caja(3, 9, 12, 9, 3)
        return d.poli([(6, 9.4), (10, 9.4), (9.4, 4), (8, .4), (6.8, 4)], 1).pix(["4"], 3, 6).pix(["4"], 12, 6).trazo([(2.4, 6), (.8, 3)], 1.8, 1, 1).trazo([(13.6, 6), (15.2, 3)], 1.8, 1, 1)
    d.pix({'peto': PETO, 'pantalon': PANTALON, 'botas': BOTAS}[p]); d.tope[0] = 3
    if p == 'peto':
        return d.poli([(4, 5), (12, 5), (11, 10.6), (8, 13), (5, 10.6)], 4).pix(["33"], 7, 7).trazo([(1.8, 2.4), (.6, .6)], 1.6, 1, 1).trazo([(14.2, 2.4), (15.4, .6)], 1.6, 1, 1).pix(["3"], 5, 5).pix(["3"], 10, 5).toca(lambda x, y, z: z == 0 and y == 12, -1)
    if p == 'pantalon':
        return d.pix(["2222222222"], 3, 2).pix(["33"], 7, 2).pix(["444", "444"], 3, 8).pix(["444", "444"], 10, 8).toca(lambda x, y, z: z == 0 and y == 11, -1)
    return d.pix(["444", "444"], 3, 5).pix(["444", "444"], 10, 5).pix(["1111", "1111"], 1, 10).pix(["1111", "1111"], 11, 10)


@ico('botas_plumas')
def _(o):
    d = D('a8763e', 'faf4e6', '6e4c2c').pix(BOTAS); return d.pix(["1...", "11..", "111.", ".111", "..11"], 1, 2).pix(["...1", "..11", ".111", "111.", "11.."], 11, 2).pix(["222"], 3, 8).pix(["222"], 10, 8).pix(["1"], 0, 1).pix(["1"], 15, 1)


@ico('pescado_asado', 'pescado_ahumado')
def _(o):       # ensartado en un palo, o ahumado y atado por la cola
    if o == 'pescado_ahumado':
        d = D('8e5426', 'd09448', '5a3418', 'e8dcc0').elipse(9.4, 6.6, 6.2, 3.8, 0, -45).poli([(1, 9.4), (6, 9.6), (6.4, 15), (4, 13.6), (3.4, 12), (1.6, 11.6)], 0).trazo([(1.6, 14.6), (4.6, 11.6)], 1, 1, 3)
    else:
        d = D('d8924a', 'f6d490', PALO).trazo([(.8, 15.2), (15.2, .8)], 1.2, 1.2, 2).elipse(9, 7, 5.9, 3.7, 0, -45).poli([(2, 8.6), (6, 9.6), (7.4, 14), (4, 13), (3, 12)], 0)
    return d.tinta(lambda x, y, z: z == 0 and x + y > 16, 1).toca(lambda x, y, z: z == 0 and (x - y) % 4 == 0 and x + y < 19, -1).punto(12, 3, '16121a')


def icono(o):
    return ICONOS[o](o).imagen()


if __name__ == '__main__':
    import sys
    from pixel import hoja
    hoja([(o, icono(o)) for o in sorted(ICONOS)], sys.argv[1], 4, 11); print(len(ICONOS))
