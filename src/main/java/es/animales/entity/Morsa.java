package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Morsa: neutral, enorme y perezosa. Vive en colonias en las playas frías, se tumba a dormir y ronca; si una es
 * atacada, toda la colonia se defiende a colmillazos. En el agua se mueve con soltura.
 */
public class Morsa extends AnimalBase {
	public static final int ESP_SIESTA = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.HOGLIN_HURT, SoundEvents.HOGLIN_DEATH, null, 0.55F, 0.0F);

	public Morsa(final EntityType<? extends Morsa> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.14)
			.add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.7).add(Attributes.ATTACK_KNOCKBACK, 1.2);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override protected boolean defiendeEnGrupo() { return true; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_SIESTA, 600, 500, m -> !m.isInWater(),
			m -> { if (m.tickCount % 60 == 0) m.playSound(SoundEvents.SNIFFER_IDLE, 0.8F, 0.4F); }));
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		net.minecraft.world.phys.Vec3 d = objetivo.position().subtract(this.position()).multiply(1, 0, 1).normalize().scale(0.8);
		objetivo.push(d.x, 0.2, d.z);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 2 && this.isInWater() ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int BRAMAR = 1, RASCARSE = 2, SACUDIR_CABEZA = 3, LIMPIARSE = 4, BOSTEZAR = 5, ABANICAR = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(BRAMAR, 80);
		} else if (dado >= 16 && dado < 32 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 32 && dado < 50 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(SACUDIR_CABEZA, 70);
		} else if (dado >= 50 && dado < 66 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(LIMPIARSE, 100);
		} else if (dado >= 66 && dado < 78 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(BOSTEZAR, 90);
		} else if (dado >= 78 && dado < 94 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(ABANICAR, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BRAMAR) {
			if (pasados % 18 == 6) {
				this.playSound(SoundEvents.HOGLIN_AMBIENT, 0.8F, 0.5F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 62 ? 1 : dado < 85 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.12 : this.variante() == 2 ? 0.92 : this.variante() == 3 ? 0.85 : 1.0;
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
