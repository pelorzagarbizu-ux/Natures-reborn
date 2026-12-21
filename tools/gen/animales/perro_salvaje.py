"""Perro salvaje africano (Lycaon pictus): cánido esbelto de pelaje a parches negros, naranjas y blancos, orejas grandes y redondas,
hocico negro y cola con la punta blanca. Cada individuo tiene un dibujo distinto. Variantes: clásico, oscuro, claro y casi blanco (raro)."""
from animales.cuad import armar, pintores

SEMILLA = [0]
BASE = dict(PELO='b8742c', PELO_OS='5a3c1c', PELO_CL='e0b070', VIENTRE='ece0c0', HOCICO='1c1612', NARIZ='0c0806', OJO='3a2010', PIERNA='241a12',
            COLA='1e1610', COLA_PUNTA='f6f0e4', OREJA_INT='d8b098')
TIPOS = [dict(),
         dict(PELO='6a4a28', PELO_OS='2e2010', PELO_CL='9a7448', VIENTRE='d0c098', PIERNA='1a120c'),
         dict(PELO='d09a50', PELO_OS='8e6030', PELO_CL='ecc888', VIENTRE='f6ecd0', PIERNA='3a2a1a'),
         dict(PELO='ecdcc0', PELO_OS='b49878', PELO_CL='f8f0e0', VIENTRE='ffffff', HOCICO='6a5a4c', PIERNA='8a7a68', COLA='4a3e34')]
MAN = ['1e1610', '120c08', '2e2214', '5a4a3a']


def modelo():
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, manchas=MAN[k], patas_oscuras=True, cejas=True, orejas_oscuras=False)
    return armar(pin, alto_pata=(4, 4, 1), grosor=2, cuerpo=(4, 5, 9), grupa=None, cabeza=(4, 4, 3), hocico=(2, 2, 3), oreja=(4, 4, 1, 8, 0),
                 cola=((3, 4, 3), (3, 4, 3), (3, 3, 3)), cola_rot=40, z_patas=(-3.5, 4), cabeza_dy=-0.5, hocico_dy=0.5)
