package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * Mapache: neutral, curioso y ladronzuelo. Coge la comida que encuentra tirada, la lleva al agua, la "lava" entre
 * las manos y se la come. Se domestica con huevos; domesticado te trae los objetos que encuentra tirados cerca.
 */
public class Mapache extends AnimalBase {
	public static final int ESP_LAVAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.3F, 0.0F);
	private int lavando;

	public Mapache(final EntityType<? extends Mapache> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.27)
			.add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.EGG); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new RecogerGoal());
	}

	public ItemStack enBoca() { return this.getItemBySlot(EquipmentSlot.MAINHAND); }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 2 ? 1.05 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		ItemStack lleva = this.enBoca();
		if (lleva.isEmpty()) {
			return;
		}
		if (this.isTame()) {
			// domesticado: se lo entrega al dueño
			if (this.getOwner() instanceof LivingEntity d && this.distanceTo(d) < 2.0) {
				ItemEntity ie = new ItemEntity(level, d.getX(), d.getY() + 0.3, d.getZ(), lleva.copy());
				level.addFreshEntity(ie);
				this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
				this.playSound(SoundEvents.ITEM_PICKUP, 0.6F, 1.2F);
			} else if (this.getOwner() != null && this.getNavigation().isDone()) {
				this.getNavigation().moveTo(this.getOwner(), 1.2);
			}
			return;
		}
		boolean comida = lleva.has(DataComponents.FOOD);
		BlockPos agua = this.aguaCerca();
		if (comida && agua != null && this.lavando == 0) {
			this.lavando = 80;
			this.animacionEspecial(ESP_LAVAR);
		}
		if (this.lavando > 0) {
			this.getNavigation().stop();
			if (--this.lavando % 10 == 0) {
				level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 0.3, this.getZ(), 6, 0.2, 0.1, 0.2, 0.1);
				level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, lleva.getItem()), this.getX(), this.getY() + 0.5, this.getZ(), 3, 0.1, 0.1, 0.1, 0.05);
				this.playSound(SoundEvents.FOX_EAT, 0.6F, 1.3F);
			}
			if (this.lavando == 0) {
				this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
				this.heal(3.0F);
			}
		} else if (!comida && this.random.nextInt(400) == 0) {
			this.spawnAtLocation(lleva.copy());
			this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
		} else if (comida && agua == null && this.random.nextInt(600) == 0) {
			this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);   // se lo come sin lavar
			this.heal(2.0F);
		}
	}

	private @Nullable BlockPos aguaCerca() {
		BlockPos base = this.blockPosition();
		for (BlockPos p : BlockPos.betweenClosed(base.offset(-1, -1, -1), base.offset(1, 0, 1))) {
			if (this.level().getFluidState(p).isSource()) {
				return p.immutable();
			}
		}
		return null;
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.enBoca().isEmpty() ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, MIRAR_MANOS = 2, OLFATEAR = 3, RASCARSE = 4, SACUDIR_COLA = 5, ESTIRARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ERGUIRSE, 110);
		} else if (dado >= 20 && dado < 36 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(MIRAR_MANOS, 100);
		} else if (dado >= 36 && dado < 58 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado >= 58 && dado < 72 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 72 && dado < 88 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(SACUDIR_COLA, 90);
		} else if (dado >= 88 && dado < 100 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRARSE, 110);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ESTIRARSE) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.FOX_AMBIENT, 0.6F, 1.2F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 76 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.EGG) || s.is(Items.SWEET_BERRIES) || s.is(Items.APPLE);
	}

	/** Busca objetos tirados (salvaje: solo comida; domesticado: cualquiera) y los coge con la boca. */
	private class RecogerGoal extends Goal {
		private @Nullable ItemEntity objetivo;

		RecogerGoal() { this.setFlags(EnumSet.of(Flag.MOVE)); }

		@Override
		public boolean canUse() {
			Mapache m = Mapache.this;
			if (!m.enBoca().isEmpty() || m.isBaby() || m.isOrderedToSit() || m.random.nextInt(20) != 0) {
				return false;
			}
			for (ItemEntity ie : m.level().getEntitiesOfClass(ItemEntity.class, m.getBoundingBox().inflate(12),
					e -> !e.hasPickUpDelay() && (m.isTame() || e.getItem().has(DataComponents.FOOD)))) {
				this.objetivo = ie;
				return true;
			}
			return false;
		}

		@Override
		public void start() {
			Mapache.this.getNavigation().moveTo(this.objetivo, 1.2);
		}

		@Override
		public boolean canContinueToUse() {
			return this.objetivo != null && this.objetivo.isAlive() && Mapache.this.enBoca().isEmpty();
		}

		@Override
		public void tick() {
			if (Mapache.this.distanceTo(this.objetivo) < 1.3) {
				ItemStack st = this.objetivo.getItem();
				Mapache.this.setItemSlot(EquipmentSlot.MAINHAND, st.split(1));
				Mapache.this.setGuaranteedDrop(EquipmentSlot.MAINHAND);
				if (st.isEmpty()) {
					this.objetivo.discard();
				}
				Mapache.this.playSound(SoundEvents.ITEM_PICKUP, 0.5F, 1.4F);
				this.objetivo = null;
			} else if (Mapache.this.getNavigation().isDone()) {
				Mapache.this.getNavigation().moveTo(this.objetivo, 1.2);
			}
		}
	}
}
