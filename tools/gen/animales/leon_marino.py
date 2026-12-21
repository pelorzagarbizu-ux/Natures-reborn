"""León marino (Zalophus): cuerpo largo y liso de pelo corto, cuello grueso y fuerte, hocico afilado con bigotes, orejillas visibles y aletas largas
sobre las que camina. Variantes: pardo, oscuro de crin clara (macho), dorado claro y albino-crema (raro)."""
from animales.cuad import armar, pintores

SEMILLA = [0]
BASE = dict(PELO='6a4a32', PELO_OS='4a3222', PELO_CL='8a6a4c', VIENTRE='7a5a40', HOCICO='8a6a4c', NARIZ='1a1210', OJO='140e0a', PIERNA='3a2a1e',
            COLA='4a3222', COLA_PUNTA='3a2a1e', OREJA_INT='5a4030')
TIPOS = [dict(),
         dict(PELO='3a2a20', PELO_OS='261a14', PELO_CL='9a7c5a', VIENTRE='4a382a', HOCICO='9a7c5a', PIERNA='241810', COLA='2a1e16', COLA_PUNTA='241810'),
         dict(PELO='b8905c', PELO_OS='987448', PELO_CL='d8b886', VIENTRE='c8a070', HOCICO='d8b886', PIERNA='8a6a40', COLA='a88050', COLA_PUNTA='8a6a40'),
         dict(PELO='e0d0b4', PELO_OS='c8b494', PELO_CL='f2e8d4', VIENTRE='ece0c8', HOCICO='f2e8d4', NARIZ='6a5048', OJO='a83040', PIERNA='c8b494', COLA='d8c8a8', COLA_PUNTA='c8b494')]
MAN = ['5e4230', '34261c', 'a88454', 'd8c8ac']


def modelo():
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, manchas=MAN[k], ojo_pupila='r', patas_oscuras=False)
    return armar(pin, alto_pata=(2, 1, 1), grosor=2, cuerpo=(7, 6, 15), grupa=None, cabeza=(5, 5, 5), hocico=(2, 2, 4), oreja=(1, 1, 1, 6, 0),
                 cola=((2, 3, 2),), cola_rot=55, z_patas=(-5, 5), cabeza_dy=-3.0, hocico_dy=0.8, hueco=1.0)
