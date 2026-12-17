"""Búfalo africano: pecho enorme, cruz alta, cuello bajo y grueso, casco de cuernos ("boss") con ganchos,
orejas caídas con flecos, patas cortas y macizas y una garcilla que a veces se le posa encima.
Tipos: 0 cafre (negro), 1 de bosque (pequeño, rojizo, cuernos cortos hacia atrás), 2 de sabana (pardo)."""
from modelo import P
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope

SEMILLA = [0]
# piel, lomo, vientre, barro, morro, cuerno, cuerno claro
TIPOS = [
    ('342c29', '201b19', '40342e', '6a5644', '14100f', '4a423a', '8d8272'),
    ('8a4626', '5e2d18', '9a5a36', '7a5a40', '241510', '3c2e24', '8a745c'),
    ('5c4232', '3c2a20', '6e5240', '86694c', '1c120e', '453830', '968470'),
]


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def ruido(x, y, z, t=2.0):
    """Manchas suaves de tamaño t: mismo valor para todo el bloque."""
    n = (int((x + 40) // t) * 73856093) ^ (int((y + 40) // t) * 19349663) ^ (int((z + 40) // t) * 83492791)
    return ((n >> 3) % 1000) / 1000.0


def piel(q, lp, cara):
    x, y, z = q
    col = mezcla(c(1), c(0), tope((y - 3) / 7))            # lomo oscuro, costados más claros
    col = mezcla(col, c(2), tope((y - 13) / 4))
    r = ruido(x, y, z, 2.0)
    if r < 0.20:
        col = oscurecer(col, 0.13)
    elif r > 0.84:
        col = aclarar(col, 0.07)
    if ruido(x, y + 9, z, 1.0) > 0.93:                     # pelo ralo
        col = aclarar(col, 0.14)
    if y > 16.5 and ruido(x + 5, y, z, 3.0) + (y - 16.5) * 0.08 > 0.95:      # barro seco
        col = mezcla(col, c(3), 0.55)
    if cara != 'arriba' and y > 14.5:
        col = oscurecer(col, 0.1)
    return col


def cuello(q, lp, cara):
    col = piel(q, lp, cara)
    if cara in ('lado_a', 'lado_b') and (q[2] + q[1] * 0.35) % 3.0 < 0.9:    # pliegues
        col = oscurecer(col, 0.18)
    return col


def pecho(q, lp, cara):
    col = piel(q, lp, cara)
    x, y, z = q
    if cara in ('lado_a', 'lado_b'):
        if 2.2 < abs(z + 3.0 + (y - 10) * 0.25) < 3.1 and 5 < y < 15:       # sombra de la paletilla
            col = oscurecer(col, 0.16)
        if abs((z - 1.5) * 0.9 - (y - 8)) < 0.6 and 0 < z < 5:              # una cicatriz
            col = mezcla(col, c(6), 0.45)
    if cara == 'arriba' and abs(x) < 0.7:
        col = oscurecer(col, 0.2)
    return col


def cabeza(q, lp, cara):
    x, y, z = lp
    col = mezcla(c(0), c(1), 0.45 if cara in ('arriba', 'frente') else 0.0)
    if ruido(x, y, z, 1.0) < 0.18:
        col = oscurecer(col, 0.12)
    if cara == 'frente' and abs(x) < 0.6:
        col = oscurecer(col, 0.2)
    if z < -8.0 and y > -1:
        col = mezcla(col, c(6), 0.22)                      # cerco claro antes del morro
    return col


def morro(q, lp, cara):
    x, y, z = lp
    col = c(4)
    if cara == 'frente':
        if 0.3 < y < 2.0 and 1.2 < abs(x) < 2.8:
            return hx('030202')                            # ollares
        if y > 3.0:
            return oscurecer(col, 0.3) if 3.0 < y < 3.8 else mezcla(col, c(6), 0.25)
    if cara == 'arriba' or (cara == 'frente' and y < 1.0):
        col = aclarar(col, 0.10)                           # brillo húmedo
    return col


def boss(q, lp, cara):
    x, y, z = lp
    col = mezcla(c(5), c(6), 0.25 if abs(x) > 3.5 else 0.0)
    if abs(x) < 0.6:
        return oscurecer(c(5), 0.45)                       # raja del centro
    if (z * 1.0 + abs(x) * 0.35) % 2.0 < 0.8:
        col = oscurecer(col, 0.18)                         # estrías
    if cara == 'arriba' and ruido(x, y, z, 1.0) > 0.7:
        col = aclarar(col, 0.14)
    return col


def cuerno(t):
    def f(q, lp, cara):
        col = mezcla(c(5), c(6), t)
        if int(abs(lp[0]) + abs(lp[1])) % 3 == 0 and t < 0.6:
            col = oscurecer(col, 0.14)
        if t >= 0.9 and abs(lp[0]) > 2.4:
            col = oscurecer(c(5), 0.35)                    # punta
        return col
    return f


def oreja(q, lp, cara):
    x, y, z = lp
    if cara == 'frente' and 0.8 < abs(x) < 3.2 and -0.6 < y < 0.8:
        return mezcla(c(2), hx('b08a7a'), 0.6)
    return oscurecer(c(0), 0.1)


def fleco(q, lp, cara):
    return mezcla(c(1), c(6), 0.5) if int((lp[0] + 40) * 1.3) % 2 else c(1)


def pata(q, lp, cara):
    col = piel(q, lp, cara)
    if q[1] > 19.0:
        col = mezcla(col, c(3), 0.2 + 0.3 * (ruido(q[0], q[1], q[2], 1.0) > 0.5))
    return col


def casco(q, lp, cara):
    return hx('0b0908') if (cara == 'frente' and abs(lp[0]) < 0.6) or q[1] > 23.2 else hx('26201d')


def borla(q, lp, cara):
    return oscurecer(c(1), 0.35)


def plano(color):
    return lambda q, lp, cara: hx(color)


def ojos(caja):
    """Ojo oscuro con brillo bajo una ceja marcada."""
    def f(p, caras):
        for cara in ('lado_a', 'lado_b'):
            u, v, w, h = caras[cara]
            col = (lambda k: u + w - 1 - k) if cara == 'lado_a' else (lambda k: u + k)
            for k in range(1, 5):
                p.put(col(k), v + 1, hx('0c0908'))                 # ceja
                p.put(col(k), v + 4, mezcla(c(2), c(6), 0.35))     # bolsa del ojo
            for k in (1, 4):
                for j in (2, 3):
                    p.put(col(k), v + j, mezcla(c(2), c(6), 0.35))
            p.put(col(2), v + 2, hx('ffffff'))
            p.put(col(3), v + 2, hx('a9672c'))
            p.put(col(2), v + 3, hx('100a07'))
            p.put(col(3), v + 3, hx('6a3c18'))
    return f


def modelo():
    e = Esqueleto(especie)
    cafre, bosque = (0, 2), (1,)

    tail = e.parte('tail', (0, -4, 12), (16, 0, 0), [
        ((-0.5, -0.5, -0.5), (1, 10, 1), piel, 'cola', {'inflar': 0.2}),
        ((-1, 9, -1), (2, 4, 2), borla, 'borla', {'inflar': 0.15}),
    ])
    bird = e.parte('bird', (1.5, -8, -3), (0, 0, 0), [
        ((-1.5, -5, -2), (3, 3, 4), plano('f4f2ec'), 'garza'),
        ((-1, -4.5, 2), (2, 1, 2), plano('dedbd2'), 'garza_cola'),
        ((-0.5, -7, -2.5), (1, 3, 1), plano('f4f2ec'), 'garza_cuello'),
        ((-1, -8.5, -3.5), (2, 2, 2), plano('faf8f2'), 'garza_cabeza'),
        ((-0.5, -7.8, -5.5), (1, 1, 2), plano('e8a22c'), 'garza_pico'),
        ((-1.2, -2, -0.5), (1, 2, 1), plano('c98a2a'), 'garza_pata'),
        ((0.2, -2, -0.5), (1, 2, 1), plano('c98a2a'), 'garza_pata'),
    ])
    body = e.parte('body', (0, 10, 0), (0, 0, 0), [
        ((-6.5, -6, -9), (13, 13, 8), pecho, 'pecho'),
        ((-6, -5, -1), (12, 12, 8), pecho, 'barril'),
        ((-5.5, -5.5, 7), (11, 11, 5), piel, 'grupa', {'inflar': 0.05}),
        ((-5, -7, -9), (10, 2, 10), pecho, 'cruz'),
        ((-3.5, -8, -7), (7, 1, 6), pecho, 'cruz2'),
        ((-4.5, 6.5, -3), (9, 2, 9), piel, 'barriga'),
        ((-4.5, -4, -12.5), (9, 10, 4), cuello, 'cuello'),
        ((-1, 5.5, -11), (2, 3, 7), cuello, 'papada'),
    ], hijos=[tail, bird])

    cuernos, orejas = [], []
    for nombre, s in (('right', -1), ('left', 1)):
        caja = lambda x0, y0, z0, w, h, d: ((x0 if s > 0 else -x0 - w, y0, z0), (w, h, d))
        punta = e.parte(nombre + '_horn_tip', (s * 3, 0, 0), (0, 0, -s * 120), [
            (*caja(-0.5, -0.7, -0.7, 3, 1, 1), cuerno(1.0), 'cu3', {'solo': cafre, 'inflar': 0.2})])
        medio = e.parte(nombre + '_horn_mid', (s * 4, 0.3, 0), (0, 0, s * 30), [
            (*caja(-0.5, -1, -1, 4, 2, 2), cuerno(0.55), 'cu2', {'solo': cafre})], hijos=[punta])
        cuernos.append(e.parte(nombre + '_horn', (s * 4.5, -5, -0.5), (0, 0, s * 8), [
            (*caja(0, -1.5, -1.5, 4, 3, 3), cuerno(0.1), 'cu1', {'solo': cafre})], hijos=[medio]))
        fin = e.parte(nombre + '_horn_b_tip', (s * 3, 0, 0), (0, s * 40, -s * 20), [
            (*caja(0, -0.5, -0.5, 3, 1, 1), cuerno(0.9), 'cb2', {'solo': bosque, 'inflar': 0.2})])
        cuernos.append(e.parte(nombre + '_horn_b', (s * 4, -4, -2), (0, -s * 30, -s * 40), [
            (*caja(0, -1, -1, 4, 2, 2), cuerno(0.25), 'cb1', {'solo': bosque})], hijos=[fin]))
        orejas.append(e.parte(nombre + '_ear', (s * 4, 0.5, 0.5), (0, s * 12, s * 24), [
            (*caja(0, -1.5, -0.5, 4, 3, 1), oreja, 'oreja'),
            (*caja(0.5, 1.5, -0.4, 3, 2, 1), fleco, 'fleco')]))

    jaw = e.parte('jaw', (0, 4, -3), (0, 0, 0), [((-2.5, -0.5, -7.5), (5, 2, 8), cabeza, 'quijada')])
    head = e.parte('head', (0, 9.5, -12), (18, 0, 0), [
        ((-4, -4, -6), (8, 8, 7), cabeza, 'craneo'),
        ((-3, -2.5, -10), (6, 6, 4), cabeza, 'cara'),
        ((-3.5, -0.8, -12.5), (7, 5, 3), morro, 'morro', {'inflar': 0.1}),
        ((-5.5, -6, -5.5), (11, 3, 4), boss, 'boss', {'solo': cafre}),
        ((-3.5, -5, -5), (7, 1, 3), boss, 'boss_b', {'solo': bosque}),
    ], hijos=[jaw] + cuernos + orejas)

    patas = []
    for nombre, x, z in (('right_front_leg', -4.3, -6), ('left_front_leg', 4.3, -6)):
        patas.append(e.parte(nombre, (x, 14, z), (0, 0, 0), [
            ((-2.5, -2, -2.5), (5, 7, 5), pata, 'brazo', {'inflar': 0.1}),
            ((-1.5, 5, -1.5), (3, 3, 3), pata, 'cana_d', {'inflar': 0.2}),
            ((-2, 8, -2.5), (4, 2, 4), casco, 'casco'),
        ]))
    for nombre, x, z in (('right_hind_leg', -3.9, 8.5), ('left_hind_leg', 3.9, 8.5)):
        patas.append(e.parte(nombre, (x, 14, z), (0, 0, 0), [
            ((-2.5, -3, -3), (5, 7, 6), pata, 'muslo', {'inflar': 0.1}),
            ((-1.5, 3.5, -0.3), (3, 5, 3), pata, 'corvejon', {'inflar': 0.15}),
            ((-2, 8, -1), (4, 2, 4), casco, 'casco'),
        ]))

    raiz = P('root', hijos=[body, head] + patas)
    e.montar(raiz)
    craneo = head.cajas[0]
    craneo.detalle = ojos(craneo)
    return raiz
