package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

/**
 * Urraca: todo lo que brilla y esté por el suelo es suyo. Lo guarda en un escondite, siempre el mismo.
 */
public class Urraca extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.9F, 0.03F);
	public static final int ALISARSE = 1, GRAZNAR = 2, LADEAR_CABEZA = 3, BRINCOS = 4, SACUDIRSE = 5, PICOTEAR = 6;
	public static final int ESP_SALUDO = 0;
	private @Nullable BlockPos escondite;
	private int espera = 100;

	public Urraca(final EntityType<? extends Urraca> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.FLYING_SPEED, 0.55).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() || i == 2 && this.conBotin() ? 1.0F : 0.0F;
	}

	public static boolean brilla(final ItemStack s) {
		return s.is(Items.GOLD_NUGGET) || s.is(Items.IRON_NUGGET) || s.is(Items.GOLD_INGOT) || s.is(Items.IRON_INGOT) || s.is(Items.EMERALD) || s.is(Items.DIAMOND) || s.is(Items.AMETHYST_SHARD)
			|| s.is(Items.LAPIS_LAZULI) || s.is(Items.GLASS_BOTTLE) || s.is(Items.CLOCK) || s.is(Items.SPYGLASS) || s.is(Items.GLOWSTONE_DUST) || s.is(Items.QUARTZ) || s.is(Items.PRISMARINE_CRYSTALS);
	}

	public boolean conBotin() { return !this.botin().isEmpty(); }

	public ItemStack botin() { return this.getItemBySlot(EquipmentSlot.MAINHAND); }

	public @Nullable BlockPos escondite() { return this.escondite; }

	/** Para las pruebas: con los dedos largos. */
	public void impaciente() { this.espera = 0; }

	@Override
	protected void guardarPropio(final ValueOutput out) {
		if (this.escondite != null) {
			out.store("escondite", BlockPos.CODEC, this.escondite);
		}
	}

	@Override
	protected void leerPropio(final ValueInput in) { this.escondite = in.read("escondite", BlockPos.CODEC).orElse(null); }

	/** Coge una sola pieza; el resto del montón se queda. */
	public void robar(final ItemEntity e) {
		ItemStack uno = e.getItem().split(1);
		if (e.getItem().isEmpty()) {
			e.discard();
		}
		this.setItemSlot(EquipmentSlot.MAINHAND, uno);
		this.setGuaranteedDrop(EquipmentSlot.MAINHAND);
		this.playSound(SoundEvents.ITEM_PICKUP, 0.4F, 1.6F);
		this.llamar("voz", 0.8F);
	}

	/** Lo deja en el escondite, que no caduca. */
	public void guardar(final ServerLevel level) {
		ItemEntity e = new ItemEntity(level, this.getX(), this.getY() + 0.2, this.getZ(), this.botin().copy(), 0, 0.05, 0);
		e.setUnlimitedLifetime();
		e.setDefaultPickUpDelay();
		level.addFreshEntity(e);
		this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
		this.espera = 300 + this.random.nextInt(600);
		this.animacionEspecial(ESP_SALUDO);
	}

	/** Un rincón a mano: encima de unas hojas, un tronco o el suelo. */
	private BlockPos buscarEscondite() {
		for (int k = 0; k < 40; k++) {
			BlockPos p = this.blockPosition().offset(this.random.nextInt(25) - 12, this.random.nextInt(9) - 2, this.random.nextInt(25) - 12);
			if (this.level().getBlockState(p).isAir() && !this.level().getBlockState(p.below()).getCollisionShape(this.level(), p.below()).isEmpty() && this.blockPosition().distSqr(p) > 16) {
				return p;
			}
		}
		return this.blockPosition();
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(2, new EsconderGoal());
		this.goalSelector.addGoal(3, new RobarGoal());
	}

	private final class RobarGoal extends Goal {
		private @Nullable ItemEntity joya;
		private int ticks;

		RobarGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			Urraca yo = Urraca.this;
			if (yo.espera > 0 || yo.isBaby() || yo.conBotin() || yo.random.nextInt(reducedTickDelay(10)) != 0) {
				return false;
			}
			for (ItemEntity e : Util.cerca(yo, ItemEntity.class, 12)) {
				if (e.isAlive() && brilla(e.getItem()) && (yo.escondite == null || e.blockPosition().distSqr(yo.escondite) > 9)) {
					this.joya = e;
					this.ticks = 0;
					return true;
				}
			}
			yo.espera = 40;
			return false;
		}

		@Override public boolean canContinueToUse() { return this.joya != null && this.joya.isAlive() && this.ticks < 200 && !Urraca.this.conBotin(); }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			Urraca yo = Urraca.this;
			if (this.joya == null) {
				return;   // ya acabó; el objetivo se cierra en el siguiente repaso
			}
			if (this.ticks++ % 10 == 0) {
				yo.getNavigation().moveTo(this.joya, 1.2);
			}
			yo.getLookControl().setLookAt(this.joya);
			if (yo.distanceToSqr(this.joya) < 1.6) {
				yo.robar(this.joya);
				this.joya = null;
			}
		}

		@Override public void stop() { this.joya = null; }
	}

	private final class EsconderGoal extends Goal {
		private int ticks;

		EsconderGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override public boolean canUse() { return Urraca.this.conBotin(); }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void start() {
			this.ticks = 0;
			if (Urraca.this.escondite == null) {
				Urraca.this.escondite = Urraca.this.buscarEscondite();
			}
		}

		@Override
		public void tick() {
			Urraca yo = Urraca.this;
			BlockPos e = yo.escondite;
			if (this.ticks++ % 20 == 0) {
				yo.getNavigation().moveTo(e.getX() + 0.5, e.getY(), e.getZ() + 0.5, 1.3);
			}
			if (yo.blockPosition().distSqr(e) <= 2) {
				yo.guardar((ServerLevel) yo.level());
			} else if (this.ticks > 400) {   // no hay quien llegue: se muda
				yo.escondite = yo.blockPosition();
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 38) {
			this.empezarAccion(GRAZNAR, 74);
		} else if (dado < 60) {
			this.empezarAccion(LADEAR_CABEZA, 102);
		} else if (dado < 76) {
			this.empezarAccion(BRINCOS, 72);
		} else if (dado < 86) {
			this.empezarAccion(SACUDIRSE, 60);
		} else {
			this.empezarAccion(PICOTEAR, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == GRAZNAR && pasados == 6) {
			this.llamar("grito", 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 91 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.0; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.espera > 0) {
			this.espera--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO) || s.is(Items.SWEET_BERRIES);
	}
}
