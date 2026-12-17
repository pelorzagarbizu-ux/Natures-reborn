"""Armaduras puestas (capas humanoid y humanoid_leggings, 64x32), diseñadas pieza a pieza:
polar (abrigo de piel de oso polar), sabana (cuero curtido con melena y piel moteada), escamas (cota de escamas de
cocodrilo con casco de mandíbula), coloso (placas de piel gruesa de rinoceronte con remaches de marfil) y plumas
(botas de plumas). Cada cara sabe qué parte del cuerpo es, para dibujar cuellos, cinturones, puños y cañas."""
import os
import random
from PIL import Image
from pintura import hx, oscurecer, aclarar, mezcla

T = (0, 0, 0, 0)


def caras(u, v, w, h, d):
    return {'arriba': (u + d, v, w, d), 'abajo': (u + d + w, v, w, d), 'der': (u, v + d, d, h),
            'frente': (u + d, v + d, w, h), 'izq': (u + d + w, v + d, d, h), 'detras': (u + 2 * d + w, v + d, w, h)}


CABEZA = caras(0, 0, 8, 8, 8)
SOMBRERO = caras(32, 0, 8, 8, 8)
CUERPO = caras(16, 16, 8, 12, 4)
BRAZO = caras(40, 16, 4, 12, 4)
PIERNA = caras(0, 16, 4, 12, 4)
LUZ_CARA = {'arriba': 0.10, 'frente': 0.0, 'der': -0.08, 'izq': -0.08, 'detras': -0.14, 'abajo': -0.2}


def luz(c, cara):
    k = LUZ_CARA[cara]
    return aclarar(c, k) if k > 0 else oscurecer(c, -k) if k < 0 else c


def pintar(img, region, f, filas=None, solo=None, tapas=True):
    """f(x, y, cara, w, h) -> color o None (transparente). filas recorta las caras laterales (botas, pantalón)."""
    px = img.load()
    for cara, (u, v, w, h) in region.items():
        if solo and cara not in solo:
            continue
        if not tapas and cara in ('arriba', 'abajo'):
            continue   # sin tapas: quedarían flotando dentro del cuerpo
        y0, y1 = filas if filas and cara not in ('arriba', 'abajo') else (0, h)
        for y in range(y0, y1):
            for x in range(w):
                c = f(x, y, cara, w, h)
                px[u + x, v + y] = T if c is None else luz(c, cara)


def ruido(x, y, semilla, n=4):
    return random.Random(x * 7919 + y * 104729 + semilla * 31).randrange(n)


def hueco_cara(x, y, cara, w, h, arriba=2):
    """El hueco de la cara del casco (se ve la cara del jugador)."""
    return cara == 'frente' and 1 <= x < w - 1 and arriba <= y < h - 1


def contorno(img, region, filas=None, k=0.22):
    """Oscurece el borde de cada cara y aclara la arista de arriba: da volumen de pieza."""
    px = img.load()
    for cara, (u, v, w, h) in region.items():
        if cara in ('arriba', 'abajo'):
            continue
        y0, y1 = filas if filas else (0, h)
        for y in range(y0, y1):
            for x in range(w):
                c = px[u + x, v + y]
                if c[3] == 0:
                    continue
                if y == y1 - 1:
                    px[u + x, v + y] = oscurecer(c, k)
                elif y == y0:
                    px[u + x, v + y] = aclarar(c, k * 0.6)


# ------------------------------------------------------------------ piel de oso polar
def polar():
    piel, piel2, sombra, cuero, cuero_os, oro = (hx(c) for c in ('f2f4f1', 'dfe6e9', 'bcc7cd', '7a5534', '4a3220', 'e0b84a'))

    def pelo(x, y, cara, s):
        r = ruido(x, y // 2, s)
        return piel if r < 2 else piel2 if r == 2 else sombra

    def casco(x, y, cara, w, h):
        # yelmo de cráneo de oso: placas de hueso blanco con juntas y remaches, no una capucha
        if hueco_cara(x, y, cara, w, h, arriba=3):
            return None
        hueso, junta, rem = hx('ece8dc'), hx('b8b2a2'), hx('8a8272')
        c = hueso if (x + y) % 5 else hx('dcd6c6')
        if y % 4 == 3 or (cara in ('der', 'izq', 'detras') and x % 4 == 3):
            c = junta
        if y % 4 == 1 and x % 4 == 1:
            c = rem
        if cara == 'frente' and y == 2:
            c = hx('8a6a4a')                     # tira de cuero sobre los ojos
        return c

    def peto(x, y, cara, w, h):
        c = pelo(x, y, cara, 2)
        if y <= 1:
            c = piel if y == 0 else piel2         # cuello de piel esponjoso
        if y in (h - 3, h - 2):
            c = cuero if y == h - 3 else cuero_os  # cinturón
            if cara == 'frente' and x in (w // 2 - 1, w // 2):
                c = oro                          # hebilla
        if cara == 'frente' and 2 <= y < h - 3 and x == w // 2:
            c = sombra                           # cierre del abrigo
        if cara == 'frente' and 2 <= y < h - 3 and x == w // 2 + 1 and y % 3 == 0:
            c = cuero                            # botones de cuero
        if cara in ('frente', 'detras') and 2 <= y < h - 3 and (x + y) == 4:
            c = cuero                            # correa cruzada al pecho
        return c

    def brazo(x, y, cara, w, h):
        c = pelo(x, y, cara, 3)
        if y >= h - 3:
            c = piel if y < h - 1 else piel2     # puño de piel
            if y == h - 3:
                c = sombra
        return c

    def botas(x, y, cara, w, h):
        c = pelo(x, y, cara, 4)
        if y == 7:
            c = piel
        if y >= h - 1:
            c = cuero_os                         # suela
        if y == h - 2:
            c = sombra
        return c

    def pantalon(x, y, cara, w, h):
        c = pelo(x, y, cara, 5)
        if cara in ('frente',) and y in (4, 5):
            c = cuero                            # rodillera de cuero
        return c

    def cintura(x, y, cara, w, h):
        return cuero if y in (8, 9) else pelo(x, y, cara, 6)

    return dict(casco=casco, peto=peto, brazo=brazo, botas=botas, pantalon=pantalon, cintura=cintura)


# ------------------------------------------------------------------ cuero de sabana con melena
def sabana():
    cuero, cuero_cl, cuero_os, costura, mancha, hueso, hueso_os = (hx(c) for c in (
        'c08a52', 'd8a86a', '7a4e28', '5a3618', '3a2412', 'efe6cf', 'c8bb98'))
    mel, mel_cl, mel_os = hx('a8742e'), hx('c89040'), hx('5a3816')

    def piel(x, y, cara, s):
        c = cuero if ruido(x, y, s, 5) else cuero_cl
        return c

    def moteado(x, y, cara, s):
        c = hx('dcae5e')
        if ruido(x // 2, y // 2, s, 5) == 0 or ruido(x, y, s + 9, 9) == 0:
            c = mancha
        return c

    def casco(x, y, cara, w, h):
        if hueco_cara(x, y, cara, w, h, arriba=3):
            return None
        c = cuero_os if ruido(x, y, 11, 4) else costura   # cuero oscuro curtido
        if cara == 'frente' and y == 2:
            c = hueso                                    # diadema de colmillos sobre los ojos
        if cara == 'arriba' and (x == 3 or x == 4):
            c = cuero
        return c

    def melena(x, y, cara, w, h):
        if cara == 'frente' and 1 <= x < w - 1 and 1 <= y < h - 1:
            return None
        if cara == 'abajo':
            return None
        r = ruido(x, y, 12, 6)
        c = mel if r < 3 else mel_cl if r < 5 else mel_os
        if cara in ('der', 'izq', 'detras') and y >= h - 2:
            c = mel_os if (x + y) % 2 else mel   # mechones largos que caen
        return c

    def peto(x, y, cara, w, h):
        c = piel(x, y, cara, 13)
        if cara in ('frente', 'detras') and 2 <= x < w - 2 and 2 <= y < h - 3:
            c = moteado(x, y, cara, 14)          # panel de piel moteada
            if x in (2, w - 3):
                c = costura
        if y == 1 and cara == 'frente':
            c = hueso if x % 2 else hueso_os      # collar de colmillos
        if y in (h - 3, h - 2):
            c = cuero_os if y == h - 3 else costura
            if cara == 'frente' and x in (w // 2 - 1, w // 2):
                c = hueso                        # hebilla de hueso
        return c

    def brazo(x, y, cara, w, h):
        c = moteado(x, y, cara, 15) if y < 3 else piel(x, y, cara, 16)
        if y == 3:
            c = costura
        if y >= h - 5:                           # brazal con cordones cruzados
            c = cuero_os if (x + y) % 3 else hueso_os
        return c

    def botas(x, y, cara, w, h):
        c = cuero_os if (x + y) % 3 else costura  # tiras enrolladas
        if y == 7:
            c = hueso_os
        if y >= h - 1:
            c = mancha
        return c

    def pantalon(x, y, cara, w, h):
        c = piel(x, y, cara, 17)
        if cara == 'frente' and 1 <= y <= 4:
            c = moteado(x, y, cara, 18)
        if cara in ('der', 'izq') and x == 1:
            c = costura
        return c

    def cintura(x, y, cara, w, h):
        return cuero_os if y in (8, 9) else piel(x, y, cara, 19)

    return dict(casco=casco, melena=melena, peto=peto, brazo=brazo, botas=botas, pantalon=pantalon, cintura=cintura)


# ------------------------------------------------------------------ escamas de cocodrilo
def escamas():
    alta, base, baja, junta = (hx(c) for c in ('8aa05a', '5e7a3c', '3e5226', '26331a'))
    vientre, vientre_os, hueso, hueso_os, cuero, bronce = (hx(c) for c in ('b4b072', '8a8650', 'efe6cf', 'c8bb98', '4a3424', 'c08a3a'))

    def escama(x, y):
        """Escamas de 3x2 en filas desplazadas: arriba iluminada, abajo con sombra."""
        fila = y // 2
        xx = (x + (fila % 2) * 2) % 3
        if xx == 2:
            return junta if y % 2 else baja
        return alta if y % 2 == 0 else base

    def casco(x, y, cara, w, h):
        if hueco_cara(x, y, cara, w, h, arriba=3):
            return None
        c = escama(x, y)
        if cara == 'frente' and y == 2 and 1 <= x < w - 1:
            c = hueso if x % 2 else hueso_os     # fila de dientes: casco de mandíbula
        if cara == 'frente' and y == 1 and x in (2, 5):
            c = hx('d8b040')                     # ojos de cocodrilo sobre la frente
        if cara in ('arriba', 'detras') and x in (3, 4) and (cara == 'arriba' or y < 4):
            c = hueso if (y % 2 == 0) else base  # cresta de osteodermos
        return c

    def peto(x, y, cara, w, h):
        c = escama(x, y)
        if cara == 'frente' and 1 <= x < w - 1 and 2 <= y < h - 3:
            c = vientre if (x % 3 and y % 3) else vientre_os   # placas del vientre
        if cara == 'detras' and x in (3, 4) and y % 2 == 0 and y < h - 3:
            c = hueso                            # osteodermos en la espalda
        if y == 0:
            c = cuero
        if y in (h - 3, h - 2):
            c = cuero
            if x % 3 == 1:
                c = bronce                       # remaches del cinturón
        return c

    def brazo(x, y, cara, w, h):
        c = escama(x, y)
        if y <= 1:
            c = hueso_os if y == 0 else base     # hombrera
        if y >= h - 2:
            c = cuero
        return c

    def botas(x, y, cara, w, h):
        c = escama(x, y)
        if y == 7:
            c = cuero
        if y >= h - 1:
            c = junta
        return c

    def pantalon(x, y, cara, w, h):
        c = escama(x, y)
        if cara == 'frente' and y in (5,):
            c = cuero
        return c

    def cintura(x, y, cara, w, h):
        return cuero if y in (8, 9) else escama(x, y)

    return dict(casco=casco, peto=peto, brazo=brazo, botas=botas, pantalon=pantalon, cintura=cintura)


# ------------------------------------------------------------------ coloso: placas de piel gruesa
def coloso():
    gris, gris_cl, gris_os, arruga, marfil, marfil_os, cuero = (hx(c) for c in (
        '8a8578', 'a8a394', '5e5a50', '4a463e', 'efe6cf', 'c8bb98', '3e3428'))

    def placa(x, y, ancho=4, alto=4, s=0):
        """Placas con bisel y remaches de marfil en las esquinas."""
        xx, yy = x % ancho, y % alto
        if yy == alto - 1 or xx == ancho - 1:
            return arruga
        if yy == 0 or xx == 0:
            c = gris_cl
        else:
            c = gris if ruido(x, y, s, 4) else gris_os
        if (xx, yy) in ((1, 1),) and (x // ancho + y // alto) % 2 == 0:
            c = marfil
        return c

    def casco(x, y, cara, w, h):
        if hueco_cara(x, y, cara, w, h, arriba=3):
            if cara == 'frente' and x in (3, 4) and y < 6:
                return gris_os if y > 3 else gris   # protector de la nariz
            return None
        c = placa(x, y, 4, 4, 21)
        if cara == 'frente' and y <= 2 and x in (3, 4):
            c = marfil if y < 2 else marfil_os      # cuerno de marfil sobre la frente
        if cara == 'arriba' and x in (3, 4) and y >= 5:
            c = marfil
        return c

    def peto(x, y, cara, w, h):
        c = placa(x, y, 4, 3, 22)
        if y == 0:
            c = marfil_os
        if y in (h - 3, h - 2):
            c = cuero
            if cara == 'frente' and x in (w // 2 - 1, w // 2):
                c = marfil
        return c

    def brazo(x, y, cara, w, h):
        if y <= 3:                                # hombrera grande de marfil
            return marfil if (x + y) % 3 else marfil_os if y < 3 else arruga
        c = placa(x, y, 4, 4, 23)
        if y >= h - 2:
            c = cuero
        return c

    def botas(x, y, cara, w, h):
        c = placa(x, y, 4, 3, 24)
        if y == 7:
            c = marfil_os
        if y >= h - 2:
            c = marfil if cara == 'frente' else gris_os   # puntera de marfil
        return c

    def pantalon(x, y, cara, w, h):
        c = placa(x, y, 4, 4, 25)
        if cara == 'frente' and y in (4, 5) and 1 <= x <= 2:
            c = marfil_os                         # rodilleras
        return c

    def cintura(x, y, cara, w, h):
        return cuero if y in (8, 9) else placa(x, y, 4, 4, 26)

    return dict(casco=casco, peto=peto, brazo=brazo, botas=botas, pantalon=pantalon, cintura=cintura)


# ------------------------------------------------------------------ botas de plumas
def plumas():
    pluma, pluma_os, punta, cuero, cuero_os, oro = (hx(c) for c in ('f4efe0', 'd8cfb8', '4a3a2a', '7a5a3a', '4a3424', 'd8c070'))

    def botas(x, y, cara, w, h):
        if y <= 9:
            # plumas superpuestas en dos filas, puntas oscuras abajo, apuntando hacia arriba
            fila = (y - 7)
            col = (x + fila) % 2
            c = pluma if col else pluma_os
            if y == 9 or (y == 8 and col == 0):
                c = punta
            return c
        if y == h - 1:
            return cuero_os
        return cuero if x % 3 else oro            # cordones dorados
    return dict(botas=botas)


DISENOS = {'polar': polar, 'sabana': sabana, 'escamas': escamas, 'coloso': coloso, 'plumas': plumas}


def generar(A, escribir):
    for nombre, fab in DISENOS.items():
        d = fab()
        l1 = Image.new('RGBA', (64, 32), T)
        l2 = Image.new('RGBA', (64, 32), T)
        if 'casco' in d:
            pintar(l1, CABEZA, d['casco'])
            contorno(l1, CABEZA, k=0.18)
        if 'melena' in d:
            pintar(l1, SOMBRERO, d['melena'])
        if 'peto' in d:
            pintar(l1, CUERPO, d['peto'])
            pintar(l1, BRAZO, d['brazo'])
            contorno(l1, CUERPO)
            contorno(l1, BRAZO)
        pintar(l1, PIERNA, d['botas'], filas=(7, 12), solo=('der', 'frente', 'izq', 'detras', 'abajo'))
        contorno(l1, PIERNA, filas=(7, 12))
        if 'pantalon' in d:
            pintar(l2, CUERPO, d['cintura'], filas=(8, 12), tapas=False)
            pintar(l2, PIERNA, d['pantalon'], filas=(0, 9), tapas=False)
            contorno(l2, PIERNA, filas=(0, 9))
        for capa, img in (('humanoid', l1), ('humanoid_leggings', l2)):
            ruta = os.path.join(A, 'textures/entity/equipment/%s/%s.png' % (capa, nombre))
            os.makedirs(os.path.dirname(ruta), exist_ok=True)
            img.save(ruta)
        escribir(os.path.join(A, 'equipment/%s.json' % nombre), {'layers': {
            'humanoid': [{'texture': 'animales:%s' % nombre}],
            'humanoid_leggings': [{'texture': 'animales:%s' % nombre}],
        }})
