package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Tiburón martillo: nada en grupo y usa la cabeza como un detector de metales para encontrar rayas en la arena.
 */
public class TiburonMartillo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.5F, 0.0F);
	public static final int PLANEAR = 1, BARRER_EL_FONDO = 2, NADAR_DE_LADO = 3, ABRIR_LA_BOCA = 4, BALANCEO = 5;
	private int saciado = 1200;

	public TiburonMartillo(final EntityType<? extends TiburonMartillo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 36.0).add(Attributes.MOVEMENT_SPEED, 1.05).add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.FOLLOW_RANGE, 20.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 40, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && e.isInWater() && (e instanceof MantaRaya || e instanceof AbstractFish || e instanceof Pulpo)));
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 4800 + this.random.nextInt(4800);
			this.heal(8.0F);
		}
	}

	/** Mientras caza, la boca entreabierta. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.getTarget() != null ? 1.0F : 0.0F; }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(PLANEAR, 150);
		} else if (dado < 50) {
			this.empezarAccion(BARRER_EL_FONDO, 150);
		} else if (dado < 72) {
			this.empezarAccion(NADAR_DE_LADO, 140);
		} else if (dado < 84) {
			this.empezarAccion(ABRIR_LA_BOCA, 66);
		} else {
			this.empezarAccion(BALANCEO, 140);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.95; case 2 -> 1.12; case 3 -> 0.9; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.getTarget() != null && !this.getTarget().isInWater()) {
			this.setTarget(null);   // no sale del agua a perseguir a nadie
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
