"""Serval (Leptailurus serval): gato esbelto de patas larguísimas y orejas enormes, pelaje dorado con manchas y rayas negras, cola corta anillada.
Variantes: dorado manchado, melánico (casi negro), pálido de manchas pequeñas y arena claro (raro)."""
from animales.cuad import armar, pintores

SEMILLA = [0]
BASE = dict(PELO='d8a448', PELO_OS='b4802c', PELO_CL='ecc878', VIENTRE='f4e8c8', HOCICO='f0e0c0', NARIZ='3a2420', OJO='c8a020', PIERNA='b88838',
            COLA='cc9a40', COLA_PUNTA='1e1610', OREJA_INT='e8c8b0')
TIPOS = [dict(),
         dict(PELO='28241e', PELO_OS='181410', PELO_CL='4a423a', VIENTRE='4e463c', HOCICO='56503e', NARIZ='0e0a08', OJO='d8b020', PIERNA='1e1a16', COLA='28241e', COLA_PUNTA='0e0a08', OREJA_INT='6a5648'),
         dict(PELO='e8c880', PELO_OS='c8a458', PELO_CL='f6e2a8', VIENTRE='fbf2dc', HOCICO='f8eed4', PIERNA='d8b068', COLA='e0b868'),
         dict(PELO='d8c8a0', PELO_OS='b8a478', PELO_CL='ece0c0', VIENTRE='f8f2e0', HOCICO='f8f2e4', PIERNA='c8b488', COLA='d0bc90', COLA_PUNTA='3a3028', OJO='88a850')]
MAN = ['1a1410', '0e0c0a', '3a2c1c', '2e241a']


def modelo():
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, manchas=MAN[k], anillos='1e1610', ojo_pupila='r', patas_oscuras=False, cejas=True)
    return armar(pin, alto_pata=(5, 4, 1), grosor=2, cuerpo=(4, 5, 8), grupa=None, cabeza=(4, 4, 3), hocico=(2, 2, 2), oreja=(3, 4, 1, 8, 0),
                 cola=((2, 4, 2), (2, 3, 2)), cola_rot=35, z_patas=(-3, 3.5), cabeza_dy=-1.0, hocico_dy=0.5)
