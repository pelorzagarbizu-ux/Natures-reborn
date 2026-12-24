package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Kudú: el fantasma de la sabana arbolada. Se queda quieto entre los matorrales y, si lo asustas, los pasa por encima de un salto.
 */
public class Kudu extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, null, 0.6F, 0.1F);
	public static final int RAMONEAR = 1, VIGILAR = 2, RUMIAR = 3, RASCARSE = 4, PASTAR = 5, ESTIRARSE = 6;
	public static final int ESP_LUCIRSE = 0;
	private int salto, volando;
	private Vec3 impulso = Vec3.ZERO;

	public Kudu(final EntityType<? extends Kudu> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 24.0).add(Attributes.MOVEMENT_SPEED, 0.26).add(Attributes.SAFE_FALL_DISTANCE, 8.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.8; }

	public boolean volando() { return this.volando > 0 && !this.onGround(); }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.volando() && !this.isInWater() ? 1.0F : 0.0F; }

	/** Un matorral, unas hojas, una valla: algo que saltar. */
	private boolean estorbo(final Vec3 d) {
		for (double k = 1.5; k <= 2.5; k += 0.5) {
			BlockPos p = BlockPos.containing(this.getX() + d.x * k, this.getY() + 0.2, this.getZ() + d.z * k);
			BlockState b = this.level().getBlockState(p);
			if (!b.isAir() && b.getFluidState().isEmpty() && this.level().getBlockState(p.above(2)).isAir()) {
				return true;
			}
		}
		return false;
	}

	/** Salto de altura: pasa por encima de dos bloques. */
	public void saltar(final Vec3 hacia) {
		Vec3 d = hacia.multiply(1, 0, 1).normalize().scale(0.8);
		this.impulso = d.scale(0.6);
		this.setDeltaMovement(d.x, 0.72, d.z);
		this.salto = 34;
		this.volando = 22;
		this.playSound(SoundEvents.GOAT_LONG_JUMP, 0.5F, 0.8F);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(RAMONEAR, 128);
		} else if (dado < 46) {
			this.empezarAccion(VIGILAR, 100);
		} else if (dado < 66) {
			this.empezarAccion(RUMIAR, 200);
		} else if (dado < 78) {
			this.empezarAccion(RASCARSE, 80);
		} else if (dado < 92) {
			this.empezarAccion(PASTAR, 90);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == RAMONEAR && pasados % 48 == 28) {
			this.playSound(SoundEvents.GRASS_BREAK, 0.4F, 1.2F);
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
		if (this.volando > 0) {
			this.volando--;
			if (this.volando > 10 && !this.onGround()) {   // que un roce con las hojas no lo frene en seco
				this.setDeltaMovement(this.impulso.x, this.getDeltaMovement().y, this.impulso.z);
			}
		}
		if (this.salto > 0) {
			this.salto--;
		} else if (this.onGround() && !this.isBaby() && !this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() > 0.012) {
			Vec3 d = this.getDeltaMovement().multiply(1, 0, 1).normalize();
			if (this.estorbo(d) || this.random.nextInt(40) == 0) {
				this.saltar(d);
			}
		}
		if (this.tickCount % 200 == 0 && this.accion() == 0 && this.onGround() && !this.isBaby() && this.random.nextInt(4) == 0 && !Util.cerca(this, Kudu.class, 8).isEmpty()) {
			this.getNavigation().stop();
			this.animacionEspecial(ESP_LUCIRSE);
			this.llamar("grito", 0.8F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(ItemTags.LEAVES);
	}
}
