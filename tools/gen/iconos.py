"""Iconos de inventario (v3): siluetas dibujadas a mano por regiones y sombreado automático de pixel-art.

Cada plantilla es de 16x16. Letras:
  1 2 3   regiones (material principal, secundario, tercero) que se sombrean por separado
  h s k   detalle sobre la región 1: brillo, sombra, oscuro          H S K igual sobre la región 2
  w       brillo blanco puntual                                     . vacío
El sombreado usa una rampa de 6 tonos por color (sombras hacia el azul/violeta, luces hacia el amarillo),
luz desde arriba a la izquierda, bisel en el borde de cada región y contorno oscuro de su propio color.
"""
import colorsys
import random
from PIL import Image

from pintura import hx


def _n(filas):
    filas = [f[:16].ljust(16, '.') for f in filas]
    return (filas + ['.' * 16] * 16)[:16]


VANILLA = True   # estilo de los objetos de Minecraft: pocos tonos, limpio, sin ruido


def rampa(base):
    """6 tonos: 0 contorno, 1 sombra fuerte, 2 sombra, 3 base, 4 luz, 5 brillo."""
    if VANILLA:
        r, g, b = [c / 255 for c in base[:3]]
        h, s, v = colorsys.hsv_to_rgb and colorsys.rgb_to_hsv(r, g, b)
        def t(dv, ds=0.0):
            vv = min(1, max(0, v * (1 + dv) if dv < 0 else v + (1 - v) * dv))
            ss = min(1, max(0, s + ds))
            rr, gg, bb = colorsys.hsv_to_rgb(h, ss, vv)
            return (int(rr * 255), int(gg * 255), int(bb * 255), 255)
        cont, somb, luz = t(-0.55, 0.08), t(-0.22, 0.04), t(0.28, -0.06)
        return [cont, somb, somb, t(0), luz, luz]
    r, g, b = [c / 255 for c in base[:3]]
    h, s, v = colorsys.rgb_to_hsv(r, g, b)
    out = []
    for k, (dv, ds, dh) in enumerate(((-0.62, 0.18, 0.07), (-0.4, 0.12, 0.05), (-0.2, 0.06, 0.025), (0, 0, 0),
                                       (0.16, -0.08, -0.02), (0.3, -0.16, -0.04))):
        # sombras: hacia azul/violeta (h≈0.7); luces: hacia amarillo (h≈0.14)
        objetivo = 0.7 if dh > 0 else 0.14
        hh = h + (objetivo - h) * abs(dh) * (1 if s > 0.08 else 0)
        vv = min(1, max(0, v + dv * (v if dv < 0 else (1 - v) + 0.15)))
        ss = min(1, max(0, s + ds * (1 if s > 0.05 else 0)))
        rr, gg, bb = colorsys.hsv_to_rgb(hh % 1, ss, vv)
        out.append((int(rr * 255), int(gg * 255), int(bb * 255), 255))
    return out


def pintar(plantilla, colores, decor=(), semilla=0):
    filas = _n(plantilla)
    rampas = [rampa(hx(c)) for c in colores] + [rampa(hx(colores[-1]))] * 3
    reg = [[None] * 16 for _ in range(16)]
    det = [[None] * 16 for _ in range(16)]
    for y, f in enumerate(filas):
        for x, ch in enumerate(f):
            if ch in '123':
                reg[y][x] = int(ch) - 1
            elif ch in 'hskw':
                reg[y][x] = 0
                det[y][x] = ch
            elif ch in 'HSK':
                reg[y][x] = 1
                det[y][x] = ch.lower()
    lleno = lambda x, y: 0 <= x < 16 and 0 <= y < 16 and reg[y][x] is not None
    misma = lambda x, y, r: lleno(x, y) and reg[y][x] == r
    # caja de cada región para el degradado
    cajas = {}
    for y in range(16):
        for x in range(16):
            r = reg[y][x]
            if r is not None:
                a = cajas.setdefault(r, [x, y, x, y])
                a[0], a[1], a[2], a[3] = min(a[0], x), min(a[1], y), max(a[2], x), max(a[3], y)
    tono = [[3] * 16 for _ in range(16)]
    for y in range(16):
        for x in range(16):
            r = reg[y][x]
            if r is None:
                continue
            x0, y0, x1, y1 = cajas[r]
            d = ((x - x0) / max(1, x1 - x0) + (y - y0) / max(1, y1 - y0)) / 2
            t = 3 + (1 if d < 0.3 else 0) - (1 if d > 0.72 else 0)
            if VANILLA:
                t = 3
                if not misma(x, y + 1, r) or not misma(x + 1, y, r):
                    t = 1
                elif not misma(x, y - 1, r) or not misma(x - 1, y, r):
                    t = 4
                if any(not lleno(x + dx, y + dy) for dx, dy in ((0, -1), (-1, 0), (0, 1), (1, 0))):
                    t = 0
                tono[y][x] = t
                continue
            if not misma(x, y - 1, r) or not misma(x - 1, y, r):
                t += 1
            if not misma(x, y + 1, r) or not misma(x + 1, y, r):
                t -= 1
            # contorno: borde con el vacío
            vac = [not lleno(x + dx, y + dy) for dx, dy in ((0, -1), (-1, 0), (0, 1), (1, 0))]
            if VANILLA and any(vac):
                t = 0
            elif vac[2] or vac[3]:
                t = 0
            elif vac[0] or vac[1]:
                t = 1
            # borde con otra región por abajo/derecha: línea de separación
            elif (lleno(x, y + 1) and reg[y + 1][x] != r) or (lleno(x + 1, y) and reg[y][x + 1] != r):
                t = min(t, 2)
            tono[y][x] = max(0, min(5, t))
    img = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
    px = img.load()
    for y in range(16):
        for x in range(16):
            r = reg[y][x]
            if r is None:
                continue
            t = tono[y][x]
            d = det[y][x]
            if d == 'h':
                t = min(5, t + 2)
            elif d == 's':
                t = max(1, t - 2)
            elif d == 'k':
                t = 0
            c = rampas[r][t]
            if d == 'w':
                c = (255, 255, 240, 255)
            px[x, y] = c
    rng = random.Random(semilla)
    for tipo, color, region in decor:
        decorar(px, reg, tono, tipo, rampa(hx(color)) if color else None, region, rampas, rng)
    return img


def decorar(px, reg, tono, tipo, rc, region, rampas, rng):
    """Dibujo del material encima, respetando el sombreado (usa el tono de cada píxel en la rampa del dibujo)."""
    dentro = lambda x, y: 0 <= x < 16 and 0 <= y < 16 and reg[y][x] == region and tono[y][x] > 0
    for y in range(16):
        for x in range(16):
            if not dentro(x, y):
                continue
            t = tono[y][x]
            pon = False
            if tipo == 'rayas':
                pon = (x + y // 2) % 4 == 0 or (not VANILLA and (x + y // 2) % 4 == 1 and y % 3 == 0)
            elif tipo == 'cebra':
                pon = (x + y // 3) % 3 == 0
            elif tipo == 'manchas':
                pon = (x * 5 + y * 3) % 7 == 0
            elif tipo == 'rosetas':
                cx, cy = x % 4, y % 4
                pon = (cx in (0, 2) and cy == 1) or (cy in (0, 2) and cx == 1) if (x // 4 + y // 4) % 2 == 0 else False
            elif tipo == 'pelo':
                pon = (not VANILLA and rng.random() < 0.16) or (VANILLA and (x * 3 + y * 5) % 11 == 0)
                if pon:
                    px[x, y] = rampas[region][min(5, t + 1)]
                    continue
            elif tipo == 'escamas':
                pon = y % 2 == 0 and (x + (y // 2) % 2) % (3 if VANILLA else 2) == 0
            elif tipo == 'remaches':
                if x % 4 == 1 and y % 4 == 1:
                    px[x, y] = rc[5]
                    if dentro(x + 1, y + 1):
                        px[x + 1, y + 1] = rc[2]
                continue
            elif tipo == 'marmol':
                pon = (not VANILLA and rng.random() < 0.12) or (x + 2 * y) % 9 == 0
            elif tipo == 'parrilla':
                pon = (x + y) % 4 == 0
            elif tipo == 'plumas':
                pon = (y - x % 2) % 3 == 0
            elif tipo == 'placas':
                pon = y % 3 == 0
            if pon:
                if VANILLA:   # dibujo más suave y fundido con el material, como en los objetos vanilla
                    b = rampas[region][max(1, min(4, t))]
                    c = rc[max(1, min(4, t))]
                    px[x, y] = tuple(int(b[k] * 0.2 + c[k] * 0.8) for k in range(3)) + (255,)
                else:
                    px[x, y] = rc[max(1, min(4, t))]


P = {k: _n(v) for k, v in {
    'piel': [
        "................",
        "..11........11..",
        ".1h11......11s1.",
        ".1h11111111111s.",
        "..111111111111..",
        "...1h11111111...",
        "...1111111111...",
        "...1111111111...",
        "...111111111s...",
        "...111111111s...",
        "..11111111111s..",
        ".11111.11.111s1.",
        ".1111..11..1111.",
        "..11...11...11..",
        ".......11.......",
        "................",
    ],
    'curtida': [
        "................",
        "................",
        "....1111111111..",
        "...1h1111111111.",
        "..1h111111111111",
        "..11111111111111",
        "..33313333333311",
        "..11131111111111",
        "..11131111111111",
        "..111311111111s1",
        "...1131111111s1.",
        "...22222222222..",
        "..2H22222222S2..",
        "...22222222222..",
        "................",
        "................",
    ],
    'pluma': [
        "..........1111..",
        ".........1hh111.",
        "........1h11111.",
        ".......1h11111..",
        "......1h11131...",
        ".....1h11131s...",
        "....1h11131s....",
        "....1h1131s.....",
        "...1h1131s......",
        "...11131s.......",
        "..22231s........",
        "..2232s.........",
        "...3............",
        "..3.............",
        ".3..............",
        "................",
    ],
    'carne': [
        "................",
        "................",
        ".....22222......",
        "...222111122....",
        "..22h11111112...",
        "..2h111111111...",
        ".22111s1111112..",
        ".211111111111233",
        ".21111111111123w3",
        ".2111111111s12333",
        "..211111111122..",
        "..22111111122...",
        "...222222222....",
        "................",
        "................",
        "................",
    ],
    'colmillo': [
        "................",
        "............11..",
        "...........1h1..",
        "..........1h11..",
        ".........1h11...",
        "........1h11s...",
        ".......1h11s....",
        "......1h111s....",
        ".....1h111s.....",
        "....1h111s......",
        "...2h111s.......",
        "..22211s........",
        "..2222s.........",
        "..222...........",
        "................",
        "................",
    ],
    'diente': [
        "................",
        "................",
        "...2222222222...",
        "..2H22222222S2..",
        "...1h11111111...",
        "...1h1111111s...",
        "....1h111111s...",
        "....1h11111s....",
        ".....1h1111s....",
        ".....1h111s.....",
        "......1h11s.....",
        "......1h1s......",
        ".......1s.......",
        ".......1........",
        "................",
        "................",
    ],
    'asta': [
        "................",
        ".1....1....1....",
        ".1h..1h...1h..1.",
        ".1h..1h..1h..1h.",
        "..1h.1h.1h..1h..",
        "..1111111111h...",
        "...1h11111111...",
        "....111111s1....",
        ".....11111s.....",
        "......111s......",
        "......11s.......",
        ".....22s........",
        ".....222........",
        "......2.........",
        "................",
        "................",
    ],
    'bellota': [
        "................",
        ".......3........",
        "......33........",
        "....22222222....",
        "...2H2H2H2H22...",
        "...2222222222...",
        "...2S2S2S2S22...",
        "....11111111....",
        "...1h11111111...",
        "...1h1111111s...",
        "...1h1111111s...",
        "....1h11111s....",
        ".....111111.....",
        "......1ss1......",
        ".......11.......",
        "................",
    ],
    'puas': [
        "................",
        "..1.....1....1..",
        "..1h...1h...1h..",
        "...1h..1h..1h...",
        "...1h..1h..1h...",
        "....1h.1h.1h....",
        "....1h.1h.1h....",
        ".....1h1h1h.....",
        ".....1h1h1h.....",
        "......22222.....",
        ".....2H2222.....",
        "......2222S.....",
        "................",
        "................",
        "................",
        "................",
    ],
    'caparazon': [
        "................",
        "................",
        ".....11111......",
        "...11h1111111...",
        "..1h11k1111k11..",
        "..1h1k1111k111..",
        ".11kk1111111kk1.",
        ".1h11k11111k1s1.",
        ".111111kkk111s1.",
        ".11111k111k11s1.",
        "..1111k111k1s1..",
        "..111111111s11..",
        "...1111111ss1...",
        ".....11111......",
        "................",
        "................",
    ],
    'escama': [
        "................",
        "................",
        "......1111......",
        "....11h11111....",
        "...1h1111111s...",
        "...1h1111111s...",
        "..1h111111111s..",
        "..1h111111111s..",
        "..1h111111111s..",
        "...1h1111111s...",
        "...1h111111ss...",
        "....11111sss....",
        "......1sss......",
        "................",
        "................",
        "................",
    ],
    'muda': [
        "................",
        "..........1111..",
        ".........1h1111.",
        "........1h111s1.",
        "........1h11s1..",
        ".......1h11s1...",
        "......1h11s1....",
        ".....1h11s1.....",
        "....1h11s1......",
        "...1h11s1.......",
        "..1h11s1........",
        ".1h11s1.........",
        ".1111s..........",
        "..11............",
        "................",
        "................",
    ],
    'tentaculo': [
        "................",
        "...........111..",
        "..........1h111.",
        ".........1h1111.",
        "........1h1111..",
        ".......1h111s...",
        "......1h111s....",
        ".....1h1112s....",
        "....1h1112s.....",
        "...1h1112s......",
        "...111222s......",
        "....1122s.......",
        ".....11s........",
        "......1.........",
        "................",
        "................",
    ],
    'tinta': [
        "................",
        "......3333......",
        "......3333......",
        ".......22.......",
        ".......22.......",
        ".....222222.....",
        "....2H11112S....",
        "...2h111111s2...",
        "...2h1111111s2..",
        "..2h11111111s2..",
        "..2h111111111S..",
        "..2h11111111sS..",
        "...2111111ss2...",
        "....22222222....",
        "................",
        "................",
    ],
    'grillo': [
        "................",
        ".1..........1...",
        "..1........1....",
        "...1......1.....",
        "....22222222....",
        "...2H22222222...",
        "..1112222222111.",
        ".1h1111111111s1.",
        "1.1h111111111s.1",
        "..11111111111s..",
        "..1s111111111s..",
        ".1..1ssssss1..1.",
        "1...1......1...1",
        "................",
        "................",
        "................",
    ],
    'gusano': [
        "................",
        "................",
        "..........111...",
        ".........1h1w1..",
        ".........1h111..",
        "........1h11s...",
        "...111..1h1s....",
        "..1h111.1h1s....",
        ".1h1s11111s.....",
        ".11s..1111s.....",
        "..1....11s......",
        "................",
        "................",
        "................",
        "................",
        "................",
    ],
    'bigote': [
        "................",
        "...............1",
        ".............11.",
        "...........11...",
        ".........11.....",
        ".......11.......",
        ".....11.........",
        "...11.........1.",
        "..1.........11..",
        "...........1....",
        ".........11.....",
        ".......11.......",
        ".....11.........",
        "...11...........",
        "..1.............",
        "................",
    ],
    'aguijon': [
        "................",
        "..111...........",
        ".1h111..........",
        ".1h1111.........",
        "..1111s.........",
        "...22222........",
        "....2H222.......",
        ".....22222......",
        "......2222S.....",
        ".......222S.....",
        "........23S.....",
        ".........33.....",
        ".........3......",
        "................",
        "................",
        "................",
    ],
    'hacha': [
        "................",
        "....11111.......",
        "...1hhh1111.....",
        "..1h11111111....",
        "..1h111111113...",
        "..1h11111113333.",
        "..1h1111113333..",
        "...1h1111s333...",
        "....11sss.33....",
        "........33......",
        ".......33.......",
        "......33........",
        ".....33.........",
        "....33..........",
        "...22...........",
        "..22............",
    ],
    'cana': [
        "................",
        "............33..",
        "...........33.1.",
        "..........33..1.",
        ".........33...1.",
        "........33....1.",
        ".......33.....1.",
        "......33......1.",
        ".....33.......1.",
        "....22........1.",
        "...22.........1.",
        "..22..........1.",
        ".22..........222",
        ".2...........2H2",
        ".............222",
        "................",
    ],
    'daga': [
        "................",
        "...........11...",
        "..........1h1...",
        ".........1h1s...",
        "........1h1s....",
        ".......1h1s.....",
        "......1h1s......",
        ".....1h1s.......",
        "..3.1h1s........",
        "..333s..........",
        "...23...........",
        "..2H23..........",
        ".2H2............",
        ".22.............",
        "................",
        "................",
    ],
    'arpon': [
        "................",
        "............111.",
        "...........1hh1.",
        "...........1h1s.",
        "..........1h1s..",
        ".........33s....",
        "........33......",
        ".......33.......",
        "......33........",
        ".....33.........",
        "....33..........",
        "...33...........",
        "..33............",
        ".22.............",
        ".2..............",
        "................",
    ],
    'flecha': [
        "................",
        "............111.",
        "...........1h11.",
        "...........1h1..",
        "..........33s...",
        ".........33.....",
        "........33......",
        ".......33.......",
        "......33........",
        ".....33.........",
        "..2.33..........",
        "..2H3...........",
        ".22H2...........",
        ".2222...........",
        "..2.............",
        "................",
    ],
    'bolsa': [
        "................",
        "......3333......",
        ".....3....3.....",
        ".....3....3.....",
        "...1111111111...",
        "..1h1111111111..",
        "..1h11222211s1..",
        "..1h12222221s1..",
        "..1h12H2222Ss1..",
        "..1h11222211s1..",
        "..11111111111s..",
        "..1111111111ss..",
        "...11111111ss...",
        "....11111111....",
        "................",
        "................",
    ],
    'escudo': [
        "................",
        "..111111111111..",
        "..1h1112211111..",
        "..1h1122221111..",
        "..1h1223322111..",
        "..1h2233332211..",
        "..122333333221..",
        "..1h2233332211..",
        "...1122332211...",
        "...1h12222111...",
        "....1h12211s....",
        ".....1h111s.....",
        "......1h1s......",
        ".......11.......",
        "................",
        "................",
    ],
    'casco': [
        "................",
        "................",
        "................",
        ".....111111.....",
        "...11h1111111...",
        "..1h111111111s..",
        "..1h1111111111..",
        "..1h11111111s1..",
        "..2222222222222.",
        "..2H2......2S2..",
        "..22........22..",
        "................",
        "................",
        "................",
        "................",
        "................",
    ],
    'peto': [
        "................",
        "..111......111..",
        ".2h1111..1111s2.",
        ".2h1111111111s2.",
        ".2h11111111111s2",
        ".22h111111111s22",
        "..2h11133111s2..",
        "...1h1133111s...",
        "...1h1111111s...",
        "...1h1133111s...",
        "...1h1133111s...",
        "...1111111111...",
        "...2222222222...",
        "................",
        "................",
        "................",
    ],
    'pantalon': [
        "................",
        "...2222222222...",
        "...2H22332222...",
        "...1h1111111s...",
        "...1h111111s1...",
        "...1h11..11s1...",
        "...1h11..1s11...",
        "...1h11..1s11...",
        "...1h11..1s11...",
        "...1h11..1s11...",
        "...1h11..1s11...",
        "...2222..2222...",
        "................",
        "................",
        "................",
        "................",
    ],
    'botas': [
        "................",
        "................",
        "................",
        "................",
        "...2222..2222...",
        "...1h11..1h11...",
        "...1h11..1h11...",
        "...1h11..1h11...",
        "...1h11..1h11...",
        "..11h11..1h111..",
        ".11h111..1h1111.",
        ".111111..1111ss.",
        ".333333..333333.",
        "................",
        "................",
        "................",
    ],
}.items()}

# ------------------------------------------------------------------ qué dibujo lleva cada objeto
# objeto -> (plantilla, colores de las regiones, decoraciones [(tipo, color, región 0..2)])
OBJ = {
    'puas_erizo': ('puas', ('eadbbd', '6b4c34'), ()),
    'carne_jabali': ('carne', ('c4504a', 'f1dccc', 'ece6d6'), [('marmol', 'f1dccc', 0)]),
    'colmillo_jabali': ('colmillo', ('efe6cf', 'b9a983'), ()),
    'piel_tigre': ('piel', ('e07a1f',), [('rayas', '1c1410', 0)]),
    'pluma_flamenco': ('pluma', ('f08aa0', 'c9506c', 'f4e6e0'), ()),
    'bellota': ('bellota', ('a8742c', '6a4a26', '4a6a2a'), ()),
    'trozo_caparazon': ('caparazon', ('6d5b3e',), ()),
    'carne_bisonte': ('carne', ('a83c38', 'efd2c2', 'ece6d6'), [('marmol', 'efd2c2', 0)]),
    'carne_alce': ('carne', ('9e3a3a', 'ead0c4', 'ece6d6'), [('marmol', 'ead0c4', 0)]),
    'asta_alce': ('asta', ('d8c7a2', '7a5a3a'), ()),
    'pluma_aguila': ('pluma', ('7a5232', 'f1ead8', 'efe6d4'), [('plumas', '4a3020', 0)]),
    'piel_oso': ('piel', ('6b4428',), [('pelo', None, 0)]),
    'piel_leopardo': ('piel', ('dcd8cc',), [('rosetas', '3c3c3c', 0)]),
    'piel_serpiente': ('muda', ('c9b483',), [('escamas', '6a5030', 0)]),
    'piel_lobo': ('piel', ('eceeee',), [('pelo', None, 0)]),
    'tentaculo_calamar': ('tentaculo', ('c4503e', 'f2b8a4'), ()),
    'escama_komodo': ('escama', ('6b6650',), [('escamas', '3e3b2c', 0)]),
    'diente_castor': ('diente', ('e8821e', 'f1e6d0'), ()),
    'bigote_nutria': ('bigote', ('efe6d4',), ()),
    'piel_canguro': ('piel', ('b47a48',), [('pelo', None, 0)]),
    'piel_leon': ('piel', ('cfa05a',), [('pelo', None, 0)]),
    'piel_cebra': ('piel', ('f1eee6',), [('cebra', '1d1a1a', 0)]),
    'piel_guepardo': ('piel', ('dcaa58',), [('manchas', '17120e', 0)]),
    'piel_elefante': ('piel', ('8a8580',), [('placas', '5f5a56', 0)]),
    'piel_rinoceronte': ('piel', ('7d7872',), [('placas', '544f4b', 0)]),
    'piel_morsa': ('piel', ('b88a6e',), [('placas', '8a604a', 0)]),
    'colmillo_morsa': ('colmillo', ('f2e9d2', 'a88a6a'), ()),
    'escama_cocodrilo': ('escama', ('5f6e3c',), [('escamas', '3a4527', 0)]),
    'diente_tiburon': ('diente', ('f6f4ec', 'b8b0a0'), ()),
    'tinta_pulpo': ('tinta', ('1e1c30', 'd4dde4', '8a6a4a'), ()),
    'pluma_tucan': ('pluma', ('22222a', 'ee7d1d', 'f2c230'), ()),
    'aguijon_escorpion': ('aguijon', ('e0a040', 'c99b4c', '2a1c10'), ()),
    'piel_curtida_polar': ('curtida', ('e6ecef', 'c4ced4', '8a6a4a'), [('pelo', None, 0)]),
    'piel_curtida_sabana': ('curtida', ('d4a35c', 'a8743a', '5a3a1a'), [('manchas', '3a2414', 0)]),
    'escamas_curtidas': ('curtida', ('667a40', '4a5a2e', '7a5a3a'), [('escamas', '3a4527', 0)]),
    'piel_curtida_gruesa': ('curtida', ('8e857c', '625b55', '5a3a1a'), [('placas', '5f5852', 0)]),
    'grillo': ('grillo', ('5a4a2a', '7a6a3a'), ()),
    'gusano': ('gusano', ('d98a8a',), [('placas', 'b06060', 0)]),
    'carne_cocodrilo': ('carne', ('dca898', 'f6e4dc', 'ece6d6'), [('marmol', 'f6e4dc', 0)]),
    'carne_cocodrilo_cocinada': ('carne', ('b07a4c', 'e6c69a', 'ece6d6'), [('parrilla', '5a3418', 0)]),
    'carne_jabali_cocinada': ('carne', ('94502c', 'd8b080', 'ece6d6'), [('parrilla', '4a2410', 0)]),
    'carne_bisonte_cocinada': ('carne', ('86442a', 'd0a070', 'ece6d6'), [('parrilla', '3e1c0c', 0)]),
    'carne_alce_cocinada': ('carne', ('8a462a', 'd2a274', 'ece6d6'), [('parrilla', '3e1c0c', 0)]),
    'tentaculo_calamar_cocinado': ('tentaculo', ('c8783e', 'f2c88e'), [('parrilla', '6a3a18', 0)]),
    'pescado_ahumado': ('carne', ('b0702e', 'e8b870', 'd8c8a8'), [('parrilla', '5a3010', 0)]),
    'hacha_castor': ('hacha', ('d8dadc', '6a4a2a', '8a6038'), [('remaches', 'e8821e', 0)]),
    'cana_nutria': ('cana', ('e8e0d0', '5a3c24', '8a6a3a'), ()),
    'daga_tiburon': ('daga', ('f6f4ec', '4a3a2a', '7a6a5a'), ()),
    'arpon_morsa': ('arpon', ('f2e9d2', '5a3c24', '8a6038'), ()),
    'flecha_aguila': ('flecha', ('a0a4a8', '7a5232', '8a6a40'), ()),
    'bolsa_canguro': ('bolsa', ('b47a48', 'd8a878', '6a4a2a'), [('pelo', None, 0)]),
    'escudo_caparazon': ('escudo', ('6d5b3e', 'a89060', 'c8b890'), ()),
}
ARMADURA = {   # set -> (colores, decoraciones)
    'polar': (('eaeff2', 'c8d2d8', '8a6a4a'), [('pelo', None, 0)]),
    'sabana': (('d4a35c', '7a4e22', 'd8c070'), [('manchas', '1c1410', 0)]),
    'escamas': (('66783e', 'cdc59a', '9aa86a'), [('escamas', '2e3820', 0)]),
    'coloso': (('8e857c', 'efe6cf', 'c8bb98'), [('placas', '4e4843', 0), ('remaches', 'efe6cf', 0)]),
}
for _set, (_cols, _dec) in ARMADURA.items():
    for _pieza in ('casco', 'peto', 'pantalon', 'botas'):
        OBJ['%s_%s' % (_pieza, _set)] = (_pieza, _cols, _dec)
OBJ['botas_plumas'] = ('botas', ('f1ead8', '6a4a2c', '7a5a3a'), [('plumas', '6a4a2c', 0)])
import tercera as _t
_t.iconos_extra(P, OBJ, _n)
import cuarta as _c4
_c4.iconos_extra(P, OBJ, _n)
import funciones as _fu
_fu.iconos_extra(P, OBJ, _n)


def icono(nombre, semilla=0):
    pl, cols, dec = OBJ[nombre]
    return pintar(P[pl], cols, dec, semilla)
