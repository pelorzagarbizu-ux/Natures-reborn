"""Peces sencillos (40 especies reales): un único molde con medidas, colores y dibujo propios de cada uno.
'normalitos y simples' -> pocos cubos, pero texturas fieles a cada especie.

Partes del modelo (las usa la animación Java): root > body > tail_fin.
"""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

def _px_(p, x, y):
    try:
        return p.img.getpixel((x, y))
    except Exception:
        return (0, 0, 0, 0)


OJO = hx('0a0a0a'); IRIS = hx('e8d080'); BLANCO = hx('f4f4f0'); NEGRO = hx('141414')

# id: (nombre, (ancho, alto, largo), forma, dorso, flanco, vientre, aletas, patron, extras)
#   forma: normal | alto | plano | largo      extras: pico, bigotes, espinas, dientes, senuelo, horquilla, velo, alas, joroba
PECES = {
    # ---- los 14 de la propuesta ----
    'atun':        ('Atún', (4, 6, 14), 'normal', '1c2c5c', '8a98b0', 'e8eef2', 'e8c040', 'liso', {'horquilla', 'pinulas'}),
    'sardina':     ('Sardina', (1, 3, 6), 'normal', '2a5a7a', 'b8c8d0', 'f0f4f4', '9aa8b0', 'puntos_linea', set()),
    'caballa':     ('Caballa', (2, 3, 8), 'normal', '2a6a5a', 'a8c0c0', 'f0f0ea', '6a8a80', 'ondas', {'horquilla', 'pinulas'}),
    'pez_espada':  ('Pez espada', (3, 5, 14), 'normal', '2e2e4e', '8a90a8', 'd8dce4', '3a3a5a', 'liso', {'pico', 'horquilla', 'dorsal_alta'}),
    'pez_luna':    ('Pez luna', (2, 10, 8), 'alto', '7a7a72', 'a8a8a0', 'd8d8d0', '7a7a72', 'manchas_suaves', {'cola_corta', 'dorsal_alta'}),
    'pez_leon':    ('Pez león', (2, 4, 6), 'normal', 'b0502a', 'f0e0d0', 'f4ece0', 'c86a3a', 'leon', {'espinas'}),
    'pez_payaso':  ('Pez payaso', (1, 3, 4), 'normal', 'f06a10', 'f07a1a', 'f08a2a', 'f07a1a', 'payaso', set()),
    'mero':        ('Mero', (4, 6, 12), 'normal', '5a4a30', '7a6a4a', 'b0a080', '5a4a30', 'manchas', {'bocazas'}),
    'trucha':      ('Trucha', (2, 3, 8), 'normal', '5a6a3a', 'c8b8a0', 'f0ece0', '8a8a5a', 'trucha', set()),
    'carpa':       ('Carpa', (2, 4, 8), 'normal', '5a4a1a', 'b8984a', 'e0d0a0', '8a6a3a', 'escamas', {'bigotes'}),
    'lucio':       ('Lucio', (2, 3, 12), 'largo', '3e4e22', '7a8a3a', 'e8e4c8', '6a6a3a', 'manchas_claras', {'dientes'}),
    'perca':       ('Perca', (2, 4, 7), 'normal', '4a5a1a', 'b8b040', 'e8e0b0', 'e06a2a', 'rayas_v', {'dorsal_alta'}),
    'siluro':      ('Siluro', (4, 4, 16), 'largo', '2e2e26', '4e4e40', 'b0a890', '3a3a30', 'manchas', {'bigotes', 'bocazas'}),
    'pirana':      ('Piraña', (1, 4, 5), 'normal', '5a6a6a', 'a0a8a8', 'd8402a', '6a6a6a', 'puntos', {'dientes'}),
    # ---- 26 más ----
    'anchoa':      ('Anchoa', (2, 3, 8), 'normal', '2e5a6a', 'c8d4dc', 'f0f4f4', '9aa8b0', 'franja_plata', {'horquilla'}),
    'lubina':      ('Lubina', (2, 4, 9), 'normal', '3e4e5e', 'b8c0c8', 'f0f2f2', '6a7480', 'linea', {'dorsal_alta'}),
    'dorada':      ('Dorada', (2, 5, 8), 'normal', '4a5a6a', 'b0b8c0', 'e8ecec', '7a8490', 'dorada', set()),
    'merluza':     ('Merluza', (2, 3, 10), 'largo', '3e3e46', 'a8acb0', 'e8e8ea', '6a6a72', 'liso', {'dientes'}),
    'rape':        ('Rape', (6, 4, 10), 'plano', '6a5a40', '7a6a4a', 'c8b8a0', '6a5a40', 'manchas', {'senuelo', 'dientes', 'bocazas'}),
    'lenguado':    ('Lenguado', (5, 1, 7), 'plano', '6a5a3a', '7a6a4a', 'f0ece0', '6a5a3a', 'manchas', set()),
    'besugo':      ('Besugo', (2, 5, 7), 'normal', 'a04a4a', 'd8a0a0', 'f0e0e0', 'c88080', 'hombro', set()),
    'salmonete':   ('Salmonete', (2, 3, 6), 'normal', 'b83a2a', 'e8907a', 'f4e0d8', 'e8a080', 'franja_amarilla', {'bigotes'}),
    'pez_cirujano': ('Pez cirujano', (1, 5, 6), 'normal', '1a40b0', '2a50c0', '3a60d0', '1a1a40', 'cirujano', {'cola_amarilla'}),
    'pez_angel':   ('Pez ángel', (1, 7, 5), 'alto', 'c8ccd0', 'e0e4e8', 'f0f2f4', 'd0d4d8', 'rayas_v', {'dorsal_alta'}),
    'pez_loro':    ('Pez loro', (2, 5, 9), 'normal', '2a9a8a', '4ab8a0', 'e080b0', '3aa0c0', 'escamas', {'pico_loro'}),
    'barracuda':   ('Barracuda', (2, 3, 14), 'largo', '3e4e58', 'b8c0c8', 'f0f0f0', '5a6670', 'rayas_tenues', {'dientes', 'horquilla'}),
    'anguila':     ('Anguila', (2, 2, 18), 'largo', '2e2e20', '4e4e30', 'c8c098', '3e3e28', 'liso', {'aleta_continua'}),
    'esturion':    ('Esturión', (3, 3, 16), 'largo', '4e4e46', '8a8a80', 'd8d4c8', '5a5a52', 'placas', {'bigotes', 'hocico_largo'}),
    'tilapia':     ('Tilapia', (2, 5, 7), 'normal', '5a6a5a', 'a8b0a0', 'd8d8c8', '7a8070', 'rayas_tenues', {'dorsal_alta'}),
    'carpin':      ('Carpín dorado', (1, 3, 4), 'normal', 'e07010', 'f08a1a', 'f8c060', 'f09a30', 'liso', {'velo'}),
    'koi':         ('Koi', (2, 4, 9), 'normal', 'f4f2ec', 'f4f2ec', 'f8f6f0', 'f0eee8', 'koi', {'bigotes'}),
    'betta':       ('Betta', (1, 3, 4), 'normal', '1a2aa0', '2a3ac0', '3a4ad0', 'c02a50', 'liso', {'velo', 'dorsal_alta'}),
    'guppy':       ('Guppy', (1, 2, 4), 'normal', '8a9090', 'a0a8a8', 'd0d4d4', 'f08a20', 'liso', {'velo'}),
    'pez_ciego':   ('Pez ciego de cueva', (1, 3, 6), 'normal', 'e8c0b8', 'f0d4cc', 'f8ece6', 'f0ccc4', 'liso', {'bigotes'}),
    'gamba_ciega': ('Gamba ciega', (1, 3, 5), 'normal', 'f0d0c8', 'f4dcd4', 'fceee8', 'f0c8c0', 'liso', set()),
    'tetra_neon':  ('Tetra neón', (1, 2, 5), 'normal', '4a4a3a', 'c8c8b8', 'f0f0e8', 'd0d0c0', 'neon', set()),
    'pez_mariposa': ('Pez mariposa', (1, 5, 5), 'alto', 'f0d020', 'f0e8d0', 'f4f0e0', 'f0d020', 'mariposa', set()),
    'pez_volador': ('Pez volador', (2, 2, 7), 'normal', '1e3a7a', 'a8c0e0', 'f0f4f8', '8aa0c8', 'liso', {'alas', 'horquilla'}),
    'arenque':     ('Arenque', (1, 3, 7), 'normal', '2e4e7a', 'c0ccd8', 'f0f4f8', '8a98a8', 'liso', {'horquilla'}),
    'rodaballo':   ('Rodaballo', (6, 1, 7), 'plano', '5e5038', '6a5a40', 'f0ece0', '5e5038', 'tuberculos', set()),
    'pez_napoleon': ('Pez napoleón', (4, 7, 12), 'normal', '1e6a5a', '3a9a8a', '6ab0a0', '2a7a6a', 'napoleon', {'joroba'}),
    'lampuga':     ('Lampuga', (2, 5, 10), 'normal', '1a5ab0', '3aa070', 'f0d030', '2a8aa0', 'puntos_azules', {'joroba', 'dorsal_larga', 'horquilla'}),
}


def _c(s):
    return hx(s)


def _kx(cara, u, w, k):
    """Columna k contada desde la parte delantera del pez en una cara lateral."""
    return u + w - 1 - k if cara == 'lado_a' else u + k


def _pintor_cuerpo(i, branquia=False):
    nombre, (W, H, L), forma, dor, fla, vie, ale, pat, ext = PECES[i]
    DOR, FLA, VIE, ALE = _c(dor), _c(fla), _c(vie), _c(ale)

    def f(p, cara, r):
        u, v, w, h = r
        plano = forma == 'plano'
        for x in range(u, u + w):
            for y in range(v, v + h):
                if cara == 'arriba':
                    c = DOR if not plano else FLA
                elif cara == 'abajo':
                    c = VIE
                else:
                    t = (y - v) / max(1, h - 1)
                    c = mezcla(DOR, FLA, min(1, t * 2.2)) if t < 0.55 else mezcla(FLA, VIE, (t - 0.55) / 0.45)
                if p.rng.random() < 0.08:
                    c = aclarar(c, 0.06) if p.rng.random() < 0.5 else oscurecer(c, 0.06)
                p.put(x, y, c)
        lado = cara in ('lado_a', 'lado_b')
        cara_dibujo = (cara == 'arriba') if plano else lado
        if cara_dibujo:
            _patron(p, r, pat, cara, i)
        if lado and pat == 'koi':
            _patron(p, r, pat, cara, i)
        if lado and h >= 3 and forma != 'plano':
            # brillo de escamas en medio cuadro (muy suave) y vientre algo más claro
            for x in range(u, u + w):
                for y in range(v + 1, v + h - 1):
                    if (x + y) % 2 == 0 and p.rng.random() < 0.25:
                        p.put(x, y, aclarar(p.img.getpixel((x, y)), 0.08))
            if pat in ('liso', 'escamas', 'rayas_tenues', 'puntos', 'manchas', 'manchas_suaves', 'manchas_claras',
                       'puntos_linea', 'ondas'):
                yl = v + max(1, h // 2 - (1 if h >= 5 else 0))
                for x in range(u, u + w):          # línea lateral
                    if (x - u) % 3 != 2:
                        p.put(x, yl, oscurecer(mezcla(DOR, FLA, 0.5), 0.12))
        if lado and branquia and forma != 'plano':
            x = _kx(cara, u, w, 0)                 # borde del opérculo (agalla) tras la cabeza
            for y in range(v + (1 if h > 3 else 0), v + h - (1 if h > 3 else 0)):
                p.put(x, y, oscurecer(mezcla(DOR, FLA, 0.6), 0.28))
    return f


def _patron(p, r, pat, cara, i):
    u, v, w, h = r
    nombre, (W, H, L), forma, dor, fla, vie, ale, _, ext = PECES[i]
    DOR, FLA, VIE = _c(dor), _c(fla), _c(vie)
    R = p.rng
    if pat == 'puntos_linea':
        for x in range(u + 1, u + w, 2):
            p.put(x, v + max(0, h // 3), oscurecer(DOR, 0.2))
    elif pat == 'ondas':
        for x in range(u, u + w):
            for y in range(v, v + max(1, h // 2)):
                if (x + 2 * (y - v)) % 3 == 0:
                    p.put(x, y, hx('101c18'))
    elif pat in ('manchas', 'manchas_suaves', 'manchas_claras', 'puntos', 'puntos_azules', 'tuberculos'):
        col = {'manchas': oscurecer(DOR, 0.35), 'manchas_suaves': aclarar(FLA, 0.12),
               'manchas_claras': hx('d8d8a0'), 'puntos': hx('c0c8c8'), 'puntos_azules': hx('40a0f0'),
               'tuberculos': hx('3e3424')}[pat]
        prob = 0.22 if pat != 'puntos_azules' else 0.12
        for x in range(u, u + w):
            for y in range(v, v + h):
                if R.random() < prob:
                    p.put(x, y, col)
    elif pat == 'leon':
        for x in range(u, u + w):
            if (x - u) % 2 == 0:
                for y in range(v, v + h):
                    p.put(x, y, hx('a83a1a') if (y + x) % 5 else hx('5a1a0a'))
    elif pat == 'payaso':
        for k in (0.1, 0.5, 0.88):
            x0 = u + int(k * (w - 1))
            for y in range(v, v + h):
                p.put(x0, y, BLANCO)
                for xb in (x0 - 1, x0 + 1):
                    if u <= xb < u + w and w > 4:
                        p.put(xb, y, NEGRO)
    elif pat == 'trucha':
        for x in range(u, u + w):
            p.put(x, v + h // 2, hx('e08a8a'))          # franja rosada
            for y in range(v, v + h // 2):
                if R.random() < 0.25:
                    p.put(x, y, hx('2a2a1a'))
    elif pat == 'escamas':
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x + (y % 2)) % 2 == 0 and R.random() < 0.6:
                    p.put(x, y, oscurecer(_c(fla), 0.15))
    elif pat == 'rayas_v':
        for x in range(u, u + w):
            if (x - u) % 3 == 1:
                for y in range(v, v + h):
                    p.put(x, y, hx('1e1e14'))
    elif pat == 'rayas_tenues':
        for x in range(u, u + w):
            if (x - u) % 3 == 1:
                for y in range(v, v + h * 2 // 3):
                    p.put(x, y, oscurecer(FLA, 0.22))
    elif pat == 'franja_plata':
        for x in range(u, u + w):
            p.put(x, v + h // 2, hx('e8f0f4'))
    elif pat == 'linea':
        for x in range(u, u + w):
            p.put(x, v + h // 3, oscurecer(DOR, 0.3))
    elif pat == 'dorada':
        for x in range(u, u + w):
            if (x - u) % 2 == 0:
                for y in range(v + h // 3, v + h):
                    p.put(x, y, oscurecer(FLA, 0.08))
    elif pat == 'hombro':
        xm = u + w - 2 if cara == 'lado_a' else u + 1     # mancha negra junto a la cabeza
        p.put(xm, v + 1, NEGRO)
    elif pat == 'franja_amarilla':
        for x in range(u, u + w):
            p.put(x, v + h // 2, hx('f0d040'))
    elif pat == 'cirujano':
        for x in range(u, u + w):
            p.put(x, v + 1, NEGRO)
            if (x - u) > w // 3:
                p.put(x, v + h - 2, NEGRO)
        for y in range(v + 1, v + h - 1):
            p.put(u + w // 3, y, NEGRO)
    elif pat == 'koi':
        for _ in range(3):
            cx, cy = u + R.randrange(w), v + R.randrange(h)
            col = hx('e04a1a') if R.random() < 0.7 else hx('1a1a1a')
            for x in range(cx - 2, cx + 2):
                for y in range(cy - 1, cy + 2):
                    if u <= x < u + w and v <= y < v + h and R.random() < 0.85:
                        p.put(x, y, col)
    elif pat == 'neon':
        for x in range(u, u + w):
            p.put(x, v + 0 if h < 2 else v, hx('30c8f0'))
            if x - u >= w // 2:
                p.put(x, v + h - 1, hx('e82a2a'))
    elif pat == 'mariposa':
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x - u) > w // 2:
                    p.put(x, y, hx('f0d020'))
                if (x - u + y - v) % 3 == 0 and (x - u) <= w // 2:
                    p.put(x, y, hx('c8b890'))
    elif pat == 'napoleon':
        for x in range(u, u + w):
            for y in range(v, v + h):
                if R.random() < 0.3:
                    p.put(x, y, hx('8ad0c0') if R.random() < 0.5 else hx('1a5a4a'))
    elif pat == 'placas':
        for x in range(u, u + w, 2):
            for y in (v, v + h // 2, v + h - 1):
                p.put(x, y, hx('d8d0b8'))


def _pintor_cabeza(i):
    cuerpo = _pintor_cuerpo(i)
    nombre, (W, H, L), forma, dor, fla, vie, ale, pat, ext = PECES[i]

    def f(p, cara, r):
        cuerpo(p, cara, r)
        u, v, w, h = r
        if i == 'pez_ciego':       # ciego: sin ojos
            return
        if pat == 'koi':
            pass
        if forma == 'plano':
            if cara == 'arriba':      # los dos ojos arriba
                p.put(u, v + h // 2, OJO); p.put(u + w - 1, v + h // 2, OJO)
            if cara == 'frente' and 'bocazas' in ext:
                for x in range(u, u + w):
                    p.put(x, v + h - 1, hx('3a2a20'))
            return
        if cara in ('lado_a', 'lado_b'):
            k = 1 if w >= 3 else 0
            x = _kx(cara, u, w, k)
            y = v + max(0, h // 3)
            if h >= 6 and w >= 3:          # ojo grande 2x2 con iris y brillo
                x2 = _kx(cara, u, w, k + 1)
                for xx in (x, x2):
                    p.put(xx, y, OJO); p.put(xx, y + 1, OJO)
                    if y > v:
                        p.put(xx, y - 1, oscurecer(_px_(p, xx, y - 1), 0.22))   # párpado
                if pat != 'mariposa':
                    p.put(x2, y, IRIS); p.put(x2, y + 1, oscurecer(IRIS, 0.35))
                p.put(x, y, BLANCO)
            else:
                p.put(x, y, OJO)
                if h >= 4:
                    p.put(_kx(cara, u, w, k + 1) if w > k + 1 else x, y, IRIS if pat != 'mariposa' else NEGRO)
            if pat == 'mariposa':
                for yy in range(v, v + h):
                    p.put(x, yy, NEGRO)
                p.put(x, y, BLANCO)
            # comisura de la boca
            p.put(_kx(cara, u, w, 0), v + h - (2 if h >= 4 else 1), oscurecer(_c(dor), 0.35))
        elif cara == 'frente':
            boca = hx('2a1a1a')
            p.put(u + w // 2, v + h - (1 if h > 2 else 1), boca)
            if 'bocazas' in ext:
                for x in range(u, u + w):
                    p.put(x, v + h - 1, boca)
            if 'dientes' in ext and w > 1:
                for x in range(u, u + w, 2):
                    p.put(x, v + h - 1, BLANCO)
            if 'pico_loro' in ext:
                for x in range(u, u + w):
                    p.put(x, v + h - 1, hx('e8f0e8'))
        if pat == 'dorada' and cara == 'arriba':
            for x in range(u, u + w):
                p.put(x, v, hx('f0c030'))
    return f


def _pintor_aleta(i, color=None, horquilla=False, perfil=None):
    """perfil: 'dorsal' (alta delante y baja detrás), 'anal' (igual pero hacia abajo), 'cola', None (rectangular).
    Radios alternos, borde exterior más claro y esquinas recortadas."""
    nombre, dims, forma, dor, fla, vie, ale, pat, ext = PECES[i]
    BASE = _c(color or ale)

    def f(p, cara, r):
        u, v, w, h = r
        lado = cara in ('lado_a', 'lado_b')
        for x in range(u, u + w):
            j = (x - _kx(cara, u, w, 0)) * (-1 if cara == 'lado_a' else 1) if lado else x - u   # 0 = delante
            for y in range(v, v + h):
                c = BASE if j % 2 == 0 else oscurecer(BASE, 0.14)        # radios
                if pat == 'leon':
                    c = hx('f4ece0') if (y - v) % 2 else hx('a83a1a')
                fuera = False
                if lado and perfil in ('dorsal', 'anal'):
                    alto = max(1, h - (j * h) // (w + 1))
                    k = (v + h - 1 - y) if perfil == 'dorsal' else (y - v)   # distancia a la base
                    fuera = k >= alto
                    if not fuera and k == alto - 1:
                        c = aclarar(c, 0.22)                              # borde claro
                elif lado and perfil == 'cola':
                    if j == w - 1:
                        c = aclarar(c, 0.2)
                    if not horquilla and j == w - 1 and h >= 4 and (y == v or y == v + h - 1):
                        fuera = True                                      # esquinas redondeadas
                    if horquilla and h >= 3:
                        mitad = (h - 1) / 2
                        if abs(y - v - mitad) < 0.8 + max(0, j - w // 2) * 0.5 and j >= w - max(1, w // 2):
                            fuera = True
                    if j == 0:
                        c = oscurecer(c, 0.1)
                p.put(x, y, TRANSP if fuera else c)
    return f


def pez(i):
    nombre, (W, H, L), forma, dor, fla, vie, ale, pat, ext = PECES[i]
    cuerpo_p = _pintor_cuerpo(i)
    cabeza_p = _pintor_cabeza(i)
    aleta_p = _pintor_aleta(i)
    hl = 2 if L < 8 else 3 if L < 13 else 4
    cuerpo_l = L - hl
    z0 = -L / 2
    ped_p = _pintor_cuerpo(i)
    cuerpo_p = _pintor_cuerpo(i, branquia=True)
    pl = max(1, L // 5) if forma not in ('plano',) and 'aleta_continua' not in ext and L >= 6 else 0
    ph = max(1, H - 2) if H >= 3 else H
    pw = W - 1 if W >= 3 else W
    hh = H - 1 if H >= 4 and forma != 'plano' else H
    hw = W - 1 if W >= 3 else W
    cajas = [C((-W / 2, -H / 2, z0 + hl), (W, H, cuerpo_l - pl), cuerpo_p),
             C((-hw / 2, -H / 2 + (H - hh) * 0.6, z0), (hw, hh, hl), cabeza_p, clave='cabeza')]
    if pl:
        cajas.append(C((-pw / 2, -ph / 2, L / 2 - pl), (pw, ph, pl), ped_p, clave='pedunculo'))
    hijos = []
    if forma != 'plano':
        dh = max(1, H // 2) + (2 if 'dorsal_alta' in ext else 0)
        dl = max(2, cuerpo_l // 2) if 'dorsal_larga' not in ext else cuerpo_l
        if 'aleta_continua' in ext:
            dl, dh = cuerpo_l, 1
        dz = z0 + hl + (0 if 'dorsal_larga' in ext or 'aleta_continua' in ext else max(0, cuerpo_l // 4))
        cajas.append(C((0, -H / 2 - dh, dz), (0, dh, dl), _pintor_aleta(i, perfil='dorsal'), clave='dorsal'))
        ah = 1 + (1 if 'dorsal_alta' in ext and forma == 'alto' else 0)
        cajas.append(C((0, H / 2, z0 + hl + cuerpo_l // 2), (0, ah + (1 if H >= 4 else 0), max(2, cuerpo_l // 3)), _pintor_aleta(i, perfil='anal'), clave='anal'))
        pec = 1 if W > 1 else 0
        if 'alas' in ext:
            cajas.append(C((W / 2, 0, z0 + hl), (5, 0, 4), aleta_p, clave='ala_d'))
            cajas.append(C((-W / 2 - 5, 0, z0 + hl), (5, 0, 4), aleta_p, clave='ala_i'))
        elif W >= 2:
            cajas.append(C((W / 2, H / 4, z0 + hl), (1 + pec, 0, 2), aleta_p, clave='pectoral_d'))
            cajas.append(C((-W / 2 - 1 - pec, H / 4, z0 + hl), (1 + pec, 0, 2), aleta_p, clave='pectoral_i'))
    else:
        # peces planos: borde de aleta alrededor
        cajas.append(C((-W / 2 - 1, 0, z0 + 1), (1, 0, L - 2), aleta_p, clave='borde_i'))
        cajas.append(C((W / 2, 0, z0 + 1), (1, 0, L - 2), aleta_p, clave='borde_d'))
    if 'espinas' in ext:
        cajas.append(C((0, -H / 2 - 4, z0 + hl), (0, 4, cuerpo_l), _pintor_aleta(i, perfil='dorsal'), clave='espinas'))
        cajas.append(C((W / 2, 0, z0 + hl), (4, 0, 3), _pintor_aleta(i), clave='abanico_d'))
        cajas.append(C((-W / 2 - 4, 0, z0 + hl), (4, 0, 3), _pintor_aleta(i), clave='abanico_i'))
    if 'pico' in ext:
        cajas.append(C((-0.5, -H / 2 + 1, z0 - 7), (1, 1, 7), lambda p, c, r: p.liso(r, c, _c(dor)), clave='pico'))
    if 'hocico_largo' in ext:
        cajas.append(C((-1, -0.5, z0 - 2), (2, 1, 2), cabeza_p, clave='hocico'))
    if 'joroba' in ext:
        cajas.append(C((-W / 2, -H / 2 - 1, z0), (W, 1, hl), cabeza_p, clave='joroba'))
    if 'bigotes' in ext:
        cajas.append(C((W / 2, H / 2 - 1, z0), (0, 2, 2), lambda p, c, r: p.liso(r, c, oscurecer(_c(dor), 0.1)), clave='bigote'))
        cajas.append(C((-W / 2, H / 2 - 1, z0), (0, 2, 2), lambda p, c, r: p.liso(r, c, oscurecer(_c(dor), 0.1)), clave='bigote'))
    if 'senuelo' in ext:
        cajas.append(C((-0.5, -H / 2 - 4, z0 + 1), (1, 4, 1), lambda p, c, r: p.liso(r, c, _c(dor)), clave='antena'))
        cajas.append(C((-0.5, -H / 2 - 5, z0 - 1), (1, 1, 2), lambda p, c, r: p.liso(r, c, hx('f0f0a0')), clave='luz'))
    if 'pinulas' in ext:
        for k in range(2):
            cajas.append(C((0, -H / 2 - 1, z0 + L - 4 + k * 1.5), (0, 1, 1), _pintor_aleta(i, 'e8c040'), clave='pinula'))
    # cola
    th = H + (2 if 'horquilla' in ext or 'velo' in ext else 0) + (2 if 'velo' in ext else 0)
    tl = max(2, L // 4) + (2 if 'velo' in ext else 0)
    if 'cola_corta' in ext:
        th, tl = H - 2, 2
    if 'aleta_continua' in ext:
        th, tl = 2, 3
    color_cola = 'f0d020' if 'cola_amarilla' in ext else None
    if forma == 'plano':
        cola = C((-W / 2 + 1, 0, 0), (W - 2, 0, tl), _pintor_aleta(i), clave='cola')
    else:
        cola = C((0, -th / 2, 0), (0, th, tl), _pintor_aleta(i, color_cola, horquilla='horquilla' in ext, perfil='cola'), clave='cola')
    hijos.append(P('tail_fin', (0, 0, L / 2), cajas=[cola]))
    y = 24 - H / 2 - (1 if forma != 'plano' else 0.5)
    return P('root', hijos=[P('body', (0, y, 0), cajas=cajas, hijos=hijos)])
