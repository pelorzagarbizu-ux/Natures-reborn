package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Ave del paraíso: guarda un incendio bajo las alas y solo lo enciende para bailar.
 */
public class AveParaiso extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 1.0F, 0.03F);
	public static final int PICOTEAR = 1, ALISARSE = 2, LANZAR_BAYA = 3, ESTIRAR_ALA = 4, DORMIR = 5, PEINAR_EL_FUEGO = 6;
	public static final int ESP_BAILE = 0;
	private int baile, esperaBaile = 300;

	public AveParaiso(final EntityType<? extends AveParaiso> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() ? 1.0F : 0.0F;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(2, new BaileGoal());
	}

	public boolean bailando() { return this.baile > 0; }

	/** Toca función: de cara al público. */
	public void bailar(final Entity publico) {
		this.terminarAccion();
		this.getNavigation().stop();
		this.baile = 160;
		this.esperaBaile = 1600 + this.random.nextInt(2400);
		this.lookAt(publico, 360F, 30F);
		this.yBodyRot = this.getYRot();
		this.animacionEspecial(ESP_BAILE);
	}

	private final class BaileGoal extends Goal {
		BaileGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override public boolean canUse() { return AveParaiso.this.baile > 0 && AveParaiso.this.hurtTime == 0; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			AveParaiso yo = AveParaiso.this;
			yo.getNavigation().stop();
			int t = 160 - yo.baile;
			if (t == 12 || t == 92) {
				yo.llamar("grito", 1.0F);
			}
			if (yo.level() instanceof ServerLevel sl && t > 20 && t < 140 && t % 16 == 0) {
				yo.playSound(SoundEvents.PARROT_FLY, 0.3F, 1.5F);
				for (AveParaiso o : Util.cerca(yo, AveParaiso.class, 7)) {   // el público, embobado
					if (o != yo && !o.bailando()) {
						o.getNavigation().stop();
						o.getLookControl().setLookAt(yo);
						if (t == 128) {
							sl.sendParticles(ParticleTypes.HEART, o.getX(), o.getY() + 0.8, o.getZ(), 1, 0.2, 0.1, 0.2, 0);
						}
					}
				}
			}
			yo.baile--;
		}

		@Override public void stop() { AveParaiso.this.baile = 0; }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(PICOTEAR, 90);
		} else if (dado < 40) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 54) {
			this.empezarAccion(LANZAR_BAYA, 60);
		} else if (dado < 68) {
			this.empezarAccion(ESTIRAR_ALA, 70);
		} else if (dado < 78) {
			this.empezarAccion(DORMIR, 188);
		} else {
			this.empezarAccion(PEINAR_EL_FUEGO, 96);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.96; case 2 -> 1.0; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaBaile > 0) {
			this.esperaBaile--;
		} else if (this.tickCount % 20 == 0 && this.baile <= 0 && !this.isBaby() && this.onGround() && !this.isInWater()) {
			AveParaiso otra = null;
			for (AveParaiso o : Util.cerca(this, AveParaiso.class, 8)) {
				if (o != this && !o.isBaby() && !o.bailando()) {
					otra = o;
				}
			}
			Player p = level.getNearestPlayer(this, 7);
			if (otra != null) {
				this.bailar(otra);
			} else if (p != null && !p.isSpectator()) {
				this.bailar(p);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.GLOW_BERRIES) || s.is(Items.SWEET_BERRIES) || s.is(ModItems.GRILLO);
	}
}
