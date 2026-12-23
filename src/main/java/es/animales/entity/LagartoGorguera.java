package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Lagarto de gorguera: si se asusta abre el paraguas del cuello, sisea y, cuando ve que no cuela, huye a dos patas.
 */
public class LagartoGorguera extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH, null, 1.6F, 0.05F);
	public static final int AGITAR_COLA = 1, CABECEAR = 2, OTEAR = 3, VENTILAR_GORGUERA = 4, ESTIRARSE = 5, TUMBARSE = 6;
	public static final int ESP_GORGUERA = 0;
	private boolean aDosPatas;

	public LagartoGorguera(final EntityType<? extends LagartoGorguera> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.28);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.9; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new SustoGoal());
	}

	@Override
	protected float objetivoValor(final int i) {
		boolean huye = this.getDeltaMovement().horizontalDistanceSqr() > 0.002 && this.getMoveControl().getSpeedModifier() > 1.4;
		return i == 1 && (this.aDosPatas || huye) ? 1.0F : 0.0F;
	}

	private boolean asusta(final LivingEntity e) {
		if (e instanceof Player p) {
			return !p.isSpectator() && !p.isShiftKeyDown() && !this.isFood(p.getMainHandItem());
		}
		return e instanceof AnimalBase a && !(a instanceof LagartoGorguera) && a.caracter() == Caracter.AGRESIVO && !a.isBaby() && !a.isTame();
	}

	/** Primero el farol (gorguera abierta, plantado) y después, la carrera. */
	private final class SustoGoal extends Goal {
		private @Nullable LivingEntity de;
		private int ticks, espera;

		SustoGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			LagartoGorguera yo = LagartoGorguera.this;
			if (yo.tickCount < this.espera || !yo.onGround() || yo.random.nextInt(reducedTickDelay(6)) != 0) {
				return false;
			}
			this.de = null;
			for (LivingEntity e : Util.cerca(yo, LivingEntity.class, 5)) {
				if (yo.asusta(e)) {
					this.de = e;
					return true;
				}
			}
			return false;
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void start() {
			this.ticks = 0;
			LagartoGorguera.this.getNavigation().stop();
			LagartoGorguera.this.terminarAccion();
			LagartoGorguera.this.animacionEspecial(ESP_GORGUERA);
		}

		@Override
		public boolean canContinueToUse() {
			return this.ticks < 46 || this.ticks < 150 && !LagartoGorguera.this.getNavigation().isDone();
		}

		@Override
		public void tick() {
			LagartoGorguera yo = LagartoGorguera.this;
			this.ticks++;
			if (this.ticks < 44) {
				yo.getNavigation().stop();
				yo.getLookControl().setLookAt(this.de, 30F, 30F);
				if (this.ticks == 6) {
					yo.llamar("grito", 0.9F);
					yo.playSound(SoundEvents.ARMOR_EQUIP_LEATHER.value(), 0.5F, 1.6F);
					for (Mob m : Util.cerca(yo, Mob.class, 10)) {   // el farol funciona: pierden el interés
						if (m.getTarget() == yo) {
							m.setTarget(null);
						}
					}
				}
			} else if (this.ticks == 44) {
				Vec3 lejos = DefaultRandomPos.getPosAway(yo, 16, 5, this.de.position());
				if (lejos != null) {
					yo.getNavigation().moveTo(lejos.x, lejos.y, lejos.z, 1.9);
					yo.aDosPatas = true;
				}
			}
		}

		@Override
		public void stop() {
			LagartoGorguera.this.aDosPatas = false;
			this.espera = LagartoGorguera.this.tickCount + 120;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16) {
			this.empezarAccion(AGITAR_COLA, 100);
		} else if (dado < 36) {
			this.empezarAccion(CABECEAR, 100);
		} else if (dado < 56) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado < 74) {
			this.empezarAccion(VENTILAR_GORGUERA, 90);
		} else if (dado < 86) {
			this.empezarAccion(ESTIRARSE, 110);
		} else {
			this.empezarAccion(TUMBARSE, 200);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.95; case 2 -> 1.08; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
