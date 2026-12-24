package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.QuietoGoal;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Salamandra de fuego: con sol no la verás. En cuanto caen cuatro gotas, sale de paseo.
 */
public class SalamandraFuego extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.FROG_HURT, SoundEvents.FROG_DEATH, null, 0.8F, 0.0F);
	public static final int MENEAR_COLA = 1, MASTICAR = 2, BANO_DE_LLUVIA = 3, LIMPIARSE = 4, ESTIRARSE = 5, TUMBARSE = 6;
	public static final int ESP_CHORRO = 0;
	private int chorro;
	private QuietoGoal escondite;

	public SalamandraFuego(final EntityType<? extends SalamandraFuego> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.13);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	public boolean escondida() { return this.escondite != null && this.escondite.activo(); }

	@Override
	protected void objetivosPropios() {
		this.escondite = new QuietoGoal(this, 40, 1600, () -> !this.level().isRaining());
		this.goalSelector.addGoal(4, this.escondite);
		this.goalSelector.addGoal(6, new net.minecraft.world.entity.ai.goal.RandomStrollGoal(this, 1.5, 50) {
			@Override public boolean canUse() { return SalamandraFuego.this.level().isRaining() && super.canUse(); }
		});
	}

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.escondida() ? 1.0F : 0.0F; }

	/** El chorrito de las glándulas: escuece. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive() && this.chorro <= 0 && source.getEntity() instanceof LivingEntity a && this.distanceToSqr(a) < 16) {
			this.chorro = 200;
			this.terminarAccion();
			this.animacionEspecial(ESP_CHORRO);
			this.playSound(SoundEvents.LLAMA_SPIT, 0.6F, 1.6F);
			a.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0), this);
			a.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 80, 0), this);
			Vec3 d = a.position().subtract(this.position()).scale(0.5);
			level.sendParticles(ParticleTypes.SPIT, this.getX() + d.x, this.getY() + 0.4, this.getZ() + d.z, 12, 0.2, 0.15, 0.2, 0.05);
		}
		return golpe;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(MENEAR_COLA, 100);
		} else if (dado < 34) {
			this.empezarAccion(MASTICAR, 100);
		} else if (dado < 56) {
			this.empezarAccion(BANO_DE_LLUVIA, 120);
		} else if (dado < 72) {
			this.empezarAccion(LIMPIARSE, 100);
		} else if (dado < 86) {
			this.empezarAccion(ESTIRARSE, 110);
		} else {
			this.empezarAccion(TUMBARSE, 140);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.chorro > 0) {
			this.chorro--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO);
	}
}
