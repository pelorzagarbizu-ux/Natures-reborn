package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Dik-dik: un antílope del tamaño de una liebre que se empareja de por vida. Donde va uno, va el otro.
 */
public class DikDik extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, null, 1.6F, 0.03F);
	public static final int ZIK_ZIK = 1, VIGILAR = 2, RUMIAR = 3, RASCARSE = 4, MARCAR = 5, ESTIRARSE = 6;
	private @Nullable DikDik pareja;
	private int esperaAviso, espanto;

	public DikDik(final EntityType<? extends DikDik> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 2.0; }

	public @Nullable DikDik pareja() { return this.pareja != null && this.pareja.isAlive() && !this.pareja.isRemoved() ? this.pareja : null; }

	public boolean espantado() { return this.espanto > 0; }

	/** Para toda la vida: los dos se eligen a la vez. */
	private void emparejar() {
		if (this.pareja() != null || this.isBaby()) {
			return;
		}
		for (DikDik o : Util.cerca(this, DikDik.class, 12)) {
			if (o != this && !o.isBaby() && o.pareja() == null) {
				this.pareja = o;
				o.pareja = this;
				return;
			}
		}
	}

	/** «¡Zik-zik!» Y los dos salen corriendo. */
	public void avisar(final Vec3 peligro) {
		this.esperaAviso = 200;
		this.llamar("grito", 1.0F);
		this.huirDe(peligro);
		if (this.pareja() != null) {
			this.pareja.esperaAviso = 200;
			this.pareja.huirDe(peligro);
		}
	}

	private void huirDe(final Vec3 peligro) {
		this.terminarAccion();
		this.espanto = 60;
		Vec3 p = DefaultRandomPos.getPosAway(this, 12, 5, peligro);
		if (p != null) {
			this.getNavigation().moveTo(p.x, p.y, p.z, this.velocidadHuida());
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive()) {
			this.avisar(source.getSourcePosition() != null ? source.getSourcePosition() : this.position());
		}
		return golpe;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new JuntosGoal());
	}

	/** No se separa más de unos pasos de su pareja. */
	private final class JuntosGoal extends Goal {
		JuntosGoal() { this.setFlags(EnumSet.of(Flag.MOVE)); }

		@Override public boolean canUse() { return DikDik.this.pareja() != null && DikDik.this.accion() == 0 && DikDik.this.distanceToSqr(DikDik.this.pareja) > 16; }
		@Override public boolean canContinueToUse() { return DikDik.this.pareja() != null && DikDik.this.distanceToSqr(DikDik.this.pareja) > 4; }

		@Override
		public void tick() {
			if (DikDik.this.tickCount % 10 == 0 || DikDik.this.getNavigation().isDone()) {
				DikDik.this.getNavigation().moveTo(DikDik.this.pareja, DikDik.this.distanceToSqr(DikDik.this.pareja) > 64 ? 1.7 : 1.2);
			}
		}

		@Override public void stop() { DikDik.this.getNavigation().stop(); }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ZIK_ZIK, 70);
		} else if (dado < 40) {
			this.empezarAccion(VIGILAR, 100);
		} else if (dado < 58) {
			this.empezarAccion(RUMIAR, 200);
		} else if (dado < 72) {
			this.empezarAccion(RASCARSE, 80);
		} else if (dado < 90) {
			this.empezarAccion(MARCAR, 86);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ZIK_ZIK && (pasados == 10 || pasados == 40)) {
			this.llamar("voz", 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.08; case 3 -> 0.94; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaAviso > 0) {
			this.esperaAviso--;
		}
		if (this.espanto > 0) {
			this.espanto--;
		}
		if (this.tickCount % 40 == 0) {
			this.emparejar();
		}
		if (this.tickCount % 10 == 0 && this.esperaAviso == 0) {
			Player p = level.getNearestPlayer(this, 6);
			if (p != null && !p.isSpectator() && !p.isShiftKeyDown() && !this.isFood(p.getMainHandItem())) {
				this.avisar(p.position());
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES) || s.is(Items.SWEET_BERRIES);
	}
}
