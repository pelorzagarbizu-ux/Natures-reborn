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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Calamar gigante: agresivo, vive en el océano profundo y caza de noche. Atrapa con los tentáculos
 * (te frena y te arrastra) y, si le hieres, suelta una nube de tinta que ciega.
 */
public class CalamarGigante extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SQUID_AMBIENT, SoundEvents.SQUID_HURT, SoundEvents.SQUID_DEATH, null, 0.5F, 0.0F);
	private int recargaTinta;

	public CalamarGigante(final EntityType<? extends CalamarGigante> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 1.0)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 20.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected double velocidadAtaque() { return 1.3; }

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return objetivo.isInWater() && level.getSkyDarken() >= 4;
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2), this);
		Vec3 tiron = this.position().subtract(objetivo.position()).normalize().scale(0.6);
		objetivo.push(tiron.x, tiron.y, tiron.z);
		objetivo.hurt(this.damageSources().mobAttack(this), 0.0F);
	}

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		boolean r = super.hurt(source, damage);
		if (r && this.recargaTinta == 0) {
			this.recargaTinta = 200;
			this.playSound(SoundEvents.SQUID_SQUIRT, 1.5F, 0.6F);
			level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 0.5, this.getZ(), 120, 1.2, 1.2, 1.2, 0.05);
			for (Player p : level.getEntitiesOfClass(Player.class, new AABB(this.blockPosition()).inflate(5))) {
				p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80, 0), this);
			}
		}
		return r;
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.5 : this.variante() == 2 ? 0.75 : this.variante() == 3 ? 0.9 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.recargaTinta > 0) {
			this.recargaTinta--;
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ONDULAR_ALETAS = 1, ABRIR_BRAZOS = 2, CHORRO = 3, BARRER_TENTACULOS = 4, MIRAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.getTarget() == null) {
			this.empezarAccion(ONDULAR_ALETAS, 130);
		} else if (dado >= 26 && dado < 44 && this.getTarget() == null) {
			this.empezarAccion(ABRIR_BRAZOS, 110);
		} else if (dado >= 44 && dado < 60 && this.getTarget() == null) {
			this.empezarAccion(CHORRO, 70);
		} else if (dado >= 60 && dado < 78 && this.getTarget() == null) {
			this.empezarAccion(BARRER_TENTACULOS, 120);
		} else if (dado >= 78 && dado < 100 && this.getTarget() == null) {
			this.empezarAccion(MIRAR, 130);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 42 ? 0 : dado < 58 ? 1 : dado < 85 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.SALMON);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 ? (float) Math.min(1.0, this.getDeltaMovement().length() * 6) : 0.0F;
	}
}
