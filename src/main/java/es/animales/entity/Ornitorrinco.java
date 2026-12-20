package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Ornitorrinco: neutral, anfibio y tímido. Bucea hurgando el fondo con el pico. Si lo golpeas cuerpo a cuerpo,
 * te clava el espolón venenoso de las patas traseras. Suele vivir cerca de las presas de castor.
 */
public class Ornitorrinco extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.55F, 0.0F);

	public Ornitorrinco(final EntityType<? extends Ornitorrinco> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 2.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		Entity a = source.getEntity();
		if (a instanceof LivingEntity vivo && a == source.getDirectEntity() && vivo != this) {
			vivo.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 1), this);   // espolón
		}
		return super.hurt(source, damage);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0), this);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.isInWater() ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int HURGAR = 1, LIMPIARSE = 2, GOLPEAR_COLA = 3, ESTIRARSE = 4, OLFATEAR = 5, SACUDIRSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(HURGAR, 110);
		} else if (dado >= 22 && dado < 40 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(LIMPIARSE, 100);
		} else if (dado >= 40 && dado < 54 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(GOLPEAR_COLA, 80);
		} else if (dado >= 54 && dado < 68 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(ESTIRARSE, 110);
		} else if (dado >= 68 && dado < 88 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 88 && dado < 102 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(SACUDIRSE, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 68 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.12 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO);
	}
}
