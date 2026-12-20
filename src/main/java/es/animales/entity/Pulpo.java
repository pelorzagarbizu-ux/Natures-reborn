package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Pulpo: neutral y listo. Vive en el agua, se camufla con el color del fondo y, si lo atacan, suelta una nube de
 * tinta que ciega al atacante y sale disparado. Cuando se enfada te enrosca y aprieta.
 */
public class Pulpo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SQUID_AMBIENT, SoundEvents.SQUID_HURT, SoundEvents.SQUID_DEATH, null, 1.2F, 0.0F);
	private int colorActual = 0xFFFFFF;
	private int tinta;

	public Pulpo(final EntityType<? extends Pulpo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.9)
			.add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.5 : this.variante() == 2 ? 0.6 : this.variante() == 3 ? 0.85 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tinta > 0) {
			this.tinta--;
		}
		if (this.tickCount % 5 == 0) {
			// enfadado recupera su rojo (sin teñir); tranquilo se mimetiza con el fondo
			int suelo = Util.colorSuelo(level, this.blockPosition().below());
			int obj = this.getTarget() != null || this.tinta > 0 ? 0xFFFFFF : mezclaBlanco(suelo);
			int r = paso((this.colorActual >> 16) & 255, (obj >> 16) & 255);
			int g = paso((this.colorActual >> 8) & 255, (obj >> 8) & 255);
			int b = paso(this.colorActual & 255, obj & 255);
			this.colorActual = r << 16 | g << 8 | b;
			// mezcla con su rojo natural para no perder del todo la forma
			this.ponerTinte(0xFF000000 | this.colorActual);
		}
	}

	private static int mezclaBlanco(final int c) {
		int r = 255 - (int) ((255 - ((c >> 16) & 255)) * 0.7), g = 255 - (int) ((255 - ((c >> 8) & 255)) * 0.7), b = 255 - (int) ((255 - (c & 255)) * 0.7);
		return r << 16 | g << 8 | b;
	}

	private static int paso(final int a, final int b) {
		return a + (int) Math.signum(b - a) * Math.max(1, Math.abs(b - a) / 4);
	}

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		boolean r = super.hurt(source, damage);
		if (r && this.tinta == 0 && this.isAlive()) {
			this.tinta = 100;
			this.playSound(SoundEvents.SQUID_SQUIRT, 1.0F, 1.0F);
			level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 0.4, this.getZ(), 60, 0.6, 0.6, 0.6, 0.05);
			if (source.getEntity() instanceof LivingEntity a) {
				a.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0), this);
				Vec3 huida = this.position().subtract(a.position()).normalize().scale(1.2);
				this.setDeltaMovement(huida);
			}
		}
		return r;
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), this);   // lo sujeta con los brazos
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ONDEAR = 1, ENROLLAR_PUNTAS = 2, PROPULSAR = 3, PALPAR = 4, MIRAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.getTarget() == null) {
			this.empezarAccion(ONDEAR, 140);
		} else if (dado >= 26 && dado < 44 && this.getTarget() == null) {
			this.empezarAccion(ENROLLAR_PUNTAS, 110);
		} else if (dado >= 44 && dado < 60 && this.getTarget() == null) {
			this.empezarAccion(PROPULSAR, 70);
		} else if (dado >= 60 && dado < 78 && this.getTarget() == null) {
			this.empezarAccion(PALPAR, 120);
		} else if (dado >= 78 && dado < 100 && this.getTarget() == null) {
			this.empezarAccion(MIRAR, 130);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 68 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.TROPICAL_FISH) || s.is(Items.COD);
	}
}
