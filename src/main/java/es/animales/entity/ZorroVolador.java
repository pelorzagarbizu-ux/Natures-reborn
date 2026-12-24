package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

/**
 * Zorro volador: el murciélago más grande y el más inofensivo. Duerme en los árboles envuelto en sus alas y de noche sale a por fruta.
 */
public class ZorroVolador extends MurcielagoBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.BAT_AMBIENT, SoundEvents.BAT_HURT, SoundEvents.BAT_DEATH, null, 0.8F, 0.03F);
	public static final int ORIENTAR_OREJAS = 1, CHUPAR_FRUTA = 2, ENVOLVERSE = 3, ESTIRAR_ALA = 4, ASEARSE = 5, CHILLAR = 6;

	public ZorroVolador(final EntityType<? extends ZorroVolador> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.1).add(Attributes.FLYING_SPEED, 0.55).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.GLOW_BERRIES) || s.is(Items.MELON_SLICE); }
	@Override public boolean enHojas() { return true; }

	private static boolean fruta(final ItemStack s) {
		return s.is(Items.APPLE) || s.is(Items.MELON_SLICE) || s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES) || s.is(Items.CHORUS_FRUIT);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(3, new FrutaGoal());
	}

	/** Se come una pieza y escupe las semillas: a veces brota algo debajo. */
	public void comerFruta(final ServerLevel level, final ItemEntity e) {
		ItemStack s = e.getItem();
		level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, s.getItem()), e.getX(), e.getY() + 0.2, e.getZ(), 10, 0.15, 0.1, 0.15, 0.05);
		boolean bayas = s.is(Items.SWEET_BERRIES);
		s.shrink(1);
		if (s.isEmpty()) {
			e.discard();
		} else {
			e.setItem(s);
		}
		this.playSound(SoundEvents.GENERIC_EAT.value(), 0.6F, 1.2F);
		this.heal(3.0F);
		BlockPos p = this.blockPosition();
		BlockState brote = (bayas ? Blocks.SWEET_BERRY_BUSH : Blocks.OAK_SAPLING).defaultBlockState();
		if (this.random.nextInt(4) == 0 && Util.griefing(level) && level.getBlockState(p).isAir() && brote.canSurvive(level, p)) {
			level.setBlockAndUpdate(p, brote);
			level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.3, this.getZ(), 6, 0.3, 0.3, 0.3, 0);
		}
	}

	/** Huele la fruta que haya por el suelo y baja a por ella. */
	private final class FrutaGoal extends Goal {
		private @Nullable ItemEntity fruta;
		private int ticks;

		FrutaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			ZorroVolador yo = ZorroVolador.this;
			if (yo.isOrderedToSit() || yo.colgado() || yo.random.nextInt(reducedTickDelay(10)) != 0) {
				return false;
			}
			for (ItemEntity e : Util.cerca(yo, ItemEntity.class, 12)) {
				if (e.isAlive() && fruta(e.getItem())) {
					this.fruta = e;
					this.ticks = 0;
					return true;
				}
			}
			return false;
		}

		@Override public boolean canContinueToUse() { return this.fruta != null && this.fruta.isAlive() && this.ticks < 200; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			ZorroVolador yo = ZorroVolador.this;
			if (this.fruta == null) {
				return;   // ya acabó; el objetivo se cierra en el siguiente repaso
			}
			if (this.ticks++ % 10 == 0) {
				yo.getNavigation().moveTo(this.fruta, 1.1);
			}
			yo.getLookControl().setLookAt(this.fruta);
			if (yo.distanceToSqr(this.fruta) < 1.7) {
				yo.comerFruta((ServerLevel) yo.level(), this.fruta);
				yo.getNavigation().stop();
				if (yo.onGround()) {
					yo.empezarAccion(CHUPAR_FRUTA, 110);
				}
				this.fruta = null;
			}
		}

		@Override public void stop() { this.fruta = null; }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ORIENTAR_OREJAS, 90);
		} else if (dado < 38) {
			this.empezarAccion(CHUPAR_FRUTA, 110);
		} else if (dado < 56) {
			this.empezarAccion(ENVOLVERSE, 150);
		} else if (dado < 72) {
			this.empezarAccion(ESTIRAR_ALA, 100);
		} else if (dado < 88) {
			this.empezarAccion(ASEARSE, 100);
		} else {
			this.empezarAccion(CHILLAR, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CHILLAR && pasados == 8) {
			this.llamar("voz", 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.92; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return fruta(s);
	}
}
