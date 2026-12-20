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


# declaraciones de hurtServer -> hurt
REGLAS_REGEX = [
    (r'public boolean hurtServer\(final ServerLevel (\w+), final DamageSource (\w+), final float (\w+)\) \{',
     r'public boolean hurt(final DamageSource \2, final float \3) {\n\t\tif (!(this.level() instanceof ServerLevel \1)) {\n\t\t\treturn super.hurt(\2, \3);\n\t\t}'),
    (r'\bhurtServer\(\s*(?:sl|level|sp\.level\(\)|\w+\.level\(\))\s*,\s*', 'hurt('),
    (r'protected void addAdditionalSaveData\(final ValueOutput out\) \{', 'public void addAdditionalSaveData(final CompoundTag tag) {\n\t\tfinal ValueOutput out = new ValueOutput(tag);'),
    (r'protected void readAdditionalSaveData\(final ValueInput in\) \{', 'public void readAdditionalSaveData(final CompoundTag tag) {\n\t\tfinal ValueInput in = new ValueInput(tag);'),
    (r'super\.addAdditionalSaveData\(out\)', 'super.addAdditionalSaveData(tag)'),
    (r'super\.readAdditionalSaveData\(in\)', 'super.readAdditionalSaveData(tag)'),
    (r'import net\.minecraft\.world\.level\.storage\.Value(Input|Output);', r'import es.animales.port.Value\1;'),
]


def portar_java(t):
    for a, b in REGLAS_REGEX:
        t = re.sub(a, b, t)
    if 'CompoundTag' in t and 'import net.minecraft.nbt.CompoundTag;' not in t:
        t = re.sub(r'(?m)^(package [^\n]+\n)', r'\1\nimport net.minecraft.nbt.CompoundTag;', t, 1)
    for a, b in REGLAS:
        t = re.sub(a, b, t)
    return t


VALUE_INPUT = """package es.animales.port;

import com.mojang.serialization.Codec;
import java.util.Optional;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;

/** Lector de datos guardados con los mismos nombres que usa el código de 26.3. */
public final class ValueInput {
	public final CompoundTag tag;
	public ValueInput(final CompoundTag tag) { this.tag = tag; }
	public int getIntOr(final String k, final int d) { return this.tag.contains(k) ? this.tag.getInt(k) : d; }
	public boolean getBooleanOr(final String k, final boolean d) { return this.tag.contains(k) ? this.tag.getBoolean(k) : d; }
	public String getStringOr(final String k, final String d) { return this.tag.contains(k) ? this.tag.getString(k) : d; }
	public float getFloatOr(final String k, final float d) { return this.tag.contains(k) ? this.tag.getFloat(k) : d; }
	public double getDoubleOr(final String k, final double d) { return this.tag.contains(k) ? this.tag.getDouble(k) : d; }
	public long getLongOr(final String k, final long d) { return this.tag.contains(k) ? this.tag.getLong(k) : d; }
	public <T> Optional<T> read(final String k, final Codec<T> codec) { return this.tag.contains(k) ? codec.parse(NbtOps.INSTANCE, this.tag.get(k)).result() : Optional.empty(); }
}
"""

VALUE_OUTPUT = """package es.animales.port;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;

/** Escritor de datos guardados con los mismos nombres que usa el código de 26.3. */
public final class ValueOutput {
	public final CompoundTag tag;
	public ValueOutput(final CompoundTag tag) { this.tag = tag; }
	public void putInt(final String k, final int v) { this.tag.putInt(k, v); }
	public void putBoolean(final String k, final boolean v) { this.tag.putBoolean(k, v); }
	public void putString(final String k, final String v) { this.tag.putString(k, v); }
	public void putFloat(final String k, final float v) { this.tag.putFloat(k, v); }
	public void putDouble(final String k, final double v) { this.tag.putDouble(k, v); }
	public void putLong(final String k, final long v) { this.tag.putLong(k, v); }
	public <T> void store(final String k, final Codec<T> codec, final T v) { codec.encodeStart(NbtOps.INSTANCE, v).result().ifPresent(n -> this.tag.put(k, n)); }
}
"""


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
    shim = os.path.join(destj, 'es', 'animales', 'port')
    os.makedirs(shim, exist_ok=True)
    open(os.path.join(shim, 'ValueInput.java'), 'w').write(VALUE_INPUT)
    open(os.path.join(shim, 'ValueOutput.java'), 'w').write(VALUE_OUTPUT)
    print('java copiado')


if __name__ == '__main__':
    main()
