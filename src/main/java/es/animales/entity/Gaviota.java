package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Gaviota: si te ve con comida en la mano, baja, te la quita y se ríe de ti. Agáchate y no te robará.
 */
public class Gaviota extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.8F, 0.05F);
	public static final int ALISARSE = 1, PICOTEAR = 2, CARCAJADA = 3, BAILE_DE_LA_LLUVIA = 4, SACUDIR_PLUMAS = 5, DORMIR = 6;
	private ItemStack botin = ItemStack.EMPTY;
	private int comiendo;

	public Gaviota(final EntityType<? extends Gaviota> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.6).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return !this.subidoAlDueno(); }

	@Override
	protected float objetivoValor(final int i) {
		boolean suelto = !this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose() && !this.agarrado() && !this.isInWater();
		return i == 1 && suelto || i == 2 && !this.botin.isEmpty() && this.onGround() ? 1.0F : 0.0F;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(3, new RoboGoal());
	}

	public ItemStack botin() { return this.botin; }

	private void soltar(final ServerLevel level) {
		if (!this.botin.isEmpty()) {
			this.spawnAtLocation(level, this.botin);
			this.botin = ItemStack.EMPTY;
		}
	}

	/** Le quita una pieza de comida de la mano. */
	public boolean robar(final Player p) {
		ItemStack mano = p.getMainHandItem();
		if (!mano.has(DataComponents.FOOD) || !this.botin.isEmpty()) {
			return false;
		}
		this.botin = mano.split(1);
		this.comiendo = 160;
		this.level().broadcastEntityEvent(this, EVENTO_ATAQUE);
		this.llamar("grito", 1.0F);
		return true;
	}

	/** Si le das un golpe, suelta lo robado. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe) {
			this.soltar(level);
		}
		return golpe;
	}

	private final class RoboGoal extends Goal {
		private @Nullable Player victima;
		private int ticks, espera = 400;

		RoboGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		private boolean tienta(final Player p) {
			return !p.isSpectator() && !p.isCreative() && !p.isShiftKeyDown() && p.getMainHandItem().has(DataComponents.FOOD);
		}

		@Override
		public boolean canUse() {
			Gaviota yo = Gaviota.this;
			if (yo.tickCount < this.espera || yo.isBaby() || !yo.botin.isEmpty() || yo.random.nextInt(reducedTickDelay(80)) != 0) {
				return false;
			}
			this.victima = yo.level().getNearestPlayer(yo, 14);
			return this.victima != null && this.tienta(this.victima);
		}

		@Override public void start() { this.ticks = 0; Gaviota.this.terminarAccion(); }

		@Override
		public boolean canContinueToUse() {
			return this.victima != null && this.victima.isAlive() && this.tienta(this.victima) && this.ticks < 200 && Gaviota.this.botin.isEmpty() && Gaviota.this.hurtTime == 0;
		}

		@Override
		public void tick() {
			Gaviota yo = Gaviota.this;
			this.ticks += 2;
			yo.getLookControl().setLookAt(this.victima, 30F, 30F);
			if (yo.distanceToSqr(this.victima.getX(), this.victima.getEyeY(), this.victima.getZ()) < 2.6) {
				if (yo.robar(this.victima)) {
					Vec3 d = yo.position().subtract(this.victima.position()).multiply(1, 0, 1);
					d = d.lengthSqr() < 0.01 ? new Vec3(1, 0, 0) : d.normalize();
					yo.getNavigation().moveTo(yo.getX() + d.x * 14, yo.getY() + 5, yo.getZ() + d.z * 14, 1.6);
				}
			} else if (this.ticks % 10 == 2) {
				yo.getNavigation().moveTo(this.victima.getX(), this.victima.getEyeY(), this.victima.getZ(), 1.4);
			}
		}

		@Override
		public void stop() {
			this.victima = null;
			this.espera = Gaviota.this.tickCount + 1800 + Gaviota.this.random.nextInt(1800);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 36) {
			this.empezarAccion(PICOTEAR, 90);
		} else if (dado < 54) {
			this.empezarAccion(CARCAJADA, 96);
		} else if (dado < 72) {
			this.empezarAccion(BAILE_DE_LA_LLUVIA, 96);
		} else if (dado < 84) {
			this.empezarAccion(SACUDIR_PLUMAS, 60);
		} else {
			this.empezarAccion(DORMIR, 188);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CARCAJADA && pasados == 28) {
			this.llamar("grito", 0.9F);
		}
		if (accion == BAILE_DE_LA_LLUVIA && pasados == 90 && this.random.nextInt(6) == 0 && level.getBlockState(this.blockPosition().below()).is(BlockTags.DIRT)) {
			this.spawnAtLocation(level, new ItemStack(ModItems.GUSANO));   // funciona de verdad
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.08; case 2 -> 0.95; case 3 -> 0.85; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.comiendo > 0 && --this.comiendo % 12 == 0 && this.onGround() && !this.botin.isEmpty()) {
			level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, this.botin.getItem()), this.getX() + this.getLookAngle().x * 0.4, this.getEyeY(), this.getZ() + this.getLookAngle().z * 0.4, 4, 0.05, 0.05, 0.05, 0.03);
			this.playSound(SoundEvents.PARROT_EAT, 0.5F, 0.9F);
		}
		if (this.comiendo == 1) {
			this.botin = ItemStack.EMPTY;
			this.heal(4.0F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES) || s.is(Items.BREAD);
	}
}
