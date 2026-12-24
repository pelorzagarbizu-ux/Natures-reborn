package es.animales.entity;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Ciervo almizclero: no tiene cuernos, tiene colmillos. Los enseña si te acercas, pero lo que sabe hacer de verdad es huir a brincos.
 */
public class CiervoAlmizclero extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, null, 1.1F, 0.06F);
	public static final int ESCARBAR_NIEVE = 1, VIGILAR = 2, RUMIAR = 3, RASCARSE = 4, DEJAR_OLOR = 5, ESTIRARSE = 6;
	public static final int ESP_COLMILLOS = 0;
	private int salto, volando, esperaColmillos;

	public CiervoAlmizclero(final EntityType<? extends CiervoAlmizclero> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.26).add(Attributes.SAFE_FALL_DISTANCE, 8.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.9; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.volando > 0 && !this.onGround() && !this.isInWater() ? 1.0F : 0.0F; }

	/** Boca abierta y colmillos fuera. */
	public void ensenarColmillos(final Entity a) {
		this.esperaColmillos = 300;
		this.terminarAccion();
		this.getNavigation().stop();
		this.lookAt(a, 360F, 30F);
		this.yBodyRot = this.getYRot();
		this.animacionEspecial(ESP_COLMILLOS);
		this.llamar("grito", 0.9F);
	}

	/** Lo que asoma bajo la nieve o el musgo. */
	public ItemStack bajoLaNieve() {
		int d = this.random.nextInt(100);
		return new ItemStack(d < 45 ? Items.MOSS_CARPET : d < 75 ? Items.BROWN_MUSHROOM : d < 95 ? Items.SWEET_BERRIES : Items.RED_MUSHROOM);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(ESCARBAR_NIEVE, 98);
		} else if (dado < 46) {
			this.empezarAccion(VIGILAR, 100);
		} else if (dado < 64) {
			this.empezarAccion(RUMIAR, 200);
		} else if (dado < 76) {
			this.empezarAccion(RASCARSE, 80);
		} else if (dado < 92) {
			this.empezarAccion(DEJAR_OLOR, 80);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ESCARBAR_NIEVE && pasados > 10 && pasados < 84 && pasados % 12 == 6) {
			BlockState aqui = level.getBlockState(this.blockPosition());
			BlockState suelo = aqui.is(Blocks.SNOW) ? aqui : level.getBlockState(this.blockPosition().below());
			if (!suelo.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.7, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.7, 8, 0.15, 0.05, 0.15, 0.05);
				this.playSound(suelo.getSoundType().getHitSound(), 0.4F, 1.1F);
			}
			if (pasados == 78 && this.random.nextInt(8) == 0) {
				this.spawnAtLocation(level, this.bajoLaNieve());
			}
		}
		if (accion == DEJAR_OLOR && pasados % 20 == 14) {
			level.sendParticles(ParticleTypes.POOF, this.getX() - this.getLookAngle().x * 0.4, this.getY() + 0.4, this.getZ() - this.getLookAngle().z * 0.4, 2, 0.1, 0.05, 0.1, 0.01);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.05; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.volando > 0) {
			this.volando--;
		}
		if (this.esperaColmillos > 0) {
			this.esperaColmillos--;
		} else if (this.tickCount % 10 == 0 && !this.isBaby() && this.onGround()) {
			Player p = level.getNearestPlayer(this, 4);
			if (p != null && !p.isSpectator() && !p.isShiftKeyDown() && !this.isFood(p.getMainHandItem())) {
				this.ensenarColmillos(p);
			}
		}
		if (this.salto > 0) {
			this.salto--;
		}
		if (this.salto == 0 && this.onGround() && !this.isOrderedToSit() && !this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() > 0.014 && this.random.nextInt(3) == 0) {
			Vec3 m = this.getDeltaMovement().multiply(1, 0, 1);
			Vec3 d = m.normalize().scale(0.5);
			this.setDeltaMovement(d.x, 0.55, d.z);
			this.salto = 16;
			this.volando = 14;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MOSS_BLOCK) || s.is(Items.MOSS_CARPET) || s.is(Items.SWEET_BERRIES);
	}
}
