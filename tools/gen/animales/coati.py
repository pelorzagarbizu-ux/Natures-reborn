"""Coatí (Nasua nasua): hocico largo y móvil, cola larga anillada que lleva tiesa, pelaje pardo rojizo, manchas blancas junto a los ojos
y antifaz oscuro. Variantes: pardo, rojizo, grisáceo y casi negro (raro)."""
from animales.cuad import armar, pintores

SEMILLA = [0]
BASE = dict(PELO='7a5030', PELO_OS='4e3020', PELO_CL='a47a4c', VIENTRE='c8a878', HOCICO='d8c098', NARIZ='1a1210', OJO='2a1608', PIERNA='2e2018',
            COLA='6a4428', COLA_PUNTA='2a1c12', OREJA_INT='b89878')
TIPOS = [dict(),
         dict(PELO='a85c2c', PELO_OS='7a3c1c', PELO_CL='c88450', VIENTRE='e0b888', HOCICO='ecd0a8', PIERNA='4a2c1c', COLA='9a5428', COLA_PUNTA='3a2418'),
         dict(PELO='6c6458', PELO_OS='46403a', PELO_CL='98907e', VIENTRE='bcb4a0', HOCICO='cfc7b2', PIERNA='36322c', COLA='5c564c', COLA_PUNTA='26221e'),
         dict(PELO='3a2e26', PELO_OS='241c16', PELO_CL='5a4a3c', VIENTRE='6a5a48', HOCICO='7a6a58', PIERNA='1a1410', COLA='2e241c', COLA_PUNTA='140e0a')]


def modelo():
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, mascara='221810', anillos='2a1c12', cejas=True)
    return armar(pin, alto_pata=(3, 3, 1), grosor=2, cuerpo=(4, 5, 9), grupa=None, cabeza=(4, 4, 3), hocico=(2, 2, 5), oreja=(2, 2, 1, 5, 0),
                 cola=((3, 5, 3), (3, 5, 3), (3, 4, 3)), cola_rot=125, z_patas=(-3.5, 4), cabeza_dy=0.0, hocico_dy=1.0)
