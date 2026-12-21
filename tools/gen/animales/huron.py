"""Hurón (Mustela putorius furo): cuerpo larguísimo y flexible, patas cortas, cabeza pequeña de orejas redondas, antifaz oscuro,
pelaje crema con la cola y las patas oscuras. Variantes: polecat (antifaz), albino de ojos rosas, canela y plateado."""
from modelo import P
from comun import hx
from animales.cuad import armar, pintores

SEMILLA = [0]
BASE = dict(PELO='4a3a2c', PELO_OS='2e241a', PELO_CL='b8a484', VIENTRE='d8c8a4', HOCICO='e8dcc0', NARIZ='3a2a24', OJO='3a1c0c', PIERNA='2a2018',
            COLA='3a2c20', COLA_PUNTA='1e160e', OREJA_INT='d8b8a0')
TIPOS = [dict(),
         dict(PELO='f4eee0', PELO_OS='e4dac4', PELO_CL='fbf6ec', VIENTRE='ffffff', HOCICO='f8d8d0', NARIZ='e89aa0', OJO='b8202c', PIERNA='f0e8d8', COLA='f4eee0', COLA_PUNTA='f4eee0', OREJA_INT='f2b8b4'),
         dict(PELO='b88a52', PELO_OS='8e6232', PELO_CL='d8b27c', VIENTRE='ecd8b0', HOCICO='f0e0c0', NARIZ='5a3a2a', OJO='4a2410', PIERNA='6a4424', COLA='8a5e32', COLA_PUNTA='4a2c14', OREJA_INT='e0b8a0'),
         dict(PELO='8a8a92', PELO_OS='5e5e68', PELO_CL='c4c4cc', VIENTRE='e4e4e8', HOCICO='ececf0', NARIZ='3a3438', OJO='2a2016', PIERNA='4a4a52', COLA='6a6a74', COLA_PUNTA='34343c', OREJA_INT='d8c0c4')]
MASCARA = ['1e1610', None, '4a2c14', '3a3a42']


def modelo():
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, mascara=MASCARA[k], patas_oscuras=True, orejas_oscuras=False)
    return armar(pin, alto_pata=(2, 2, 1), grosor=2, cuerpo=(4, 4, 11), grupa=None, cabeza=(4, 3, 3), hocico=(2, 2, 2), oreja=(2, 2, 1, 6, 0),
                 cola=((3, 4, 3), (3, 4, 3), (2, 3, 2)), cola_rot=28, z_patas=(-4, 4.5), cabeza_dy=0.0, hocico_dy=0.5)
