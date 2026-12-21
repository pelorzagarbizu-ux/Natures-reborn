"""Iconos del inventario al estilo de Minecraft (16x16), dibujados a mano por plantillas.

Cada plantilla es una cuadrícula de 16x16 con letras:
  .        vacío
  A B C D  regiones de material (A principal, B secundario, C tercero, D cuarto); se sombrean solas:
           contorno oscuro hacia fuera, luz arriba-izquierda, sombra abajo-derecha
  a b c d  la región en su tono más claro (brillo)
  1 2 3 4  la región A, B, C, D en sombra fuerte
  P        región A donde se dibuja el patrón del animal (rayas, manchas...) con el color de patrón
  e        ojo (negro)   w  blanco   k  casi negro   x  color de acento
Los colores salen de cada objeto; las sombras tiran a frío y las luces a cálido, como en el juego.
"""
import colorsys
import random
from PIL import Image

from pintura import hx

T = (0, 0, 0, 0)


def rampa(base):
    """0 contorno, 1 sombra fuerte, 2 sombra, 3 base, 4 luz, 5 brillo."""
    r, g, b = [c / 255 for c in base[:3]]
    h, s, v = colorsys.rgb_to_hsv(r, g, b)
    out = []
    for dv, ds, dh in ((-0.58, 0.16, 0.05), (-0.36, 0.1, 0.035), (-0.17, 0.05, 0.015), (0, 0, 0), (0.17, -0.07, -0.015), (0.34, -0.14, -0.03)):
        objetivo = 0.66 if dh > 0 else 0.13
        hh = h + (objetivo - h) * abs(dh) * (1 if s > 0.08 else 0)
        vv = min(1, max(0, v + dv * (v if dv < 0 else (1 - v) + 0.12)))
        ss = min(1, max(0, s + ds * (1 if s > 0.05 else 0)))
        rr, gg, bb = colorsys.hsv_to_rgb(hh % 1, ss, vv)
        out.append((int(rr * 255), int(gg * 255), int(bb * 255), 255))
    return out


def _g(filas):
    filas = [f.ljust(16, '.')[:16] for f in filas]
    return (filas + ['.' * 16] * 16)[:16]


REG = {'A': 0, 'B': 1, 'C': 2, 'D': 3, 'P': 0, 'a': 0, 'b': 1, 'c': 2, 'd': 3, '1': 0, '2': 1, '3': 2, '4': 3, 'W': 4}


def dibujar(plantilla, colores, patron=None, color_patron=None, acento=None, semilla=0, espejo=False):
    """colores: lista de hasta 4 colores hex (regiones A-D). patron: función (x, y, rng) -> bool."""
    rampas = [rampa(hx(c)) for c in colores] + [rampa(hx('888888'))] * 4
    g = [list(f) for f in _g(plantilla)]
    if espejo:
        g = [f[::-1] for f in g]
    rng = random.Random(semilla)
    img = Image.new('RGBA', (16, 16), T)
    px = img.load()

    def reg(x, y):
        if 0 <= x < 16 and 0 <= y < 16:
            ch = g[y][x]
            return REG.get(ch, 9 if ch in 'ewkx' else None)
        return None

    for y in range(16):
        for x in range(16):
            ch = g[y][x]
            if ch == '.':
                continue
            if ch == 'e':
                px[x, y] = hx('141018')
                continue
            if ch == 'w':
                px[x, y] = hx('f6f2ea')
                continue
            if ch == 'k':
                px[x, y] = hx('22181a')
                continue
            if ch == 'x':
                px[x, y] = rampa(hx(acento or 'd84030'))[3]
                continue
            r = REG[ch]
            ramp = rampas[r]
            if ch in 'abcd':
                tono = 5
            elif ch in '1234':
                tono = 1
            else:
                fuera = [reg(x + dx, y + dy) is None for dx, dy in ((-1, 0), (1, 0), (0, -1), (0, 1))]
                if any(fuera):
                    tono = 0
                else:
                    arriba, abajo = reg(x, y - 1), reg(x, y + 1)
                    izq, der = reg(x - 1, y), reg(x + 1, y)
                    if arriba != r or izq != r:
                        tono = 4
                    elif abajo != r or der != r:
                        tono = 2
                    else:
                        tono = 3
            if ch == 'P' and patron and color_patron and tono >= 2 and patron(x, y, rng):
                pr = rampa(hx(color_patron))
                px[x, y] = pr[min(4, max(1, tono))]
                continue
            px[x, y] = ramp[tono]
    return img


# ===================================================================== plantillas
HUEVO = _g([
    "................",
    "......PPPP......",
    ".....PaaPPP.....",
    "....PaPPPPPP....",
    "....PaPPPPPP....",
    "...PaPPPPPPPP...",
    "...PaPPPPPPPP...",
    "...PPPPPPPPPP...",
    "...PPPPPPPPPP...",
    "...PPPPPPPPP1...",
    "...PPPPPPPPP1...",
    "....PPPPPPP1....",
    "....PPPPPP11....",
    ".....PP111......",
    "................",
    "................",
])

CUBO = _g([
    "................",
    "......BBBBB.C...",
    ".....BeBBBBCC...",
    "....DDBBBBBDCD..",
    "...DWWWBBWWWWDD.",
    "...DDWWWWWWWDDD.",
    "...DdDDDDDDDD4D.",
    "...DdDDDDDDDD4D.",
    "....DdDDDDDD4D..",
    "....DdDDDDDD4D..",
    "....DdDDDDDD4D..",
    ".....DdDDDD4D...",
    ".....DDDDDDDD...",
    "......DDDDDD....",
    "................",
    "................",
])

PEZ = {
    'normal': _g([
        "................",
        "................",
        "................",
        "......CCC.......",
        "....AAAAAAA..CC.",
        "...aAAAPAAAA.CC.",
        "..aAPAAAPAAAACC.",
        ".AewAAPAAAPAACC.",
        ".AAAAAAAPAAAACC.",
        "..BBBBBBBBBBBCC.",
        "...BBBBBBBBB.CC.",
        ".....CC..CC.....",
        "................",
        "................",
        "................",
        "................",
    ]),
    'alto': _g([
        "................",
        "......CCC.......",
        ".....CAAAC......",
        "....AAAAAAA.....",
        "...aAPAAPAAA....",
        "..aAPAAPAAPAA.CC",
        "..AwePAAPAAPACCC",
        ".AAAPAAPAAPAAACC",
        "..AAPAAPAAPAACCC",
        "..BBBBBBBBBBB.CC",
        "...BBBBBBBBB....",
        "....BBBBBBB.....",
        ".....CCCCC......",
        "................",
        "................",
        "................",
    ]),
    'largo': _g([
        "................",
        "................",
        "................",
        "................",
        "..........CCCC..",
        "...AAAAAAAAAACCC",
        "..aAPAAAPAAAPAAC",
        ".AewAAPAAAPAAAAC",
        ".AAAAAAAAAAAAAC.",
        "..BBBBBBBBBBBB..",
        "....CCCC........",
        "................",
        "................",
        "................",
        "................",
        "................",
    ]),
    'plano': _g([
        "................",
        "................",
        "................",
        ".....CCCCCC.....",
        "...CAAAAAAAAC...",
        "..CAaPAAAPAAAC..",
        ".CAaweAPAAAPAAC.",
        ".CAAAAAPAAAPAACC",
        ".CAAPAAAPAAAAACC",
        "..CAAAPAAAAPAAC.",
        "...CAAAAAAAAC...",
        ".....CCCCCC.....",
        "................",
        "................",
        "................",
        "................",
    ]),
    'espada': _g([
        "................",
        "................",
        "................",
        ".........CC.....",
        "........CCAA..CC",
        "......AAAAAAA.CC",
        "BBBBBaAPAAAPAACC",
        "....AewAAPAAAACC",
        ".....BBBBBBBBBCC",
        "......BBBBBBB.CC",
        "........CC......",
        "................",
        "................",
        "................",
        "................",
        "................",
    ]),
    'redondo': _g([
        "................",
        "......CCC.......",
        "....AAAAAAAA....",
        "...aAPAAAPAAA...",
        "..aAAAAPAAAPAA..",
        "..AweAAAAAAAAAC.",
        ".AAAAAPAAAPAAACC",
        ".AAAAAAAAAAAAACC",
        "..BBBBBBBBBBBBC.",
        "..BBBBBBBBBBBB..",
        "...BBBBBBBBBB...",
        "....BBBBBBBB....",
        "......CCC.......",
        "................",
        "................",
        "................",
    ]),
    'cabezon': _g([
        "................",
        "................",
        "....AAAA........",
        "...AAAAAAAA.....",
        "..aAPAAAPAAAA.CC",
        ".aAwePAAAAPAAACC",
        ".AAAAAAPAAAAAACC",
        ".kwkwkAAAAPAAACC",
        ".BBBBBBBBBBBB.CC",
        "..BBBBBBBBBB....",
        "....CCC..CC.....",
        "................",
        "................",
        "................",
        "................",
        "................",
    ]),
}

# pescado cocinado: misma silueta en tonos tostados (se usa la normal)

FILETE = _g([
    "................",
    "................",
    ".......AAAA.....",
    ".....AAaaAAAB...",
    "....AaaAAAAABB..",
    "...AaAAA2AAAABB.",
    "..AaAAAAAAAAABB.",
    "..AaAA2AAAAAAB..",
    ".AAAAAAAAA2AAB..",
    ".AAAAAAAAAAABB..",
    ".AAA2AAAAAABB...",
    "..AAAAAAAABB....",
    "...BBBBBBBB.....",
    "....BBBBB.......",
    "................",
    "................",
])

FILETE_HECHO = _g([
    "................",
    "................",
    ".......AAAA.....",
    ".....AAaaAAAB...",
    "....AaaA1AAABB..",
    "...AaAA1AAA1BB..",
    "..AaAA1AAA1AABB.",
    "..AaA1AAA1AAAB..",
    ".AAA1AAA1AAA1B..",
    ".AA1AAA1AAA1BB..",
    ".AAAAA1AAA1BB...",
    "..AAAAAAAABB....",
    "...BBBBBBBB.....",
    "....BBBBB.......",
    "................",
    "................",
])

PINZA_CARNE = _g([
    "................",
    "................",
    "..........BB....",
    ".........BAAB...",
    "........BAaAB...",
    ".......BAaAAB...",
    "......BAaAAB....",
    ".....BAAAAB.....",
    "....BAAAAB......",
    "...BBAAAB.......",
    "..BCCBBB........",
    ".BCcCB..........",
    ".BCCB...........",
    "..BB............",
    "................",
    "................",
])

PIEL = _g([
    "................",
    "..AA........AA..",
    "..AAA......AAA..",
    "...APPPPPPPPA...",
    "...PaPPPPPPPP...",
    "...PaPPPPPPPP...",
    "....PPPPPPPP....",
    "....PPPPPPPP....",
    "....PPPPPPPP....",
    "...PPPPPPPPPP...",
    "...PPPPPPPPPP...",
    "...APPPPPPPPA...",
    "..AAA..PP..AAA..",
    "..AA...PP...AA..",
    ".......PP.......",
    "................",
])

CURTIDA = _g([
    "................",
    "................",
    "................",
    "...AAAAAAAAAA...",
    "..AaaaaaaaaaaA..",
    "..AaAAAAAAAAA2..",
    "..AaABBBBBBAA2..",
    "..AaAAAAAAAAA2..",
    "..AaAAAAAAAAA2..",
    "..AAAAAAAAAAA2..",
    "...AAAAAAAAAA...",
    "...BBBBBBBBBB...",
    "....BBBBBBBB....",
    "................",
    "................",
    "................",
])

PLUMA = _g([
    "................",
    "...........PP...",
    "..........PPPP..",
    ".........PPaPP..",
    "........PPaPPP..",
    ".......PPaPPPP..",
    "......PPaPPPP...",
    ".....PPaPPPP....",
    "....PPaPPPP.....",
    "....PaPPPP......",
    "...PaPPPP.......",
    "...BPPP.........",
    "..B.PP..........",
    ".B..............",
    "B...............",
    "................",
])

COLMILLO = _g([
    "................",
    "................",
    ".............AA.",
    "............AaA.",
    "...........AaAA.",
    "..........AaAA..",
    ".........AaAA...",
    "........AaAA....",
    ".......AaAA.....",
    "......AaAA......",
    ".....AAAA.......",
    "....AAAA........",
    "...BBBA.........",
    "..BBBB..........",
    "..BBB...........",
    "................",
])

DIENTE = _g([
    "................",
    "................",
    "................",
    ".......AA.......",
    "......AaAA......",
    "......AaAA......",
    ".....AaAAAA.....",
    ".....AaAAAA.....",
    "....AaAAAAAA....",
    "....AAAAAAAA....",
    "...AAAAAAAAAA...",
    "...BBBBBBBBBB...",
    "....BBBBBBBB....",
    "................",
    "................",
    "................",
])

GARRA = _g([
    "................",
    "................",
    ".....AAAA.......",
    "....AaaAAA......",
    "....AaAAAAA.....",
    ".........AAA....",
    "..........AAA...",
    "..........AAA...",
    ".........BBBB...",
    "........BBBBB...",
    ".......BBBBB....",
    "......BBBBB.....",
    "......BBBB......",
    "................",
    "................",
    "................",
])

ASTA = _g([
    "................",
    "..A.....A.......",
    "..AA...AA...A...",
    "...AA.AA...AA...",
    "....AAAA..AA....",
    ".....AaAAAA.....",
    "......AaAA..A...",
    "......AaA..AA...",
    ".......AaAAA....",
    ".......AaAA.....",
    "........AaA.....",
    "........AAA.....",
    ".........BB.....",
    ".........BB.....",
    "................",
    "................",
])

CUERNO_ESPIRAL = _g([
    "................",
    "..............A.",
    ".............AA.",
    "............AaA.",
    "...........aAA..",
    "..........AA2...",
    ".........aAA....",
    "........AA2.....",
    ".......aAA......",
    "......AA2.......",
    ".....aAA........",
    "....AA2.........",
    "...aAA..........",
    "..BBB...........",
    "..BB............",
    "................",
])

AGUIJON = _g([
    "................",
    "................",
    "............AA..",
    "...........AAa..",
    "..........AAA...",
    ".........BBB....",
    "........BBB.....",
    ".......BBB......",
    "......BBB.......",
    ".....BBB........",
    ".....CC.........",
    "....CCC.........",
    "...CC...........",
    "..C.............",
    "................",
    "................",
])

PINZA = _g([
    "................",
    "................",
    ".....AAA........",
    "....AaaAA.......",
    "....AaAAAA......",
    "....AAAA.AA.....",
    "....AAA...A.....",
    "....AAAA........",
    ".....AAAA..AA...",
    "......AAAAAAAA..",
    ".......AAAAAA...",
    "........1AA.....",
    ".........11.....",
    "................",
    "................",
    "................",
])

ESCAMA = _g([
    "................",
    "................",
    "....AAAAA.......",
    "...AaaAAAA......",
    "..AaAA2AAAA.....",
    "..AaA2AAAAAA....",
    "..AAAAAAAAAA....",
    "...AAAAAAAAAA...",
    "...AAAAAAA2AA...",
    "....AAAA2AAAA...",
    ".....AAAAAAA....",
    "......AAAAA.....",
    "................",
    "................",
    "................",
    "................",
])

CAPARAZON = _g([
    "................",
    "................",
    ".....AAAAAA.....",
    "...AAaABBAAAA...",
    "..AaABBBBBAAAA..",
    "..AaABBBBBABBA..",
    ".AAAAAABAAABBBA.",
    ".ABBAAAAAABBBBA.",
    ".ABBBAAAAAABBAA.",
    "..ABBBBAAAAAAA..",
    "...AABBAAAAAA...",
    ".....AAAAAA.....",
    "................",
    "................",
    "................",
    "................",
])

TENTACULO = _g([
    "................",
    "................",
    "...........AA...",
    "..........AaAA..",
    ".........AaAA...",
    "........AaAA....",
    ".......AxAA.....",
    "......AAAx......",
    ".....AxAA.......",
    ".....AAAx.......",
    "....AxAA........",
    "....AAA.........",
    "...AAx..........",
    "...AA...........",
    "..AA............",
    "................",
])

TINTA = _g([
    "................",
    "......BBBB......",
    ".......BB.......",
    "......AAAA......",
    ".....AaAAAA.....",
    "....AaAAAAAA....",
    "...AaAAAAAAAA...",
    "...AaAAAAAAAA...",
    "...AAAAAAAAAA...",
    "...AAAAAAAAAA...",
    "....AAAAAAAA....",
    ".....AAAAAA.....",
    "................",
    "................",
    "................",
    "................",
])

GELATINA = _g([
    "................",
    "................",
    "................",
    "......AAAA......",
    "....AAaaAAAA....",
    "...AaawAAAAAA...",
    "...AaAAAAAAAA...",
    "..AAAAAAAAAAAA..",
    "..AAAAAAAAAAAA..",
    "..AABAAABAAABA..",
    "...B.B..B.B.B...",
    "...B....B...B...",
    "................",
    "................",
    "................",
    "................",
])

GRILLO = _g([
    "................",
    "................",
    "..B..........B..",
    "...B........B...",
    "....B.AAAA.B....",
    ".....AaaAAA.....",
    "....AaAAAAAA....",
    "...eAAAAAAAAA...",
    "...AAAAAAAAAAB..",
    "....AAAAAAAA..B.",
    "....B..B..B....B",
    "...B..B..B......",
    "................",
    "................",
    "................",
    "................",
])

GUSANO = _g([
    "................",
    "................",
    "................",
    "...........AA...",
    "..........AaAA..",
    "..........AAA...",
    ".........AA.....",
    "....AAA..AA.....",
    "...AaAAA.AA.....",
    "..AA..AAAA......",
    "..AA...AA.......",
    "..eA............",
    "...A............",
    "................",
    "................",
    "................",
])

BELLOTA = _g([
    "................",
    "........B.......",
    ".......BB.......",
    ".....BBBBBB.....",
    "....BbBbBBBB....",
    "....BBBBBBBB....",
    ".....AAAAAA.....",
    ".....AaAAAA.....",
    ".....AaAAAA.....",
    ".....AaAAAA.....",
    "......AAAA......",
    ".......AA.......",
    "................",
    "................",
    "................",
    "................",
])

CUBITO = _g([
    "................",
    "................",
    "................",
    "................",
    ".....AAAAAA.....",
    "....AaaaaaA.....",
    "....AaAAAAA2....",
    "....AaAAAAA2....",
    "....AaAAAAA2....",
    "....AAAAAAA2....",
    ".....222222.....",
    "................",
    "................",
    "................",
    "................",
    "................",
])

HUEVO_GRANDE = _g([
    "................",
    "................",
    "......AAAA......",
    ".....AaaAAA.....",
    "....AaAAAAAA....",
    "....AaAAAPAA....",
    "...AaAAAAAAAA...",
    "...AAAAPAAAAA...",
    "...AAAAAAAPAA...",
    "...AAAAAAAAAA...",
    "....AAPAAAAA....",
    "....AAAAAAAA....",
    ".....AAAAAA.....",
    "................",
    "................",
    "................",
])

TORTILLA = _g([
    "................",
    "................",
    "................",
    "................",
    ".....AAAAAA.....",
    "...AAaaAAAAAA...",
    "..AaaAAA1AAAAA..",
    "..AaAAAAAAAA1A..",
    "..AAA1AAAAAAAA..",
    "...AAAAAA1AAA...",
    "....BBBBBBBB....",
    "...BbBBBBBBBB...",
    "....BBBBBBBB....",
    "................",
    "................",
    "................",
])

LANA = _g([
    "................",
    "................",
    "................",
    "......AAA.......",
    "....AAaAAAA.....",
    "...AaAAAAAAA....",
    "..AaAA2AAA2AA...",
    "..AAAAAAAAAAAA..",
    "..AA2AAA2AAAAA..",
    "...AAAAAAA2AA...",
    "....AAAAAAAA....",
    "......AAAA......",
    "................",
    "................",
    "................",
    "................",
])

PUAS = _g([
    "................",
    "..A.....A....A..",
    "...A...A....A...",
    "....A.A....A....",
    "..A..A....A..A..",
    "...A..A..A..A...",
    "....A..AA..A....",
    ".....A.AA.A.....",
    "......BBBB......",
    "......BBBB......",
    "................",
    "................",
    "................",
    "................",
    "................",
    "................",
])

PUA = _g([
    "................",
    "..............A.",
    ".............A..",
    "............A...",
    "...........A....",
    "..........B.....",
    ".........B......",
    "........B.......",
    ".......A........",
    "......A.........",
    ".....A..........",
    "....A...........",
    "...A............",
    "..B.............",
    ".B..............",
    "................",
])

BIGOTE = _g([
    "................",
    "................",
    "................",
    "..A.........A...",
    "...A.......A....",
    "....A.....A.....",
    ".AA..A...A..AA..",
    "...AA.A.A.AA....",
    ".....AABAA......",
    "...AA.A.A.AA....",
    ".AA..A...A..AA..",
    "....A.....A.....",
    "................",
    "................",
    "................",
    "................",
])

# ---- herramientas y armas
HACHA = _g([
    "................",
    "................",
    "....AAAA........",
    "...AaaAAA.......",
    "...AaAAAAA......",
    "...AaAAAABB.....",
    "....AAAABBB.....",
    "......ABB.......",
    ".......BB.......",
    "........BB......",
    ".........BB.....",
    "..........BB....",
    "...........BB...",
    "............BB..",
    "................",
    "................",
])

DAGA = _g([
    "................",
    ".............A..",
    "............AaA.",
    "...........AaA..",
    "..........AaA...",
    ".........AaA....",
    "........AaA.....",
    ".......AaA......",
    "....CC.AA.......",
    ".....CBA........",
    "......BC........",
    ".....BB.C.......",
    "....BB..........",
    "...BB...........",
    "................",
    "................",
])

ARPON = _g([
    "................",
    ".............AA.",
    "............AaA.",
    "...........AAA..",
    "..........BA.A..",
    ".........BB.....",
    "........BB......",
    ".......BB.......",
    "......BB........",
    ".....BB.........",
    "....BB..........",
    "...BB...........",
    "..CC............",
    ".CC.............",
    "................",
    "................",
])

CANA = _g([
    "................",
    "..............A.",
    ".............AC.",
    "............A.C.",
    "...........A..C.",
    "..........A...C.",
    ".........A....C.",
    "........A.....C.",
    ".......A......C.",
    "......A.......C.",
    ".....A.......BB.",
    "....A.........B.",
    "...A............",
    "..A.............",
    ".A..............",
    "................",
])

ESCUDO = _g([
    "................",
    "................",
    "....AAAAAAAA....",
    "...AaABBBBAAA...",
    "..AaBBAAAABBAA..",
    "..ABBAABBAABBA..",
    "..ABAABBBBAABA..",
    "..ABAABBBBAABA..",
    "..ABBAABBAABBA..",
    "..AABBAAAABBAA..",
    "...AAABBBBAAA...",
    "....AAAAAAAA....",
    "......AAAA......",
    "................",
    "................",
    "................",
])

FLECHA = _g([
    "................",
    "..........AAA...",
    "...........AA...",
    "..........B.A...",
    ".........B......",
    "........B.......",
    ".......B........",
    "......B.........",
    ".....B..........",
    "..CCB...........",
    "..CB............",
    ".CcC............",
    ".CC.............",
    "................",
    "................",
    "................",
])

GUANTE = _g([
    "................",
    "................",
    "......A.A.A.....",
    ".....AAAAAAA....",
    ".....AaAAAAA....",
    "....AAaAAAAA....",
    "...AA.AAAAAA....",
    "...AA.AAAAAA....",
    "....AAAAAAAA....",
    ".....AAAAAA.....",
    ".....BBBBBB.....",
    ".....BbBBBB.....",
    ".....BBBBBB.....",
    "................",
    "................",
    "................",
])

SILBATO = _g([
    "................",
    "................",
    "................",
    "................",
    "........AAAAA...",
    "..BBBBBAaaAAAA..",
    "..BbbbBAaAAAAA..",
    "..BBBBBAAAkAAA..",
    "........AAAAA...",
    ".........AAA....",
    "................",
    "................",
    "................",
    "................",
    "................",
    "................",
])

PRISMATICOS = _g([
    "................",
    "................",
    "................",
    "...AAAA..AAAA...",
    "..AaaAAAAaaAAA..",
    "..AaAAABBAaAAA..",
    "..AAAAABBAAAAA..",
    "..AAAAA..AAAAA..",
    "..CCCCC..CCCCC..",
    "..CcccC..CcccC..",
    "..CCCCC..CCCCC..",
    "................",
    "................",
    "................",
    "................",
    "................",
])

JAULA = _g([
    "................",
    "................",
    ".......BB.......",
    "......B..B......",
    "....AAAAAAAA....",
    "....A.A.A..A....",
    "....A.A.A..A....",
    "....A.A.A..A....",
    "....A.A.A..A....",
    "....A.A.A..A....",
    "....AAAAAAAA....",
    "....AAAAAAAA....",
    "................",
    "................",
    "................",
    "................",
])

COLLAR = _g([
    "................",
    "................",
    ".....AAAAAA.....",
    "....AA....AA....",
    "...AA......AA...",
    "...A........A...",
    "...A........A...",
    "...AA......AA...",
    "....AA....AA....",
    ".....AAAAAA.....",
    ".......BB.......",
    "......BbBB......",
    ".......BB.......",
    "................",
    "................",
    "................",
])

CUADERNO = _g([
    "................",
    "................",
    "...AAAAAAAAA....",
    "...AaaaaaaaAB...",
    "...AaAAAAAAAB...",
    "...AaACCCCAAB...",
    "...AaACccCAAB...",
    "...AaACCCCAAB...",
    "...AaAAAAAAAB...",
    "...AaAAAAAAAB...",
    "...AaAAAAAAAB...",
    "...AAAAAAAAABB..",
    "....BBBBBBBBBB..",
    "................",
    "................",
    "................",
])

# ---- armaduras (siluetas de Minecraft)
CASCO = _g([
    "................",
    "................",
    "................",
    "................",
    "....AAAAAAAA....",
    "...AaaaaaaaaA...",
    "..AaAAAAAAAAAA..",
    "..AaABBBBBBAAA..",
    "..AAA......AAA..",
    "..AAA......AAA..",
    "..AA........AA..",
    "................",
    "................",
    "................",
    "................",
    "................",
])

PETO = _g([
    "................",
    "..AAAA....AAAA..",
    ".AaaaAAAAAAaaAA.",
    ".AaAAAAAAAAAAAA.",
    ".AaAAAAAAAAAAAA.",
    ".AAAAAABBAAAAAA.",
    "..AA.AABBAA.AA..",
    ".....AAAAAA.....",
    ".....AaAAAA.....",
    ".....AaAAAA.....",
    ".....BBBBBB.....",
    ".....AAAAAA.....",
    ".....AAAAAA.....",
    "................",
    "................",
    "................",
])

PANTALON = _g([
    "................",
    "................",
    "....BBBBBBBB....",
    "....AaaaaaaA....",
    "....AaAAAAAA....",
    "....AaAAAAAA....",
    "....AaAA.AAA....",
    "....AaAA.AAA....",
    "....AAAA.AAA....",
    "....AAAA.AAA....",
    "....AAAA.AAA....",
    "....AAAA.AAA....",
    "....AAAA.AAA....",
    "................",
    "................",
    "................",
])

BOTAS = _g([
    "................",
    "................",
    "................",
    "................",
    "................",
    "...BBBB..BBBB...",
    "...AaAA..AaAA...",
    "...AaAA..AaAA...",
    "...AaAA..AaAA...",
    "...AAAA..AAAA...",
    "..AAAAA..AAAAA..",
    "..AAAAA..AAAAA..",
    "..CCCCC..CCCCC..",
    "................",
    "................",
    "................",
])


# ===================================================================== patrones
def rayas(paso=3, ancho=1, inclinadas=True):
    return lambda x, y, rng: ((x + (y // 2 if inclinadas else 0)) % paso) < ancho


def manchas(densidad=0.22):
    cache = {}

    def f(x, y, rng):
        if (x, y) not in cache:
            # manchas de 1-2 píxeles: deciden en bloques de 2x2
            random.seed(x // 2 * 131 + y // 2 * 977 + int(densidad * 1000))
            cache[(x, y)] = random.random() < densidad and (x + y) % 2 == 0
        return cache[(x, y)]
    return f


def rosetas():
    return lambda x, y, rng: ((x % 4 in (0, 2)) and (y % 4 == 1)) or ((x % 4 == 1) and (y % 4 in (0, 2)))


def lomo():
    return lambda x, y, rng: y <= 6


PATRONES = {'rayas': rayas(3, 1), 'rayas_finas': rayas(2, 1, False), 'manchas': manchas(), 'rosetas': rosetas(),
            'puntos': manchas(0.12), 'lomo': lomo()}


# ===================================================================== qué dibujo lleva cada objeto
FORMA_PEZ = {
    'pez_angel': 'alto', 'pez_mariposa': 'alto', 'besugo': 'alto', 'dorada': 'alto', 'pirana': 'alto', 'tilapia': 'alto',
    'pez_cirujano': 'alto', 'pez_payaso': 'normal', 'anguila': 'largo', 'barracuda': 'largo', 'lucio': 'largo',
    'merluza': 'largo', 'esturion': 'largo', 'siluro': 'cabezon', 'rape': 'cabezon', 'mero': 'cabezon',
    'pez_napoleon': 'cabezon', 'lenguado': 'plano', 'rodaballo': 'plano', 'pez_espada': 'espada', 'pez_luna': 'redondo',
}
PATRON_PEZ = {
    'payaso': ('rayas_v_anchas', 'f6f2ea'), 'leon': ('rayas', 'f0e0d0'), 'rayas_v': ('rayas_v', '2a2a20'),
    'ondas': ('rayas', '1a3a30'), 'trucha': ('puntos', 'c84a4a'), 'koi': ('manchas', 'e85a1a'),
    'manchas': ('manchas', '3a2e1e'), 'puntos': ('puntos', '3a3a3a'), 'neon': ('lomo_neon', '2ac8e8'),
    'mariposa': ('rayas_v', '2a2a20'), 'cirujano': ('lomo', '101030'), 'napoleon': ('rayas_finas', '6ae0c0'),
    'puntos_azules': ('puntos', '1a5ab0'), 'tuberculos': ('puntos', '4a3e2a'), 'manchas_claras': ('puntos', 'd8d8a0'),
    'escamas': ('rayas_finas', '000000'), 'franja_amarilla': ('lomo_neon', 'f0d030'), 'placas': ('puntos', 'd8d4c8'),
}


_MOTAS = _g([
    "................",
    "................",
    ".........S......",
    "........SS......",
    "................",
    "....SS.....SS...",
    "....S......S....",
    ".......SS.......",
    ".......SSS......",
    "....S...........",
    "....SS.....SS...",
    "..........S.....",
    "......S.........",
    "................",
    "................",
    "................",
])
MOTAS = {(x, y) for y, f in enumerate(_MOTAS) for x, ch in enumerate(f) if ch == 'S'}


def _patron(nombre, rng_semilla=0):
    if nombre == 'rayas_v':
        return lambda x, y, rng: x % 4 == 1
    if nombre == 'rayas_v_anchas':
        return lambda x, y, rng: x in (4, 5, 9, 10)
    if nombre == 'lomo_neon':
        return lambda x, y, rng: y == 7
    if nombre == 'motas':   # manchas de huevo generador: pocas, grandes e irregulares, como las de Minecraft
        return lambda x, y, rng: (x, y) in MOTAS
    if nombre == 'lomo':
        return lambda x, y, rng: y <= 5
    return PATRONES.get(nombre)


ESTILO_ANIMAL = {   # patrón del huevo generador
    'cebra': 'rayas', 'tigre': 'rayas', 'okapi': 'rayas_v', 'lemur': 'rayas_v', 'mapache': 'rayas_v',
    'leopardo_nieves': 'rosetas', 'jaguar': 'rosetas', 'guepardo': 'manchas', 'hiena': 'manchas', 'jirafa': 'rosetas',
    'lince': 'puntos', 'trucha': 'puntos', 'pez_payaso': 'rayas_v_anchas', 'tejon': 'lomo', 'tejon_miel': 'lomo',
    'mofeta': 'rayas_v', 'orca': 'lomo', 'pinguino': 'lomo', 'pinguino_macaroni': 'lomo', 'panda_rojo': 'manchas',
}


def pez(i, plantilla=None, cocinado=False):
    from peces_base import PECES
    n, dims, forma, dor, fla, vie, ale, pat, ext = PECES[i]
    f = FORMA_PEZ.get(i, 'normal')
    if cocinado:
        return dibujar(PEZ[f], ['b0702e', 'e0b070', '8a5020']), f
    pp = PATRON_PEZ.get(pat)
    return dibujar(plantilla or PEZ[f], [dor if dor != fla else fla, vie, ale],
                   patron=_patron(pp[0]) if pp else None, color_patron=pp[1] if pp else None, semilla=hash(i) % 97), f


def cubo_pez(i):
    from peces_base import PECES
    n, dims, forma, dor, fla, vie, ale, pat, ext = PECES[i]
    return dibujar(CUBO, ['888888', dor, ale, 'b8bcc4', '3a78d0'])


def _contraste(c1, c2):
    a, b = hx(c1), hx(c2)
    la = 0.3 * a[0] + 0.59 * a[1] + 0.11 * a[2]
    lb = 0.3 * b[0] + 0.59 * b[1] + 0.11 * b[2]
    if abs(la - lb) >= 55:
        return c2
    from pintura import aclarar, oscurecer
    c = aclarar(b, 0.45) if la < 128 else oscurecer(b, 0.45)
    return '%02x%02x%02x' % c[:3]


def huevo(animal, c1, c2):
    c2 = _contraste(c1, c2)
    pat = ESTILO_ANIMAL.get(animal, 'motas')
    return dibujar(HUEVO, [c1], patron=_patron(pat), color_patron=c2, semilla=hash(animal) % 97,
                   espejo=pat == 'motas' and sum(map(ord, animal)) % 2 == 1)


PLANTILLA_NOMBRE = {
    'hacha_castor': HACHA, 'daga_tiburon': DAGA, 'arpon_morsa': ARPON, 'cana_nutria': CANA, 'escudo_caparazon': ESCUDO,
    'flecha_aguila': FLECHA, 'guante_cetreria': GUANTE, 'silbato': SILBATO, 'prismaticos': PRISMATICOS, 'jaula': JAULA,
    'collar': COLLAR, 'cuaderno': CUADERNO, 'colmillo_narval': CUERNO_ESPIRAL, 'garra_oso_hormiguero': GARRA,
    'pinza_cangrejo': PINZA, 'aguijon_escorpion': AGUIJON, 'gelatina_medusa': GELATINA, 'caca_wombat': CUBITO,
    'lana_yak': LANA, 'pua_puercoespin': PUA, 'carne_cangrejo': PINZA_CARNE, 'carne_cangrejo_cocinada': PINZA_CARNE,
    'tinta_pulpo': TINTA, 'huevo_avestruz': HUEVO_GRANDE, 'tortilla_avestruz': TORTILLA, 'bigote_nutria': BIGOTE,
    'grillo': GRILLO, 'gusano': GUSANO, 'bellota': BELLOTA, 'trozo_caparazon': CAPARAZON, 'puas_erizo': PUAS,
    'guano': CUBITO, 'seda_cueva': LANA, 'quitina': CAPARAZON, 'nido_salangana': TORTILLA,
}
PLANTILLA_TIPO = {
    'piel': PIEL, 'curtida': CURTIDA, 'pluma': PLUMA, 'colmillo': COLMILLO, 'diente': DIENTE, 'asta': ASTA,
    'escama': ESCAMA, 'caparazon': CAPARAZON, 'tentaculo': TENTACULO, 'tinta': TINTA, 'muda': PIEL, 'puas': PUAS,
    'casco': CASCO, 'peto': PETO, 'pantalon': PANTALON, 'botas': BOTAS, 'huevo': HUEVO_GRANDE, 'tortilla': TORTILLA,
}
PATRON_PIEL = {'piel_tigre': 'rayas', 'piel_cebra': 'rayas', 'piel_leopardo': 'rosetas', 'piel_jaguar': 'rosetas',
               'piel_guepardo': 'manchas', 'piel_hiena': 'manchas', 'piel_lince': 'puntos', 'piel_serpiente': 'rosetas'}
# colores fijos para objetos que no los traen bien
COLORES = {
    'guante_cetreria': ['8a5a32', '5a3a22'], 'silbato': ['c8a040', '6a4a2a'], 'prismaticos': ['3a3a40', '8a8a90', '8ab0d0'],
    'jaula': ['6a6a70', '8a8a90'], 'collar': ['a83a2a', 'd8b040'], 'cuaderno': ['3a7a3a', 'efe6cf', 'c8a040'],
    'cana_nutria': ['7a5232', 'd8d8d0', 'efe6d4'], 'hacha_castor': ['e8821e', '7a5232'], 'daga_tiburon': ['f0eee4', '5a4a3a', '3a2a1a'],
    'arpon_morsa': ['efe5cc', '7a5232', '5a4a3a'], 'flecha_aguila': ['9a9a9a', '7a5232', '6a4a2c'],
    'escudo_caparazon': ['6d5b3e', 'a89060'], 'tinta_pulpo': ['1c1a2a', '8a6a4a'], 'gelatina_medusa': ['b8c4f0', 'e89ac8'],
    'pinza_cangrejo': ['c84a2a'], 'aguijon_escorpion': ['2a1c10', 'd38a2c', 'c99b4c'], 'caca_wombat': ['6a5236'],
    'lana_yak': ['4a3a30'], 'carne_cangrejo': ['f0d8d0', 'd04a2a', 'c84a2a'], 'carne_cangrejo_cocinada': ['f4e8e0', 'e86a3a', 'e05a2a'],
    'grillo': ['4a3a1e', '2a2010'], 'gusano': ['d98a8a'], 'bellota': ['b07a3a', '6a4a24'], 'trozo_caparazon': ['6d5b3e', '9a8458'],
    'guano': ['5a4a3a'], 'seda_cueva': ['f0ece0'], 'quitina': ['6a3a22', 'a8704a'], 'nido_salangana': ['e8dcc0', 'b8a888'],
    'puas_erizo': ['eadbbd', '4b3424'], 'bigote_nutria': ['efe6d4', '8a6a4a'], 'pua_puercoespin': ['f0ece4', '1e1a18'],
}


def icono(o):
    """Icono 16x16 del objeto o (id), o None si no se sabe dibujar."""
    from datos import OBJETOS
    if o.startswith('cubo_'):
        return cubo_pez(o[5:])
    if o in ('pescado_asado', 'pescado_ahumado'):
        img, _ = pez('carpa', cocinado=True)
        if o == 'pescado_ahumado':
            img = dibujar(PEZ['normal'], ['6a4a2a', 'a8784a', '4a3020'])
        return img
    if o.startswith('pescado_'):
        return pez(o[8:])[0]
    _, _, tipo, colores, _ = OBJETOS[o]
    cols = COLORES.get(o, list(colores))
    if o in PLANTILLA_NOMBRE:
        return dibujar(PLANTILLA_NOMBRE[o], cols)
    if tipo == 'carne':
        cocida = o.endswith('_cocinada')
        grasa = 'f0e0d0' if not cocida else 'c8945a'
        return dibujar(FILETE_HECHO if cocida else FILETE, [cols[0], grasa])
    if tipo == 'piel':
        pat = PATRON_PIEL.get(o)
        return dibujar(PIEL, [cols[0]], patron=_patron(pat) if pat else None, color_patron=cols[1] if pat else None,
                       semilla=hash(o) % 97)
    if tipo in ('casco', 'peto', 'pantalon', 'botas'):
        return dibujar(PLANTILLA_TIPO[tipo], [cols[0], cols[1], '4a3424'])
    if tipo == 'pluma':
        if o == 'pluma_pavo_real':
            img = dibujar(PLUMA, ['2a8a5a', '6a5a3a'])
            px = img.load()
            for (x, y), c in (((11, 2), '1a4fb0'), ((12, 2), '1a4fb0'), ((11, 3), 'd8b040'), ((12, 3), '1a4fb0'), ((10, 3), 'd8b040')):
                px[x, y] = hx(c)
            return img
        return dibujar(PLUMA, [cols[0], cols[1] if len(cols) > 1 else '6a5a3a'])
    if tipo in PLANTILLA_TIPO:
        return dibujar(PLANTILLA_TIPO[tipo], cols)
    return None
