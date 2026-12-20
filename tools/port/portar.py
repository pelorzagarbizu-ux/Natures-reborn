"""Pasa el código de 26.3 Fabric (carpeta /tmp/orig, sin animales de cuevas) a 1.21.1 NeoForge.
Uso: python3 tools/port/portar.py   (se puede repetir: vuelve a generar todo desde el origen)"""
import os, re, shutil, sys
ORIG = '/tmp/orig/src'
DEST = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', '..', 'src', 'main')
DEST = os.path.normpath(DEST)

REGLAS = [
    (r'net\.minecraft\.world\.entity\.animal\.(fish|rabbit|chicken)\.', 'net.minecraft.world.entity.animal.'),
    (r'net\.minecraft\.world\.entity\.projectile\.arrow\.', 'net.minecraft.world.entity.projectile.'),
    (r'net\.minecraft\.world\.level\.gamerules\.GameRules', 'net.minecraft.world.level.GameRules'),
    (r'net\.minecraft\.world\.entity\.npc\.villager\.', 'net.minecraft.world.entity.npc.'),
    (r'net\.minecraft\.world\.item\.equipment\.ArmorMaterial', 'net.minecraft.world.item.ArmorMaterial'),
    (r'\bEntitySpawnReason\.SPAWN_ITEM_USE\b', 'MobSpawnType.SPAWN_EGG'),
    (r'\bEntitySpawnReason\b', 'MobSpawnType'),
    (r'import net\.minecraft\.world\.entity\.MobSpawnType;', 'import net.minecraft.world.entity.MobSpawnType;'),
    (r'\bIdentifier\b', 'ResourceLocation'),
    (r'import net\.minecraft\.resources\.ResourceLocation;', 'import net.minecraft.resources.ResourceLocation;'),
    (r'import org\.jspecify\.annotations\.Nullable;', 'import org.jetbrains.annotations.Nullable;'),
    (r'(?m)^import net\.fabricmc\..*\n', ''),
]


def portar_java(t):
    for a, b in REGLAS:
        t = re.sub(a, b, t)
    return t


def main():
    destj = os.path.join(DEST, 'java')
    if os.path.isdir(destj):
        shutil.rmtree(destj)
    for raiz, _, fs in os.walk(os.path.join(ORIG, 'main', 'java')):
        for f in fs:
            if not f.endswith('.java'):
                continue
            ruta = os.path.join(raiz, f)
            rel = os.path.relpath(ruta, os.path.join(ORIG, 'main', 'java'))
            salida = os.path.join(destj, rel)
            os.makedirs(os.path.dirname(salida), exist_ok=True)
            open(salida, 'w', encoding='utf-8').write(portar_java(open(ruta, encoding='utf-8').read()))
    print('java copiado')


if __name__ == '__main__':
    main()
