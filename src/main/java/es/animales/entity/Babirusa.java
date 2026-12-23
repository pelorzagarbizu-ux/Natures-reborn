package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

/**
 * Babirusa: los colmillos de arriba le salen por encima del morro. Los machos no se embisten: se ponen de pie y boxean.
 */
public class Babirusa extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.HOGLIN_AMBIENT, SoundEvents.HOGLIN_HURT, SoundEvents.HOGLIN_DEATH, null, 0.6F, 0.1F);
	public static final int REVOLCARSE = 1, SIESTA = 2, ROZARSE = 3, HUSMEAR = 4, RASCARSE = 5, ESTIRARSE = 6;
	public static final int ESP_HOZAR = 0, ESP_BOXEO = 1;
	private @Nullable Babirusa rival;
	private int duelo;

	public Babirusa(final EntityType<? extends Babirusa> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 26.0).add(Attributes.MOVEMENT_SPEED, 0.24).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.ATTACK_KNOCKBACK, 0.6).add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new BoxeoGoal());
	}

	public boolean boxeando() { return this.duelo > 0; }

	/** Los dos se plantan cara a cara. */
	public void retar(final Babirusa otro) {
		this.rival = otro;
		otro.rival = this;
		this.duelo = otro.duelo = 130;
		this.terminarAccion();
		otro.terminarAccion();
	}

	private final class BoxeoGoal extends Goal {
		BoxeoGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override public boolean canUse() { return Babirusa.this.duelo > 0 && Babirusa.this.rival != null; }
		@Override public boolean canContinueToUse() { return this.canUse() && Babirusa.this.rival.isAlive() && Babirusa.this.getTarget() == null; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			Babirusa yo = Babirusa.this;
			int t = 130 - yo.duelo;
			double d = yo.distanceTo(yo.rival), justo = yo.getBbWidth() + 0.35;
			yo.lookAt(yo.rival, 20F, 30F);
			yo.yBodyRot = yo.getYRot();
			if (t < 40 && d > justo + 0.2) {
				yo.getMoveControl().setWantedPosition(yo.rival.getX(), yo.rival.getY(), yo.rival.getZ(), 1.0);
			}
			if (t == 40) {
				yo.animacionEspecial(ESP_BOXEO);
				yo.llamar("grito", 0.8F);
			}
			if (t > 50 && t < 106 && t % 10 == 5) {
				yo.playSound(SoundEvents.PLAYER_ATTACK_WEAK, 0.5F, 0.7F);
			}
			yo.duelo--;
		}

		@Override
		public void stop() {
			Babirusa.this.duelo = 0;
			Babirusa.this.rival = null;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(REVOLCARSE, 112);
		} else if (dado < 38) {
			this.empezarAccion(SIESTA, 208);
		} else if (dado < 54) {
			this.empezarAccion(ROZARSE, 90);
		} else if (dado < 76) {
			this.empezarAccion(HUSMEAR, 90);
		} else if (dado < 88) {
			this.empezarAccion(RASCARSE, 90);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == HUSMEAR && pasados == 60) {
			this.animacionEspecial(ESP_HOZAR);
			this.playSound(SoundEvents.ROOTED_DIRT_BREAK, 0.5F, 0.8F);
			if (this.random.nextInt(6) == 0 && level.getBlockState(this.blockPosition().below()).is(BlockTags.DIRT)) {
				this.spawnAtLocation(level, new ItemStack(this.random.nextInt(3) == 0 ? Items.BROWN_MUSHROOM : Items.HANGING_ROOTS));
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tickCount % 200 == 0 && this.duelo <= 0 && !this.isBaby() && this.getTarget() == null && !this.isInWater() && this.random.nextInt(4) == 0) {
			for (Babirusa o : Util.cerca(this, Babirusa.class, 6)) {
				if (!o.isBaby() && !o.boxeando() && o.getTarget() == null && !o.isInWater()) {
					this.retar(o);
					break;
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.CARROT) || s.is(Items.BROWN_MUSHROOM);
	}
}
