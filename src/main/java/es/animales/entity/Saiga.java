package es.animales.entity;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Saiga: un antílope con trompa. Va en manada, levanta polvo al correr y, si el polvo se le mete en la nariz, estornuda.
 */
public class Saiga extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, null, 0.8F, 0.1F);
	public static final int OLFATEAR = 1, VIGILAR = 2, RUMIAR = 3, RASCARSE = 4, LEVANTAR_POLVO = 5, ESTIRARSE = 6;
	public static final int ESP_ESTORNUDO = 0;
	private int susto;
	private Vec3 deQue = Vec3.ZERO;

	public Saiga(final EntityType<? extends Saiga> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.28);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.9; }

	public boolean corre() { return this.getDeltaMovement().horizontalDistanceSqr() > 0.012; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.corre() && !this.isInWater() ? 1.0F : 0.0F; }

	/** Si le dan a una, corren todas. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe) {
			Vec3 lejos = source.getSourcePosition() != null ? source.getSourcePosition() : this.position();
			for (Saiga s : Util.cerca(this, Saiga.class, 14)) {
				if (s != this) {
					s.estampida(lejos);
				}
			}
		}
		return golpe;
	}

	/** Con esa nariz, los estornudos se oyen desde lejos. */
	public void estornudar() {
		this.getNavigation().stop();
		this.animacionEspecial(ESP_ESTORNUDO);
		this.playSound(SoundEvents.PANDA_SNEEZE, 1.0F, 0.7F);
	}

	public void estampida(final Vec3 de) {
		this.terminarAccion();
		this.susto = 80 + this.random.nextInt(40);
		this.deQue = de;
	}

	public boolean asustada() { return this.susto > 0; }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(OLFATEAR, 102);
		} else if (dado < 42) {
			this.empezarAccion(VIGILAR, 100);
		} else if (dado < 62) {
			this.empezarAccion(RUMIAR, 200);
		} else if (dado < 74) {
			this.empezarAccion(RASCARSE, 80);
		} else if (dado < 90) {
			this.empezarAccion(LEVANTAR_POLVO, 88);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == LEVANTAR_POLVO && pasados > 6 && pasados < 78 && pasados % 12 == 6) {
				BlockState suelo = level.getBlockState(this.blockPosition().below());
				if (!suelo.isAir()) {
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.5, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.5, 8, 0.2, 0.05, 0.2, 0.05);
				}
			if (this.random.nextInt(9) == 0) {
				this.terminarAccion();
				this.estornudar();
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
		if (this.susto > 0 && --this.susto % 5 == 0 && this.getNavigation().isDone()) {   // en estampida
			Vec3 p = DefaultRandomPos.getPosAway(this, 16, 7, this.deQue);
			if (p != null) {
				this.getNavigation().moveTo(p.x, p.y, p.z, this.velocidadHuida());
			}
		}
		if (this.tickCount % 3 == 0 && this.corre() && this.onGround()) {
			BlockState suelo = level.getBlockState(this.blockPosition().below());
			if (!suelo.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX(), this.getY() + 0.1, this.getZ(), 3, 0.25, 0.05, 0.25, 0.05);
				if (this.tickCount % 9 == 0) {
					level.sendParticles(ParticleTypes.POOF, this.getX(), this.getY() + 0.1, this.getZ(), 1, 0.2, 0.05, 0.2, 0.01);
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.SHORT_GRASS);
	}
}
