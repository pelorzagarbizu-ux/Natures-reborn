"""Lobo de crin (Chrysocyon brachyurus): el cánido más alto, de patas larguísimas y negras, pelaje rojizo dorado, crin negra erizable en la nuca,
orejas enormes y hocico fino. Variantes: rojizo, dorado claro, oscuro y albino pálido (raro)."""
from modelo import C
from comun import hx
from animales.cuad import armar, pintores
from pintura import pelaje

SEMILLA = [0]
BASE = dict(PELO='c0642c', PELO_OS='8e4418', PELO_CL='dc8c4c', VIENTRE='ecd8b8', HOCICO='2a1e18', NARIZ='0e0a08', OJO='b8821c', PIERNA='1c1410',
            COLA='b45c28', COLA_PUNTA='ecd8b8', OREJA_INT='e0b8a0')
TIPOS = [dict(),
         dict(PELO='d89448', PELO_OS='aa6c2c', PELO_CL='ecb472', VIENTRE='f6ead0', HOCICO='4a3828', PIERNA='4a3424', COLA='ca8438', COLA_PUNTA='f6ead0'),
         dict(PELO='7a3c1c', PELO_OS='502410', PELO_CL='a05c30', VIENTRE='c8a888', HOCICO='1a1210', PIERNA='120c08', COLA='6a3418', COLA_PUNTA='c8a888'),
         dict(PELO='f0e4d0', PELO_OS='d4c4a8', PELO_CL='f8f0e0', VIENTRE='ffffff', HOCICO='e8d8c4', NARIZ='d89098', OJO='7898c0', PIERNA='cfc0a8', COLA='eadcc4', COLA_PUNTA='ffffff', OREJA_INT='f0b8b4')]
CRIN = ['16100c', '0e0a08', '0c0806', 'a89880']


def modelo():
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, patas_oscuras=True, cejas=True, orejas_oscuras=True)
    cr = hx(CRIN[k])

    def crin(p, cara, r):
        pelaje(p, r, cara, cr, oscurecer_(cr), mechon=0.18, densidad=0.5)
    return armar(pin, alto_pata=(6, 5, 1), grosor=2, cuerpo=(4, 5, 9), grupa=None, cabeza=(4, 4, 3), hocico=(2, 2, 4), oreja=(3, 5, 1, 10, 0),
                 cola=((3, 4, 3), (3, 4, 3)), cola_rot=30, z_patas=(-3.5, 4), cabeza_dy=-1.5, hocico_dy=0.5,
                 extra_cuerpo=[C((-1.5, -3.5, -4.5), (3, 2, 5), crin, clave='crin')])


def oscurecer_(c):
    return tuple(int(v * 0.7) for v in c[:3]) + (255,)
