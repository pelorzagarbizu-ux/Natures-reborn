package es.animales.entity;

import es.animales.entity.ai.PosarseGoal;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Polilla luna: gigante y verde. Duerme de día con las alas juntas y de noche da vueltas a cualquier luz que encuentre.
 */
public class PolillaLuna extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.AZALEA_LEAVES_HIT, SoundEvents.AZALEA_LEAVES_BREAK, null, 1.4F, 0.0F);
	public static final int LUCIR_ALAS = 1, OLER_LA_NOCHE = 2, LIMPIAR_ANTENA = 3, TOMAR_EL_FRESCO = 4, TIRITAR = 5, DORMIR = 6;
	private @Nullable BlockPos luz;
	private int espera = 40;

	public PolillaLuna(final EntityType<? extends PolillaLuna> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 5.0).add(Attributes.MOVEMENT_SPEED, 0.12).add(Attributes.FLYING_SPEED, 0.4).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && !this.onGround() && !this.posado() && !this.isInWater() ? 1.0F : 0.0F; }

	/** La luz que la tiene hipnotizada, si hay alguna. */
	public @Nullable BlockPos luz() { return this.luz; }

	private static boolean tronco(final Level nivel, final BlockPos p) { return nivel.getBlockState(p).is(BlockTags.LOGS) || nivel.getBlockState(p).is(BlockTags.LEAVES); }
	private static boolean brilla(final Level nivel, final BlockPos p) { return nivel.getBlockState(p).getLightEmission() >= 10 && nivel.getFluidState(p).isEmpty(); }

	/** Para las pruebas: que mire si hay luces alrededor. */
	public void buscarLuz() {
		this.luz = null;
		double mejor = Double.MAX_VALUE;
		BlockPos yo = this.blockPosition();
		for (BlockPos p : BlockPos.betweenClosed(yo.offset(-12, -8, -12), yo.offset(12, 6, 12))) {
			double d = p.distSqr(yo);
			if (d < mejor && brilla(this.level(), p)) {
				mejor = d;
				this.luz = p.immutable();
			}
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(3, new LuzGoal());
		this.goalSelector.addGoal(4, new PosarseGoal(this, 30, false, (l, p) -> l.isBrightOutside() && tronco(l, p)));
		this.goalSelector.addGoal(5, new PosarseGoal(this, 400, true, PolillaLuna::tronco));
	}

	/** Vueltas y más vueltas a la farola, subiendo y bajando. */
	private final class LuzGoal extends Goal {
		private int ticks;
		private float vuelta;

		LuzGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override public boolean canUse() { return PolillaLuna.this.luz != null && !PolillaLuna.this.posado() && !PolillaLuna.this.isInWater(); }
		@Override public boolean canContinueToUse() { return this.canUse() && this.ticks < 1200 && PolillaLuna.this.hurtTime == 0; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void start() {
			this.ticks = 0;
			this.vuelta = PolillaLuna.this.random.nextFloat() * Mth.TWO_PI;
			PolillaLuna.this.terminarAccion();
			PolillaLuna.this.getNavigation().stop();
		}

		@Override
		public void tick() {
			PolillaLuna yo = PolillaLuna.this;
			if (yo.luz == null) {
				return;
			}
			this.ticks++;
			this.vuelta += 0.07F;
			double r = 1.5 + 0.5 * Math.sin(this.ticks * 0.031);
			Vec3 meta = Vec3.atCenterOf(yo.luz).add(Math.cos(this.vuelta) * r, 0.7 + 0.5 * Math.sin(this.ticks * 0.053), Math.sin(this.vuelta) * r);
			Vec3 v = meta.subtract(yo.position());
			double l = Math.max(0.01, v.length());
			yo.setNoGravity(true);
			yo.setDeltaMovement(yo.getDeltaMovement().scale(0.75).add(v.scale(Math.min(0.055, l * 0.12) / l)));
			Vec3 m = yo.getDeltaMovement();
			if (m.horizontalDistanceSqr() > 0.0004) {
				yo.setYRot(Mth.rotLerp(0.3F, yo.getYRot(), (float) (Mth.atan2(m.z, m.x) * Mth.RAD_TO_DEG) - 90F));
				yo.yBodyRot = yo.getYRot();
			}
			if (this.ticks % 20 == 0 && !brilla(yo.level(), yo.luz)) {   // alguien la ha apagado
				yo.luz = null;
			}
		}

		@Override
		public void stop() {
			PolillaLuna.this.setNoGravity(false);
			PolillaLuna.this.luz = null;
			PolillaLuna.this.espera = 300 + PolillaLuna.this.random.nextInt(600);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(LUCIR_ALAS, 120);
		} else if (dado < 48) {
			this.empezarAccion(OLER_LA_NOCHE, 100);
		} else if (dado < 64) {
			this.empezarAccion(LIMPIAR_ANTENA, 100);
		} else if (dado < 78) {
			this.empezarAccion(TOMAR_EL_FRESCO, 160);
		} else if (dado < 88) {
			this.empezarAccion(TIRITAR, 64);
		} else {
			this.empezarAccion(DORMIR, 170);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.95; case 2 -> 1.05; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.luz == null && --this.espera <= 0) {
			this.espera = 200;
			if (!level.isBrightOutside() && !this.posado()) {
				this.buscarLuz();
			}
		}
		if (!this.onGround() && !this.posado() && !this.isInWater() && this.luz == null && this.tickCount % 9 == 0) {
			this.setDeltaMovement(this.getDeltaMovement().add((this.random.nextDouble() - 0.5) * 0.08, (this.random.nextDouble() - 0.42) * 0.08, (this.random.nextDouble() - 0.5) * 0.08));
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SUGAR) || s.is(ItemTags.LEAVES);
	}
}
