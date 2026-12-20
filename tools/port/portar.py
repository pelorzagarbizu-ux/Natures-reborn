"""Pasa el código de 26.3 Fabric (carpeta /tmp/orig, sin animales de cuevas) a 1.21.1 NeoForge.
Uso: python3 tools/port/portar.py   (se puede repetir: vuelve a generar todo desde el origen)"""
import os, re, shutil, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import parches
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
    (r'new (FlyingMoveControl|SmoothSwimmingMoveControl)<>\(', r'new \1('),
    (r'new DustParticleOptions\((0x[0-9A-Fa-f]+), ', r'new DustParticleOptions(net.minecraft.world.phys.Vec3.fromRGB24(\1).toVector3f(), '),
    (r'\((\w+), (?:level|l|sl|lvl|nivel|w|ignorado)\) ->', r'(\1) ->'),
    (r'this\.feed\(player, hand, stack, ([0-9.]+F), [0-9.]+F\)', r'this.alimentar(player, stack, \1)'),
    (r'InteractionResult\.SUCCESS\.withoutItem\(\)', 'InteractionResult.SUCCESS'),
    (r'protected void customServerAiStep\(final ServerLevel level\) \{\n\t\tsuper\.customServerAiStep\(level\);',
     'protected void customServerAiStep() {\n\t\tsuper.customServerAiStep();\n\t\tfinal ServerLevel level = (ServerLevel) this.level();'),
    (r'public boolean doHurtTarget\(final ServerLevel level, final ((?:net\.minecraft\.world\.entity\.)?Entity) target\) \{',
     r'public boolean doHurtTarget(final \1 target) {\n\t\tfinal ServerLevel level = (ServerLevel) this.level();'),
    (r'super\.doHurtTarget\(level, target\)', 'super.doHurtTarget(target)'),
    (r'isInvulnerableTo\(\s*(?:sl|level)\s*,\s*', 'isInvulnerableTo('),
    (r'createAnimalAttributes\(\)', 'net.minecraft.world.entity.Mob.createMobAttributes()'),
    (r'(ModEntities\.[A-Z_0-9]+\.create)\((\w+), [^;]*?\);', r'\1(\2);'),
    (r'new ItemParticleOption\(ParticleTypes\.ITEM, origen\.getItem\(\)\)', 'new ItemParticleOption(ParticleTypes.ITEM, origen)'),
    (r'org\.jspecify\.annotations\.', 'org.jetbrains.annotations.'),
    (r'getGameRules\(\)\.get\(GameRules\.MOB_GRIEFING\)', 'getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)'),
    (r'net\.minecraft\.sounds\.SoundEvents\.', 'SoundEvents.'),
    (r'(?<![\w.])SoundEvents\.([A-Z][A-Z0-9_]*)\.value\(\)', r'es.animales.port.S.v(SoundEvents.\1)'),
    (r'\t@Override\n\tprotected void travelInWater\(.*?\n\t\}\n',
     '\t@Override\n\tpublic void travel(final Vec3 input) {\n\t\tif ((this.anfibio() || this.acuatico()) && this.isInWater()) {\n\t\t\tthis.moveRelative(this.getSpeed(), input);\n\t\t\tthis.move(MoverType.SELF, this.getDeltaMovement());\n\t\t\tthis.setDeltaMovement(this.getDeltaMovement().scale(0.9));\n\t\t} else {\n\t\t\tsuper.travel(input);\n\t\t}\n\t}\n\n\tprotected void alimentar(final Player player, final ItemStack stack, final float vida) {\n\t\tif (!this.level().isClientSide()) {\n\t\t\tthis.heal(vida);\n\t\t\tif (!player.getAbilities().instabuild) {\n\t\t\t\tstack.shrink(1);\n\t\t\t}\n\t\t}\n\t}\n'),
    (r'\t@Override\n\tpublic boolean canBreatheUnderwater\(\) \{\n.*?\n\t\}\n', ''),

    (r'\bspawnAtLocation\(\s*(?:sl|level|serverLevel)\s*,\s*', 'spawnAtLocation('),
    (r'startRiding\((\w+), (\w+), (?:true|false)\)', r'startRiding(\1, \2)'),
    (r'\bsnapTo\(', 'moveTo('),
    (r'boolean isInvulnerableTo\(final ServerLevel \w+, ', 'boolean isInvulnerableTo('),
    (r'\bgetOwnerReference\(\)', 'getOwnerUUID()'),
    (r'\bsetOwnerReference\(', 'setOwnerUUID('),
    (r'\.isBrightOutside\(\)', '.isDay()'),
    (r'MobEffects\.SLOWNESS\b', 'MobEffects.MOVEMENT_SLOWDOWN'),
    (r'MobEffects\.NAUSEA\b', 'MobEffects.CONFUSION'),
    (r'MobEffects\.HASTE\b', 'MobEffects.DIG_SPEED'),
    (r'MobEffects\.MINING_FATIGUE\b', 'MobEffects.DIG_SLOWDOWN'),
    (r'MobEffects\.STRENGTH\b', 'MobEffects.DAMAGE_BOOST'),
    (r'MobEffects\.RESISTANCE\b', 'MobEffects.DAMAGE_RESISTANCE'),
    (r'MobEffects\.JUMP_BOOST\b', 'MobEffects.JUMP'),
    (r'MobEffects\.SPEED\b', 'MobEffects.MOVEMENT_SPEED'),
    (r'MobEffects\.INSTANT_HEALTH\b', 'MobEffects.HEAL'),
    (r'MobEffects\.INSTANT_DAMAGE\b', 'MobEffects.HARM'),
    (r'\.getMinY\(\)', '.getMinBuildHeight()'),
    (r'\.sendOverlayMessage\(([^;]*)\);', r'.displayClientMessage(\1, true);'),
    (r'SoundEvents\.CAMEL_HUSK_AMBIENT', 'SoundEvents.CAMEL_AMBIENT'),

    (r'public boolean hurtServer\(final ServerLevel (\w+), final DamageSource (\w+), final float (\w+)\) \{',
     r'public boolean hurt(final DamageSource \2, final float \3) {\n\t\tif (!(this.level() instanceof ServerLevel \1)) {\n\t\t\treturn super.hurt(\2, \3);\n\t\t}'),
    (r'\bhurtServer\(\s*(?:sl|level|sp\.level\(\)|\w+\.level\(\))\s*,\s*', 'hurt('),
    (r'protected void addAdditionalSaveData\(final ValueOutput out\) \{', 'public void addAdditionalSaveData(final CompoundTag tag) {\n\t\tfinal ValueOutput out = new ValueOutput(tag);'),
    (r'protected void readAdditionalSaveData\(final ValueInput in\) \{', 'public void readAdditionalSaveData(final CompoundTag tag) {\n\t\tfinal ValueInput in = new ValueInput(tag);'),
    (r'super\.addAdditionalSaveData\(out\)', 'super.addAdditionalSaveData(tag)'),
    (r'super\.readAdditionalSaveData\(in\)', 'super.readAdditionalSaveData(tag)'),
    (r'import net\.minecraft\.world\.level\.storage\.Value(Input|Output);', r'import es.animales.port.Value\1;'),
]


SILLA_CAMPO = """// ---- montura ----
	private boolean ensillado;

	public boolean isSaddled() { return this.ensillado; }

	@Override
	public void addAdditionalSaveData(final CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		tag.putBoolean("ensillado", this.ensillado);
	}

	@Override
	public void readAdditionalSaveData(final CompoundTag tag) {
		super.readAdditionalSaveData(tag);
		this.ensillado = tag.getBoolean("ensillado");
	}
"""

SILLA_PONER = """if (!this.isSaddled() && stack.is(net.minecraft.world.item.Items.SADDLE)) {
				if (!this.level().isClientSide()) {
					this.ensillado = true;
					if (!player.getAbilities().instabuild) {
						stack.shrink(1);
					}
					this.playSound(net.minecraft.sounds.SoundEvents.HORSE_SADDLE, 0.5F, 1.0F);
				}
				return InteractionResult.SUCCESS;
			}"""


def parche_silla(t):
    if 'EquipmentSlot.SADDLE' not in t:
        return t
    t = re.sub(r'\t@Override\n\tpublic boolean canUseSlot\(final EquipmentSlot slot\) \{.*?\n\t\}\n', '', t, count=1, flags=re.S)
    t = re.sub(r'if \(!this\.isSaddled\(\) && this\.isEquippableInSlot\(stack, EquipmentSlot\.SADDLE\)\) \{\n\t*return stack\.interactLivingEntity\(player, this, hand\);\n\t*\}', lambda m: SILLA_PONER, t, count=1)
    return t.replace('// ---- montura ----', SILLA_CAMPO, 1)


def portar_java(t):
    for a, b in REGLAS_REGEX:
        t = re.sub(a, b, t, flags=re.S)
    for nom in ('ValueInput', 'ValueOutput'):
        if nom in t and ('import es.animales.port.%s;' % nom) not in t and 'package es.animales.port' not in t:
            t = re.sub(r'(?m)^(package [^\n]+\n)', r'\1\nimport es.animales.port.%s;' % nom, t, count=1)
    t = parche_silla(t)
    t = '\n'.join(re.sub(r'\((\w+), \w+\) ->', r'(\1) ->', l) if 'NearestAttackableTargetGoal' in l else l for l in t.split('\n'))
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


def generar_etiqueta_agua(destj):
    """can_breathe_under_water: los animales acuáticos (en 1.21.1 no se puede sobreescribir canBreatheUnderwater)."""
    import json
    ids = []
    ent = open(os.path.join(destj, 'es', 'animales', 'ModEntities.java'), encoding='utf-8').read()
    ed = os.path.join(destj, 'es', 'animales', 'entity')
    for f in sorted(os.listdir(ed)):
        if not f.endswith('.java'):
            continue
        t = open(os.path.join(ed, f), encoding='utf-8').read()
        if re.search(r'boolean acuatico\(\) \{ return true; \}', t):
            c = f[:-5]
            if c == 'Pez':
                pz = open(os.path.join(destj, 'es', 'animales', 'ModPeces.java'), encoding='utf-8').read()
                ids += re.findall(r'pez\("(\w+)"', pz)
            else:
                ids += re.findall(r'animal\("(\w+)", %s::new' % c, ent)
    d = os.path.join(DEST, 'resources', 'data', 'minecraft', 'tags', 'entity_type')
    os.makedirs(d, exist_ok=True)
    json.dump({'replace': False, 'values': ['animales:' + i for i in ids]}, open(os.path.join(d, 'can_breathe_under_water.json'), 'w'), indent=1)
    print('acuáticos', len(ids))


SHIM_S = '''package es.animales.port;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

/** Da el sonido tanto si el juego lo guarda suelto como dentro de un Holder. */
public final class S {
	public static SoundEvent v(final SoundEvent s) { return s; }
	public static SoundEvent v(final Holder<SoundEvent> h) { return h.value(); }
}
'''


def generar_tratos(orig_res, destj):
    import json
    base = os.path.join(orig_res, 'data', 'animales')
    lineas = []
    for n in range(1, 6):
        ruta = os.path.join(base, 'tags', 'villager_trade', 'naturalista', 'level_%d.json' % n)
        ids = json.load(open(ruta))['values'] if os.path.isfile(ruta) else []
        lineas.append('\t\tcase %d -> java.util.List.of(' % n)
        trozos = []
        for i in ids:
            t = json.load(open(os.path.join(base, 'villager_trade', i.split(':')[1] + '.json')))
            trozos.append('\t\t\ttrato("%s", %d, "%s", %d, %d, %d, %sF)' % (
                t['wants']['id'], t['wants'].get('count', 1), t['gives']['id'], t['gives'].get('count', 1),
                t['max_uses'], t['xp'], t.get('reputation_discount', 0.05)))
        lineas.append(',\n'.join(trozos) + '),')
    codigo = '''package es.animales.port;

import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.BasicItemListing;

/** Intercambios del aldeano naturalista (generado desde los datos de la versión 26.3). */
public final class TratosNaturalista {
	private TratosNaturalista() {}

	private static VillagerTrades.ItemListing trato(final String pide, final int nPide, final String da, final int nDa, final int usos, final int xp, final float desc) {
		return new BasicItemListing(new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(pide)), nPide),
			new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(da)), nDa), usos, xp, desc);
	}

	public static List<VillagerTrades.ItemListing> nivel(final int n) {
		return switch (n) {
%s
			default -> List.of();
		};
	}
}
''' % '\n'.join(lineas)
    d = os.path.join(destj, 'es', 'animales', 'port')
    os.makedirs(d, exist_ok=True)
    open(os.path.join(d, 'TratosNaturalista.java'), 'w').write(codigo)


def parches_archivos(destj):
    parches.aplicar(destj)


def copiar_manuales(destj):
    raiz = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'manual')
    for r, _, fs in os.walk(raiz):
        for f in fs:
            rel = os.path.relpath(os.path.join(r, f), raiz)
            salida = os.path.join(destj, rel)
            os.makedirs(os.path.dirname(salida), exist_ok=True)
            shutil.copy(os.path.join(r, f), salida)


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
    open(os.path.join(shim, 'S.java'), 'w').write(SHIM_S)
    generar_etiqueta_agua(destj)
    generar_tratos(os.path.join(ORIG, 'main', 'resources'), destj)
    parches_archivos(destj)
    copiar_manuales(destj)
    print('java copiado')


if __name__ == '__main__':
    main()
