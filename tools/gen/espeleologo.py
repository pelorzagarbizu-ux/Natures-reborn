"""Aldeano espeleólogo: oficio nuevo con puesto de trabajo en el farol de espeleólogo. Compra guano, seda de cueva,
quitina y nidos de salangana; vende faroles, bayas luminosas, dripstone, musgo y huevos de bichos de cueva.
Genera el bloque (modelo, textura, receta, botín), los intercambios por niveles y la textura del oficio.
Se ejecuta al importarlo, como naturalista.py."""
import json, os, random
from PIL import Image

AQUI = os.path.dirname(os.path.abspath(__file__))
RAIZ = os.path.join(AQUI, '../../src/main/resources')
D = os.path.join(RAIZ, 'data')
A = os.path.join(RAIZ, 'assets/animales')
E = 'minecraft:emerald'
R = random.Random(11)

NIVELES = {
    1: [('guano', ('animales:guano', 10), (E, 1), 16, 2), ('seda', ('animales:seda_cueva', 6), (E, 1), 16, 2),
        ('farol', (E, 3), ('animales:farol_espeleologo', 1), 6, 5), ('antorchas', (E, 1), ('minecraft:torch', 8), 16, 1)],
    2: [('quitina', ('animales:quitina', 4), (E, 1), 12, 10), ('bayas', (E, 1), ('minecraft:glow_berries', 6), 12, 8),
        ('cuerda', (E, 1), ('minecraft:string', 6), 12, 8), ('linterna', (E, 3), ('minecraft:lantern', 1), 8, 8)],
    3: [('nidos', ('animales:nido_salangana', 2), (E, 2), 10, 15), ('dripstone', (E, 1), ('minecraft:pointed_dripstone', 6), 12, 15),
        ('musgo', (E, 1), ('minecraft:moss_block', 6), 12, 15), ('amatista', (E, 2), ('minecraft:amethyst_shard', 4), 10, 15)],
    4: [('espeleobotas', (E, 5), ('minecraft:iron_boots', 1), 4, 20), ('azalea', (E, 4), ('minecraft:flowering_azalea', 1), 6, 20),
        ('hongo', (E, 2), ('minecraft:glow_lichen', 6), 12, 20)],
    5: [('huevo_pez_ciego', (E, 22), ('animales:pez_ciego_spawn_egg', 1), 2, 30), ('huevo_salangana', (E, 24), ('animales:salangana_spawn_egg', 1), 2, 30),
        ('huevo_ciempies', (E, 28), ('animales:ciempies_gigante_spawn_egg', 1), 2, 30), ('huevo_gamba', (E, 22), ('animales:gamba_ciega_spawn_egg', 1), 2, 30)],
}
CUANTOS = {1: 2, 2: 2, 3: 2, 4: 2, 5: 2}


def escribir(ruta, obj):
    os.makedirs(os.path.dirname(ruta), exist_ok=True)
    with open(ruta, 'w', encoding='utf-8') as f:
        json.dump(obj, f, ensure_ascii=False, indent=2)


H = lambda s: tuple(int(s[i:i + 2], 16) for i in (0, 2, 4)) + (255,)

# ---- bloque: farol de espeleólogo (marco de hierro oscuro con cristal ámbar que da luz) ----
HIERRO, HIERRO_C, HIERRO_O = H('4a4c52'), H('6a6c74'), H('2a2c30')
AMBAR, AMBAR_C, AMBAR_O = H('e8a838'), H('f8d878'), H('b87820')
img = Image.new('RGBA', (16, 16), HIERRO)
for x in range(16):
    for y in range(16):
        borde = x in (0, 15) or y in (0, 15)
        marco = x in (1, 14) or y in (1, 14) or x in (7, 8)
        if borde:
            c = HIERRO_O
        elif marco and not (3 <= y <= 12 and x in (7, 8) and False):
            c = HIERRO_C if (x + y) % 4 else HIERRO
        else:
            c = AMBAR if R.random() > 0.3 else AMBAR_O
            if x in (4, 5, 11, 12) and 3 <= y <= 5:
                c = AMBAR_C          # brillo
        img.putpixel((x, y), c)
for x, y in ((0, 0), (15, 0), (0, 15), (15, 15), (3, 3), (12, 3), (3, 12), (12, 12)):
    img.putpixel((x, y), HIERRO_C)   # remaches
os.makedirs(os.path.join(A, 'textures/block'), exist_ok=True)
img.save(os.path.join(A, 'textures/block/farol_espeleologo.png'))
escribir(os.path.join(A, 'models/block/farol_espeleologo.json'), {'parent': 'minecraft:block/cube_all', 'textures': {'all': 'animales:block/farol_espeleologo'}})
escribir(os.path.join(A, 'blockstates/farol_espeleologo.json'), {'variants': {'': {'model': 'animales:block/farol_espeleologo'}}})
escribir(os.path.join(A, 'items/farol_espeleologo.json'), {'model': {'type': 'minecraft:model', 'model': 'animales:block/farol_espeleologo'}})
escribir(os.path.join(D, 'animales/loot_table/blocks/farol_espeleologo.json'), {'type': 'minecraft:block', 'pools': [{'rolls': 1, 'entries': [
    {'type': 'minecraft:item', 'name': 'animales:farol_espeleologo'}], 'conditions': [{'condition': 'minecraft:survives_explosion'}]}],
    'random_sequence': 'animales:blocks/farol_espeleologo'})
escribir(os.path.join(D, 'animales/recipe/farol_espeleologo.json'), {
    'type': 'minecraft:crafting_shaped', 'category': 'equipment', 'pattern': ['III', 'ITI', 'III'],
    'key': {'I': 'minecraft:iron_ingot', 'T': 'minecraft:torch'}, 'result': {'id': 'animales:farol_espeleologo', 'count': 1}})
escribir(os.path.join(D, 'minecraft/tags/block/mineable/pickaxe.json'), {'replace': False, 'values': ['animales:farol_espeleologo']})

# ---- intercambios ----
for n, lista in NIVELES.items():
    ids = []
    for nombre, (qi, qn), (di, dn), usos, xp in lista:
        ids.append('animales:espeleologo/%s' % nombre)
        escribir(os.path.join(D, 'animales/villager_trade/espeleologo/%s.json' % nombre), {
            'wants': {'id': qi, 'count': qn}, 'gives': {'id': di, 'count': dn}, 'max_uses': usos, 'xp': xp, 'reputation_discount': 0.05})
    escribir(os.path.join(D, 'animales/tags/villager_trade/espeleologo/level_%d.json' % n), {'values': ids})
    escribir(os.path.join(D, 'animales/trade_set/espeleologo/level_%d.json' % n), {
        'amount': CUANTOS[n], 'trades': '#animales:espeleologo/level_%d' % n, 'random_sequence': 'animales:trade_set/espeleologo/level_%d' % n})

# ---- textura del oficio: casco de minero con lámpara, chaqueta de cuero oscuro con correas, pañuelo gris ----
sk = Image.new('RGBA', (64, 64), (0, 0, 0, 0))
CASCO, CASCO_O, LAMPARA, LUZ = H('c8a028'), H('9a7a18'), H('d8d8d0'), H('fff0a0')
CUERO, CUERO_O, CORREA, PANO = H('4a3626'), H('34261a'), H('2a1e14'), H('7a7a80')


def caras(u, v, w, h, d):
    return {'arriba': (u + d, v, w, d), 'abajo': (u + d + w, v, w, d), 'der': (u, v + d, d, h), 'frente': (u + d, v + d, w, h),
            'izq': (u + d + w, v + d, d, h), 'detras': (u + 2 * d + w, v + d, w, h)}


def llenar(r, col, oscuro, ruido=0.15, filas=None):
    x0, y0, w, h = r
    for x in range(x0, x0 + w):
        for y in range(y0, y0 + (filas if filas else h)):
            sk.putpixel((x, y), oscuro if R.random() < ruido else col)


cs = caras(32, 0, 8, 10, 8)
llenar(cs['arriba'], CASCO, CASCO_O)
for k in ('der', 'frente', 'izq', 'detras'):
    llenar(cs[k], CASCO, CASCO_O, filas=3)
x0, y0, w, h = cs['frente']
for x in (x0 + 3, x0 + 4):
    sk.putpixel((x, y0 + 1), LAMPARA)               # lámpara del casco
    sk.putpixel((x, y0), LUZ)
for x in range(x0, x0 + w):
    sk.putpixel((x, y0 + 3), CASCO_O)               # borde del casco
cc = caras(0, 38, 8, 20, 6)
for k in ('der', 'izq', 'detras'):
    llenar(cc[k], CUERO, CUERO_O, filas=14)
x0, y0, w, h = cc['frente']
for y in range(y0, y0 + 14):
    for x in range(x0, x0 + w):
        if x in (x0 + 3, x0 + 4):
            continue
        sk.putpixel((x, y), CUERO_O if R.random() < 0.15 else CUERO)
for k in range(8):                                  # correa cruzada con pico colgando
    sk.putpixel((x0 + k, y0 + 1 + k if k + 1 < 14 else y0 + 13), CORREA)
for x in range(x0 + 2, x0 + 6):
    sk.putpixel((x, y0), PANO)                      # pañuelo
sk.putpixel((x0 + 3, y0 + 1), PANO)
sk.putpixel((x0 + 4, y0 + 1), PANO)
llenar(cc['arriba'], CUERO, CUERO_O)
base = os.path.join(A, 'textures/entity')
os.makedirs(os.path.join(base, 'villager/profession'), exist_ok=True)
os.makedirs(os.path.join(base, 'zombie_villager/profession'), exist_ok=True)
sk.save(os.path.join(base, 'villager/profession/espeleologo.png'))
sk.save(os.path.join(base, 'zombie_villager/profession/espeleologo.png'))

TEXTOS = {'entity.animales.villager.espeleologo': ('Espeleólogo', 'Speleologist'),
          'block.animales.farol_espeleologo': ('Farol de espeleólogo', "Speleologist's Lantern"),
          'item.animales.farol_espeleologo': ('Farol de espeleólogo', "Speleologist's Lantern")}
