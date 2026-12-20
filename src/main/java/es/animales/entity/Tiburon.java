package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Tiburón blanco: agresivo, solo vive en el agua (fuera se ahoga). Patrulla el océano profundo y ataca a quien
 * nade cerca y a los peces; huele la sangre: va a por los que tienen poca vida desde más lejos.
 */
public class Tiburon extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.5F, 0.0F);

	public Tiburon(final EntityType<? extends Tiburon> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 45.0).add(Attributes.MOVEMENT_SPEED, 1.1)
			.add(Attributes.ATTACK_DAMAGE, 9.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected double velocidadAtaque() { return 1.6; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractFish.class, 40, true, false, null));
	}

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		double alcance = objetivo.getHealth() < objetivo.getMaxHealth() * 0.5F ? 20 : 10;
		return objetivo.isInWater() && this.distanceTo(objetivo) < alcance;
	}

	@Override
	public void tick() {
		super.tick();
		if (!this.level().isClientSide() && this.getTarget() != null && !this.getTarget().isInWater()) {
			this.setTarget(null);   // no sale del agua a perseguir
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 2 && (this.getTarget() != null || this.isAggressive()) ? 1.0F : 0.0F;   // mandíbula abierta
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ABRIR_BOCA = 1, BARRIDO = 2, PLANEAR = 3, SACUDIR = 4, CABECEO = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20 && this.isInWater()) {
			this.empezarAccion(ABRIR_BOCA, 80);
		} else if (dado >= 20 && dado < 44 && this.isInWater()) {
			this.empezarAccion(BARRIDO, 120);
		} else if (dado >= 44 && dado < 64 && this.isInWater()) {
			this.empezarAccion(PLANEAR, 160);
		} else if (dado >= 64 && dado < 78 && this.isInWater()) {
			this.empezarAccion(SACUDIR, 50);
		} else if (dado >= 78 && dado < 96 && this.isInWater()) {
			this.empezarAccion(CABECEO, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 38 ? 0 : dado < 65 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 2 ? 0.9 : this.variante() == 3 ? 1.5 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.SALMON);
	}
}
