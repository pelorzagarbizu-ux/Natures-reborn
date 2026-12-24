package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Águila arpía: la reina de la selva. Caza monos y perezosos en las copas; a la gente solo le pone la cresta de punta.
 */
public class AguilaArpia extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.5F, 0.02F);
	public static final int PICOTEAR = 1, ESTIRAR_ALA = 2, VIGILAR = 3, DORMIR = 4, LUCIR_PENACHO = 5, ESTIRAR_ALAS = 6;
	public static final int ESP_CRESTA = 0;
	private int saciado = 1200, esperaCresta;

	public AguilaArpia(final EntityType<? extends AguilaArpia> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.24).add(Attributes.FLYING_SPEED, 0.62).add(Attributes.ATTACK_DAMAGE, 6.0).add(Attributes.FOLLOW_RANGE, 32.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }
	@Override protected double velocidadAtaque() { return 1.6; }

	/** 1: volando. 2: en picado. */
	@Override
	protected float objetivoValor(final int i) {
		boolean aire = !this.onGround() && !this.isInWater();
		return i == 1 && aire || i == 2 && aire && this.getTarget() != null && this.getDeltaMovement().y < -0.05 ? 1.0F : 0.0F;
	}

	/** Lo que hay en las copas. */
	public static boolean presa(final LivingEntity e) {
		return e instanceof TitiEmperador || e instanceof MonoNarigudo || e instanceof Lemur || e instanceof AyeAye || e instanceof Perezoso || e instanceof Gibon g && g.isBaby();
	}

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AnimalBase.class, 30, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && presa(e) && e instanceof AnimalBase a && !a.isTame()));
	}

	/** Para las pruebas: con hambre. */
	public void hambrienta() { this.saciado = 0; }

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) { this.llamar("grito", 1.0F); }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 6000 + this.random.nextInt(6000);
			this.heal(6.0F);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16) {
			this.empezarAccion(PICOTEAR, 120);
		} else if (dado < 32) {
			this.empezarAccion(ESTIRAR_ALA, 80);
		} else if (dado < 58) {
			this.empezarAccion(VIGILAR, 110);
		} else if (dado < 70) {
			this.empezarAccion(DORMIR, 190);
		} else if (dado < 88) {
			this.empezarAccion(LUCIR_PENACHO, 100);
		} else {
			this.empezarAccion(ESTIRAR_ALAS, 90);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.96; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.esperaCresta > 0) {
			this.esperaCresta--;
		} else if (this.tickCount % 10 == 0 && this.onGround() && this.getTarget() == null && !this.isBaby()) {
			Player p = level.getNearestPlayer(this, 4);
			if (p != null && !p.isSpectator() && !p.isShiftKeyDown()) {
				this.esperaCresta = 240;
				this.terminarAccion();
				this.lookAt(p, 360F, 30F);
				this.yBodyRot = this.getYRot();
				this.animacionEspecial(ESP_CRESTA);
				this.llamar("grito", 1.0F);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
