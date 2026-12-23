package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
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
 * Grulla coronada: baila en pareja con reverencias y brincos. Si saltas a su lado, baila contigo.
 */
public class GrullaCoronada extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.5F, 0.06F);
	public static final int ASEARSE = 1, ESTIRAR_ALAS = 2, UNA_PATA = 3, PICOTEAR = 4, TROMPETEAR = 5, SACUDIRSE = 6;
	public static final int ESP_BAILE = 0;
	private int baile, esperaBaile = 400;

	public GrullaCoronada(final EntityType<? extends GrullaCoronada> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.24).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(2, new BaileGoal());
	}

	public boolean bailando() { return this.baile > 0; }

	/** Empieza a bailar mirando a su pareja. */
	public void bailar(final Entity pareja) {
		this.terminarAccion();
		this.getNavigation().stop();
		this.baile = 160;
		this.esperaBaile = 2400 + this.random.nextInt(2400);
		this.lookAt(pareja, 360F, 30F);
		this.yBodyRot = this.getYRot();
		this.animacionEspecial(ESP_BAILE);
	}

	/** Quietecita mientras dura el baile. */
	private final class BaileGoal extends Goal {
		BaileGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override public boolean canUse() { return GrullaCoronada.this.baile > 0 && GrullaCoronada.this.hurtTime == 0; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			GrullaCoronada yo = GrullaCoronada.this;
			yo.getNavigation().stop();
			int t = 160 - yo.baile;
			if (t == 38 || t == 100) {
				yo.playSound(SoundEvents.PARROT_FLY, 0.5F, 0.7F);
			}
			if (t == 40) {
				yo.llamar("voz", 0.9F);
			}
			yo.baile--;
		}

		@Override public void stop() { GrullaCoronada.this.baile = 0; }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(ASEARSE, 120);
		} else if (dado < 34) {
			this.empezarAccion(ESTIRAR_ALAS, 110);
		} else if (dado < 52) {
			this.empezarAccion(UNA_PATA, 180);
		} else if (dado < 74) {
			this.empezarAccion(PICOTEAR, 110);
		} else if (dado < 88) {
			this.empezarAccion(TROMPETEAR, 90);
		} else {
			this.empezarAccion(SACUDIRSE, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == TROMPETEAR && pasados == 5) {
			this.llamar("grito", 1.0F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.96; case 3 -> 1.03; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaBaile > 0) {
			this.esperaBaile--;
		}
		if (this.tickCount % 5 == 0 && this.baile <= 0 && !this.isBaby() && this.getTarget() == null && this.onGround() && !this.isInWater()) {
			Player p = level.getNearestPlayer(this, 5);
			if (p != null && !p.isSpectator() && !p.onGround() && p.getDeltaMovement().y > 0.1 && this.esperaBaile < 2200) {   // alguien da saltos: se apunta
				this.bailar(p);
			} else if (this.esperaBaile <= 0) {
				for (GrullaCoronada o : Util.cerca(this, GrullaCoronada.class, 5)) {
					if (!o.isBaby() && !o.bailando() && o.onGround() && o.getTarget() == null && !o.isInWater()) {
						this.bailar(o);
						o.bailar(this);
						break;
					}
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT_SEEDS) || s.is(ModItems.GRILLO);
	}
}
