"""Animaciones propias descritas como datos: de aquí salen a la vez el Java (modelo y entidad), los textos de
las pruebas y la vista previa, así no pueden descuadrarse.

pose: (parte, canal, base, amplitud, frecuencia, fase) -> valor = (base + amplitud*sin(t*frec+fase)) * peso.
canales: x y z (desplaza), rx ry rz (gira), sy (estira). parte '*' con 'rodar' vuelca el cuerpo entero.
"""
import math, os, re, json, sys

AQUI = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, AQUI)
RAIZ = os.path.dirname(os.path.dirname(AQUI))
PATAS = ('rf', 'lf', 'rh', 'lh')


def P_(parte, canal, base=0.0, amp=0.0, frec=0.0, fase=0.0):
    return (parte, canal, base, amp, frec, fase)


def tumbar(largo, cuello=True):
    """Echado sobre la barriga con las patas dobladas. largo = altura del pivote de las patas sobre el suelo."""
    baja = largo - 3.0
    pose = [P_('body', 'y', baja)]
    pose.append(P_('neck' if cuello else 'head', 'y', baja - 0.5))
    for p in PATAS:
        pose += [P_(p, 'y', baja + 0.5), P_(p, 'rx', -1.5 if p in ('rf', 'lf') else -1.52),
                 P_(p, 'x', -0.8 if p[0] == 'r' else 0.8)]
    return pose


def rodar(base, amp, frec, fase=0.0):
    return [P_('*', 'rodar', base, amp, frec, fase)]


# ---------------------------------------------------------------- las cinco
PLEGADAS = [('rWing', 'rz', -0.35, 0, 0, 0), ('lWing', 'rz', 0.35, 0, 0, 0), ('rWing', 'ry', 1.45, 0, 0, 0), ('lWing', 'ry', -1.45, 0, 0, 0)]


def animales():
    a = {}
    a['nu'] = dict(clase='Nu', cuello=True, partes={}, acciones=[
        dict(n='BRINCAR', peso=18, dur=60, cond='!this.isBaby()', sonido=('GOAT_LONG_JUMP', 20, 0.8, 0.8), polvo=('DIRT', 8), pose=[
            P_('body', 'y', -3.0, 3.0, 0.55), P_('neck', 'y', -3.0, 3.0, 0.55), P_('body', 'rx', 0.0, 0.3, 0.55, 1.6),
            P_('neck', 'rx', 0.4, 0.3, 0.55), P_('rf', 'y', -3.0, 3.0, 0.55), P_('lf', 'y', -3.0, 3.0, 0.55),
            P_('rh', 'y', -3.5, 3.5, 0.55), P_('lh', 'y', -3.5, 3.5, 0.55), P_('rf', 'rx', -0.3, 0.7, 0.55),
            P_('lf', 'rx', 0.2, 0.7, 0.55, 1.0), P_('rh', 'rx', 0.5, 0.6, 0.55, 3.1), P_('lh', 'rx', 0.3, 0.6, 0.55, 3.6),
            P_('tail', 'rz', 0.0, 0.9, 0.8), P_('tail', 'rx', 0.7)], vista=2.8),
        dict(n='BEBER', peso=20, dur=120, cond='true', sonido=('GENERIC_DRINK', 24, 0.5, 0.8), polvo=None, pose=[
            P_('neck', 'rx', 0.95, 0.04, 0.3), P_('neck', 'y', 2.0), P_('head', 'rx', -0.1, 0.07, 0.6),
            P_('rf', 'rz', 0.16), P_('lf', 'rz', -0.16), P_('body', 'rx', 0.1), P_('tail', 'rz', 0.0, 0.35, 0.15)], vista=0),
        dict(n='ARRODILLARSE', peso=18, dur=90, cond='!this.isBaby()', sonido=('GOAT_RAM_IMPACT', 30, 0.6, 1.0), polvo=('DIRT', 10), pose=[
            P_('body', 'rx', 0.3), P_('body', 'y', 2.5), P_('neck', 'y', 6.0), P_('neck', 'rx', 0.5, 0.12, 0.45),
            P_('head', 'rz', 0.0, 0.3, 0.45), P_('rf', 'y', 6.0), P_('lf', 'y', 6.0), P_('rf', 'rx', 1.45), P_('lf', 'rx', 1.45),
            P_('tail', 'rx', 0.8, 0.3, 0.5)], vista=0),
        dict(n='REVOLCARSE', peso=16, dur=100, cond='true', sonido=('GENERIC_SPLASH', 40, 0.3, 0.6), polvo=('DIRT', 6), pose=
             tumbar(11) + rodar(1.1, 0.8, 0.25) + [P_('neck', 'rx', 0.2), P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2)], vista=2),
    ])
    a['yak'] = dict(clase='Yak', cuello=False, partes={}, acciones=[
        dict(n='RUMIAR', peso=26, dur=260, cond='!this.isVehicle()', sonido=('HORSE_EAT', 45, 0.5, 0.5), polvo=None, pose=
             tumbar(8, False) + [P_('head', 'rx', -0.1, 0.06, 0.06), P_('head', 'ry', 0.0, 0.25, 0.04), P_('head', 'z', 0.0, 0.25, 0.5)], vista=0),
        dict(n='REVOLCARSE', peso=16, dur=120, cond='!this.isVehicle() && !this.tieneCofre()', sonido=('RAVAGER_STEP', 30, 0.6, 0.8), polvo=('DIRT', 6), pose=
             tumbar(8, False) + rodar(0.9, 0.6, 0.22) + [P_('head', 'rz', 0.4), P_('rf', 'rx', 0.0, 0.4, 0.5), P_('lh', 'rx', 0.0, 0.4, 0.45, 2)], vista=2),
        dict(n='GRUNIR', peso=20, dur=50, cond='!this.isVehicle()', sonido=('RAVAGER_AMBIENT', 22, 0.8, 1.5), polvo=None, pose=[
            P_('head', 'rx', -0.75, 0.08, 0.9), P_('head', 'y', -2.0), P_('body', 'rx', -0.04), P_('tail', 'rx', 0.9, 0.2, 0.4)], vista=0),
        dict(n='HOZAR', peso=20, dur=110, cond='!this.isVehicle()', sonido=('SNOW_BREAK', 14, 0.7, 0.8), polvo=('SNOW_BLOCK', 8), pose=[
            P_('head', 'rx', 0.55), P_('head', 'y', 2.5), P_('head', 'ry', 0.0, 0.5, 0.2), P_('head', 'rz', 0.0, 0.25, 0.2),
            P_('rf', 'rx', -0.2, 0.35, 0.4), P_('tail', 'rz', 0.0, 0.4, 0.12)], vista=0),
    ])
    a['okapi'] = dict(clase='Okapi', cuello=True, partes={}, acciones=[
        dict(n='RAMONEAR', peso=28, dur=120, cond='true', sonido=('LLAMA_EAT', 20, 0.5, 1.1), polvo=('OAK_LEAVES', 14), pose=[
            P_('neck', 'rx', -0.55, 0.06, 0.2), P_('head', 'rx', -0.3, 0.18, 0.7), P_('head', 'rz', 0.0, 0.25, 0.25),
            P_('tongue', 'z', -1.0, 1.0, 0.5), P_('tail', 'rz', 0.0, 0.3, 0.2)], vista=0, ver=('tongue',)),
        dict(n='ESCUCHAR', peso=26, dur=80, cond='true', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.45), P_('head', 'rx', 0.25), P_('head', 'ry', 0.0, 0.7, 0.09),
            P_('re', 'ry', 0.0, 0.8, 0.35), P_('le', 'ry', 0.0, 0.8, 0.29, 1.7), P_('re', 'rz', 0.4), P_('le', 'rz', -0.4),
            P_('rf', 'rx', -0.35)], vista=0),
        dict(n='DORMIR', peso=18, dur=300, cond='true', sonido=('LLAMA_AMBIENT', 120, 0.25, 0.6), polvo=None, pose=
             tumbar(12) + [P_('neck', 'ry', 2.3), P_('neck', 'rx', 0.15, 0.03, 0.08), P_('head', 'rx', 0.45),
                           P_('re', 'rz', -0.3), P_('le', 'rz', 0.3), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
        dict(n='ACICALAR', peso=18, dur=100, cond='true', sonido=('LLAMA_EAT', 30, 0.3, 1.5), polvo=None, pose=[
            P_('neck', 'ry', 2.0), P_('neck', 'rx', 0.1, 0.08, 0.5), P_('head', 'rx', 0.2, 0.2, 0.9), P_('head', 'ry', 0.5),
            P_('tongue', 'z', -0.6, 1.2, 0.9), P_('tail', 'rz', 0.0, 0.6, 0.4)], vista=0, ver=('tongue',)),
    ])
    a['ciervo'] = dict(clase='Ciervo', cuello=True, partes={}, acciones=[
        dict(n='BERREAR', peso=18, dur=80, cond='!this.hembra() && !this.isBaby()', sonido=('RAVAGER_AMBIENT', 34, 1.2, 1.5), polvo=None, pose=[
            P_('neck', 'rx', -0.15, 0.04, 0.5), P_('head', 'rx', -0.85, 0.07, 1.3), P_('body', 'rx', -0.06),
            P_('tail', 'rx', 0.5), P_('lf', 'rx', -0.15)], vista=0),
        dict(n='FROTAR', peso=18, dur=100, cond='!this.hembra() && !this.isBaby()', sonido=('AXE_STRIP', 18, 0.6, 1.2), polvo=('OAK_LOG', 7), pose=[
            P_('neck', 'rx', 0.55, 0.2, 0.55), P_('head', 'rx', 0.45), P_('head', 'rz', 0.0, 0.45, 0.55), P_('neck', 'ry', 0.0, 0.3, 0.28),
            P_('rh', 'rx', 0.25), P_('lh', 'rx', 0.25)], vista=0),
        dict(n='TUMBARSE', peso=24, dur=240, cond='true', sonido=('HORSE_EAT', 50, 0.3, 1.0), polvo=None, pose=
             tumbar(12) + [P_('neck', 'rx', -0.15), P_('head', 'ry', 0.0, 0.5, 0.035), P_('head', 'z', 0.0, 0.2, 0.55),
                           P_('re', 'rz', 0.0, 0.25, 0.17)], vista=0),
        dict(n='SACUDIRSE', peso=16, dur=36, cond='true', sonido=('WOOL_STEP', 6, 0.7, 0.8), polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.2, 1.7), P_('neck', 'rz', 0.0, 0.25, 1.7, 0.9), P_('head', 'rz', 0.0, 0.45, 1.7, 1.8),
            P_('tail', 'rz', 0.0, 0.8, 1.7, 2.5), P_('neck', 'rx', 0.35), P_('re', 'rz', 0.0, 0.5, 2.1), P_('le', 'rz', 0.0, 0.5, 2.1, 1)], vista=1),
    ])
    a['reno'] = dict(clase='Reno', cuello=True, partes={}, acciones=[
        dict(n='TUMBARSE', peso=24, dur=240, cond='true', sonido=('GOAT_EAT', 50, 0.3, 0.7), polvo=None, pose=
             tumbar(10) + [P_('neck', 'rx', -0.3), P_('head', 'ry', 0.0, 0.4, 0.035), P_('head', 'z', 0.0, 0.2, 0.55),
                           P_('re', 'rz', 0.0, 0.3, 0.15)], vista=0),
        dict(n='SACUDIRSE', peso=18, dur=40, cond='true', sonido=('SNOW_STEP', 6, 0.7, 1.2), polvo=('SNOW_BLOCK', 4), pose=[
            P_('body', 'rz', 0.0, 0.22, 1.7), P_('neck', 'rz', 0.0, 0.2, 1.7, 0.9), P_('head', 'rz', 0.0, 0.4, 1.7, 1.8),
            P_('tail', 'rz', 0.0, 0.8, 1.7, 2.5), P_('neck', 'rx', 0.3)], vista=1),
        dict(n='RETOZAR', peso=18, dur=60, cond='true', sonido=('GOAT_LONG_JUMP', 20, 0.6, 1.2), polvo=('SNOW_BLOCK', 6), pose=[
            P_('body', 'y', -3.0, 3.0, 0.6), P_('neck', 'y', -3.0, 3.0, 0.6), P_('rf', 'y', -3.0, 3.0, 0.6), P_('lf', 'y', -3.0, 3.0, 0.6),
            P_('rh', 'y', -3.0, 3.0, 0.6), P_('lh', 'y', -3.0, 3.0, 0.6), P_('rf', 'rx', -0.6, 0.4, 0.6), P_('lf', 'rx', -0.6, 0.4, 0.6, 0.6),
            P_('rh', 'rx', 0.5, 0.4, 0.6, 3.1), P_('lh', 'rx', 0.5, 0.4, 0.6, 3.7), P_('neck', 'rx', -0.2, 0.2, 0.6), P_('tail', 'rx', 1.1)], vista=2.6),
        dict(n='RASCARSE', peso=18, dur=80, cond='true', sonido=('GOAT_AMBIENT', 60, 0.4, 0.8), polvo=None, pose=[
            P_('rh', 'rx', -1.15, 0.28, 1.3), P_('rh', 'x', -1.2), P_('rh', 'rz', -0.15), P_('neck', 'ry', -1.1),
            P_('neck', 'rx', 0.45), P_('head', 'rz', -0.35, 0.1, 1.3), P_('body', 'rz', 0.07), P_('tail', 'rz', 0.0, 0.4, 0.4)], vista=0),
    ])
    a['gacela'] = dict(clase='Gacela', cuello=True, partes={}, acciones=[
        dict(n='SALTAR', peso=22, dur=50, cond='true', sonido=('GOAT_LONG_JUMP', 16, 0.6, 1.4), polvo=('DIRT', 12), pose=[
            P_('body', 'y', -3.0, 3.0, 0.5), P_('neck', 'y', -3.0, 3.0, 0.5), P_('rf', 'y', -3.0, 3.0, 0.5), P_('lf', 'y', -3.0, 3.0, 0.5),
            P_('rh', 'y', -3.0, 3.0, 0.5), P_('lh', 'y', -3.0, 3.0, 0.5), P_('body', 'rx', -0.12), P_('neck', 'rx', -0.15),
            P_('head', 'rx', 0.3), P_('tail', 'rx', -0.9), P_('tail', 'rz', 0.0, 0.8, 1.2)], vista=3.1),
        dict(n='ALERTA', peso=30, dur=90, cond='true', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.55), P_('head', 'rx', 0.25), P_('head', 'ry', 0.0, 0.8, 0.1), P_('re', 'ry', 0.0, 0.7, 0.3),
            P_('le', 'ry', 0.0, 0.7, 0.27, 1.5), P_('rf', 'rx', -0.35), P_('tail', 'rz', 0.0, 0.9, 1.3)], vista=0),
        dict(n='TUMBARSE', peso=22, dur=240, cond='true', sonido=('GOAT_EAT', 50, 0.3, 1.3), polvo=None, pose=
             tumbar(13) + [P_('neck', 'rx', -0.2), P_('head', 'ry', 0.0, 0.5, 0.04), P_('re', 'rz', 0.0, 0.3, 0.17), P_('tail', 'rz', 0.0, 0.3, 0.6)], vista=0),
        dict(n='RASCARSE', peso=20, dur=80, cond='true', sonido=('GOAT_AMBIENT', 60, 0.3, 1.5), polvo=None, pose=[
            P_('rh', 'rx', -1.15, 0.28, 1.3), P_('rh', 'x', -1.0), P_('neck', 'ry', -1.0),
            P_('neck', 'rx', 0.35), P_('head', 'rz', -0.35, 0.1, 1.3), P_('body', 'rz', 0.06), P_('tail', 'rz', 0.0, 0.8, 1.3)], vista=0),
    ])
    a['cabra_montes'] = dict(clase='CabraMontes', cuello=True, partes={}, acciones=[
        dict(n='RAMONEAR', peso=24, dur=120, cond='!this.isBaby()', sonido=('GOAT_EAT', 20, 0.5, 1.0), polvo=('OAK_LEAVES', 14), pose=[
            P_('body', 'rx', -0.75), P_('body', 'y', -2.0), P_('rh', 'rx', 0.75), P_('lh', 'rx', 0.75), P_('rf', 'rx', -0.5, 0.3, 0.5),
            P_('lf', 'rx', -0.5, 0.3, 0.5, 2), P_('neck', 'rx', -0.35), P_('head', 'rx', 0.35, 0.2, 0.7), P_('tail', 'rz', 0.0, 0.3, 0.3)], vista=0),
        dict(n='OTEAR', peso=26, dur=100, cond='true', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.6), P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.8, 0.09), P_('re', 'ry', 0.0, 0.5, 0.3),
            P_('le', 'ry', 0.0, 0.5, 0.26, 1.2), P_('rf', 'rx', -0.2), P_('rf', 'y', -0.6), P_('tail', 'rz', 0.0, 0.4, 0.5)], vista=0),
        dict(n='TUMBARSE', peso=24, dur=240, cond='true', sonido=('GOAT_EAT', 50, 0.3, 0.9), polvo=None, pose=
             tumbar(15) + [P_('neck', 'rx', -0.25), P_('head', 'ry', 0.0, 0.4, 0.04), P_('head', 'z', 0.0, 0.2, 0.55), P_('re', 'rz', 0.0, 0.3, 0.17)], vista=0),
        dict(n='RASCARSE', peso=26, dur=90, cond='true', sonido=('GOAT_AMBIENT', 40, 0.4, 0.8), polvo=None, pose=[
            P_('neck', 'ry', 0.9), P_('neck', 'rx', 0.45), P_('head', 'rx', 0.3, 0.15, 1.2), P_('head', 'rz', -0.3),
            P_('body', 'rz', 0.0, 0.05, 1.2), P_('tail', 'rz', 0.0, 0.5, 0.9)], vista=0),
    ])
    a['jabali'] = dict(clase='Jabali', cuello=False, partes={}, acciones=[
        dict(n='REVOLCARSE', peso=26, dur=110, cond='true', sonido=('HOGLIN_AMBIENT', 40, 0.5, 1.4), polvo=('MUD', 6), pose=
             tumbar(6.5, False) + rodar(1.15, 0.5, 0.25) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('tail', 'rz', 0.0, 0.5, 0.4)], vista=2),
        dict(n='TUMBARSE', peso=26, dur=260, cond='true', sonido=('HOGLIN_AMBIENT', 90, 0.25, 0.6), polvo=None, pose=
             tumbar(6.5, False) + [P_('head', 'rx', 0.35), P_('head', 'ry', 0.0, 0.2, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
        dict(n='ROZARSE', peso=24, dur=100, cond='true', sonido=('HOGLIN_STEP', 14, 0.6, 1.3), polvo=('OAK_LOG', 7), pose=[
            P_('body', 'rz', 0.0, 0.12, 0.7), P_('body', 'x', 0.0, 0.9, 0.7), P_('head', 'rz', 0.25), P_('head', 'ry', 0.5),
            P_('rf', 'rz', 0.0, 0.2, 0.7), P_('lf', 'rz', 0.0, 0.2, 0.7), P_('tail', 'rz', 0.0, 0.5, 0.7)], vista=0),
        dict(n='OLFATEAR', peso=24, dur=90, cond='true', sonido=('HOGLIN_STEP', 18, 0.3, 1.9), polvo=None, pose=[
            P_('head', 'rx', -0.55, 0.1, 1.6), P_('head', 'y', -1.0), P_('head', 'ry', 0.0, 0.6, 0.12), P_('body', 'rx', -0.05),
            P_('tail', 'rz', 0.0, 0.4, 0.5)], vista=0),
    ])
    a['tapir'] = dict(clase='Tapir', cuello=False, partes={}, acciones=[
        dict(n='REVOLCARSE', peso=24, dur=110, cond='true', sonido=('GENERIC_SPLASH', 40, 0.4, 0.8), polvo=('MUD', 6), pose=
             tumbar(8, False) + rodar(1.1, 0.5, 0.25) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('trunk', 'rx', 0.0, 0.3, 0.6)], vista=2),
        dict(n='TUMBARSE', peso=24, dur=260, cond='true', sonido=('SNIFFER_SNIFFING', 90, 0.3, 0.7), polvo=None, pose=
             tumbar(8, False) + [P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.2, 0.03), P_('trunk', 'rx', 0.0, 0.1, 0.1), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
        dict(n='RAMONEAR', peso=26, dur=120, cond='true', sonido=('HORSE_EAT', 24, 0.4, 0.7), polvo=('OAK_LEAVES', 14), pose=[
            P_('head', 'rx', -0.55), P_('head', 'y', -1.0), P_('head', 'ry', 0.0, 0.3, 0.1), P_('trunk', 'rx', -0.7, 0.5, 0.9),
            P_('body', 'rx', -0.06), P_('tail', 'rz', 0.0, 0.3, 0.4)], vista=0),
        dict(n='OLFATEAR_AIRE', peso=26, dur=90, cond='true', sonido=('SNIFFER_SNIFFING', 20, 0.5, 1.2), polvo=None, pose=[
            P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 0.7, 0.12), P_('trunk', 'rx', -0.5, 0.45, 1.6), P_('trunk', 'ry', 0.0, 0.4, 0.8),
            P_('tail', 'rz', 0.0, 0.3, 0.4)], vista=0),
    ])
    a['oso_hormiguero'] = dict(clase='OsoHormiguero', cuello=False, partes={}, acciones=[
        dict(n='ESCARBAR', peso=28, dur=120, cond='true', sonido=('MUD_STEP', 12, 0.6, 0.7), polvo=('COARSE_DIRT', 6), pose=[
            P_('body', 'rx', 0.14), P_('head', 'rx', 0.55), P_('head', 'y', 1.0),
            P_('rf', 'rx', -0.6, 0.9, 1.3), P_('lf', 'rx', -0.6, 0.9, 1.3, 3.14), P_('rf', 'y', -0.8), P_('lf', 'y', -0.8),
            P_('tongue', 'sz', -0.4, 0.4, 2.2), P_('tail', 'rz', 0.0, 0.2, 0.5)], vista=0, ver=('tongue',)),
        dict(n='DORMIR', peso=22, dur=300, cond='true', sonido=('SNIFFER_SNIFFING', 90, 0.25, 0.6), polvo=None, pose=
             tumbar(10, False) + [P_('head', 'rx', 0.7), P_('head', 'ry', 0.5), P_('tail', 'ry', 0.9), P_('tail', 'rx', 0.5),
                                  P_('tail', 'rz', 0.0, 0.03, 0.09), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
        dict(n='OTEAR', peso=26, dur=110, cond='true', sonido=('SNIFFER_SNIFFING', 20, 0.5, 1.2), polvo=None, pose=[
            P_('body', 'rx', -0.7), P_('body', 'y', -0.6), P_('head', 'y', -5.8), P_('head', 'z', 2.6), P_('head', 'rx', -0.5),
            P_('head', 'ry', 0.0, 0.6, 0.18), P_('rf', 'y', -5.2), P_('lf', 'y', -5.2), P_('rf', 'z', 2.6), P_('lf', 'z', 2.6),
            P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9), P_('rf', 'rz', 0.3), P_('lf', 'rz', -0.3), P_('tail', 'rx', 0.4),
            P_('tongue', 'sz', -0.4, 0.4, 1.6)], vista=0, ver=('tongue',)),
        dict(n='RASCARSE', peso=24, dur=90, cond='true', sonido=('SNIFFER_SNIFFING', 30, 0.3, 1.6), polvo=None, pose=[
            P_('rf', 'rx', -1.5, 0.35, 1.4), P_('rf', 'y', -2.0), P_('rf', 'rz', -0.3), P_('head', 'ry', -0.6),
            P_('head', 'rz', -0.3, 0.08, 1.4), P_('body', 'rz', 0.07), P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
    ])
    a['leon'] = dict(clase='Leon', cuello=False, partes={}, acciones=[
        dict(n='BOSTEZAR', peso=24, dur=70, cond='true', sonido=('POLAR_BEAR_WARNING', 40, 0.4, 0.6), polvo=None, pose=[
            P_('head', 'rx', -0.6), P_('jaw', 'rx', 1.05, 0.1, 1.2), P_('body', 'rx', -0.05), P_('tail', 'rz', 0.0, 0.3, 0.4)], vista=0),
        dict(n='LAMERSE', peso=26, dur=100, cond='true', sonido=('GOAT_EAT', 20, 0.3, 0.8), polvo=None, pose=[
            P_('rf', 'rx', -1.35, 0.1, 2.0), P_('rf', 'y', -1.5), P_('head', 'rx', 0.6, 0.12, 2.0), P_('head', 'ry', -0.5),
            P_('jaw', 'rx', 0.1, 0.15, 1.8), P_('body', 'rz', 0.05), P_('tail', 'rz', 0.0, 0.4, 0.4)], vista=0),
        dict(n='ESTIRARSE', peso=26, dur=90, cond='true', sonido=None, polvo=None, pose=[
            P_('body', 'rx', 0.3), P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('rf', 'y', 3.0), P_('lf', 'y', 3.0),
            P_('head', 'rx', -0.5), P_('tail', 'rx', -0.6), P_('jaw', 'rx', 0.5), P_('rh', 'rx', 0.1), P_('lh', 'rx', 0.1)], vista=0),
        dict(n='REVOLCARSE', peso=24, dur=100, cond='!this.isBaby()', sonido=('POLAR_BEAR_AMBIENT', 40, 0.3, 1.3), polvo=('COARSE_DIRT', 6), pose=
             tumbar(9.5, False) + rodar(1.3, 0.9, 0.22) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('tail', 'rz', 0.0, 0.5, 0.4)], vista=2),
    ])
    a['tigre'] = dict(clase='Tigre', cuello=False, partes={}, acciones=[
        dict(n='BEBER', peso=22, dur=110, cond='true', sonido=('GENERIC_DRINK', 24, 0.5, 1.0), polvo=None, pose=[
            P_('head', 'rx', 0.85), P_('head', 'y', 4.0), P_('head', 'z', -2.0), P_('jaw', 'rx', 0.1, 0.15, 1.6),
            P_('body', 'rx', 0.1), P_('rf', 'rx', -0.2), P_('lf', 'rx', -0.2), P_('tail', 'rz', 0.0, 0.3, 0.3)], vista=0),
        dict(n='AFILARSE', peso=24, dur=100, cond='!this.isBaby()', sonido=('AXE_STRIP', 14, 0.5, 1.3), polvo=('OAK_LOG', 7), pose=[
            P_('body', 'rx', -0.8), P_('body', 'y', -3.0), P_('head', 'y', -10.0), P_('head', 'z', 3.3), P_('head', 'rx', -0.2),
            P_('rf', 'y', -7.0), P_('lf', 'y', -7.0), P_('rf', 'z', 3.0), P_('lf', 'z', 3.0),
            P_('rf', 'rx', -1.3, 0.5, 1.5), P_('lf', 'rx', -1.3, 0.5, 1.5, 3.14), P_('tail', 'rx', 0.3), P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
        dict(n='LAMERSE', peso=26, dur=100, cond='true', sonido=('GOAT_EAT', 20, 0.3, 0.8), polvo=None, pose=[
            P_('rf', 'rx', -1.35, 0.1, 2.0), P_('rf', 'y', -1.5), P_('head', 'rx', 0.6, 0.12, 2.0), P_('head', 'ry', -0.5),
            P_('jaw', 'rx', 0.1, 0.15, 1.8), P_('body', 'rz', 0.05), P_('tail', 'rz', 0.0, 0.4, 0.4)], vista=0),
        dict(n='TUMBARSE', peso=28, dur=260, cond='true', sonido=('POLAR_BEAR_AMBIENT', 120, 0.2, 1.0), polvo=None, pose=
             tumbar(10, False) + [P_('head', 'rx', -0.15), P_('head', 'ry', 0.0, 0.25, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                  P_('tail', 'rz', 0.0, 0.5, 0.25)], vista=0),
    ])
    a['leopardo_nieves'] = dict(clase='LeopardoNieves', cuello=False, partes={}, acciones=[
        dict(n='SALTAR', peso=24, dur=50, cond='!this.isBaby()', sonido=('GOAT_LONG_JUMP', 16, 0.4, 1.3), polvo=('SNOW_BLOCK', 12), pose=[
            P_('body', 'y', -3.0, 3.0, 0.5), P_('head', 'y', -3.0, 3.0, 0.5), P_('rf', 'y', -3.0, 3.0, 0.5), P_('lf', 'y', -3.0, 3.0, 0.5),
            P_('rh', 'y', -3.0, 3.0, 0.5), P_('lh', 'y', -3.0, 3.0, 0.5), P_('body', 'rx', -0.15), P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9),
            P_('rh', 'rx', 0.9), P_('lh', 'rx', 0.9), P_('tail', 'rx', -0.7), P_('tailTip', 'rz', 0.0, 0.5, 1.2)], vista=3.1),
        dict(n='DORMIR', peso=26, dur=300, cond='true', sonido=('SNIFFER_SNIFFING', 90, 0.2, 1.3), polvo=None, pose=
             tumbar(8, False) + [P_('head', 'rx', 0.4), P_('head', 'ry', 0.7), P_('tail', 'ry', 0.9), P_('tailMid', 'ry', 0.8), P_('tailTip', 'ry', 0.7),
                                 P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
        dict(n='VIGILAR', peso=26, dur=110, cond='true', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.15), P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 0.8, 0.1), P_('rf', 'rx', -0.5), P_('rf', 'y', -1.5),
            P_('tailTip', 'rz', 0.0, 0.6, 0.35), P_('tail', 'rz', 0.0, 0.3, 0.25)], vista=0),
        dict(n='REVOLCARSE', peso=24, dur=100, cond='!this.isBaby()', sonido=('SNOW_STEP', 20, 0.5, 1.0), polvo=('SNOW_BLOCK', 6), pose=
             tumbar(8, False) + rodar(1.3, 0.9, 0.22) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('tail', 'rz', 0.0, 0.5, 0.4)], vista=2),
    ])
    a['jaguar'] = dict(clase='Jaguar', cuello=False, partes={}, acciones=[
        dict(n='PESCAR', peso=24, dur=110, cond='true', sonido=('GENERIC_SPLASH', 14, 0.5, 1.2), polvo=None, pose=[
            P_('head', 'rx', 0.8), P_('head', 'y', 3.0), P_('head', 'z', -1.5), P_('body', 'rx', 0.12),
            P_('rf', 'rx', -0.9, 0.9, 1.5), P_('rf', 'y', -0.8), P_('jaw', 'rx', 0.15), P_('tail', 'rz', 0.0, 0.3, 0.3)], vista=0),
        dict(n='OLFATEAR', peso=24, dur=90, cond='true', sonido=('SNIFFER_SNIFFING', 18, 0.3, 1.6), polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.1, 1.6), P_('head', 'y', 2.0), P_('head', 'ry', 0.0, 0.7, 0.14), P_('body', 'rx', 0.05),
            P_('tail', 'rz', 0.0, 0.3, 0.4), P_('tip', 'rx', 0.0, 0.3, 0.8)], vista=0),
        dict(n='ESTIRARSE', peso=24, dur=90, cond='true', sonido=None, polvo=None, pose=[
            P_('body', 'rx', 0.3), P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('rf', 'y', 3.0), P_('lf', 'y', 3.0),
            P_('head', 'rx', -0.5), P_('tail', 'rx', -0.6), P_('jaw', 'rx', 0.5), P_('rh', 'rx', 0.1), P_('lh', 'rx', 0.1)], vista=0),
        dict(n='TUMBARSE', peso=28, dur=260, cond='true', sonido=('SNIFFER_SNIFFING', 120, 0.2, 1.0), polvo=None, pose=
             tumbar(10.5, False) + [P_('head', 'rx', -0.1), P_('head', 'ry', 0.0, 0.25, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                    P_('tail', 'rz', 0.0, 0.5, 0.25)], vista=0),
    ])
    a['guepardo'] = dict(clase='Guepardo', cuello=False, partes={}, acciones=[
        dict(n='SENTARSE', peso=28, dur=160, cond='true', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.6), P_('body', 'y', 2.0), P_('head', 'y', -4.2), P_('head', 'z', 1.4), P_('head', 'rx', 0.0, 0.0),
            P_('head', 'ry', 0.0, 0.7, 0.07), P_('rf', 'y', -3.4), P_('lf', 'y', -3.4), P_('rf', 'sy', 0.38), P_('lf', 'sy', 0.38),
            P_('rf', 'z', 1.5), P_('lf', 'z', 1.5), P_('rh', 'y', 3.0), P_('lh', 'y', 3.0), P_('rh', 'rx', -1.2), P_('lh', 'rx', -1.2),
            P_('tail', 'rx', 0.5), P_('tail', 'rz', 0.0, 0.3, 0.2)], vista=0),
        dict(n='CHIRRIAR', peso=22, dur=70, cond='true', sonido=('OCELOT_AMBIENT', 10, 0.8, 1.6), polvo=None, pose=[
            P_('head', 'rx', -0.35), P_('head', 'y', -1.0), P_('jaw', 'rx', 0.3, 0.2, 2.6), P_('head', 'ry', 0.0, 0.3, 0.2),
            P_('tail', 'rz', 0.0, 0.4, 0.4)], vista=0),
        dict(n='TUMBARSE', peso=28, dur=260, cond='true', sonido=('OCELOT_AMBIENT', 120, 0.25, 0.7), polvo=None, pose=
             tumbar(9.5, False) + [P_('head', 'rx', -0.2), P_('head', 'ry', 0.0, 0.25, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                   P_('tail', 'rz', 0.0, 0.4, 0.25)], vista=0),
        dict(n='REVOLCARSE', peso=22, dur=100, cond='!this.isBaby()', sonido=('GOAT_EAT', 40, 0.3, 1.5), polvo=('COARSE_DIRT', 6), pose=
             tumbar(9.5, False) + rodar(1.3, 0.9, 0.22) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('tail', 'rz', 0.0, 0.5, 0.4)], vista=2),
    ])
    a['lince'] = dict(clase='Lince', cuello=False, partes={}, acciones=[
        dict(n='ABALANZARSE', peso=22, dur=50, cond='!this.isBaby()', sonido=('GOAT_LONG_JUMP', 16, 0.4, 1.5), polvo=('SNOW_BLOCK', 12), pose=[
            P_('body', 'y', -3.0, 3.0, 0.5), P_('head', 'y', -3.0, 3.0, 0.5), P_('rf', 'y', -3.0, 3.0, 0.5), P_('lf', 'y', -3.0, 3.0, 0.5),
            P_('rh', 'y', -3.0, 3.0, 0.5), P_('lh', 'y', -3.0, 3.0, 0.5), P_('body', 'rx', 0.25), P_('head', 'rx', 0.35),
            P_('rf', 'rx', -1.2), P_('lf', 'rx', -1.2), P_('rh', 'rx', 0.8), P_('lh', 'rx', 0.8), P_('tail', 'rx', -0.5)], vista=3.1),
        dict(n='ESCUCHAR', peso=28, dur=100, cond='true', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.2), P_('head', 'ry', 0.0, 0.8, 0.12), P_('re', 'ry', 0.0, 0.8, 0.35), P_('le', 'ry', 0.0, 0.8, 0.29, 1.7),
            P_('re', 'rz', -0.15), P_('le', 'rz', 0.15), P_('rf', 'rx', -0.3), P_('tail', 'rz', 0.0, 0.3, 0.3)], vista=0),
        dict(n='TUMBARSE', peso=28, dur=260, cond='true', sonido=('OCELOT_AMBIENT', 120, 0.2, 0.8), polvo=None, pose=
             tumbar(11, False) + [P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.25, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                  P_('re', 'rz', 0.0, 0.2, 0.2)], vista=0),
        dict(n='OLFATEAR_NIEVE', peso=22, dur=100, cond='true', sonido=('SNOW_STEP', 18, 0.4, 1.2), polvo=('SNOW_BLOCK', 8), pose=[
            P_('head', 'rx', 0.75, 0.1, 1.6), P_('head', 'y', 3.0), P_('head', 'z', -1.0), P_('head', 'ry', 0.0, 0.6, 0.12),
            P_('body', 'rx', 0.08), P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
    ])
    a['lobo_artico'] = dict(clase='LoboArtico', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR_NIEVE', peso=26, dur=100, cond='true', sonido=('SNOW_STEP', 18, 0.4, 1.0), polvo=('SNOW_BLOCK', 8), pose=[
            P_('head', 'rx', 0.8, 0.1, 1.6), P_('head', 'y', 3.0), P_('head', 'z', -1.0), P_('head', 'ry', 0.0, 0.6, 0.12),
            P_('body', 'rx', 0.08), P_('tail', 'rz', 0.0, 0.25, 0.4)], vista=0),
        dict(n='CAVAR', peso=18, dur=100, cond='true', sonido=('SNOW_BREAK', 7, 0.6, 1.1), polvo=('SNOW_BLOCK', 4), pose=[
            P_('head', 'rx', 0.7), P_('head', 'y', 2.0), P_('body', 'rx', 0.1), P_('rf', 'rx', -0.2, 0.8, 0.9), P_('lf', 'rx', -0.2, 0.8, 0.9, 3.1),
            P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
        dict(n='TUMBARSE', peso=28, dur=260, cond='true', sonido=('FOX_AMBIENT', 140, 0.15, 0.6), polvo=None, pose=
             tumbar(8, False) + [P_('head', 'rx', 0.35), P_('head', 'rz', 0.35), P_('head', 'ry', 0.0, 0.1, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                 P_('tail', 'rx', 1.2), P_('tail', 'rz', 0.5), P_('re', 'rz', 0.0, 0.12, 0.2)], vista=0),
        dict(n='REVOLCARSE', peso=16, dur=110, cond='true', sonido=('SNOW_STEP', 12, 0.5, 0.9), polvo=('SNOW_BLOCK', 6), pose=
             tumbar(8, False) + rodar(1.1, 0.8, 0.25) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('tail', 'rz', 0.0, 0.4, 0.4)], vista=2),
    ])
    a['hiena'] = dict(clase='Hiena', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='true', sonido=('SNIFFER_SNIFFING', 22, 0.35, 1.6), polvo=('COARSE_DIRT', 8), pose=[
            P_('head', 'rx', 0.7, 0.1, 1.5), P_('head', 'y', 2.5), P_('head', 'ry', 0.0, 0.5, 0.12), P_('body', 'rx', 0.06),
            P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
        dict(n='VIGILAR', peso=22, dur=110, cond='true', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.2), P_('head', 'ry', 0.0, 0.9, 0.1), P_('mane', 'sy', 0.25), P_('re', 'ry', 0.0, 0.4, 0.3), P_('le', 'ry', 0.0, 0.4, 0.26, 1.7),
            P_('tail', 'rx', -0.3)], vista=0),
        dict(n='TUMBARSE', peso=26, dur=260, cond='true', sonido=('FOX_AMBIENT', 140, 0.15, 0.5), polvo=None, pose=
             tumbar(10, False) + [P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.15, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                  P_('re', 'rz', 0.0, 0.15, 0.2)], vista=0),
        dict(n='REVOLCARSE', peso=14, dur=110, cond='true', sonido=('GENERIC_SPLASH', 40, 0.3, 0.7), polvo=('COARSE_DIRT', 6), pose=
             tumbar(10, False) + rodar(1.1, 0.8, 0.25) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('tail', 'rz', 0.0, 0.4, 0.4)], vista=2),
    ])
    a['aguila'] = dict(clase='Aguila', cuello=False, partes={}, acciones=[
        dict(n='ASEARSE', peso=30, dur=120, cond='this.onGround()', sonido=('PARROT_AMBIENT', 40, 0.25, 1.3), polvo=None, previo=PLEGADAS, pose=[
            P_('head', 'rx', 0.9, 0.12, 1.4), P_('head', 'ry', 0.9, 0.5, 0.35), P_('head', 'rz', 0.3), P_('body', 'rz', 0.0, 0.05, 0.35),
            P_('rWing', 'rz', 0.18, 0.1, 0.7)], vista=0),
        dict(n='ESTIRAR_ALAS', peso=22, dur=80, cond='this.onGround()', sonido=('PARROT_FLY', 14, 0.35, 1.2), polvo=None, previo=PLEGADAS, pose=[
            P_('rWing', 'ry', -1.4), P_('lWing', 'ry', 1.4), P_('rWing', 'rz', 0.5, 0.15, 0.5), P_('lWing', 'rz', -0.5, -0.15, 0.5),
            P_('rTip', 'rz', 0.1, 0.12, 0.5), P_('lTip', 'rz', -0.1, -0.12, 0.5), P_('head', 'rx', -0.55), P_('body', 'rx', 0.15), P_('tail', 'rx', -0.3)], vista=0),
        dict(n='OTEAR', peso=26, dur=110, cond='this.onGround()', sonido=None, polvo=None, previo=PLEGADAS, pose=[
            P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 1.0, 0.12), P_('head', 'rz', 0.0, 0.25, 0.12, 1.6), P_('body', 'ry', 0.0, 0.15, 0.12)], vista=0),
        dict(n='DORMIR', peso=22, dur=260, cond='this.onGround()', sonido=None, polvo=None, previo=PLEGADAS, pose=[
            P_('head', 'rx', 0.5), P_('head', 'ry', 2.6), P_('head', 'y', 1.5), P_('body', 'sy', 0.0, 0.04, 0.08), P_('body', 'rx', -0.1)], vista=0),
    ])
    a['buho'] = dict(clase='Buho', cuello=False, partes={}, acciones=[
        dict(n='GIRAR_CABEZA', peso=28, dur=130, cond='this.onGround() && !this.durmiendo()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 2.3, 0.1), P_('head', 'rz', 0.0, 0.12, 0.2), P_('rt', 'rz', 0.0, 0.15, 0.3), P_('lt', 'rz', 0.0, -0.15, 0.3)], vista=4),
        dict(n='ASEARSE', peso=24, dur=120, cond='this.onGround() && !this.durmiendo()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.85, 0.12, 1.3), P_('head', 'ry', 0.0, 0.7, 0.3), P_('head', 'y', 1.0), P_('rw', 'rz', 0.5, 0.12, 0.6), P_('body', 'rz', 0.0, 0.04, 0.3)], vista=2),
        dict(n='ESTIRAR_ALAS', peso=18, dur=80, cond='this.onGround() && !this.durmiendo()', sonido=('PARROT_FLY', 14, 0.3, 1.1), polvo=None, pose=[
            P_('rw', 'rz', 1.3, 0.12, 0.5), P_('lw', 'rz', -1.3, -0.12, 0.5), P_('head', 'rx', -0.3), P_('body', 'rx', 0.1), P_('tail', 'rx', -0.3)], vista=0),
        dict(n='SACUDIRSE', peso=16, dur=40, cond='this.onGround() && !this.durmiendo()', sonido=('PARROT_FLY', 8, 0.25, 1.5), polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.14, 2.4), P_('head', 'rz', 0.0, 0.2, 2.4, 1.0), P_('rw', 'rz', 0.25, 0.2, 2.4), P_('lw', 'rz', -0.25, -0.2, 2.4), P_('rt', 'rz', 0.0, 0.3, 2.4), P_('lt', 'rz', 0.0, -0.3, 2.4)], vista=1),
        dict(n='EGAGROPILA', peso=14, dur=70, cond='this.onGround() && !this.durmiendo()', sonido=('PARROT_AMBIENT', 14, 0.3, 0.5), polvo=None, pose=[
            P_('head', 'rx', 0.7, 0.3, 0.55), P_('head', 'y', 1.0), P_('body', 'rx', 0.1, 0.06, 0.55), P_('rt', 'rz', 0.3), P_('lt', 'rz', -0.3)], vista=3),
    ])
    a['pavo_real'] = dict(clase='PavoReal', cuello=False, partes={}, acciones=[
        dict(n='PICOTEAR', peso=30, dur=100, cond='this.onGround() && this.abanico == 0', sonido=None, polvo=('DIRT', 8), pose=[
            P_('neck', 'rx', 1.35, 0.28, 0.9), P_('neck', 'y', 3.5), P_('head', 'rx', 0.8, 0.2, 0.9, 0.5), P_('body', 'rx', 0.1)], vista=1),
        dict(n='ACICALARSE', peso=24, dur=110, cond='this.onGround() && this.abanico == 0', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.6, 0.1, 0.7), P_('neck', 'rz', 0.5), P_('head', 'rz', 0.7, 0.1, 0.9), P_('head', 'ry', 0.9), P_('crest', 'rx', 0.3, 0.2, 1.4)], vista=2),
        dict(n='ESTIRAR_ALA', peso=18, dur=70, cond='this.onGround() && this.abanico == 0', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.1, 0.08, 0.5), P_('rw', 'rx', -0.2), P_('rl', 'rx', -0.35), P_('body', 'rz', 0.1), P_('neck', 'rx', 0.1)], vista=0),
        dict(n='SACUDIRSE', peso=16, dur=40, cond='this.onGround() && this.abanico == 0', sonido=('PARROT_FLY', 8, 0.2, 1.8), polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.13, 2.6), P_('neck', 'rz', 0.0, 0.18, 2.6, 1.0), P_('rw', 'rz', 0.2, 0.15, 2.6), P_('lw', 'rz', -0.2, -0.15, 2.6), P_('crest', 'rx', 0.0, 0.5, 2.6)], vista=1),
        dict(n='GRITAR', peso=14, dur=60, cond='this.onGround() && this.abanico == 0', sonido=('PARROT_AMBIENT', 12, 1.2, 0.55), polvo=None, pose=[
            P_('neck', 'rx', -0.5, 0.06, 2.4), P_('head', 'rx', -0.5, 0.25, 2.4), P_('body', 'rx', -0.12), P_('crest', 'rx', -0.3, 0.2, 2.4)], vista=3),
    ])
    a['tucan'] = dict(clase='Tucan', cuello=False, partes={}, acciones=[
        dict(n='PICOTEAR', peso=26, dur=90, cond='this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.3, 1.1), P_('body', 'rx', 0.18, 0.05, 1.1), P_('tail', 'rx', -0.2)], vista=1),
        dict(n='ACICALARSE', peso=22, dur=110, cond='this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 1.9, 0.1, 0.8), P_('head', 'rz', 0.7, 0.2, 1.6), P_('head', 'rx', 0.3), P_('rw', 'rz', 0.35)], vista=2),
        dict(n='LANZAR_FRUTA', peso=20, dur=60, cond='this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()', sonido=('PARROT_AMBIENT', 14, 0.6, 1.6), polvo=None, pose=[
            P_('head', 'rx', -0.3, 0.7, 2.2), P_('body', 'rx', 0.0, 0.1, 2.2), P_('tail', 'rx', 0.0, 0.2, 2.2)], vista=1),
        dict(n='ESTIRAR_ALA', peso=16, dur=70, cond='this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.2, 0.08, 0.6), P_('rw', 'rx', -0.15), P_('rl', 'rx', -0.4), P_('body', 'rz', 0.1), P_('head', 'rz', -0.15)], vista=0),
        dict(n='DORMITAR', peso=14, dur=240, cond='this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 2.9, 0.02, 0.4), P_('head', 'rx', 0.3), P_('head', 'y', 1.0), P_('body', 'y', 1.0), P_('tail', 'rx', 0.3), P_('rw', 'rz', 0.1), P_('lw', 'rz', -0.1)], vista=2),
    ])
    a['flamenco'] = dict(clase='Flamenco', cuello=False, partes={}, acciones=[
        dict(n='ASEARSE', peso=26, dur=120, cond='this.onGround() && !this.isBaby()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.8, 0.08, 0.8), P_('neckUp', 'rx', 0.7, 0.1, 0.8), P_('head', 'rx', 0.9, 0.15, 1.3), P_('head', 'ry', 0.0, 0.6, 1.3)], vista=2),
        dict(n='ESTIRAR', peso=18, dur=80, cond='this.onGround() && !this.isBaby()', sonido=None, polvo=None, pose=[
            P_('lLeg', 'rx', 0.9), P_('lWing', 'rz', -1.1, -0.08, 0.5), P_('neck', 'rx', -0.35), P_('head', 'rx', -0.2), P_('body', 'rx', 0.1)], vista=0),
        dict(n='SACUDIRSE', peso=16, dur=40, cond='this.onGround() && !this.isBaby()', sonido=('PARROT_FLY', 8, 0.3, 1.4), polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.1, 2.6), P_('rWing', 'rz', 0.2, 0.2, 2.6), P_('lWing', 'rz', -0.2, -0.2, 2.6), P_('neck', 'rz', 0.0, 0.15, 2.6, 1.0)], vista=1),
        dict(n='CABECEAR', peso=18, dur=100, cond='this.onGround() && !this.isBaby()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.4), P_('neckUp', 'rx', -0.3), P_('head', 'ry', 0.0, 0.9, 2.0), P_('neck', 'ry', 0.0, 0.3, 2.0, 1.0)], vista=3),
        dict(n='GRAZNAR', peso=16, dur=60, cond='this.onGround() && !this.isBaby()', sonido=('PARROT_AMBIENT', 12, 1.0, 0.6), polvo=None, pose=[
            P_('neck', 'rx', -0.5, 0.06, 2.4), P_('neckUp', 'rx', -0.4, 0.1, 2.4), P_('head', 'rx', -0.5, 0.25, 2.4), P_('body', 'rx', -0.1)], vista=1),
    ])
    a['pinguino'] = dict(clase='Pinguino', cuello=False, partes={}, acciones=[
        dict(n='ASEARSE', peso=26, dur=110, cond='this.onGround() && !this.isInWater() && !this.deslizando()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.5, 0.1, 1.3), P_('head', 'rz', 0.6, 0.15, 1.3), P_('head', 'ry', 0.0, 0.5, 1.3), P_('rw', 'rz', 0.5, 0.08, 1.3)], vista=2),
        dict(n='ESTIRAR', peso=18, dur=80, cond='this.onGround() && !this.isInWater() && !this.deslizando()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.2, 0.1, 0.6), P_('lw', 'rz', -1.2, -0.1, 0.6), P_('head', 'rx', -0.55), P_('body', 'rx', -0.1)], vista=0),
        dict(n='TROMPETEAR', peso=16, dur=70, cond='this.onGround() && !this.isInWater() && !this.deslizando()', sonido=('PARROT_AMBIENT', 14, 1.2, 0.5), polvo=None, pose=[
            P_('head', 'rx', -0.9, 0.1, 2.0), P_('body', 'rx', -0.18), P_('rw', 'rz', 0.5), P_('lw', 'rz', -0.5)], vista=1),
        dict(n='SACUDIRSE', peso=16, dur=40, cond='this.onGround() && !this.isInWater() && !this.deslizando()', sonido=('PARROT_FLY', 8, 0.25, 1.5), polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.14, 2.6), P_('rw', 'rz', 0.3, 0.25, 2.6), P_('lw', 'rz', -0.3, -0.25, 2.6), P_('head', 'rz', 0.0, 0.2, 2.6, 1.0)], vista=1),
        dict(n='REVERENCIA', peso=18, dur=90, cond='this.onGround() && !this.isInWater() && !this.deslizando()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.8, 0.12, 0.8), P_('body', 'rx', 0.3, 0.05, 0.8), P_('rw', 'rz', 0.3), P_('lw', 'rz', -0.3)], vista=3),
    ])
    a['avestruz'] = dict(clase='Avestruz', cuello=False, partes={}, acciones=[
        dict(n='PICOTEAR', peso=30, dur=110, cond='this.onGround() && !this.isVehicle()', sonido=None, polvo=('DIRT', 10), pose=[
            P_('neck', 'rx', 2.3, 0.12, 0.9), P_('head', 'rx', 0.4, 0.2, 0.9, 0.5), P_('body', 'rx', 0.06)], vista=1),
        dict(n='ALETEAR', peso=18, dur=60, cond='this.onGround() && !this.isVehicle()', sonido=('PARROT_FLY', 6, 0.4, 0.8), polvo=None, pose=[
            P_('rw', 'rz', 0.9, 0.5, 1.6), P_('lw', 'rz', -0.9, -0.5, 1.6), P_('body', 'rx', 0.0, 0.04, 1.6), P_('neck', 'rx', -0.1)], vista=0),
        dict(n='CORTEJO', peso=16, dur=140, cond='this.onGround() && !this.isVehicle()', sonido=('CAMEL_AMBIENT', 40, 0.5, 1.5), polvo=None, pose=[
            P_('rw', 'rz', 1.2, 0.1, 0.8), P_('lw', 'rz', -1.2, -0.1, 0.8), P_('neck', 'ry', 0.0, 0.7, 0.9), P_('neck', 'rx', -0.25), P_('tail', 'rx', 0.3)], vista=3),
        dict(n='ESTIRAR', peso=14, dur=80, cond='this.onGround() && !this.isVehicle()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.5, 0.05, 0.5), P_('head', 'rx', -0.3), P_('ll', 'rx', 0.7), P_('lw', 'rz', -0.9), P_('body', 'rx', 0.1)], vista=0),
        dict(n='SACUDIRSE', peso=16, dur=40, cond='this.onGround() && !this.isVehicle()', sonido=('PARROT_FLY', 8, 0.3, 0.7), polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.1, 2.6), P_('rw', 'rz', 0.3, 0.2, 2.6), P_('lw', 'rz', -0.3, -0.2, 2.6), P_('tail', 'rz', 0.0, 0.3, 2.6), P_('neck', 'rz', 0.0, 0.12, 2.6, 1.0)], vista=1),
    ])
    a['camaleon'] = dict(clase='Camaleon', cuello=False, partes={}, acciones=[
        dict(n='ENROLLAR_COLA', peso=24, dur=120, cond='this.onGround()', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', -0.5, 0.08, 0.6), P_('tail2', 'rx', -1.0, 0.15, 0.6, 1.0), P_('head', 'rx', 0.1)], vista=0),
        dict(n='MECERSE', peso=22, dur=150, cond='this.onGround()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.1, 1.4), P_('head', 'rz', 0.0, -0.08, 1.4), P_('rf', 'rx', 0.0, 0.2, 1.4), P_('lf', 'rx', 0.0, -0.2, 1.4),
            P_('rh', 'rx', 0.0, -0.2, 1.4), P_('lh', 'rx', 0.0, 0.2, 1.4), P_('tail', 'rz', 0.0, 0.15, 1.4)], vista=1),
        dict(n='ACECHAR', peso=18, dur=100, cond='this.onGround()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.6, 0.05, 0.5), P_('head', 'rx', 0.15), P_('body', 'rx', -0.05), P_('re', 'ry', 0.9), P_('le', 'ry', -0.9), P_('tail', 'rx', -0.25)], vista=2),
        dict(n='INFLARSE', peso=16, dur=90, cond='this.onGround()', sonido=None, polvo=None, pose=[
            P_('body', 'sy', 0.25, 0.03, 1.2), P_('body', 'sz', 0.08), P_('head', 'rx', -0.15), P_('tail', 'rx', 0.25)], vista=0),
        dict(n='ESCANEAR', peso=20, dur=130, cond='this.onGround()', sonido=None, polvo=None, pose=[
            P_('re', 'ry', 0.0, 1.2, 0.9), P_('le', 'ry', 0.0, 1.2, 0.9, 3.14), P_('re', 'rx', 0.0, 0.4, 0.5), P_('le', 'rx', 0.0, 0.4, 0.5, 1.5), P_('head', 'ry', 0.0, 0.25, 0.45)], vista=3),
    ])
    a['cocodrilo'] = dict(clase='Cocodrilo', cuello=False, partes={}, acciones=[
        dict(n='ABRIR_BOCA', peso=26, dur=180, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.42, 0.05, 0.5), P_('head', 'rx', -0.1), P_('body', 'y', 0.0)], vista=2),
        dict(n='CHASQUEAR', peso=16, dur=50, cond='this.onGround() && !this.isInWater()', sonido=('RAVAGER_AMBIENT', 14, 0.6, 0.6), polvo=None, pose=[
            P_('jaw', 'rx', 0.28, 0.28, 2.6), P_('head', 'rx', -0.1, 0.1, 2.6)], vista=1),
        dict(n='OLFATEAR', peso=20, dur=120, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.28, 0.05, 1.0), P_('head', 'ry', 0.0, 0.45, 0.6), P_('body', 'ry', 0.0, 0.05, 0.6)], vista=3),
        dict(n='BARRER_COLA', peso=18, dur=90, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'ry', 0.0, 0.55, 1.1), P_('tail2', 'ry', 0.0, 0.7, 1.1, -1.0), P_('tail3', 'ry', 0.0, 0.8, 1.1, -2.0), P_('body', 'ry', 0.0, 0.08, 1.1)], vista=1),
        dict(n='ALERTA', peso=16, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'y', -2.0), P_('head', 'rx', -0.3), P_('jaw', 'rx', 0.15), P_('tail', 'rx', -0.1)], vista=0),
    ])
    a['komodo'] = dict(clase='Komodo', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=130, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.2, 0.06, 1.1), P_('neck', 'ry', 0.0, 0.5, 0.7), P_('head', 'rx', 0.1, 0.1, 1.5), P_('body', 'ry', 0.0, 0.05, 0.7)], vista=3),
        dict(n='ASOLEARSE', peso=20, dur=200, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'y', 1.2), P_('neck', 'rx', -0.15), P_('head', 'rx', -0.1), P_('tail', 'ry', 0.0, 0.1, 0.4)], vista=0),
        dict(n='BOSTEZAR', peso=14, dur=70, cond='this.onGround() && !this.isInWater()', sonido=('CAMEL_HUSK_AMBIENT', 20, 0.6, 0.6), polvo=None, pose=[
            P_('jaw', 'rx', 0.45, 0.08, 1.2), P_('head', 'rx', -0.15), P_('neck', 'rx', -0.1)], vista=2),
        dict(n='ERGUIRSE', peso=16, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.28), P_('neck', 'rx', -0.35), P_('head', 'rx', 0.2), P_('rf', 'rx', -0.4), P_('lf', 'rx', -0.4), P_('tail', 'rx', 0.15)], vista=0),
        dict(n='ZARANDEAR', peso=14, dur=60, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.7, 5.0), P_('neck', 'ry', 0.0, 0.3, 5.0), P_('neck', 'rx', 0.25), P_('jaw', 'rx', 0.2)], vista=1),
        dict(n='BARRER_COLA', peso=16, dur=90, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'ry', 0.0, 0.5, 1.1), P_('tailTip', 'ry', 0.0, 0.7, 1.1, -1.2), P_('body', 'ry', 0.0, 0.07, 1.1)], vista=1),
    ])
    a['serpiente'] = dict(clase='Serpiente', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=22, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'y', -3.2), P_('head', 'rx', -0.25), P_('head', 'ry', 0.0, 0.35, 0.8), P_('mid', 'rx', -0.1)], vista=0),
        dict(n='CASCABELEAR', peso=16, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SILVERFISH_AMBIENT', 4, 0.5, 2.0), polvo=None, pose=[
            P_('rattle', 'rx', -1.2), P_('rattle', 'ry', 0.0, 0.35, 6.0), P_('rear', 'rx', -0.35), P_('rear', 'ry', 0.0, 0.15, 6.0)], vista=3),
        dict(n='OTEAR', peso=22, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'y', -1.6), P_('head', 'ry', 0.0, 0.9, 1.3), P_('mid', 'ry', 0.0, 0.2, 1.3, 1.0)], vista=2),
        dict(n='BOSTEZAR', peso=12, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.55, 0.06, 1.2), P_('head', 'rx', -0.15), P_('head', 'y', -1.0)], vista=1),
        dict(n='ONDULAR', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('mid', 'ry', 0.0, 0.45, 1.0), P_('rear', 'ry', 0.0, 0.6, 1.0, -1.0), P_('head', 'ry', 0.0, 0.3, 1.0, 1.0)], vista=1),
    ])
    a['anaconda'] = dict(clase='Anaconda', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=22, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'y', -4.0), P_('head', 'rx', -0.3), P_('head', 'ry', 0.0, 0.3, 0.7), P_('mid', 'rx', -0.06)], vista=0),
        dict(n='OTEAR', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'y', -2.0), P_('head', 'ry', 0.0, 0.8, 1.2), P_('mid', 'ry', 0.0, 0.25, 1.2, 1.0)], vista=2),
        dict(n='BOSTEZAR', peso=12, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.5, 0.06, 1.2), P_('head', 'rx', -0.2), P_('head', 'y', -1.5)], vista=1),
        dict(n='ONDULAR', peso=18, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('mid', 'ry', 0.0, 0.5, 0.9), P_('rear', 'ry', 0.0, 0.7, 0.9, -1.2), P_('head', 'ry', 0.0, 0.3, 0.9, 1.0)], vista=1),
        dict(n='ENROSCARSE', peso=14, dur=160, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('mid', 'ry', 0.5), P_('rear', 'ry', 0.6), P_('head', 'ry', -0.4), P_('head', 'y', -1.0)], vista=3),
    ])
    a['tortuga_gigante'] = dict(clase='TortugaGigante', cuello=True, partes={}, acciones=[
        dict(n='ESTIRAR_CUELLO', peso=24, dur=120, cond='this.onGround() && !this.isInWater() && !this.escondida()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.35, 0.05, 0.8), P_('neck', 'z', -2.0), P_('head', 'rx', -0.25)], vista=0),
        dict(n='COMER', peso=26, dur=140, cond='this.onGround() && !this.isInWater() && !this.escondida()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.55), P_('head', 'rx', 0.35), P_('jaw', 'rx', 0.15, 0.15, 3.0), P_('neck', 'z', -1.0)], vista=1),
        dict(n='ASOLEARSE', peso=18, dur=220, cond='this.onGround() && !this.isInWater() && !this.escondida()', sonido=None, polvo=None, pose=[
            P_('rh', 'rx', 0.6), P_('lh', 'rx', 0.6), P_('rf', 'ry', 0.25), P_('lf', 'ry', -0.25), P_('neck', 'rx', -0.15), P_('neck', 'z', -2.0)], vista=3),
        dict(n='BOSTEZAR', peso=12, dur=80, cond='this.onGround() && !this.isInWater() && !this.escondida()', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.5, 0.06, 1.2), P_('head', 'rx', -0.3), P_('neck', 'rx', -0.2)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && !this.isInWater() && !this.escondida()', sonido=None, polvo=None, pose=[
            P_('rh', 'rx', -0.6, 0.35, 2.4), P_('shell', 'rz', -0.08), P_('head', 'ry', 0.5)], vista=1),
    ])
    a['tiburon'] = dict(clase='Tiburon', cuello=False, partes={}, acciones=[
        dict(n='ABRIR_BOCA', peso=20, dur=80, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.55, 0.08, 1.2), P_('head', 'rx', -0.15)], vista=2),
        dict(n='BARRIDO', peso=24, dur=120, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.5, 1.2), P_('tail', 'ry', 0.0, 0.2, 1.2, 1.0), P_('body', 'ry', 0.0, 0.08, 1.2, 0.5)], vista=3),
        dict(n='PLANEAR', peso=20, dur=160, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rfin', 'rz', 0.3), P_('lfin', 'rz', -0.3), P_('body', 'rx', -0.06), P_('head', 'rx', -0.05)], vista=0),
        dict(n='SACUDIR', peso=14, dur=50, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.55, 6.0), P_('jaw', 'rx', 0.3), P_('body', 'ry', 0.0, 0.12, 6.0, 1.0)], vista=1),
        dict(n='CABECEO', peso=18, dur=100, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.0, 0.3, 1.0), P_('body', 'rx', 0.0, 0.1, 1.0, 0.5), P_('rfin', 'rz', 0.0, 0.2, 1.0), P_('lfin', 'rz', 0.0, -0.2, 1.0)], vista=1),
    ])
    a['cobra'] = dict(clase='Cobra', cuello=False, partes={}, acciones=[
        dict(n='ALZARSE', peso=20, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('s0', 'rx', -1.2), P_('s1', 'rx', 0.9), P_('s2', 'rx', 0.3), P_('head', 'y', -6.3), P_('s0', 'y', -6.3), P_('head', 'ry', 0.0, 0.2, 0.7)], vista=0),
        dict(n='BAILE', peso=14, dur=170, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('s0', 'rx', -1.2), P_('s1', 'rx', 0.9), P_('s2', 'rx', 0.3), P_('head', 'y', -6.3), P_('s0', 'y', -6.3), P_('head', 'ry', 0.0, 0.6, 1.4), P_('s0', 'ry', 0.0, 0.25, 1.4, 1.0)], vista=3),
        dict(n='OTEAR', peso=22, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'y', -1.5), P_('head', 'ry', 0.0, 0.8, 1.2), P_('mid', 'ry', 0.0, 0.2, 1.2, 1.0)], vista=2),
        dict(n='BOSTEZAR', peso=12, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.55, 0.06, 1.2), P_('head', 'rx', -0.15), P_('head', 'y', -1.0)], vista=1),
        dict(n='ONDULAR', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('mid', 'ry', 0.0, 0.45, 1.0), P_('rear', 'ry', 0.0, 0.6, 1.0, -1.0), P_('head', 'ry', 0.0, 0.3, 1.0, 1.0)], vista=1),
    ])
    a['iguana_marina'] = dict(clase='IguanaMarina', cuello=False, partes={}, acciones=[
        dict(n='CABECEO', peso=24, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.1, 0.45, 3.0), P_('head', 'y', -0.8), P_('rf', 'rx', -0.15), P_('lf', 'rx', -0.15)], vista=1),
        dict(n='ESCANEAR', peso=20, dur=120, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.8, 1.0), P_('head', 'rx', -0.15), P_('body', 'ry', 0.0, 0.08, 1.0, 0.8)], vista=3),
        dict(n='BOSTEZAR', peso=12, dur=70, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.6, 0.08, 1.2), P_('head', 'rx', -0.3)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rh', 'rx', -0.5, 0.5, 2.8), P_('body', 'rz', 0.06), P_('head', 'ry', 0.4)], vista=1),
        dict(n='ESTIRAR_COLA', peso=16, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', -0.35), P_('tail', 'ry', 0.0, 0.3, 1.0), P_('tailTip', 'ry', 0.0, 0.4, 1.0, -1.0), P_('head', 'rx', -0.2)], vista=0),
    ])
    todos = lambda f: [q for k in range(8) for q in f(k)]
    a['pulpo'] = dict(clase='Pulpo', cuello=False, partes={}, acciones=[
        dict(n='ONDEAR', peso=26, dur=140, cond='this.getTarget() == null', sonido=None, polvo=None, pose=todos(
            lambda k: [P_('a%d' % k, 'rx', 0.0, 0.5, 1.5, k * 0.8), P_('t%d' % k, 'rx', 0.0, 0.7, 1.5, k * 0.8 - 1.0)]), vista=1),
        dict(n='ENROLLAR_PUNTAS', peso=18, dur=110, cond='this.getTarget() == null', sonido=None, polvo=None, pose=todos(
            lambda k: [P_('a%d' % k, 'rx', -0.25), P_('t%d' % k, 'rx', 1.2, 0.1, 1.0, k * 0.6)]), vista=0),
        dict(n='PROPULSAR', peso=16, dur=70, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.3)] + todos(
            lambda k: [P_('a%d' % k, 'rx', -0.9, 0.1, 3.0), P_('t%d' % k, 'rx', -0.5)]), vista=3),
        dict(n='PALPAR', peso=18, dur=120, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('a0', 'rx', 1.0, 0.3, 1.8), P_('t0', 'rx', -0.6, 0.3, 1.8, 1.0), P_('a1', 'rx', 0.4, 0.2, 1.8, 0.5), P_('body', 'ry', 0.0, 0.2, 0.9), P_('body', 'rx', 0.25)], vista=2),
        dict(n='MIRAR', peso=22, dur=130, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'ry', 0.0, 0.6, 0.8), P_('body', 'rx', 0.2), P_('body', 'y', -1.0)] + todos(lambda k: [P_('a%d' % k, 'rz', 0.0, 0.08, 0.8, k)]), vista=0),
    ])
    todos = lambda f: [q for k in range(8) for q in f(k)]
    a['calamar_gigante'] = dict(clase='CalamarGigante', cuello=False, partes={}, acciones=[
        dict(n='ONDULAR_ALETAS', peso=26, dur=130, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('fins', 'rz', 0.0, 0.5, 1.4), P_('body', 'y', 0.0, 0.5, 0.7)] + todos(lambda k: [P_('t%d' % k, 'rx', 0.0, 0.25, 0.7, k * 0.5)]), vista=1),
        dict(n='ABRIR_BRAZOS', peso=18, dur=110, cond='this.getTarget() == null', sonido=None, polvo=None, pose=todos(
            lambda k: [P_('a%d' % k, 'rx', -math.sin(k * math.pi / 4) * 0.6, 0.05, 1.0, k), P_('a%d' % k, 'ry', math.cos(k * math.pi / 4) * 0.6, 0.05, 1.0, k)]) + [
            P_('tenR', 'ry', 0.5), P_('tenL', 'ry', -0.5)], vista=0),
        dict(n='CHORRO', peso=16, dur=70, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[] + todos(
            lambda k: [P_('a%d' % k, 'rx', math.sin(k * math.pi / 4) * 0.2), P_('a%d' % k, 'ry', -math.cos(k * math.pi / 4) * 0.2)]) + [
            P_('tenR', 'ry', -0.25), P_('tenL', 'ry', 0.25), P_('fins', 'rz', 0.0, 0.3, 2.5)], vista=3),
        dict(n='BARRER_TENTACULOS', peso=18, dur=120, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('tenR', 'ry', 0.0, 0.7, 1.3), P_('tenL', 'ry', 0.0, 0.7, 1.3, 3.14), P_('clubR', 'rx', 0.0, 0.4, 1.3, 1.0), P_('clubL', 'rx', 0.0, 0.4, 1.3, 4.1)], vista=2),
        dict(n='MIRAR', peso=22, dur=130, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.5, 0.8), P_('head', 'rx', 0.15), P_('body', 'ry', 0.0, 0.1, 0.8)], vista=0),
    ])
    def aleteo(amp, fr):
        return [P_('rw', 'rz', 0.0, amp, fr), P_('lw', 'rz', 0.0, -amp, fr),
                P_('rTip', 'rz', 0.0, amp * 1.15, fr, -0.7), P_('lTip', 'rz', 0.0, -amp * 1.15, fr, -0.7),
                P_('rTip2', 'rz', 0.0, amp * 1.3, fr, -1.4), P_('lTip2', 'rz', 0.0, -amp * 1.3, fr, -1.4)]
    a['manta_raya'] = dict(clase='MantaRaya', cuello=False, partes={}, acciones=[
        dict(n='PLANEAR', peso=26, dur=150, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', -0.25), P_('lw', 'rz', 0.25), P_('rTip', 'rz', -0.15), P_('lTip', 'rz', 0.15), P_('rTip2', 'rz', -0.1), P_('lTip2', 'rz', 0.1),
            P_('body', 'rz', 0.0, 0.06, 0.4)], vista=1),
        dict(n='ALETEO_RAPIDO', peso=16, dur=90, cond='this.getTarget() == null', sonido=None, polvo=None, pose=aleteo(0.6, 0.3) + [P_('body', 'y', 0.0, 1.5, 0.3)], vista=2),
        dict(n='VOLTERETA', peso=10, dur=100, cond='this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.0, 0.9, 0.25)] + aleteo(0.3, 0.25), vista=3),
        dict(n='ALIMENTARSE', peso=20, dur=130, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.25), P_('hornR', 'ry', 0.6), P_('hornL', 'ry', -0.6), P_('body', 'rx', -0.12)] + aleteo(0.2, 0.1), vista=0),
        dict(n='ONDULAR_COLA', peso=18, dur=110, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('tail', 'ry', 0.0, 0.6, 0.5), P_('tailTip', 'ry', 0.0, 0.8, 0.5, -0.9), P_('body', 'rz', 0.0, 0.1, 0.5)], vista=0),
        dict(n='CURIOSEAR', peso=18, dur=120, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.4, 0.8), P_('body', 'rz', 0.2), P_('body', 'ry', 0.0, 0.15, 0.8)], vista=0),
    ])
    a['foca'] = dict(clase='Foca', cuello=False, partes={}, acciones=[
        dict(n='LADRAR', peso=16, dur=70, cond='this.onGround() && !this.isInWater()', sonido=('FOX_AMBIENT', 16, 0.8, 0.6), polvo=None, pose=[
            P_('body', 'rx', -0.45), P_('head', 'rx', -0.35, 0.18, 2.6), P_('rFlip', 'rx', -0.3), P_('lFlip', 'rx', -0.3)], vista=0),
        dict(n='RASCARSE', peso=18, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.35), P_('head', 'rz', 0.25), P_('head', 'rx', -0.1), P_('lFlip', 'rx', -2.0, 0.3, 2.0), P_('lFlip', 'rz', -0.5)], vista=0),
        dict(n='OLFATEAR', peso=22, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.25, 0.1, 2.8), P_('head', 'ry', 0.0, 0.4, 0.8)], vista=0),
        dict(n='REVOLCARSE', peso=12, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.7, 0.5), P_('head', 'rz', 0.0, 0.4, 0.5, 0.5), P_('rFlip', 'rz', 0.0, 0.5, 1.0), P_('lFlip', 'rz', 0.0, -0.5, 1.0)], vista=1),
        dict(n='MENEAR_COLA', peso=18, dur=90, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('back', 'ry', 0.0, 0.4, 1.2), P_('tail', 'ry', 0.0, 0.5, 1.2, -0.8), P_('tail', 'rx', 0.3), P_('back', 'rx', -0.15)], vista=0),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', 0.18), P_('head', 'rx', 0.3), P_('back', 'rx', -0.3), P_('rFlip', 'rx', -1.1), P_('lFlip', 'rx', -1.1), P_('tail', 'rx', 0.0, 0.1, 1.0)], vista=0),
    ])
    a['morsa'] = dict(clase='Morsa', cuello=False, partes={}, acciones=[
        dict(n='BRAMAR', peso=16, dur=80, cond='this.onGround() && !this.isInWater()', sonido=('HOGLIN_AMBIENT', 18, 0.8, 0.5), polvo=None, pose=[
            P_('body', 'rx', -0.2), P_('head', 'rx', -0.45, 0.15, 2.2), P_('rf', 'rx', -0.3), P_('lf', 'rx', -0.3)], vista=0),
        dict(n='RASCARSE', peso=16, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('back', 'rz', 0.35), P_('rhf', 'rz', 0.0, 0.3, 2.0), P_('rhf', 'rx', -0.2), P_('head', 'rz', 0.1)], vista=0),
        dict(n='SACUDIR_CABEZA', peso=18, dur=70, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.4, 2.5), P_('head', 'rz', 0.0, 0.12, 2.5, 1.0), P_('rTusk', 'rx', 0.0, 0.1, 2.5), P_('lTusk', 'rx', 0.0, 0.1, 2.5)], vista=0),
        dict(n='LIMPIARSE', peso=16, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.5, 0.3, 2.0), P_('head', 'rx', 0.2), P_('head', 'rz', -0.15), P_('body', 'rx', -0.1)], vista=0),
        dict(n='BOSTEZAR', peso=12, dur=90, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.5, 0.05, 1.5), P_('body', 'rx', -0.12), P_('rTusk', 'rx', -0.2), P_('lTusk', 'rx', -0.2)], vista=0),
        dict(n='ABANICAR', peso=16, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rz', 0.0, 0.45, 1.2), P_('lf', 'rz', 0.0, -0.45, 1.2), P_('rhf', 'ry', 0.0, 0.3, 1.2), P_('lhf', 'ry', 0.0, -0.3, 1.2)], vista=1),
    ])
    a['ornitorrinco'] = dict(clase='Ornitorrinco', cuello=False, partes={}, acciones=[
        dict(n='HURGAR', peso=22, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.45, 0.15, 2.2), P_('head', 'ry', 0.0, 0.3, 0.9), P_('rf', 'rx', 0.0, 0.3, 2.2)], vista=0),
        dict(n='LIMPIARSE', peso=18, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.5, 0.3, 2.0), P_('head', 'rz', 0.2), P_('head', 'rx', 0.15)], vista=0),
        dict(n='GOLPEAR_COLA', peso=14, dur=80, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', 0.0, 0.5, 1.6), P_('body', 'rz', 0.0, 0.05, 1.6)], vista=0),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.45), P_('lf', 'rx', -0.45), P_('head', 'rx', 0.3), P_('tail', 'rx', -0.4), P_('rh', 'rx', 0.3), P_('lh', 'rx', 0.3)], vista=0),
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.45, 0.9), P_('bill', 'rx', 0.0, 0.12, 3.0), P_('head', 'rx', -0.1)], vista=0),
        dict(n='SACUDIRSE', peso=14, dur=70, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.25, 2.8), P_('head', 'rz', 0.0, 0.3, 2.8, 0.5), P_('tail', 'ry', 0.0, 0.5, 2.8, 1.0)], vista=0),
    ])
    a['nutria'] = dict(clase='Nutria', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=18, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.5), P_('body', 'y', 0.5), P_('head', 'y', -2.5), P_('head', 'ry', 0.0, 0.5, 0.8), P_('rf', 'rx', -1.2), P_('lf', 'rx', -1.2), P_('rf', 'y', -2.0), P_('lf', 'y', -2.0)], vista=0),
        dict(n='LIMPIARSE', peso=18, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.5), P_('body', 'y', 0.5), P_('head', 'y', -2.5), P_('head', 'rx', 0.3), P_('rf', 'rx', -1.6, 0.25, 2.2), P_('lf', 'rx', -1.6, 0.25, 2.2, 1.5), P_('rf', 'y', -2.0), P_('lf', 'y', -2.0)], vista=0),
        dict(n='RASCARSE', peso=16, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.2), P_('head', 'rz', 0.3), P_('rh', 'rx', -0.9, 0.4, 3.0)], vista=0),
        dict(n='REVOLCARSE', peso=12, dur=110, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.6, 0.7), P_('head', 'rz', 0.0, 0.5, 0.7), P_('tail', 'ry', 0.0, 0.5, 0.7)], vista=1),
        dict(n='OLFATEAR', peso=22, dur=100, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.15, 0.1, 3.0), P_('head', 'ry', 0.0, 0.4, 0.9)], vista=0),
        dict(n='SALTITOS', peso=14, dur=90, cond='this.onGround() && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'y', 0.0, 1.2, 0.9), P_('head', 'y', 0.0, 1.2, 0.9), P_('tail', 'rx', 0.0, 0.3, 0.9), P_('tailTip', 'rx', 0.0, 0.4, 0.9, -1.0)], vista=0),
    ])
    a['ardilla'] = dict(clase='Ardilla', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -0.5), P_('head', 'y', -2.0), P_('head', 'z', 1.2), P_('head', 'ry', 0.0, 0.5, 1.0),
            P_('rf', 'rx', -1.2), P_('lf', 'rx', -1.2), P_('rf', 'y', -2.0), P_('lf', 'y', -2.0), P_('tail', 'rx', -0.3)], vista=0),
        dict(n='LIMPIARSE', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -0.5), P_('head', 'y', -2.0), P_('head', 'z', 1.2), P_('head', 'rx', 0.25),
            P_('rf', 'rx', -1.9, 0.3, 3.0), P_('lf', 'rx', -1.9, 0.3, 3.0, 1.5), P_('rf', 'y', -2.0), P_('lf', 'y', -2.0), P_('tail', 'rx', -0.3)], vista=0),
        dict(n='SACUDIR_COLA', peso=18, dur=90, cond='this.onGround() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', 0.0, 0.3, 1.6), P_('tail', 'rz', 0.0, 0.25, 1.6, 1.0), P_('tailTop', 'rz', 0.0, 0.4, 1.6, 2.0), P_('tailTop', 'rx', 0.0, 0.2, 1.6)], vista=0),
        dict(n='OLFATEAR', peso=22, dur=90, cond='this.onGround() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.1, 0.12, 4.0), P_('head', 'ry', 0.0, 0.3, 0.8), P_('body', 'rx', 0.1)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.15), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='ENROLLAR_COLA', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', 0.5, 0.05, 1.0), P_('tailTop', 'rx', 0.8, 0.05, 1.0), P_('head', 'rx', 0.15)], vista=0),
    ])
    a['mapache'] = dict(clase='Mapache', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -1.5), P_('body', 'z', 1.5), P_('head', 'y', -5.0), P_('head', 'z', 3.0), P_('rf', 'y', -4.0), P_('lf', 'y', -4.0), P_('rf', 'z', 3.0), P_('lf', 'z', 3.0), P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('tail', 'rx', 0.8), P_('head', 'ry', 0.0, 0.5, 1.0), P_('head', 'rx', -0.1, 0.08, 3.0)], vista=0),
        dict(n='MIRAR_MANOS', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -1.5), P_('body', 'z', 1.5), P_('head', 'y', -5.0), P_('head', 'z', 3.0), P_('rf', 'y', -4.0), P_('lf', 'y', -4.0), P_('rf', 'z', 3.0), P_('lf', 'z', 3.0), P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('tail', 'rx', 0.8), P_('head', 'rx', 0.45), P_('rf', 'rx', 0.0, 0.2, 2.0), P_('lf', 'rx', 0.0, 0.2, 2.0, 1.5)], vista=0),
        dict(n='OLFATEAR', peso=22, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.15, 0.12, 4.0), P_('head', 'ry', 0.0, 0.35, 0.8), P_('body', 'rx', 0.08)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.15), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='SACUDIR_COLA', peso=16, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'ry', 0.0, 0.4, 1.4), P_('tail', 'rx', 0.0, 0.15, 1.4), P_('tailTip', 'ry', 0.0, 0.5, 1.4, 1.5)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_AMBIENT', 40, 0.6, 1.2), polvo=None, pose=[
            P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('head', 'rx', 0.35), P_('body', 'rx', 0.0, 0.03, 1.0), P_('tail', 'rx', 0.2), P_('rh', 'rx', 0.2), P_('lh', 'rx', 0.2)], vista=0),
    ])
    a['panda_rojo'] = dict(clase='PandaRojo', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -1.2), P_('body', 'y', -2.0), P_('body', 'z', 2.0), P_('head', 'y', -6.0), P_('head', 'z', 4.0), P_('rf', 'y', -5.0), P_('lf', 'y', -5.0), P_('rf', 'z', 4.0), P_('lf', 'z', 4.0), P_('tail', 'rx', 1.0), P_('rf', 'rx', -1.4), P_('lf', 'rx', -1.4), P_('head', 'ry', 0.0, 0.5, 1.0), P_('head', 'rx', -0.1, 0.08, 3.0)], vista=0),
        dict(n='LIMPIARSE', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -1.2), P_('body', 'y', -2.0), P_('body', 'z', 2.0), P_('head', 'y', -6.0), P_('head', 'z', 4.0), P_('rf', 'y', -5.0), P_('lf', 'y', -5.0), P_('rf', 'z', 4.0), P_('lf', 'z', 4.0), P_('tail', 'rx', 1.0), P_('head', 'rx', 0.3), P_('rf', 'rx', -2.0, 0.3, 3.0), P_('lf', 'rx', -2.0, 0.3, 3.0, 1.5)], vista=0),
        dict(n='OLFATEAR', peso=22, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.15, 0.12, 4.0), P_('head', 'ry', 0.0, 0.35, 0.8), P_('body', 'rx', 0.08)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.15), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='SACUDIR_COLA', peso=16, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'ry', 0.0, 0.45, 1.4), P_('tail', 'rx', 0.0, 0.15, 1.4), P_('tailTip', 'ry', 0.0, 0.5, 1.4, 1.5)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('head', 'rx', 0.35), P_('body', 'rx', 0.0, 0.03, 1.0), P_('tail', 'rx', 0.2), P_('rh', 'rx', 0.2), P_('lh', 'rx', 0.2)], vista=0),
    ])
    a['suricata'] = dict(clase='Suricata', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -1.45), P_('head', 'rx', 1.45), P_('rf', 'rx', 1.3), P_('lf', 'rx', 1.3), P_('tail', 'rx', 1.5), P_('head', 'ry', 0.0, 0.9, 0.5)], vista=0),
        dict(n='CAVAR', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', 0.2), P_('head', 'rx', 0.3), P_('rf', 'rx', 0.0, 0.9, 4.0), P_('lf', 'rx', 0.0, 0.9, 4.0, 3.14), P_('tail', 'rx', 0.3)], vista=0),
        dict(n='LIMPIARSE', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -1.45), P_('head', 'rx', 1.45), P_('rf', 'rx', 1.3), P_('lf', 'rx', 1.3), P_('tail', 'rx', 1.5), P_('head', 'rx', 1.7), P_('rf', 'rx', 0.2, 0.3, 3.0), P_('lf', 'rx', 0.2, 0.3, 3.0, 1.5)], vista=0),
        dict(n='OLFATEAR', peso=22, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.15, 0.12, 4.0), P_('head', 'ry', 0.0, 0.35, 0.8), P_('body', 'rx', 0.08)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.15), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='ASOLEARSE', peso=12, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -1.45), P_('head', 'rx', 1.45), P_('rf', 'rx', 1.3), P_('lf', 'rx', 1.3), P_('tail', 'rx', 1.5), P_('head', 'rx', 1.75), P_('rf', 'rz', -0.6), P_('lf', 'rz', 0.6), P_('head', 'ry', 0.0, 0.1, 0.4)], vista=0),
    ])
    a['tejon'] = dict(clase='Tejon', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.6), P_('body', 'y', -3.0), P_('body', 'z', 1.0), P_('head', 'y', -6.0), P_('head', 'z', 3.0), P_('rf', 'y', -5.0), P_('lf', 'y', -5.0), P_('rf', 'z', 3.0), P_('lf', 'z', 3.0), P_('rf', 'rx', -1.1), P_('lf', 'rx', -1.1), P_('tail', 'rx', 0.5), P_('head', 'ry', 0.0, 0.5, 1.0), P_('head', 'rx', -0.1, 0.08, 3.0)], vista=0),
        dict(n='OLFATEAR', peso=24, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.45, 0.15, 4.5), P_('head', 'ry', 0.0, 0.3, 0.8), P_('body', 'rx', 0.06), P_('tailTip', 'rx', 0.0, 0.1, 2.0)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.12), P_('head', 'rz', 0.18), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9), P_('head', 'rx', 0.3), P_('body', 'rx', 0.0, 0.03, 1.0), P_('tail', 'rx', 0.2), P_('rh', 'rx', 0.2), P_('lh', 'rx', 0.2)], vista=0),
        dict(n='SACUDIRSE', peso=14, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.14, 7.0), P_('head', 'rz', 0.0, -0.18, 7.0), P_('tail', 'ry', 0.0, 0.4, 7.0)], vista=0),
        dict(n='MIRAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.8, 0.6), P_('head', 'rx', -0.15), P_('re', 'rz', 0.0, 0.1, 1.2), P_('le', 'rz', 0.0, -0.1, 1.2)], vista=0),
    ])
    a['mofeta'] = dict(clase='Mofeta', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -1.5), P_('body', 'z', 1.5), P_('head', 'y', -5.0), P_('head', 'z', 3.0), P_('rf', 'y', -4.0), P_('lf', 'y', -4.0), P_('rf', 'z', 3.0), P_('lf', 'z', 3.0), P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('tail', 'rx', 0.6), P_('head', 'ry', 0.0, 0.5, 1.0), P_('head', 'rx', -0.1, 0.08, 3.0)], vista=0),
        dict(n='OLFATEAR', peso=24, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.4, 0.15, 4.5), P_('head', 'ry', 0.0, 0.3, 0.8), P_('body', 'rx', 0.06)], vista=0),
        dict(n='CAVAR', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', 0.15), P_('head', 'rx', 0.45), P_('rf', 'rx', 0.0, 0.9, 4.5), P_('lf', 'rx', 0.0, 0.9, 4.5, 3.14), P_('tail', 'rx', 0.2)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.15), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='ABANICAR_COLA', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', 0.3, 0.12, 1.6), P_('tail', 'ry', 0.0, 0.3, 1.0), P_('tailTip', 'ry', 0.0, 0.4, 1.0, 1.5), P_('tailTip', 'rx', 0.0, 0.1, 1.6)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('head', 'rx', 0.35), P_('body', 'rx', 0.0, 0.03, 1.0), P_('tail', 'rx', 0.2), P_('rh', 'rx', 0.2), P_('lh', 'rx', 0.2)], vista=0),
    ])
    a['castor'] = dict(clase='Castor', cuello=False, partes={}, acciones=[
        dict(n='ERGUIRSE', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -1.5), P_('body', 'z', 1.5), P_('head', 'y', -5.0), P_('head', 'z', 3.5), P_('rf', 'y', -4.0), P_('lf', 'y', -4.0), P_('rf', 'z', 3.5), P_('lf', 'z', 3.5), P_('rf', 'rx', -1.1), P_('lf', 'rx', -1.1), P_('tail', 'rx', 0.4), P_('head', 'ry', 0.0, 0.5, 1.0), P_('head', 'rx', -0.1, 0.08, 3.0)], vista=0),
        dict(n='LIMPIARSE', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -1.5), P_('body', 'z', 1.5), P_('head', 'y', -5.0), P_('head', 'z', 3.5), P_('rf', 'y', -4.0), P_('lf', 'y', -4.0), P_('rf', 'z', 3.5), P_('lf', 'z', 3.5), P_('rf', 'rx', -1.1), P_('lf', 'rx', -1.1), P_('tail', 'rx', 0.4), P_('head', 'rx', 0.3), P_('rf', 'rx', -1.9, 0.3, 3.0), P_('lf', 'rx', -1.9, 0.3, 3.0, 1.5)], vista=0),
        dict(n='MASTICAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.9), P_('body', 'y', -1.5), P_('body', 'z', 1.5), P_('head', 'y', -5.0), P_('head', 'z', 3.5), P_('rf', 'y', -4.0), P_('lf', 'y', -4.0), P_('rf', 'z', 3.5), P_('lf', 'z', 3.5), P_('rf', 'rx', -1.1), P_('lf', 'rx', -1.1), P_('tail', 'rx', 0.4), P_('head', 'rx', 0.15, 0.15, 5.0), P_('rf', 'rx', -1.7), P_('lf', 'rx', -1.7)], vista=0),
        dict(n='OLFATEAR', peso=22, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.15, 0.12, 4.0), P_('head', 'ry', 0.0, 0.3, 0.8), P_('body', 'rx', 0.06)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.15), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='SACUDIRSE', peso=14, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.12, 7.0), P_('head', 'rz', 0.0, -0.16, 7.0), P_('tail', 'ry', 0.0, 0.35, 7.0)], vista=0),
    ])
    a['capibara'] = dict(clase='Capibara', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=24, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.3, 0.12, 4.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=0),
        dict(n='PASTAR', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.08, 5.0), P_('head', 'y', 2.0), P_('re', 'rz', 0.0, 0.15, 5.0), P_('le', 'rz', 0.0, -0.15, 5.0)], vista=0),
        dict(n='MOVER_OREJAS', peso=16, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('re', 'rz', 0.0, 0.5, 4.0), P_('le', 'rz', 0.0, -0.5, 4.0, 1.5), P_('head', 'ry', 0.0, 0.15, 0.7)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.1), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='SACUDIRSE', peso=12, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.1, 7.0), P_('head', 'rz', 0.0, -0.14, 7.0)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', 0.25), P_('body', 'rx', 0.0, 0.02, 1.0), P_('rh', 'rx', 0.2), P_('lh', 'rx', 0.2)], vista=0),
    ])
    a['perezoso'] = dict(clase='Perezoso', cuello=False, partes={}, acciones=[
        dict(n='MIRAR_ARRIBA', peso=24, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.5, 0.05, 1.5), P_('head', 'ry', 0.0, 0.3, 0.5)], vista=0),
        dict(n='ESTIRAR_BRAZO', peso=20, dur=160, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.1, 0.1, 1.5), P_('body', 'rz', 0.1), P_('head', 'rz', -0.15), P_('head', 'ry', 0.4)], vista=0),
        dict(n='RASCARSE', peso=16, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()', sonido=None, polvo=None, pose=[
            P_('lf', 'rx', -1.8, 0.35, 2.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.0, 0.04, 2.0)], vista=0),
        dict(n='BOSTEZAR', peso=14, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.7, 0.1, 1.0), P_('body', 'rx', -0.05)], vista=0),
        dict(n='OLFATEAR', peso=18, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.1, 0.1, 2.0), P_('head', 'ry', 0.0, 0.35, 0.7)], vista=0),
        dict(n='SACUDIR_CABEZA', peso=10, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()', sonido=None, polvo=None, pose=[
            P_('head', 'rz', 0.0, 0.25, 4.0), P_('head', 'ry', 0.0, 0.2, 4.0, 1.0)], vista=0),
    ])
    a['koala'] = dict(clase='Koala', cuello=False, partes={}, acciones=[
        dict(n='MASTICAR', peso=24, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo() && !this.abrazado()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.15, 0.07, 6.0), P_('head', 'ry', 0.0, 0.1, 3.0)], vista=0),
        dict(n='OLFATEAR', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo() && !this.abrazado()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.2, 0.1, 4.0), P_('head', 'ry', 0.0, 0.35, 0.8)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo() && !this.abrazado()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.1), P_('head', 'rz', 0.2), P_('rh', 'rx', -1.2, 0.5, 3.5)], vista=0),
        dict(n='MOVER_OREJAS', peso=16, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo() && !this.abrazado()', sonido=None, polvo=None, pose=[
            P_('re', 'rz', 0.0, 0.3, 4.0), P_('le', 'rz', 0.0, -0.3, 4.0, 1.5), P_('head', 'ry', 0.0, 0.15, 0.7)], vista=0),
        dict(n='BOSTEZAR', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo() && !this.abrazado()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.6, 0.08, 1.2), P_('body', 'rx', -0.05)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo() && !this.abrazado()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('head', 'rx', 0.25), P_('body', 'rx', 0.1), P_('rh', 'rx', 0.2), P_('lh', 'rx', 0.2)], vista=0),
    ])
    a['pinguino_macaroni'] = dict(clase='PinguinoMacaroni', cuello=False, partes={}, acciones=[
        dict(n='ALISARSE', peso=22, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.7, 0.1, 3.0), P_('head', 'rz', 0.5, 0.2, 1.5), P_('rw', 'rz', 0.35, 0.1, 3.0)], vista=0),
        dict(n='SACUDIR_ALETAS', peso=16, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 0.9, 0.45, 6.0), P_('lw', 'rz', -0.9, -0.45, 6.0), P_('body', 'rx', -0.05)], vista=0),
        dict(n='MIRAR_AL_LADO', peso=20, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.8, 0.8), P_('head', 'rz', 0.0, 0.15, 1.6)], vista=2),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.0, 0.45, 4.0), P_('body', 'rz', 0.12), P_('head', 'rz', 0.3, 0.1, 4.0)], vista=0),
        dict(n='ESTIRAR_ALETAS', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.2, 0.08, 1.0), P_('lw', 'rz', -1.2, -0.08, 1.0), P_('head', 'rx', -0.55), P_('body', 'rx', -0.1)], vista=0),
        dict(n='AGITAR_PENACHOS', peso=12, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rc', 'ry', 0.0, 0.45, 5.0), P_('lc', 'ry', 0.0, -0.45, 5.0), P_('head', 'rz', 0.0, 0.2, 2.5)], vista=0),
    ])
    a['escorpion'] = dict(clase='Escorpion', cuello=False, partes={}, acciones=[
        dict(n='PALPAR', peso=24, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.enterrado()', sonido=None, polvo=None, pose=[
            P_('rc', 'ry', 0.0, 0.3, 4.0), P_('lc', 'ry', 0.0, -0.3, 4.0, 1.6), P_('body', 'ry', 0.0, 0.12, 0.8)], vista=0),
        dict(n='LIMPIAR_PINZAS', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.enterrado()', sonido=None, polvo=None, pose=[
            P_('rp', 'ry', -0.2, 0.5, 6.0), P_('lp', 'ry', 0.2, -0.5, 6.0, 1.5), P_('tail', 'rx', 0.1)], vista=0),
        dict(n='AGITAR_COLA', peso=16, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.enterrado()', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', 0.15, 0.12, 2.5), P_('tail4', 'rx', 0.0, 0.2, 2.5, 0.8), P_('stinger', 'rx', 0.1, 0.25, 4.0)], vista=0),
        dict(n='ALZAR_COLA', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.enterrado()', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', 0.45), P_('tail2', 'rx', 0.2), P_('stinger', 'rx', 0.4, 0.1, 2.0), P_('rc', 'ry', -0.25), P_('lc', 'ry', 0.25)], vista=0),
        dict(n='ESCUCHAR', peso=18, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.enterrado()', sonido=None, polvo=None, pose=[
            P_('body', 'ry', 0.0, 0.35, 0.7), P_('rp', 'ry', 0.0, 0.15, 3.0), P_('lp', 'ry', 0.0, -0.15, 3.0)], vista=2),
        dict(n='ENCORVARSE', peso=10, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.enterrado()', sonido=None, polvo=None, pose=[
            P_('tail', 'rx', 0.6), P_('tail3', 'rx', 0.3), P_('stinger', 'rx', 0.5, 0.15, 3.0), P_('rp', 'ry', -0.4), P_('lp', 'ry', 0.4), P_('body', 'rx', -0.05)], vista=0),
    ])
    a['orangutan'] = dict(clase='Orangutan', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR_MANO', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('ra', 'rx', -2.1, 0.08, 2.0), P_('head', 'rx', 0.2, 0.08, 2.0), P_('head', 'ry', 0.0, 0.15, 0.7)], vista=0),
        dict(n='PEINARSE', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('la', 'rx', -2.5, 0.2, 4.0), P_('la', 'rz', -0.3), P_('head', 'rz', -0.2), P_('body', 'rz', 0.0, 0.04, 2.0)], vista=0),
        dict(n='RASCAR_BARRIGA', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('ra', 'rx', -0.9, 0.3, 3.5), P_('ra', 'rz', 0.4), P_('body', 'rz', 0.1), P_('head', 'rx', 0.2)], vista=0),
        dict(n='MIRAR_ARRIBA', peso=22, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.55, 0.05, 1.5), P_('head', 'ry', 0.0, 0.5, 0.6)], vista=2),
        dict(n='BOSTEZAR', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.7, 0.1, 1.0), P_('body', 'rx', -0.1), P_('ra', 'rx', -0.4), P_('la', 'rx', -0.4)], vista=0),
        dict(n='ESTIRAR_BRAZOS', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('ra', 'rx', -2.8, 0.1, 1.5), P_('la', 'rx', -2.8, 0.1, 1.5, 0.8), P_('ra', 'rz', -0.3), P_('la', 'rz', 0.3), P_('head', 'rx', -0.3), P_('body', 'rx', -0.1)], vista=0),
    ])
    a['chimpance'] = dict(clase='Chimpance', cuello=False, partes={}, acciones=[
        dict(n='DESPIOJARSE', peso=20, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('la', 'rx', -1.4, 0.12, 3.0), P_('ra', 'rx', -0.9, 0.2, 3.0, 1.5), P_('head', 'rx', 0.4), P_('head', 'rz', 0.25), P_('body', 'rz', 0.08)], vista=0),
        dict(n='TAMBORILEAR_PECHO', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('ra', 'rx', -1.2, 0.5, 8.0), P_('la', 'rx', -1.2, -0.5, 8.0), P_('body', 'rx', -0.25), P_('head', 'rx', -0.25)], vista=0),
        dict(n='MOVER_OREJAS', peso=16, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('re', 'rz', 0.0, 0.3, 4.0), P_('le', 'rz', 0.0, -0.3, 4.0, 1.5), P_('head', 'ry', 0.0, 0.15, 0.7)], vista=0),
        dict(n='MASTICAR', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.15, 0.08, 7.0), P_('head', 'ry', 0.0, 0.1, 3.0), P_('la', 'rx', -1.1)], vista=0),
        dict(n='BOSTEZAR', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.7, 0.1, 1.0), P_('body', 'rx', -0.1), P_('ra', 'rx', -0.4), P_('la', 'rx', -0.4)], vista=0),
        dict(n='BALANCEARSE', peso=16, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.1, 2.0), P_('head', 'rz', 0.0, 0.12, 2.0, 1.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
    ])
    a['lemur'] = dict(clase='Lemur', cuello=False, partes={}, acciones=[
        dict(n='LIMPIARSE_CARA', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('ra', 'rx', -2.0, 0.35, 6.0), P_('la', 'rx', -2.0, -0.35, 6.0), P_('head', 'rx', 0.2), P_('body', 'rx', -0.2)], vista=0),
        dict(n='SACUDIR_COLA', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'rz', 0.0, 0.35, 3.0), P_('head', 'rz', 0.0, 0.1, 3.0, 1.0)], vista=2),
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.15, 0.12, 4.0), P_('head', 'ry', 0.0, 0.35, 0.8)], vista=0),
        dict(n='MOVER_OREJAS', peso=14, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('re', 'rz', 0.0, 0.35, 4.0), P_('le', 'rz', 0.0, -0.35, 4.0, 1.5), P_('head', 'ry', 0.0, 0.2, 0.7)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('ra', 'rx', -1.6), P_('la', 'rx', -1.6), P_('head', 'rx', -0.35), P_('body', 'rx', 0.15), P_('tail', 'rx', 0.25)], vista=0),
        dict(n='ALERTA', peso=16, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.8, 0.7), P_('tail', 'rx', 0.4, 0.05, 2.0), P_('body', 'rx', -0.1)], vista=2),
    ])
    a['lobo_iberico'] = dict(clase='LoboIberico', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.3, 1.6), polvo=None, pose=[
            P_('head', 'rx', 0.8, 0.1, 1.6), P_('head', 'y', 3.0), P_('head', 'z', -1.0), P_('head', 'ry', 0.0, 0.6, 0.12),
            P_('body', 'rx', 0.08), P_('tail', 'rz', 0.0, 0.25, 0.4)], vista=0),
        dict(n='VIGILAR', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.15), P_('head', 'ry', 0.0, 0.9, 0.1), P_('re', 'ry', 0.0, 0.3, 0.3), P_('le', 'ry', 0.0, 0.3, 0.26, 1.7),
            P_('tail', 'rx', -0.2)], vista=0),
        dict(n='RASCARSE', peso=16, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.3, 0.5, 5.0), P_('head', 'rz', 0.3), P_('head', 'rx', 0.25), P_('body', 'rz', 0.06),
            P_('re', 'rz', 0.0, 0.2, 5.0)], vista=2),
        dict(n='TUMBARSE', peso=26, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_AMBIENT', 140, 0.15, 0.5), polvo=None, pose=
             tumbar(8, False) + [P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.15, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                 P_('tail', 'rx', 1.0), P_('re', 'rz', 0.0, 0.12, 0.2)], vista=0),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9), P_('head', 'rx', 0.45), P_('body', 'rx', 0.3), P_('tail', 'rx', 0.5),
            P_('jaw', 'rx', 0.0, 0.3, 0.5)], vista=0),
        dict(n='REVOLCARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_AMBIENT', 40, 0.15, 0.7), polvo=('COARSE_DIRT', 6), pose=
             tumbar(8, False) + rodar(1.1, 0.8, 0.25) + [P_('rf', 'rx', 0.0, 0.5, 0.5), P_('lh', 'rx', 0.0, 0.5, 0.45, 2), P_('tail', 'rz', 0.0, 0.4, 0.4)], vista=2),
    ])
    a['puma'] = dict(clase='Puma', cuello=False, partes={}, acciones=[
        dict(n='ESCUCHAR', peso=26, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.2), P_('head', 'ry', 0.0, 0.8, 0.12), P_('re', 'ry', 0.0, 0.7, 0.35), P_('le', 'ry', 0.0, 0.7, 0.29, 1.7),
            P_('rf', 'rx', -0.3), P_('tail', 'rz', 0.0, 0.3, 0.3)], vista=0),
        dict(n='OLFATEAR', peso=22, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.3, 1.6), polvo=None, pose=[
            P_('head', 'rx', 0.75, 0.1, 1.6), P_('head', 'y', 3.0), P_('head', 'z', -1.0), P_('head', 'ry', 0.0, 0.6, 0.12),
            P_('body', 'rx', 0.08), P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
        dict(n='AFILAR_GARRAS', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('GOAT_SCREAMING_AMBIENT', 50, 0.1, 1.5), polvo=('COARSE_DIRT', 4), pose=[
            P_('body', 'rx', -0.5), P_('body', 'y', -2.0), P_('head', 'rx', -0.3), P_('rf', 'rx', -2.3, 0.5, 2.4), P_('lf', 'rx', -2.3, 0.5, 2.4, 3.1),
            P_('rf', 'y', -3.0), P_('lf', 'y', -3.0), P_('tail', 'rz', 0.0, 0.3, 0.4)], vista=0),
        dict(n='ESTIRARSE', peso=18, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('body', 'rx', 0.3), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.6),
            P_('jaw', 'rx', 0.0, 0.25, 0.5)], vista=0),
        dict(n='BOSTEZAR', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('OCELOT_AMBIENT', 30, 0.2, 0.7), polvo=None, pose=[
            P_('head', 'rx', -0.45), P_('jaw', 'rx', 0.9), P_('re', 'rz', 0.3), P_('le', 'rz', -0.3)], vista=0),
        dict(n='TUMBARSE', peso=26, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('OCELOT_AMBIENT', 140, 0.15, 0.7), polvo=None, pose=
             tumbar(11, False) + [P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.25, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                  P_('re', 'rz', 0.0, 0.2, 0.2), P_('tail', 'rz', 0.0, 0.2, 0.2)], vista=0),
    ])
    a['caracal'] = dict(clase='Caracal', cuello=False, partes={}, acciones=[
        dict(n='ESCUCHAR', peso=28, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.15), P_('head', 'ry', 0.0, 0.9, 0.12), P_('re', 'ry', 0.0, 0.7, 0.4), P_('le', 'ry', 0.0, 0.7, 0.33, 1.7),
            P_('re', 'rz', -0.2), P_('le', 'rz', 0.2), P_('tail', 'rz', 0.0, 0.3, 0.3)], vista=0),
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.3, 1.8), polvo=None, pose=[
            P_('head', 'rx', 0.75, 0.1, 1.6), P_('head', 'y', 3.0), P_('head', 'z', -1.0), P_('head', 'ry', 0.0, 0.6, 0.12),
            P_('body', 'rx', 0.08), P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
        dict(n='LAMERSE_PATA', peso=18, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.6), P_('rf', 'y', -1.0), P_('head', 'rx', 0.7), P_('head', 'rz', 0.15), P_('jaw', 'rx', 0.15, 0.15, 4.0),
            P_('body', 'rx', -0.1), P_('re', 'rz', 0.0, 0.1, 0.3)], vista=0),
        dict(n='ESTIRARSE', peso=16, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('body', 'rx', 0.3), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.5),
            P_('jaw', 'rx', 0.0, 0.25, 0.5)], vista=0),
        dict(n='BOSTEZAR', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('OCELOT_AMBIENT', 30, 0.2, 1.1), polvo=None, pose=[
            P_('head', 'rx', -0.45), P_('jaw', 'rx', 0.9), P_('re', 'rz', 0.3), P_('le', 'rz', -0.3)], vista=0),
        dict(n='TUMBARSE', peso=26, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('OCELOT_AMBIENT', 140, 0.15, 1.0), polvo=None, pose=
             tumbar(9, False) + [P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.25, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                 P_('re', 'rz', 0.0, 0.2, 0.2)], vista=0),
    ])
    a['fenec'] = dict(clase='Fenec', cuello=False, partes={}, acciones=[
        dict(n='ESCUCHAR', peso=28, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.15), P_('head', 'ry', 0.0, 0.9, 0.12), P_('re', 'rz', -0.25, 0.15, 0.4), P_('le', 'rz', 0.25, -0.15, 0.33, 1.7),
            P_('tail', 'rz', 0.0, 0.2, 0.3)], vista=0),
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.25, 2.0), polvo=('SAND', 5), pose=[
            P_('head', 'rx', 0.7, 0.12, 1.8), P_('head', 'y', 1.5), P_('head', 'z', -0.5), P_('head', 'ry', 0.0, 0.6, 0.12),
            P_('body', 'rx', 0.08), P_('tail', 'rz', 0.0, 0.3, 0.5)], vista=0),
        dict(n='RASCARSE', peso=16, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.3, 0.5, 5.0), P_('head', 'rz', 0.3), P_('head', 'rx', 0.25), P_('body', 'rz', 0.06),
            P_('re', 'rz', 0.0, 0.2, 5.0)], vista=2),
        dict(n='SACUDIRSE', peso=14, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=('SAND', 8), pose=[
            P_('body', 'rz', 0.0, 0.18, 1.6), P_('head', 'rz', 0.0, 0.25, 1.6, 1.0), P_('tail', 'rz', 0.0, 0.5, 1.6), P_('re', 'rz', 0.0, 0.3, 1.6), P_('le', 'rz', 0.0, -0.3, 1.6)], vista=2),
        dict(n='ESTIRARSE', peso=16, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.0), P_('lf', 'rx', -1.0), P_('body', 'rx', 0.3), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.5),
            P_('jaw', 'rx', 0.0, 0.25, 0.5)], vista=0),
        dict(n='TUMBARSE', peso=24, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_AMBIENT', 140, 0.15, 1.4), polvo=None, pose=
             tumbar(6, False) + [P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.25, 0.03), P_('body', 'sy', 0.0, 0.04, 0.08),
                                 P_('re', 'rz', 0.0, 0.2, 0.2), P_('tail', 'rx', 0.8)], vista=0),
    ])
    a['pangolin'] = dict(clase='Pangolin', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.25, 1.4), polvo=None, pose=[
            P_('head', 'rx', 0.7, 0.1, 1.6), P_('head', 'y', 2.0), P_('head', 'z', -0.5), P_('head', 'ry', 0.0, 0.6, 0.12),
            P_('body', 'rx', 0.06), P_('tail', 'rz', 0.0, 0.2, 0.3)], vista=0),
        dict(n='CAVAR', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('GRAVEL_BREAK', 7, 0.5, 0.9), polvo=('DIRT', 5), pose=[
            P_('head', 'rx', 0.6), P_('head', 'y', 1.5), P_('body', 'rx', 0.12), P_('rf', 'rx', -0.2, 0.9, 0.9), P_('lf', 'rx', -0.2, 0.9, 0.9, 3.1),
            P_('tail', 'rz', 0.0, 0.15, 0.5)], vista=0),
        dict(n='ERGUIRSE', peso=16, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.4), P_('body', 'y', -1.0), P_('head', 'rx', -0.2), P_('head', 'ry', 0.0, 0.5, 0.1),
            P_('rf', 'rx', -0.9, 0.1, 1.0), P_('lf', 'rx', -0.9, 0.1, 1.0, 1.5), P_('tail', 'rx', 0.3)], vista=0),
        dict(n='SACUDIRSE', peso=14, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('TURTLE_SHAMBLE', 8, 0.35, 0.8), polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.1, 1.8), P_('head', 'rz', 0.0, 0.15, 1.8, 1.0), P_('tail', 'rz', 0.0, 0.3, 1.8, 2.0)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 5.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.05)], vista=2),
        dict(n='ALERTA', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.2), P_('head', 'ry', 0.0, 0.8, 0.1), P_('tail', 'rx', 0.15), P_('body', 'rx', -0.06)], vista=0),
    ])
    a['puercoespin'] = dict(clase='Puercoespin', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.25, 1.3), polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.1, 1.6), P_('head', 'y', 1.5), P_('head', 'ry', 0.0, 0.6, 0.12), P_('body', 'rx', 0.05)], vista=0),
        dict(n='ROER', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_EAT', 8, 0.35, 1.2), polvo=None, pose=[
            P_('body', 'rx', -0.3), P_('body', 'y', -1.0), P_('head', 'rx', 0.3, 0.12, 6.0), P_('rf', 'rx', -1.2), P_('lf', 'rx', -1.2),
            P_('puas', 'rx', 0.15)], vista=0),
        dict(n='SACUDIR_PUAS', peso=16, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('BAMBOO_HIT', 5, 0.35, 1.4), polvo=None, pose=[
            P_('puas', 'rx', 0.35, 0.12, 3.0), P_('puasD', 'rz', -0.35, -0.12, 3.0), P_('puasI', 'rz', 0.35, 0.12, 3.0), P_('body', 'rz', 0.0, 0.05, 2.0)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 5.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.05)], vista=2),
        dict(n='ALERTA', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.2), P_('head', 'ry', 0.0, 0.8, 0.1), P_('puas', 'rx', 0.3), P_('puasD', 'rz', -0.2), P_('puasI', 'rz', 0.2)], vista=0),
        dict(n='TUMBARSE', peso=24, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=
             tumbar(6, False) + [P_('head', 'rx', 0.3), P_('body', 'sy', 0.0, 0.04, 0.08), P_('puas', 'rx', 0.0, 0.05, 0.08)], vista=0),
    ])
    a['demonio_tasmania'] = dict(clase='DemonioTasmania', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.25, 1.5), polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.1, 1.6), P_('head', 'ry', 0.0, 0.6, 0.12), P_('body', 'rx', 0.05)], vista=0),
        dict(n='GRUNIR', peso=18, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_AGGRO', 16, 0.4, 0.6), polvo=None, pose=[
            P_('jaw', 'rx', 0.55, 0.12, 4.0), P_('head', 'rx', -0.2), P_('head', 'rz', 0.0, 0.12, 3.0), P_('re', 'rx', -0.3), P_('le', 'rx', -0.3)], vista=0),
        dict(n='ESCUCHAR', peso=20, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('re', 'rz', 0.0, 0.2, 0.2), P_('le', 'rz', 0.0, -0.2, 0.2), P_('head', 'ry', 0.0, 0.5, 0.08)], vista=0),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 5.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.05)], vista=2),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9), P_('body', 'rx', -0.15), P_('head', 'rx', -0.35), P_('tail', 'rx', 0.2)], vista=2),
        dict(n='TUMBARSE', peso=24, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=
             tumbar(5, False) + [P_('head', 'rx', 0.3), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
    ])
    a['wombat'] = dict(clase='Wombat', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.25, 1.1), polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.1, 1.6), P_('head', 'ry', 0.0, 0.5, 0.1), P_('body', 'rx', 0.04)], vista=0),
        dict(n='RASCAR_SUELO', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('ARMADILLO_STEP', 9, 0.3, 0.8), polvo=None, pose=[
            P_('head', 'rx', 0.5), P_('body', 'rx', 0.12), P_('rf', 'rx', -0.5, -0.8, 4.0), P_('lf', 'rx', -0.5, 0.8, 4.0)], vista=0),
        dict(n='ROER', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_EAT', 8, 0.35, 0.8), polvo=None, pose=[
            P_('head', 'rx', 0.45, 0.12, 6.0), P_('body', 'rx', 0.1), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6)], vista=0),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 5.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.06)], vista=2),
        dict(n='ESCUCHAR', peso=18, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('re', 'rz', 0.0, 0.2, 0.2), P_('le', 'rz', 0.0, -0.2, 0.2), P_('head', 'ry', 0.0, 0.5, 0.08), P_('head', 'rx', -0.15)], vista=0),
        dict(n='TUMBARSE', peso=26, dur=280, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=
             tumbar(6, False) + [P_('head', 'rx', 0.3), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
    ])
    a['equidna'] = dict(clase='Equidna', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.2, 1.7), polvo=None, pose=[
            P_('head', 'rx', 0.5, 0.12, 1.8), P_('head', 'ry', 0.0, 0.5, 0.1), P_('body', 'rx', 0.04)], vista=0),
        dict(n='BUSCAR_HORMIGAS', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('ARMADILLO_STEP', 10, 0.2, 1.4), polvo=None, pose=[
            P_('head', 'rx', 0.8, 0.1, 5.0), P_('body', 'rx', 0.1), P_('rf', 'rx', -0.4, 0.5, 3.0), P_('lf', 'rx', -0.4, -0.5, 3.0)], vista=0),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 5.0), P_('head', 'rz', 0.15), P_('body', 'rz', 0.05)], vista=2),
        dict(n='ALERTA', peso=16, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.3), P_('head', 'ry', 0.0, 0.6, 0.09), P_('body', 'rx', -0.08)], vista=0),
        dict(n='TUMBARSE', peso=24, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=
             tumbar(4, False) + [P_('head', 'rx', 0.3), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
    ])
    a['tejon_miel'] = dict(clase='TejonMiel', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.25, 1.4), polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.1, 1.6), P_('head', 'ry', 0.0, 0.6, 0.12), P_('body', 'rx', 0.05)], vista=0),
        dict(n='CAVAR', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('ARMADILLO_STEP', 9, 0.3, 0.9), polvo=None, pose=[
            P_('head', 'rx', 0.5), P_('body', 'rx', 0.15), P_('rf', 'rx', -0.6, -0.9, 4.5), P_('lf', 'rx', -0.6, 0.9, 4.5)], vista=0),
        dict(n='GRUNIR', peso=14, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_AGGRO', 16, 0.35, 0.7), polvo=None, pose=[
            P_('head', 'rx', 0.1, 0.1, 4.0), P_('head', 'y', 0.5), P_('body', 'rx', -0.05), P_('tail', 'rx', 0.3)], vista=0),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 5.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.06)], vista=2),
        dict(n='ALERTA', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.25), P_('head', 'ry', 0.0, 0.7, 0.09), P_('tail', 'rx', 0.25)], vista=0),
        dict(n='TUMBARSE', peso=24, dur=260, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=
             tumbar(6, False) + [P_('head', 'rx', 0.3), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
    ])
    a['marmota'] = dict(clase='Marmota', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=24, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.2, 1.6), polvo=None, pose=[
            P_('head', 'rx', 0.55, 0.1, 1.6), P_('head', 'ry', 0.0, 0.5, 0.11), P_('body', 'rx', 0.04)], vista=0),
        dict(n='ROER', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_EAT', 8, 0.3, 1.5), polvo=None, pose=[
            P_('head', 'rx', 0.4, 0.12, 6.0), P_('body', 'rx', -0.25), P_('body', 'y', -1.0), P_('rf', 'rx', -1.1), P_('lf', 'rx', -1.1)], vista=0),
        dict(n='LIMPIARSE_CARA', peso=16, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.3), P_('body', 'y', -1.0), P_('rf', 'rx', -1.5, 0.3, 6.0), P_('lf', 'rx', -1.5, -0.3, 6.0), P_('head', 'rx', 0.3)], vista=0),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 5.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.06)], vista=2),
        dict(n='SACUDIR_COLA', peso=12, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('tail', 'rz', 0.0, 0.5, 5.0), P_('tail', 'rx', 0.2)], vista=2),
        dict(n='TUMBARSE', peso=26, dur=300, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=
             tumbar(6, False) + [P_('head', 'rx', 0.3), P_('body', 'sy', 0.0, 0.04, 0.08)], vista=0),
    ])
    a['liebre_artica'] = dict(clase='LiebreArtica', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=26, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('SNIFFER_SNIFFING', 22, 0.2, 1.8), polvo=None, pose=[
            P_('head', 'rx', 0.5, 0.1, 1.8), P_('head', 'ry', 0.0, 0.5, 0.12), P_('re', 'rx', 0.0, 0.1, 0.3)], vista=0),
        dict(n='ESCUCHAR', peso=22, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('re', 'rz', 0.0, 0.18, 0.2), P_('le', 'rz', 0.0, -0.18, 0.2), P_('head', 'ry', 0.0, 0.5, 0.08), P_('head', 'rx', -0.15)], vista=0),
        dict(n='LIMPIARSE_CARA', peso=18, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.35), P_('rf', 'rx', -1.5, 0.3, 6.0), P_('lf', 'rx', -1.5, -0.3, 6.0), P_('head', 'rx', 0.3), P_('re', 'rx', 0.5), P_('le', 'rx', 0.5)], vista=0),
        dict(n='ROER', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('RABBIT_AMBIENT', 12, 0.2, 1.6), polvo=None, pose=[
            P_('head', 'rx', 0.45, 0.12, 6.0), P_('body', 'rx', 0.08), P_('re', 'rx', 0.3), P_('le', 'rx', 0.3)], vista=0),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('lh', 'rx', -1.2, 0.5, 6.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.05)], vista=2),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9), P_('body', 'rx', -0.2), P_('head', 'rx', -0.3), P_('re', 'rx', -0.2), P_('le', 'rx', -0.2)], vista=2),
    ])
    a['kiwi'] = dict(clase='Kiwi', cuello=False, partes={}, acciones=[
        dict(n='SONDEAR', peso=28, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.9, 0.18, 5.0), P_('body', 'rx', 0.12), P_('beak', 'rx', 0.15, 0.08, 5.0)], vista=0),
        dict(n='OLFATEAR', peso=24, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo()', sonido=('SNIFFER_SNIFFING', 22, 0.15, 1.9), polvo=None, pose=[
            P_('head', 'rx', 0.4, 0.08, 1.8), P_('head', 'ry', 0.0, 0.6, 0.12)], vista=0),
        dict(n='ACICALARSE', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 1.1), P_('head', 'rx', 0.7, 0.15, 3.0), P_('body', 'rz', 0.08)], vista=0),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.0, 0.45, 5.0), P_('body', 'rz', 0.12), P_('head', 'rz', 0.15)], vista=2),
        dict(n='ALERTA', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 0.7, 0.09), P_('body', 'rx', -0.1)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=12, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater() && !this.durmiendo()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.1, 6.0), P_('head', 'rz', 0.0, 0.1, 6.0, 1.0)], vista=2),
    ])
    a['casuario'] = dict(clase='Casuario', cuello=False, partes={}, acciones=[
        dict(n='BUSCAR_FRUTA', peso=26, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 1.0, 0.15, 4.0), P_('head', 'rx', 0.3), P_('body', 'rx', 0.08)], vista=0),
        dict(n='ALERTA', peso=22, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.35), P_('head', 'ry', 0.0, 0.9, 0.1), P_('body', 'rx', -0.06)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.08, 6.0), P_('rw', 'rz', 0.3, 0.2, 6.0), P_('lw', 'rz', -0.3, -0.2, 6.0), P_('tail', 'rx', 0.0, 0.2, 5.0)], vista=0),
        dict(n='RASCARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.0, 0.45, 4.0), P_('body', 'rz', 0.1), P_('head', 'rz', 0.15)], vista=2),
        dict(n='ALISARSE', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.45), P_('neck', 'ry', 1.0), P_('head', 'rx', 0.5, 0.15, 3.0), P_('body', 'rz', 0.06)], vista=0),
        dict(n='MIRAR_AL_LADO', peso=18, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 1.0, 0.7), P_('neck', 'rz', 0.0, 0.1, 0.7), P_('neck', 'rx', -0.1)], vista=2),
    ])
    a['pelicano'] = dict(clase='Pelicano', cuello=False, partes={}, acciones=[
        dict(n='ALISARSE', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.45), P_('neck', 'ry', 0.9), P_('head', 'rx', 0.5, 0.15, 3.0), P_('rw', 'rz', 0.15, 0.08, 3.0)], vista=0),
        dict(n='ESTIRAR_ALAS', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.2, 0.08, 1.0), P_('lw', 'rz', -1.2, -0.08, 1.0), P_('neck', 'rx', -0.4), P_('body', 'rx', -0.1)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.08, 6.0), P_('rw', 'rz', 0.2, 0.15, 6.0), P_('lw', 'rz', -0.2, -0.15, 6.0), P_('tail', 'rx', 0.0, 0.2, 5.0)], vista=0),
        dict(n='DESCANSAR_PICO', peso=20, dur=180, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.9), P_('head', 'rx', 0.7), P_('body', 'y', 0.5)], vista=0),
        dict(n='MIRAR_AL_LADO', peso=20, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.9, 0.7), P_('neck', 'rz', 0.0, 0.12, 0.7)], vista=2),
        dict(n='RASCARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.0, 0.45, 4.0), P_('body', 'rz', 0.1), P_('head', 'rz', 0.2)], vista=2),
    ])
    a['ciguena'] = dict(clase='Ciguena', cuello=False, partes={}, acciones=[
        dict(n='ALISARSE', peso=22, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.45), P_('neck', 'ry', 0.9), P_('head', 'rx', 0.5, 0.15, 3.0), P_('rw', 'rz', 0.15, 0.08, 3.0)], vista=0),
        dict(n='ESTIRAR_ALAS', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.2, 0.08, 1.0), P_('lw', 'rz', -1.2, -0.08, 1.0), P_('neck', 'rx', -0.4), P_('body', 'rx', -0.1)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.08, 6.0), P_('rw', 'rz', 0.2, 0.15, 6.0), P_('lw', 'rz', -0.2, -0.15, 6.0), P_('tail', 'rx', 0.0, 0.2, 5.0)], vista=0),
        dict(n='UNA_PATA', peso=22, dur=220, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', 1.3), P_('neck', 'rx', 0.25), P_('head', 'ry', 0.0, 0.2, 0.5)], vista=2),
        dict(n='MIRAR_AL_LADO', peso=20, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.9, 0.7), P_('neck', 'rz', 0.0, 0.12, 0.7)], vista=2),
        dict(n='RASCARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', 0.8, 0.35, 4.0), P_('head', 'rz', 0.2), P_('neck', 'rx', 0.3)], vista=2),
    ])
    a['condor'] = dict(clase='Condor', cuello=False, partes={}, acciones=[
        dict(n='ESTIRAR_ALAS', peso=22, dur=180, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.35, 0.05, 1.0), P_('lw', 'rz', -1.35, -0.05, 1.0), P_('neck', 'rx', -0.3), P_('body', 'rx', -0.1)], vista=0),
        dict(n='ALISARSE', peso=20, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.45), P_('neck', 'ry', 0.9), P_('head', 'rx', 0.5, 0.15, 3.0), P_('rw', 'rz', 0.15, 0.08, 3.0)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.08, 6.0), P_('rw', 'rz', 0.2, 0.15, 6.0), P_('lw', 'rz', -0.2, -0.15, 6.0), P_('tail', 'rx', 0.0, 0.2, 5.0)], vista=0),
        dict(n='MIRAR_AL_LADO', peso=20, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.9, 0.7), P_('neck', 'rz', 0.0, 0.12, 0.7)], vista=2),
        dict(n='OLISQUEAR_SUELO', peso=14, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.7), P_('head', 'rx', 0.4, 0.12, 2.5), P_('body', 'rx', 0.08)], vista=2),
        dict(n='RASCARSE', peso=10, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.0, 0.45, 4.0), P_('body', 'rz', 0.1), P_('head', 'rz', 0.2)], vista=2),
    ])
    a['frailecillo'] = dict(clase='Frailecillo', cuello=False, partes={}, acciones=[
        dict(n='ALETEAR_DE_PIE', peso=18, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 0.6, 0.7, 9.0), P_('lw', 'rz', -0.6, -0.7, 9.0), P_('body', 'rx', -0.15)], vista=0),
        dict(n='SACUDIR_CABEZA', peso=16, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.5, 8.0), P_('head', 'rz', 0.0, 0.12, 8.0)], vista=0),
        dict(n='ALISARSE', peso=20, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.7), P_('head', 'ry', 0.8), P_('rw', 'rz', 0.2, 0.08, 3.0)], vista=0),
        dict(n='MIRAR_AL_LADO', peso=20, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.9, 0.7), P_('head', 'rz', 0.0, 0.15, 0.7)], vista=2),
        dict(n='RASCARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.2, 0.45, 5.0), P_('head', 'rz', 0.25), P_('body', 'rz', 0.1)], vista=2),
        dict(n='ERGUIRSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.25), P_('head', 'rx', -0.35), P_('rw', 'rz', 0.3), P_('lw', 'rz', -0.3)], vista=2),
    ])
    a['colibri'] = dict(clase='Colibri', cuello=False, partes={}, acciones=[
        dict(n='MIRAR_RAPIDO', peso=22, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.8, 3.5), P_('head', 'rx', 0.0, 0.1, 2.0)], vista=0),
        dict(n='ALISARSE', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.6), P_('head', 'ry', 0.9), P_('rw', 'rz', 0.15, 0.08, 4.0)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=14, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.12, 9.0), P_('rw', 'rz', 0.2, 0.15, 9.0), P_('lw', 'rz', -0.2, -0.15, 9.0)], vista=0),
        dict(n='ESTIRAR_ALA', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.1, 0.05, 1.0), P_('head', 'rz', 0.2), P_('body', 'rz', -0.1)], vista=0),
        dict(n='LIMPIAR_PICO', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.5, 5.0), P_('head', 'rz', 0.3)], vista=2),
        dict(n='RASCARSE', peso=10, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.2, 0.5, 6.0), P_('head', 'rz', 0.25)], vista=2),
    ])
    a['martin_pescador'] = dict(clase='MartinPescador', cuello=False, partes={}, acciones=[
        dict(n='CABECEAR', peso=22, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.2, 0.35, 3.0), P_('tail', 'rx', 0.0, 0.2, 3.0)], vista=0),
        dict(n='MIRAR_AL_AGUA', peso=20, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', 0.25), P_('head', 'rx', 0.7), P_('head', 'ry', 0.0, 0.1, 1.0)], vista=2),
        dict(n='ALISARSE', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.5), P_('head', 'ry', 0.9), P_('rw', 'rz', 0.15, 0.08, 4.0)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=14, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.12, 9.0), P_('rw', 'rz', 0.2, 0.15, 9.0), P_('lw', 'rz', -0.2, -0.15, 9.0), P_('tail', 'rx', 0.0, 0.25, 7.0)], vista=0),
        dict(n='ESTIRAR_ALA', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 1.1, 0.05, 1.0), P_('head', 'rz', 0.2), P_('body', 'rz', -0.1)], vista=0),
        dict(n='RASCARSE', peso=10, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rl', 'rx', -1.2, 0.5, 6.0), P_('head', 'rz', 0.25)], vista=2),
    ])
    a['cisne'] = dict(clase='Cisne', cuello=False, partes={}, acciones=[
        dict(n='ZAMBULLIR_CABEZA', peso=22, dur=140, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 1.1), P_('head', 'rx', 0.7), P_('body', 'rx', 0.15), P_('tail', 'rx', -0.2)], vista=2),
        dict(n='ALISARSE', peso=22, dur=120, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', 0.5), P_('neck', 'ry', 1.0), P_('head', 'rx', 0.6, 0.15, 3.0), P_('rw', 'rz', 0.15, 0.08, 3.0)], vista=0),
        dict(n='SACUDIR_PLUMAS', peso=14, dur=70, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.08, 6.0), P_('rw', 'rz', 0.2, 0.15, 6.0), P_('lw', 'rz', -0.2, -0.15, 6.0), P_('tail', 'rx', 0.0, 0.2, 5.0)], vista=0),
        dict(n='ALETEAR_DE_PIE', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rw', 'rz', 0.7, 0.8, 7.0), P_('lw', 'rz', -0.7, -0.8, 7.0), P_('neck', 'rx', -0.3), P_('body', 'rx', -0.15)], vista=0),
        dict(n='ARQUEAR_CUELLO', peso=18, dur=140, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('neck', 'rx', -0.35), P_('head', 'rx', 0.4), P_('rw', 'rz', 0.35), P_('lw', 'rz', -0.35)], vista=2),
        dict(n='MIRAR_AL_LADO', peso=18, dur=120, cond='this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.9, 0.7), P_('neck', 'rz', 0.0, 0.12, 0.7)], vista=2),
    ])
    a['orca'] = dict(clase='Orca', cuello=False, partes={}, acciones=[
        dict(n='PLANEAR', peso=22, dur=160, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('rfin', 'rz', 0.3), P_('lfin', 'rz', -0.3), P_('body', 'rx', -0.06), P_('head', 'rx', -0.05)], vista=0),
        dict(n='BARRIDO', peso=20, dur=120, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.45, 1.2), P_('tail', 'ry', 0.0, 0.2, 1.2, 1.0), P_('body', 'ry', 0.0, 0.07, 1.2, 0.5)], vista=3),
        dict(n='ECOLOCALIZAR', peso=18, dur=100, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.15, 0.08, 8.0), P_('head', 'rx', 0.0, 0.05, 8.0), P_('head', 'ry', 0.0, 0.3, 1.0)], vista=1),
        dict(n='GOLPEAR_AGUA', peso=14, dur=90, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('rfin', 'rz', 0.9, 0.5, 3.0), P_('body', 'rz', 0.15), P_('head', 'ry', 0.2)], vista=0),
        dict(n='BALANCEO', peso=16, dur=140, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.5, 1.0), P_('rfin', 'rz', 0.2, 0.2, 1.0), P_('lfin', 'rz', -0.2, -0.2, 1.0)], vista=3),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.15), P_('tail', 'rx', -0.5), P_('head', 'rx', -0.2), P_('jaw', 'rx', 0.25)], vista=1),
    ])
    a['ballena'] = dict(clase='Ballena', cuello=False, partes={}, acciones=[
        dict(n='PLANEAR', peso=22, dur=170, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('rfin', 'rz', 0.35), P_('lfin', 'rz', -0.35), P_('body', 'rx', -0.05), P_('head', 'rx', -0.05)], vista=0),
        dict(n='ALETA_AL_AGUA', peso=14, dur=120, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('rfin', 'rz', 1.0, 0.45, 2.5), P_('body', 'rz', 0.2), P_('head', 'ry', 0.15)], vista=0),
        dict(n='GIRAR_LENTO', peso=16, dur=160, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.55, 0.8), P_('rfin', 'rz', 0.25, 0.2, 0.8), P_('lfin', 'rz', -0.25, -0.2, 0.8)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=130, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.12), P_('tail', 'rx', -0.35), P_('head', 'rx', -0.15), P_('rfin', 'rz', 0.5), P_('lfin', 'rz', -0.5)], vista=1),
        dict(n='CABECEO', peso=18, dur=110, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.0, 0.25, 1.0), P_('body', 'rx', 0.0, 0.07, 1.0, 0.5), P_('tail', 'rx', 0.0, 0.2, 1.0, 1.0)], vista=1),
        dict(n='ABRIR_BOCA', peso=14, dur=100, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('jaw', 'rx', 0.5, 0.06, 1.0), P_('head', 'rx', -0.12)], vista=1),
    ])
    a['narval'] = dict(clase='Narval', cuello=False, partes={}, acciones=[
        dict(n='PLANEAR', peso=22, dur=150, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('rfin', 'rz', 0.3), P_('lfin', 'rz', -0.3), P_('body', 'rx', -0.05), P_('head', 'rx', -0.05)], vista=0),
        dict(n='ESGRIMA', peso=18, dur=110, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.5, 2.5), P_('head', 'rx', -0.3), P_('body', 'rx', -0.15)], vista=3),
        dict(n='ECOLOCALIZAR', peso=16, dur=100, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.0, 0.06, 8.0), P_('head', 'ry', 0.0, 0.3, 1.0)], vista=1),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.15), P_('tail', 'rx', -0.45), P_('head', 'rx', -0.25)], vista=1),
        dict(n='BALANCEO', peso=16, dur=140, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.5, 1.0), P_('rfin', 'rz', 0.2, 0.2, 1.0), P_('lfin', 'rz', -0.2, -0.2, 1.0)], vista=3),
        dict(n='CABECEO', peso=16, dur=100, cond='this.isInWater() && this.getTarget() == null', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.0, 0.3, 1.0), P_('body', 'rx', 0.0, 0.08, 1.0, 0.5)], vista=1),
    ])
    a['medusa'] = dict(clase='Medusa', cuello=False, partes={}, acciones=[
        dict(n='PULSAR_FUERTE', peso=22, dur=90, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'sy', 0.0, 0.2, 0.5), P_('t0', 'rx', 0.0, 0.2, 0.5, 1.0), P_('t1', 'rz', 0.0, 0.2, 0.5, 1.0)], vista=0),
        dict(n='ONDULAR_TENTACULOS', peso=20, dur=130, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('t0', 'rx', 0.0, 0.3, 0.35), P_('t1', 'rz', 0.0, 0.3, 0.35, 1.0), P_('t2', 'rz', 0.0, 0.3, 0.35, 2.0), P_('t3', 'rx', 0.0, 0.3, 0.35, 3.0)], vista=1),
        dict(n='ABRIR_BRAZOS', peso=16, dur=110, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('a0', 'rx', 0.45, 0.1, 0.3), P_('a1', 'rz', 0.45, 0.1, 0.3, 1.0), P_('a2', 'rx', -0.45, 0.1, 0.3, 2.0), P_('a3', 'rz', -0.45, 0.1, 0.3, 3.0)], vista=1),
        dict(n='GIRAR', peso=16, dur=130, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'ry', 0.0, 0.9, 0.35), P_('t0', 'rx', 0.2), P_('t1', 'rz', 0.2)], vista=3),
        dict(n='ENCOGERSE', peso=12, dur=100, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'sy', -0.18), P_('a0', 'rx', 0.3), P_('a1', 'rz', 0.3), P_('t2', 'rx', 0.25), P_('t3', 'rz', 0.25)], vista=0),
        dict(n='INCLINARSE', peso=14, dur=120, cond='this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rz', 0.0, 0.3, 0.3), P_('body', 'rx', 0.0, 0.15, 0.3, 1.0), P_('t0', 'rz', 0.0, 0.2, 0.3, 0.5)], vista=3),
    ])
    a['cangrejo'] = dict(clase='Cangrejo', cuello=False, partes={}, acciones=[
        dict(n='ALZAR_PINZAS', peso=20, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('pincR', 'rx', -0.8), P_('pincL', 'rx', -0.8), P_('tipR', 'rx', 0.3, 0.3, 1.2), P_('tipL', 'rx', 0.3, 0.3, 1.2, 1.0)], vista=2),
        dict(n='MIRAR_OJOS', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('ojos', 'rx', 0.0, 0.25, 0.35), P_('ojos', 'rz', 0.0, 0.2, 0.2, 1.0)], vista=2),
        dict(n='LIMPIAR_PINZA', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('pincR', 'ry', 0.5), P_('pincR', 'rx', -0.4, 0.25, 1.0), P_('tipR', 'rx', 0.0, 0.3, 1.0)], vista=2),
        dict(n='PATALEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('pr0', 'rz', -0.1, -0.3, 1.2), P_('pr1', 'rz', -0.1, -0.3, 1.2, 1.5), P_('pr2', 'rz', -0.1, -0.3, 1.2, 3.0), P_('pr3', 'rz', -0.1, -0.3, 1.2, 4.5),
            P_('pl0', 'rz', 0.1, 0.3, 1.2, 0.8), P_('pl1', 'rz', 0.1, 0.3, 1.2, 2.3), P_('pl2', 'rz', 0.1, 0.3, 1.2, 3.8), P_('pl3', 'rz', 0.1, 0.3, 1.2, 5.3), P_('body', 'rz', 0.0, 0.04, 1.2)], vista=3),
        dict(n='ENCOGERSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'y', 1.0), P_('pincR', 'rx', 0.3), P_('pincL', 'rx', 0.3), P_('ojos', 'rx', 0.5), P_('pr0', 'rz', -0.3), P_('pl0', 'rz', 0.3), P_('pr3', 'rz', -0.3), P_('pl3', 'rz', 0.3)], vista=2),
        dict(n='SALUDAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('pincL', 'rx', -0.7), P_('pincL', 'rz', 0.0, 0.4, 1.4), P_('tipL', 'rx', 0.2, 0.2, 1.4)], vista=2),
    ])
    a['topo_nariz_estrellada'] = dict(clase='TopoNarizEstrellada', cuello=False, partes={}, acciones=[
        dict(n='CAVAR', peso=22, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=('DIRT', 6), pose=[
            P_('rf', 'rx', 0.0, 0.9, 1.8), P_('lf', 'rx', 0.0, 0.9, 1.8, 3.1), P_('body', 'rx', 0.15), P_('head', 'rx', 0.4)], vista=2),
        dict(n='OLER', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('star', 'rz', 0.0, 0.5, 2.0), P_('head', 'rx', -0.25), P_('head', 'ry', 0.0, 0.3, 0.4)], vista=2),
        dict(n='TOCAR_SUELO', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'rx', 0.6, 0.1, 1.5), P_('star', 'rx', 0.0, 0.35, 3.0), P_('body', 'rx', 0.1)], vista=2),
        dict(n='LIMPIAR_MANOS', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('rf', 'rx', -1.3, 0.2, 1.4), P_('lf', 'rx', -1.3, 0.2, 1.4, 2.0), P_('head', 'rx', 0.3), P_('body', 'rx', -0.2)], vista=2),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('body', 'rx', -0.2), P_('rf', 'rx', -0.7), P_('lf', 'rx', -0.7), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='ESCUCHAR', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[
            P_('head', 'ry', 0.0, 0.5, 0.35), P_('head', 'rx', -0.2), P_('star', 'rz', 0.0, 0.2, 1.0)], vista=1),
    ])
    a['rata_topo_desnuda'] = dict(clase='RataTopoDesnuda', cuello=False, partes={}, acciones=[
        dict(n='ROER', peso=22, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.12, 2.6), P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9)], vista=2),
        dict(n='CAVAR', peso=18, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=('DIRT', 6), pose=[P_('rf', 'rx', 0.0, 0.9, 1.8), P_('lf', 'rx', 0.0, 0.9, 1.8, 3.1), P_('body', 'rx', 0.15), P_('head', 'rx', 0.35)], vista=2),
        dict(n='LIMPIAR_CARA', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.4, 0.2, 1.6), P_('lf', 'rx', -1.4, 0.2, 1.6, 2.0), P_('head', 'rx', 0.3), P_('body', 'rx', -0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.2), P_('rf', 'rx', -0.7), P_('lf', 'rx', -0.7), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='HUSMEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'ry', 0.0, 0.45, 0.4), P_('head', 'rx', -0.2, 0.1, 2.0)], vista=1),
        dict(n='AMONTONARSE', peso=14, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3), P_('rh', 'rx', -0.3), P_('lh', 'rx', -0.3), P_('tail', 'rz', 0.0, 0.2, 0.8)], vista=2),
    ])
    a['geco_leopardo'] = dict(clase='GecoLeopardo', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=22, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=18, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.5), P_('body', 'rx', -0.15), P_('head', 'ry', 0.0, 0.4, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['geco_tokay'] = dict(clase='GecoTokay', cuello=False, partes={}, acciones=[
        dict(n='TOKEAR', peso=20, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.5, 0.1, 6.0), P_('body', 'rx', -0.2), P_('rf', 'rx', -0.2), P_('lf', 'rx', -0.2)], vista=2),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4), P_('body', 'rx', -0.1), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='AGAZAPARSE', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.2), P_('head', 'rx', 0.15), P_('tail', 'ry', 0.3, 0.2, 1.0)], vista=2),
    ])
    a['geco_cueva'] = dict(clase='GecoCueva', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['chuckwalla'] = dict(clase='Chuckwalla', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='HINCHARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', -0.5), P_('head', 'rx', 0.25), P_('rf', 'rz', 0.0, 0.1, 2.0), P_('lf', 'rz', 0.0, 0.1, 2.0)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='ASOLEARSE', peso=16, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.9), P_('head', 'rx', -0.25), P_('tail', 'ry', 0.25)], vista=2),
    ])
    a['monstruo_gila'] = dict(clase='MonstruoGila', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='OLFATEAR', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.3, 0.15, 2.5), P_('head', 'ry', 0.0, 0.3, 0.9)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['varano_roca'] = dict(clase='VaranoRoca', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='OLFATEAR', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.2, 0.2, 2.5), P_('head', 'ry', 0.0, 0.4, 0.9), P_('rf', 'rx', -0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['oso_negro'] = dict(clase='OsoNegro', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.08, 6.0), P_('head', 'rz', 0.15)], vista=3),
        dict(n='SACUDIRSE', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.18, 9.0), P_('head', 'rz', 0.0, 0.25, 9.0), P_('tail', 'ry', 0.0, 0.5, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3), P_('tail', 'ry', 0.3, 0.15, 0.8)], vista=2),
    ])
    a['leopardo'] = dict(clase='Leopardo', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.08, 6.0), P_('head', 'rz', 0.15)], vista=3),
        dict(n='SACUDIRSE', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.18, 9.0), P_('head', 'rz', 0.0, 0.25, 9.0), P_('tail', 'ry', 0.0, 0.5, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3), P_('tail', 'ry', 0.3, 0.15, 0.8)], vista=2),
    ])
    a['cerdo_hormiguero'] = dict(clase='CerdoHormiguero', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='CAVAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=('DIRT', 8), pose=[P_('rf', 'rx', -0.6, 0.7, 6.0), P_('lf', 'rx', -0.6, 0.7, 6.0, 1.5), P_('head', 'rx', 0.4)], vista=3),
        dict(n='SACUDIRSE', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.18, 9.0), P_('head', 'rz', 0.0, 0.25, 9.0), P_('tail', 'ry', 0.0, 0.5, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3), P_('tail', 'ry', 0.3, 0.15, 0.8)], vista=2),
    ])
    a['rata_monte'] = dict(clase='RataMonte', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.08, 6.0), P_('head', 'rz', 0.15)], vista=3),
        dict(n='SACUDIRSE', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.18, 9.0), P_('head', 'rz', 0.0, 0.25, 9.0), P_('tail', 'ry', 0.0, 0.5, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3), P_('tail', 'ry', 0.3, 0.15, 0.8)], vista=2),
    ])
    a['musarana_cueva'] = dict(clase='MusaranaCueva', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.08, 6.0), P_('head', 'rz', 0.15)], vista=3),
        dict(n='SACUDIRSE', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.18, 9.0), P_('head', 'rz', 0.0, 0.25, 9.0), P_('tail', 'ry', 0.0, 0.5, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3), P_('tail', 'ry', 0.3, 0.15, 0.8)], vista=2),
    ])
    a['culebra_cuevas'] = dict(clase='CulebraCuevas', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['olm'] = dict(clase='Olm', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['salamandra_cueva'] = dict(clase='SalamandraCueva', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['salamandra_china'] = dict(clase='SalamandraChina', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['cecilia'] = dict(clase='Cecilia', cuello=False, partes={}, acciones=[
        dict(n='AGITAR_COLA', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('tail', 'ry', 0.0, 0.6, 3.0), P_('tailMid', 'ry', 0.0, 0.5, 3.0, 1.0)], vista=3),
        dict(n='CABECEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.1, 0.25, 1.6), P_('rf', 'rx', -0.3, 0.15, 1.6), P_('lf', 'rx', -0.3, 0.15, 1.6)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45), P_('body', 'rx', -0.12), P_('head', 'ry', 0.0, 0.45, 0.35)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.2, 1.8), P_('head', 'rx', 0.2), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('rf', 'rx', -0.6), P_('lf', 'rx', -0.6), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2), P_('tail', 'ry', 0.3)], vista=2),
    ])
    a['murcielago_herradura'] = dict(clase='MurcielagoHerradura', cuello=False, partes={}, acciones=[
        dict(n='ORIENTAR_OREJAS', peso=20, dur=90, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('re', 'rz', 0.0, 0.35, 5.0), P_('le', 'rz', 0.0, -0.35, 5.0, 1.5), P_('head', 'ry', 0.0, 0.3, 1.0)], vista=2),
        dict(n='HUSMEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.15, 6.0), P_('head', 'ry', 0.0, 0.25, 1.2)], vista=2),
        dict(n='ENVOLVERSE', peso=14, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', -0.35), P_('lw', 'rz', 0.35), P_('head', 'rx', 0.45), P_('body', 'y', 0.5)], vista=0),
        dict(n='ESTIRAR_ALA', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', 1.2, 0.05, 1.0), P_('rw', 'sy', 0.65), P_('head', 'rz', 0.2), P_('body', 'rz', -0.1)], vista=0),
        dict(n='ASEARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rl', 'rx', -1.2, 0.5, 7.0), P_('head', 'rz', 0.3)], vista=2),
        dict(n='CHILLAR', peso=12, dur=70, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4, 0.1, 8.0), P_('re', 'rz', 0.2, 0.15, 8.0), P_('le', 'rz', -0.2, -0.15, 8.0)], vista=2),
    ])
    a['murcielago_vampiro'] = dict(clase='MurcielagoVampiro', cuello=False, partes={}, acciones=[
        dict(n='ORIENTAR_OREJAS', peso=20, dur=90, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('re', 'rz', 0.0, 0.35, 5.0), P_('le', 'rz', 0.0, -0.35, 5.0, 1.5), P_('head', 'ry', 0.0, 0.3, 1.0)], vista=2),
        dict(n='HUSMEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.15, 6.0), P_('head', 'ry', 0.0, 0.25, 1.2)], vista=2),
        dict(n='ENVOLVERSE', peso=14, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', -0.35), P_('lw', 'rz', 0.35), P_('head', 'rx', 0.45), P_('body', 'y', 0.5)], vista=0),
        dict(n='ESTIRAR_ALA', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', 1.2, 0.05, 1.0), P_('rw', 'sy', 0.65), P_('head', 'rz', 0.2), P_('body', 'rz', -0.1)], vista=0),
        dict(n='ASEARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rl', 'rx', -1.2, 0.5, 7.0), P_('head', 'rz', 0.3)], vista=2),
        dict(n='CHILLAR', peso=12, dur=70, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4, 0.1, 8.0), P_('re', 'rz', 0.2, 0.15, 8.0), P_('le', 'rz', -0.2, -0.15, 8.0)], vista=2),
    ])
    a['murcielago_pescador'] = dict(clase='MurcielagoPescador', cuello=False, partes={}, acciones=[
        dict(n='ORIENTAR_OREJAS', peso=20, dur=90, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('re', 'rz', 0.0, 0.35, 5.0), P_('le', 'rz', 0.0, -0.35, 5.0, 1.5), P_('head', 'ry', 0.0, 0.3, 1.0)], vista=2),
        dict(n='HUSMEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.15, 6.0), P_('head', 'ry', 0.0, 0.25, 1.2)], vista=2),
        dict(n='ENVOLVERSE', peso=14, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', -0.35), P_('lw', 'rz', 0.35), P_('head', 'rx', 0.45), P_('body', 'y', 0.5)], vista=0),
        dict(n='ESTIRAR_ALA', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', 1.2, 0.05, 1.0), P_('rw', 'sy', 0.65), P_('head', 'rz', 0.2), P_('body', 'rz', -0.1)], vista=0),
        dict(n='ASEARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rl', 'rx', -1.2, 0.5, 7.0), P_('head', 'rz', 0.3)], vista=2),
        dict(n='CHILLAR', peso=12, dur=70, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4, 0.1, 8.0), P_('re', 'rz', 0.2, 0.15, 8.0), P_('le', 'rz', -0.2, -0.15, 8.0)], vista=2),
    ])
    a['murcielago_orejudo'] = dict(clase='MurcielagoOrejudo', cuello=False, partes={}, acciones=[
        dict(n='ORIENTAR_OREJAS', peso=20, dur=90, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('re', 'rz', 0.0, 0.35, 5.0), P_('le', 'rz', 0.0, -0.35, 5.0, 1.5), P_('head', 'ry', 0.0, 0.3, 1.0)], vista=2),
        dict(n='HUSMEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.25, 0.15, 6.0), P_('head', 'ry', 0.0, 0.25, 1.2)], vista=2),
        dict(n='ENVOLVERSE', peso=14, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', -0.35), P_('lw', 'rz', 0.35), P_('head', 'rx', 0.45), P_('body', 'y', 0.5)], vista=0),
        dict(n='ESTIRAR_ALA', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', 1.2, 0.05, 1.0), P_('rw', 'sy', 0.65), P_('head', 'rz', 0.2), P_('body', 'rz', -0.1)], vista=0),
        dict(n='ASEARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rl', 'rx', -1.2, 0.5, 7.0), P_('head', 'rz', 0.3)], vista=2),
        dict(n='CHILLAR', peso=12, dur=70, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4, 0.1, 8.0), P_('re', 'rz', 0.2, 0.15, 8.0), P_('le', 'rz', -0.2, -0.15, 8.0)], vista=2),
    ])
    a['guacharo'] = dict(clase='Guacharo', cuello=False, partes={}, acciones=[
        dict(n='CHILLAR', peso=18, dur=80, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.5, 0.1, 8.0), P_('beak', 'rx', 0.5, 0.25, 8.0), P_('body', 'rx', -0.1)], vista=2),
        dict(n='ECOLOCALIZAR', peso=20, dur=110, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'ry', 0.0, 0.7, 2.0), P_('head', 'rx', -0.15, 0.08, 9.0), P_('body', 'ry', 0.0, 0.15, 2.0)], vista=2),
        dict(n='ESTIRAR_ALAS', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', 1.2, 0.08, 1.0), P_('lw', 'rz', -1.2, -0.08, 1.0), P_('head', 'rx', -0.2), P_('tail', 'rx', -0.4)], vista=0),
        dict(n='ASEARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.9, 0.1, 1.2), P_('head', 'ry', 0.0, 0.6, 0.35), P_('rw', 'rz', 0.35, 0.08, 0.6)], vista=2),
        dict(n='SACUDIRSE', peso=10, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.12, 12.0), P_('rw', 'rz', 0.3, 0.1, 12.0), P_('lw', 'rz', -0.3, -0.1, 12.0), P_('head', 'rz', 0.0, 0.1, 12.0)], vista=2),
        dict(n='ENCOGERSE', peso=12, dur=160, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', -0.3), P_('lw', 'rz', 0.3), P_('head', 'rx', 0.4), P_('body', 'y', 0.8)], vista=0),
    ])
    a['salangana'] = dict(clase='Salangana', cuello=False, partes={}, acciones=[
        dict(n='CHASQUEAR', peso=20, dur=90, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'ry', 0.0, 0.6, 2.0), P_('head', 'rx', -0.15, 0.08, 10.0)], vista=2),
        dict(n='TRINAR', peso=16, dur=70, cond='this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.45, 0.1, 9.0), P_('beak', 'rx', 0.5, 0.3, 9.0)], vista=2),
        dict(n='ESTIRAR_ALAS', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', 1.2, 0.08, 1.0), P_('lw', 'rz', -1.2, -0.08, 1.0), P_('tail', 'rx', -0.4)], vista=0),
        dict(n='ASEARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.9, 0.1, 1.3), P_('head', 'ry', 0.0, 0.6, 0.35)], vista=2),
        dict(n='SACUDIRSE', peso=10, dur=60, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.14, 13.0), P_('rw', 'rz', 0.3, 0.1, 13.0), P_('lw', 'rz', -0.3, -0.1, 13.0)], vista=2),
        dict(n='ENCOGERSE', peso=12, dur=160, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rw', 'rz', -0.3), P_('lw', 'rz', 0.3), P_('head', 'rx', 0.4), P_('body', 'y', 0.6)], vista=0),
    ])
    a['rana_cueva'] = dict(clase='RanaCueva', cuello=False, partes={}, acciones=[
        dict(n='CROAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.3, 0.18, 2.2), P_('body', 'rx', 0.08, 0.05, 2.2)], vista=2),
        dict(n='OTEAR', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4), P_('head', 'ry', 0.0, 0.5, 0.4)], vista=2),
        dict(n='LIMPIARSE_OJO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.3, 0.25, 2.0), P_('head', 'rz', 0.2)], vista=2),
        dict(n='ESTIRAR_PATAS', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rh', 'rx', 1.0), P_('lh', 'rx', 1.0), P_('body', 'rx', -0.1)], vista=1),
        dict(n='HINCHARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.0, 0.5, 1.4), P_('head', 'rx', 0.1, 0.08, 1.4)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3)], vista=2),
    ])
    a['sapo_partero'] = dict(clase='SapoPartero', cuello=False, partes={}, acciones=[
        dict(n='PITAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.25, 0.15, 2.6), P_('body', 'y', 0.0, 0.25, 2.6)], vista=2),
        dict(n='HINCHARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.0, 0.5, 1.4), P_('head', 'rx', 0.1, 0.08, 1.4)], vista=2),
        dict(n='OTEAR', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4), P_('head', 'ry', 0.0, 0.5, 0.4)], vista=2),
        dict(n='REVISAR_HUEVOS', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'ry', 0.9), P_('head', 'rx', 0.35), P_('rh', 'rx', 0.3)], vista=2),
        dict(n='ESTIRAR_PATAS', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rh', 'rx', 1.0), P_('lh', 'rx', 1.0), P_('body', 'rx', -0.1)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.0), P_('head', 'rx', 0.3)], vista=2),
    ])
    a['arana_ciega'] = dict(clase='AranaCiega', cuello=False, partes={}, acciones=[
        dict(n='PALPAR', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.2, 0.12, 2.4), P_('rf', 'rx', -0.5, 0.25, 2.4), P_('lf', 'rx', -0.5, 0.25, 2.4, 1.5)], vista=2),
        dict(n='LIMPIAR_PATAS', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -0.9, 0.3, 1.8), P_('lf', 'rx', -0.9, 0.3, 1.8, 1.5), P_('head', 'rx', 0.2)], vista=2),
        dict(n='BALANCEARSE', peso=14, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.1, 1.6), P_('head', 'rz', 0.0, 0.08, 1.6)], vista=2),
        dict(n='ASEARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.3), P_('rf', 'rx', -1.0, 0.2, 2.0), P_('lf', 'rx', -1.0, 0.2, 2.0, 0.8)], vista=2),
        dict(n='ENCOGERSE', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 1.2), P_('rf', 'rx', 0.5), P_('lf', 'rx', 0.5), P_('rh', 'rx', -0.4), P_('lh', 'rx', -0.4)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2)], vista=2),
    ])
    a['grillo_cueva'] = dict(clase='GrilloCueva', cuello=False, partes={}, acciones=[
        dict(n='MOVER_ANTENAS', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.1, 0.1, 1.8)], vista=2),
        dict(n='LIMPIAR_ANTENA', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.3, 0.3, 1.8), P_('head', 'rx', 0.3), P_('head', 'rz', 0.15)], vista=2),
        dict(n='SALTITO', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.0, -1.0, 2.6), P_('rh', 'rx', 0.0, 0.5, 2.6), P_('lh', 'rx', 0.0, 0.5, 2.6)], vista=2),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rh', 'rx', 0.9), P_('lh', 'rx', 0.9), P_('body', 'rx', -0.1), P_('head', 'rx', -0.2)], vista=1),
        dict(n='ASEARSE', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.4), P_('rf', 'rx', -1.0, 0.2, 2.2), P_('lf', 'rx', -1.0, 0.2, 2.2, 1.0)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2)], vista=2),
    ])
    a['ciempies_gigante'] = dict(clase='CiempiesGigante', cuello=False, partes={}, acciones=[
        dict(n='MOVER_ANTENAS', peso=20, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.1, 0.1, 1.8), P_('head', 'ry', 0.0, 0.2, 1.0)], vista=2),
        dict(n='ONDULAR', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'ry', 0.0, 0.25, 1.6), P_('tail', 'ry', 0.0, 0.5, 1.6)], vista=2),
        dict(n='ENROSCARSE', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'ry', 0.5), P_('tail', 'ry', 0.9), P_('head', 'ry', 0.3)], vista=1),
        dict(n='LIMPIAR_PATAS', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -0.9, 0.3, 2.0), P_('lf', 'rx', -0.9, 0.3, 2.0, 1.5), P_('head', 'rx', 0.2)], vista=2),
        dict(n='OTEAR', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 0.5, 0.4)], vista=2),
        dict(n='DESCANSAR', peso=16, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 0.8), P_('head', 'rx', 0.2)], vista=2),
    ])
    return _mas_acciones(a)


def _mas_acciones(a):
    """Dos acciones más para los animales que tenían cuatro (estirarse, sacudir la cabeza, alzar la cabeza, estirar una pata, lamerse, otear, aullar, reír)."""
    def acc(n, dur, pose, sonido=None, vista=0, peso=20):
        return dict(n=n, peso=peso, dur=dur, cond='true', sonido=sonido, polvo=None, pose=pose, vista=vista)
    def estirarse(cuello):
        return acc('ESTIRARSE', 90, [P_('body', 'rx', 0.14), P_('rf', 'rx', -0.75), P_('lf', 'rx', -0.75), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0),
                                     P_('neck' if cuello else 'head', 'rx', -0.3), P_('tail', 'rx', -0.4, 0.1, 0.5)])
    def sacudir_cabeza(cuello):
        pose = [P_('head', 'ry', 0.0, 0.45, 2.4), P_('head', 'rz', 0.0, 0.2, 1.7), P_('tail', 'rz', 0.0, 0.7, 1.6)]
        if cuello:
            pose.append(P_('neck', 'ry', 0.0, 0.15, 2.4))
        return acc('SACUDIR_CABEZA', 50, pose)
    def alzar_cabeza(cuello):
        return acc('ALZAR_CABEZA', 100, [P_('neck' if cuello else 'head', 'rx', -0.5, 0.04, 0.4), P_('head', 'rx', -0.15), P_('head', 'ry', 0.0, 0.5, 0.35), P_('tail', 'rx', 0.3)])
    estirar_pata = acc('ESTIRAR_PATA', 80, [P_('lh', 'rx', 0.9, 0.08, 0.7), P_('lh', 'y', -0.5), P_('body', 'rx', -0.03), P_('tail', 'rz', 0.0, 0.3, 0.4)])
    otear = acc('OTEAR', 110, [P_('head', 'rx', -0.28), P_('head', 'ry', 0.0, 0.6, 0.4), P_('body', 'rx', -0.04), P_('tail', 'rz', 0.0, 0.3, 0.3)])
    lamerse = acc('LAMERSE', 100, [P_('rf', 'rx', -1.35, 0.1, 2.0), P_('rf', 'y', -1.5), P_('head', 'rx', 0.6, 0.12, 2.0), P_('head', 'ry', -0.5),
                                   P_('body', 'rz', 0.05), P_('tail', 'rz', 0.0, 0.4, 0.4)], ('GOAT_EAT', 20, 0.3, 0.8))
    rascarse = acc('RASCARSE_PATA', 80, [P_('lh', 'rx', -0.9, 0.5, 3.0), P_('head', 'rx', 0.3), P_('head', 'rz', 0.25), P_('body', 'rz', 0.06), P_('tail', 'rz', 0.0, 0.3, 0.5)])
    plan = {
        'nu': ('E', 'S'), 'okapi': ('E', 'P'), 'ciervo': ('A', 'P'), 'reno': ('E', 'A'), 'gacela': ('E', 'P'), 'cabra_montes': ('E', 'S'),
        'yak': ('E', 'S'), 'jabali': ('E', 'P'), 'tapir': ('E', 'S'), 'oso_hormiguero': ('E', 'P'),
        'leon': ('O', 'S'), 'tigre': ('E', 'O'), 'leopardo_nieves': ('E', 'L'), 'jaguar': ('L', 'O'), 'guepardo': ('E', 'L'), 'lince': ('E', 'L'),
        'lobo_artico': ('H', 'E'), 'hiena': ('R', 'E'),
    }
    hiena_risa = acc('RISA', 70, [P_('head', 'rx', -0.4), P_('head', 'y', -1.0), P_('body', 'rx', -0.03, 0.04, 2.6), P_('tail', 'rx', 0.8, 0.2, 2.6)], ('FOX_SCREECH', 20, 0.5, 1.4))
    aullar = acc('AULLAR', 110, [P_('head', 'rx', -0.95), P_('head', 'y', -1.5), P_('body', 'rx', -0.08), P_('tail', 'rx', 0.5, 0.1, 0.8)], ('FOX_SCREECH', 50, 0.5, 0.7))
    for k, (x, y) in plan.items():
        cu = a[k]['cuello']
        hechas = {ac['n'] for ac in a[k]['acciones']}
        for c in (x, y):
            n = {'E': estirarse(cu), 'S': sacudir_cabeza(cu), 'A': alzar_cabeza(cu), 'P': estirar_pata, 'O': otear, 'L': lamerse, 'H': aullar, 'R': hiena_risa}[c]
            if n['n'] not in hechas:
                a[k]['acciones'].append(n)
                hechas.add(n['n'])
            else:
                a[k]['acciones'].append(dict(rascarse, n='RASCARSE_PATA'))
        total = sum(ac['peso'] for ac in a[k]['acciones'])
        if total > 96:      # los pesos son tramos de una tirada de 0 a 99: si pasan de 100 las últimas no salen nunca
            f_ = 96.0 / total
            for ac in a[k]['acciones']:
                ac['peso'] = max(4, int(ac['peso'] * f_))
    a['huron'] = dict(clase='Huron', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.35, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='BAILE_DE_GUERRA', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', -1.0), P_('body', 'rx', -0.1, 0.1, 5.0), P_('head', 'rz', 0.0, 0.3, 5.0), P_('tail', 'rz', 0.0, 0.5, 5.0), P_('rf', 'y', -1.0, 0.8, 5.0)], vista=3),
        dict(n='RASCARSE', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('head', 'rz', 0.2)], vista=3),
        dict(n='SACUDIRSE', peso=12, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.15, 9.0), P_('head', 'rz', 0.0, 0.25, 9.0), P_('tail', 'ry', 0.0, 0.5, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.15), P_('rf', 'rx', -0.9), P_('lf', 'rx', -0.9), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0), P_('head', 'rx', -0.4), P_('tail', 'rx', -0.3)], vista=1),
        dict(n='ERGUIRSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.7), P_('body', 'y', -2.0), P_('head', 'rx', 0.3), P_('head', 'ry', 0.0, 0.5, 0.4), P_('rf', 'rx', -0.4), P_('lf', 'rx', -0.4), P_('tail', 'rx', 0.4)], vista=2),
        dict(n='ENROSCARSE', peso=12, dur=170, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 2.0), P_('head', 'rx', 0.5), P_('head', 'ry', 0.8), P_('tail', 'ry', 0.0, 0.08, 0.6), P_('tail', 'rx', -0.4)], vista=2),
    ])
    a['coati'] = dict(clase='Coati', cuello=False, partes={}, acciones=[
        dict(n='HURGAR', peso=17, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.55, 0.1, 3.5), P_('head', 'ry', 0.0, 0.35, 1.0), P_('rf', 'rx', 0.0, 0.4, 3.5)], vista=3),
        dict(n='RASCARSE', peso=13, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.05, 6.0), P_('head', 'rz', 0.2)], vista=3),
        dict(n='SACUDIRSE', peso=13, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.12, 9.0), P_('head', 'rz', 0.0, 0.2, 9.0), P_('tail', 'ry', 0.0, 0.4, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=13, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='OTEAR', peso=13, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4), P_('body', 'rx', -0.08), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='ERGUIRSE', peso=11, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.6), P_('body', 'y', -2.0), P_('head', 'rx', 0.2), P_('head', 'ry', 0.0, 0.5, 0.4), P_('rf', 'rx', -0.5), P_('lf', 'rx', -0.5), P_('tail', 'rx', 0.3)], vista=2),
        dict(n='ASEARSE', peso=11, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.7, 0.1, 3.0), P_('rf', 'rx', -0.8, 0.2, 3.0), P_('body', 'rz', 0.05)], vista=3),
    ])
    a['serval'] = dict(clase='Serval', cuello=False, partes={}, acciones=[
        dict(n='SALTO_CAZA', peso=13, dur=80, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', -3.0), P_('body', 'rx', -0.35), P_('rf', 'rx', -0.7), P_('lf', 'rx', -0.7), P_('rh', 'rx', 0.6), P_('lh', 'rx', 0.6), P_('head', 'rx', 0.3), P_('tail', 'rx', -0.4)], vista=1),
        dict(n='OTEAR', peso=15, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 0.6, 0.4), P_('re', 'rx', 0.0, 0.2, 1.2)], vista=2),
        dict(n='RASCARSE', peso=13, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.05, 6.0), P_('head', 'rz', 0.2)], vista=3),
        dict(n='SACUDIRSE', peso=13, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.12, 9.0), P_('head', 'rz', 0.0, 0.2, 9.0), P_('tail', 'ry', 0.0, 0.4, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=13, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='LAMERSE', peso=11, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.2, 0.1, 2.0), P_('head', 'rx', 0.6, 0.12, 2.0), P_('head', 'ry', -0.4)], vista=3),
        dict(n='DESCANSAR', peso=13, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 4.0), P_('head', 'rx', 0.3), P_('rf', 'rx', -0.4), P_('lf', 'rx', -0.4), P_('tail', 'ry', 0.3, 0.1, 0.8)], vista=2),
    ])
    a['lobo_crin'] = dict(clase='LoboCrin', cuello=False, partes={}, acciones=[
        dict(n='OTEAR', peso=17, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4), P_('head', 'ry', 0.0, 0.6, 0.35), P_('re', 'rx', 0.0, 0.2, 1.2), P_('body', 'rx', -0.05)], vista=2),
        dict(n='OLFATEAR', peso=17, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.35, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='RASCARSE', peso=13, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.05, 6.0), P_('head', 'rz', 0.2)], vista=3),
        dict(n='SACUDIRSE', peso=13, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.12, 9.0), P_('head', 'rz', 0.0, 0.2, 9.0), P_('tail', 'ry', 0.0, 0.4, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=13, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='AULLAR', peso=9, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_SCREECH', 40, 0.5, 0.7), polvo=None, pose=[P_('head', 'rx', -0.9), P_('head', 'y', -1.0), P_('body', 'rx', -0.08), P_('tail', 'rx', 0.4)], vista=2),
        dict(n='DESCANSAR', peso=11, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 5.0), P_('head', 'rx', 0.3), P_('rf', 'rx', -0.4), P_('lf', 'rx', -0.4), P_('tail', 'ry', 0.3, 0.1, 0.8)], vista=2),
    ])
    a['perro_salvaje'] = dict(clase='PerroSalvaje', cuello=False, partes={}, acciones=[
        dict(n='OLFATEAR', peso=17, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.35, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='OTEAR', peso=15, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 0.6, 0.35), P_('re', 'rx', 0.0, 0.2, 1.2)], vista=2),
        dict(n='RASCARSE', peso=13, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.05, 6.0), P_('head', 'rz', 0.2)], vista=3),
        dict(n='SACUDIRSE', peso=13, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.12, 9.0), P_('head', 'rz', 0.0, 0.2, 9.0), P_('tail', 'ry', 0.0, 0.4, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=13, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='AULLAR', peso=9, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_SCREECH', 40, 0.5, 0.8), polvo=None, pose=[P_('head', 'rx', -0.9), P_('head', 'y', -1.0), P_('body', 'rx', -0.08), P_('tail', 'rx', 0.4)], vista=2),
        dict(n='DESCANSAR', peso=13, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 2.0), P_('head', 'rx', 0.3), P_('tail', 'ry', 0.3, 0.12, 0.8)], vista=2),
    ])
    a['numbat'] = dict(clase='Numbat', cuello=False, partes={}, acciones=[
        dict(n='BUSCAR_TERMITAS', peso=16, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.6, 0.1, 4.0), P_('rf', 'rx', 0.0, 0.6, 4.0), P_('tail', 'ry', 0.0, 0.3, 1.0)], vista=3),
        dict(n='OLFATEAR', peso=16, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.35, 0.12, 3.0), P_('head', 'ry', 0.0, 0.3, 0.8)], vista=2),
        dict(n='RASCARSE', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.05, 6.0), P_('head', 'rz', 0.2)], vista=3),
        dict(n='SACUDIRSE', peso=12, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.12, 9.0), P_('head', 'rz', 0.0, 0.2, 9.0), P_('tail', 'ry', 0.0, 0.4, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='OTEAR', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.4), P_('body', 'rx', -0.08), P_('head', 'ry', 0.0, 0.5, 0.35)], vista=2),
        dict(n='SENTARSE', peso=12, dur=140, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.7), P_('body', 'y', -1.0), P_('rh', 'rx', -0.8), P_('lh', 'rx', -0.8), P_('head', 'rx', 0.4), P_('head', 'ry', 0.0, 0.5, 0.4)], vista=2),
    ])
    a['mandril'] = dict(clase='Mandril', cuello=False, partes={}, acciones=[
        dict(n='DESPIOJARSE', peso=16, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('la', 'rx', -1.4, 0.12, 3.0), P_('ra', 'rx', -0.9, 0.2, 3.0, 1.5), P_('head', 'rx', 0.4), P_('head', 'rz', 0.25), P_('body', 'rz', 0.08)], vista=0),
        dict(n='MOVER_OREJAS', peso=10, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('re', 'rz', 0.0, 0.3, 4.0), P_('le', 'rz', 0.0, -0.3, 4.0), P_('head', 'ry', 0.0, 0.15, 0.7)], vista=0),
        dict(n='MASTICAR', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.15, 0.08, 7.0), P_('head', 'ry', 0.0, 0.1, 3.0), P_('la', 'rx', -1.1)], vista=0),
        dict(n='ENSENAR_COLMILLOS', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', -0.35), P_('head', 'ry', 0.0, 0.3, 2.0), P_('body', 'rx', -0.2), P_('ra', 'rx', -0.6), P_('la', 'rx', -0.6)], vista=0),
        dict(n='RASCARSE', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('ll', 'rx', -0.8, 0.4, 6.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.05)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('ra', 'rx', -2.6), P_('la', 'rx', -2.6), P_('body', 'rx', -0.15), P_('head', 'rx', -0.3)], vista=0),
    ])
    a['gibon'] = dict(clase='Gibon', cuello=False, partes={}, acciones=[
        dict(n='CANTAR', peso=16, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('FOX_SCREECH', 22, 0.5, 1.4), polvo=None, pose=[P_('head', 'rx', -0.8), P_('body', 'rx', -0.15), P_('ra', 'rx', -1.0, 0.15, 2.0), P_('la', 'rx', -1.0, 0.15, 2.0, 1.5)], vista=0),
        dict(n='DESPIOJARSE', peso=14, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('la', 'rx', -1.8, 0.12, 3.0), P_('ra', 'rx', -1.2, 0.2, 3.0, 1.5), P_('head', 'rx', 0.3), P_('head', 'rz', 0.25)], vista=0),
        dict(n='MOVER_OREJAS', peso=10, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('re', 'rz', 0.0, 0.3, 4.0), P_('le', 'rz', 0.0, -0.3, 4.0), P_('head', 'ry', 0.0, 0.15, 0.7)], vista=0),
        dict(n='MASTICAR', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.15, 0.08, 7.0), P_('head', 'ry', 0.0, 0.1, 3.0), P_('la', 'rx', -1.4)], vista=0),
        dict(n='RASCARSE', peso=12, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('ll', 'rx', -0.8, 0.4, 6.0), P_('head', 'rz', 0.2), P_('body', 'rz', 0.05)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('ra', 'rx', -3.0), P_('la', 'rx', -3.0), P_('body', 'rx', -0.15), P_('head', 'rx', -0.3)], vista=0),
        dict(n='COLGARSE', peso=12, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('ra', 'rx', -3.1), P_('la', 'rx', -3.1), P_('body', 'y', -6.0), P_('rl', 'rx', 0.4), P_('ll', 'rx', 0.4), P_('head', 'rx', 0.1)], vista=0),
    ])
    a['manati'] = dict(clase='Manati', cuello=False, partes={}, acciones=[
        dict(n='PASTAR', peso=16, dur=150, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('head', 'rx', 0.5, 0.1, 2.0), P_('body', 'rx', 0.12), P_('rf', 'rx', 0.4), P_('lf', 'rx', 0.4)], vista=0),
        dict(n='RESPIRAR', peso=14, dur=120, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.28), P_('head', 'rx', -0.35), P_('tail', 'rx', 0.2), P_('rf', 'rz', 0.0, 0.12, 3.0)], vista=0),
        dict(n='ESTIRARSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.15), P_('tail', 'rx', -0.35), P_('rf', 'rz', -0.7), P_('lf', 'rz', 0.7)], vista=0),
        dict(n='RODAR', peso=14, dur=130, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.9, 0.1, 2.0), P_('rf', 'rz', -0.5), P_('lf', 'rz', 0.5)], vista=0),
        dict(n='DESCANSAR', peso=16, dur=160, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.1), P_('head', 'rx', 0.2), P_('tail', 'rx', 0.15), P_('rf', 'rz', 0.0, 0.05, 2.0)], vista=0),
        dict(n='RASCARSE_ALETA', peso=12, dur=100, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('rf', 'rx', -1.0, 0.3, 5.0), P_('head', 'rz', 0.15), P_('body', 'rz', 0.08)], vista=0),
    ])
    a['leon_marino'] = dict(clase='LeonMarino', cuello=False, partes={}, acciones=[
        dict(n='LADRAR', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=('DOLPHIN_AMBIENT', 20, 0.7, 0.9), polvo=None, pose=[P_('head', 'rx', -0.7), P_('body', 'rx', -0.25), P_('head', 'ry', 0.0, 0.25, 2.0), P_('rf', 'rx', -0.4), P_('lf', 'rx', -0.4)], vista=1),
        dict(n='ERGUIRSE', peso=12, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', -0.6), P_('body', 'y', -3.0), P_('head', 'rx', 0.2), P_('head', 'ry', 0.0, 0.4, 0.4)], vista=2),
        dict(n='RASCARSE', peso=14, dur=90, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('lh', 'rx', -0.9, 0.5, 6.0), P_('body', 'rz', 0.0, 0.05, 6.0), P_('head', 'rz', 0.2)], vista=3),
        dict(n='SACUDIRSE', peso=14, dur=70, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rz', 0.0, 0.12, 9.0), P_('head', 'rz', 0.0, 0.2, 9.0), P_('tail', 'ry', 0.0, 0.4, 9.0)], vista=3),
        dict(n='ESTIRARSE', peso=14, dur=110, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'rx', 0.12), P_('rf', 'rx', -0.8), P_('lf', 'rx', -0.8), P_('rf', 'y', 2.0), P_('lf', 'y', 2.0), P_('head', 'rx', -0.3), P_('tail', 'rx', -0.35)], vista=1),
        dict(n='DESCANSAR', peso=16, dur=160, cond='this.onGround() && this.getTarget() == null && !this.isInWater()', sonido=None, polvo=None, pose=[P_('body', 'y', 3.0), P_('head', 'rx', 0.25), P_('rf', 'rx', -0.4), P_('lf', 'rx', -0.4)], vista=2),
    ])
    return a


CAMPO = {'x': 'x', 'y': 'y', 'z': 'z', 'rx': 'xRot', 'ry': 'yRot', 'rz': 'zRot', 'sy': 'yScale', 'sz': 'zScale'}


def f(v):
    return ('%.3f' % v).rstrip('0').rstrip('.') + 'F' if v != int(v) else '%dF' % v


def expr(base, amp, frec, fase):
    e = f(base)
    if amp:
        s = 'Mth.sin(t * %s%s)' % (f(frec), (' + ' + f(fase)) if fase else '')
        e = '%s * %s' % (f(amp), s) if not base else '%s + %s * %s' % (e, f(amp), s)
    return '(%s) * e' % e


def java_modelo(d):
    out = ['\t/** Las posturas propias (generadas por tools/gen/acciones.py). */',
           '\tprivate void accion(final AnimalRenderState s) {',
           '\t\tfloat e = s.pesoAccion, t = s.edadAccion;',
           '\t\tif (neck != null) neck.yRot *= 1 - e;' if d['cuello'] else '',
           '\t\thead.yRot *= 1 - e;',
           '\t\tswitch (s.accion) {']
    for ac in d['acciones']:
        out.append('\t\t\tcase %s.%s -> {' % (d['clase'], ac['n']))
        roll = None
        for parte, canal, base, amp, frec, fase in ac['pose']:
            if canal == 'rodar':
                roll = (base, amp, frec, fase)
            elif parte == 'tongue':
                out.append('\t\t\t\tlengua.visible = true; lengua.%s += %s;' % (CAMPO[canal], expr(base, amp, frec, fase)))
            else:
                out.append('\t\t\t\t%s.%s += %s;' % ({'trunk': 'trompa'}.get(parte, parte), CAMPO[canal], expr(base, amp, frec, fase)))
        if roll:
            out.append('\t\t\t\tfloat ang = %s;' % expr(*roll))
            cab = 'neck' if d['cuello'] else 'head'
            out.append('\t\t\t\t' + ' '.join('rodar(%s, body, ang);' % p for p in (cab,) + PATAS))
            out.append('\t\t\t\tbody.zRot += ang; %s.zRot += ang * 0.5F;' % cab)
        out.append('\t\t\t}')
    out += ['\t\t\tdefault -> {}', '\t\t}', '\t}']
    return '\n'.join(x for x in out if x) + '\n'


def java_entidad(d, variantes_extra=''):
    ns = ', '.join('%s = %d' % (ac['n'], i + 1) for i, ac in enumerate(d['acciones']))
    out = ['\t// ---- acciones propias (generadas por tools/gen/acciones.py) ----',
           '\tpublic static final int %s;' % ns, '',
           '\t@Override protected boolean tieneAcciones() { return true; }', '',
           '\t@Override', '\tprotected void buscarAccion(final ServerLevel level) {',
           '\t\tint dado = this.random.nextInt(100);']
    tope = 0
    for i, ac in enumerate(d['acciones']):
        ini, tope = tope, tope + ac['peso']
        cond = 'dado < %d' % tope if i == 0 else 'dado >= %d && dado < %d' % (ini, tope)
        if ac['cond'] != 'true':
            cond += ' && ' + ac['cond']
        out.append('\t\t%sif (%s) {' % ('} else ' if i else '', cond) if i else '\t\tif (%s) {' % cond)
        out.append('\t\t\tthis.empezarAccion(%s, %d);' % (ac['n'], ac['dur']))
    out += ['\t\t}', '\t}', '', '\t@Override',
            '\tprotected void durante(final ServerLevel level, final int accion, final int pasados) {']
    for ac in d['acciones']:
        cuerpo = []
        if ac['sonido']:
            nombre, cada, vol, tono = ac['sonido']
            v = '.value()' if nombre in ('GENERIC_DRINK', 'AXE_STRIP') else ''
            if nombre == 'GOAT_RAM_IMPACT' or nombre == 'GOAT_LONG_JUMP' or nombre == 'GOAT_EAT' or True:
                cuerpo.append('\t\t\tif (pasados %% %d == %d) {\n\t\t\t\tthis.playSound(SoundEvents.%s%s, %s, %s);\n\t\t\t}' % (
                    cada, min(6, cada - 1), nombre, v, f(vol), f(tono)))
        if ac['polvo']:
            bloque, cada = ac['polvo']
            cuerpo.append('\t\t\tif (pasados %% %d == 0) {\n\t\t\t\tlevel.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,\n'
                          '\t\t\t\t\tnet.minecraft.world.level.block.Blocks.%s.defaultBlockState()), this.getX(), this.getY() + %s, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);\n\t\t\t}' % (
                              cada, bloque, '1.6' if bloque.startswith('OAK') else '0.1'))
        if cuerpo:
            out.append('\t\tif (accion == %s) {' % ac['n'])
            out += cuerpo
            out.append('\t\t}')
    out += ['\t}', '']
    return '\n'.join(out) + variantes_extra


def pose_vista(raiz, d, accion, partes_nombres):
    """Aplica la pose a un modelo leído del Java (vista previa), en el momento 'vista'."""
    ac = next(x for x in d['acciones'] if x['n'] == accion)
    t = ac['vista']
    cab = 'neck' if d['cuello'] else 'head'
    nombres = dict(puas='quills', puasD='right_quills', puasI='left_quills', rc='right_crest', lc='left_crest', body='body', neck='neck', head='head', tail='tail', re='right_ear', le='left_ear', tongue='tongue', trunk='trunk', jaw='jaw', tailMid='tail_mid', tailTip='tail_tip', tip='tail_tip', rt='right_tuft', tail2='tail2', neckUp='neck_upper', s0='seg0', s1='seg1', s2='seg2', hood='hood', rfin='right_fin', lfin='left_fin', shell='shell', mid='seg3', rear='seg6', rattle='rattle', beak='beak', train='train', crest='crest', lt='left_tuft', rw='right_wing', lw='left_wing', rl='right_leg', ll='left_leg', rWing='right_wing', lWing='left_wing', rTip='right_wing_tip', lTip='left_wing_tip', rLeg='right_leg', lLeg='left_leg',
                   rf='right_front_leg', lf='left_front_leg', rh='right_hind_leg', lh='left_hind_leg')
    nombres.update({**{'a%d' % k: 'arm%d' % k for k in range(8)}, **{'t%d' % k: 'arm%d_tip' % k for k in range(8)}})
    nombres.update(dict(star='star'))
    nombres.update({'re': 'right_ear', 'le': 'left_ear'})
    nombres.update({'re': 'right_ear', 'le': 'left_ear'})
    nombres.update({'re': 'right_ear', 'le': 'left_ear'})
    nombres.update({'re': 'right_ear', 'le': 'left_ear'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update({'tailMid': 'tail_mid'})
    nombres.update(dict(pincR='right_claw', pincL='left_claw', tipR='right_pincer_tip', tipL='left_pincer_tip', ojos='eyes', **{'pr%d' % k: 'right_leg_%d' % k for k in range(4)}, **{'pl%d' % k: 'left_leg_%d' % k for k in range(4)}))
    nombres.update(dict(fins='fins', tenR='tentacle_r', tenL='tentacle_l', clubR='club_r', clubL='club_l'))
    nombres.update(dict(rTip2='right_wing_tip2', lTip2='left_wing_tip2', hornR='right_horn', hornL='left_horn'))
    nombres.update(dict(back='rear', rFlip='right_flipper', lFlip='left_flipper'))
    nombres.update(dict(rhf='right_hind_flipper', lhf='left_hind_flipper', rTusk='right_tusk', lTusk='left_tusk'))
    nombres.update(dict(bill='bill'))
    if any(q.nombre == 'right_claw' for q in raiz.todas()):
        nombres.update(dict(rc='right_claw', lc='left_claw', rp='right_pincer', lp='left_pincer', tail3='tail3', tail4='tail4', stinger='stinger'))
    partes = {}
    for k, v in nombres.items():
        p = next((q for q in raiz.todas() if q.nombre == v), None)
        if p is not None:
            p.pivote, p.rot = list(p.pivote), list(p.rot)
            partes[k] = p
    if 'tongue' in partes and 'tongue' not in ac.get('ver', ()):
        partes['tongue'].cajas = []
    roll = 0
    for parte, canal, base, amp, frec, fase in ac.get('previo', []) + ac['pose']:
        v = base + amp * math.sin(t * frec + fase)
        if canal == 'rodar':
            roll = v
            continue
        if parte not in partes:
            continue
        p = partes[parte]
        i = dict(x=0, y=1, z=2, rx=0, ry=1, rz=2).get(canal)
        if canal in ('x', 'y', 'z'):
            p.pivote[i] += v
        elif canal not in ('sy', 'sz'):
            p.rot[i] += v
    if roll:
        b = partes['body']
        for k in (cab,) + PATAS:
            p = partes[k]
            dx, dy = p.pivote[0] - b.pivote[0], p.pivote[1] - b.pivote[1]
            p.pivote[0] = b.pivote[0] + dx * math.cos(roll) - dy * math.sin(roll)
            p.pivote[1] = b.pivote[1] + dx * math.sin(roll) + dy * math.cos(roll)
            if k != cab:
                p.rot[2] += roll
        b.rot[2] += roll
        partes[cab].rot[2] += roll * 1.5
    return raiz
