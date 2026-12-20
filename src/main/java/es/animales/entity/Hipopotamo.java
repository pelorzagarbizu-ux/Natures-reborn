package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

/** Hipopótamo: neutral pero territorial. Tranquilo en el agua, bosteza enseñando los colmillos; si te acercas demasiado, carga. */
public class Hipopotamo extends AnimalBase {
	public static final int ESP_BOSTEZO = 0;
	// acciones propias
	public static final int PASTAR = 1, COLA = 2, SIESTA = 3, CHAPOTEO = 4;
	public static final int PIGMEO = 2;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH,
		SoundEvents.RAVAGER_STEP, 0.7F, 0.2F);
	private int molestia;

	public Hipopotamo(final EntityType<? extends Hipopotamo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 9.0).add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
			.add(Attributes.ARMOR, 4.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override protected double velocidadAtaque() { return 1.4; }

	/** 0 común, 1 rojizo (su "sudor rojo"), 2 pigmeo: más pequeño y oscuro, y más raro. */
	@Override public int variantes() { return 3; }

	@Override
	protected int elegirVariante() {
		int dado = this.random.nextInt(12);
		return dado < 2 ? PIGMEO : dado < 5 ? 1 : 0;
	}

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (this.isInWater()) {
			if (dado < 70) {
				this.empezarAccion(CHAPOTEO, 70);
			}
		} else if (level.getBlockState(this.blockPosition().below()).is(Blocks.GRASS_BLOCK) && dado < 45) {
			this.empezarAccion(PASTAR, 200);
		} else if (dado < 65 && !this.isBaby()) {
			this.empezarAccion(COLA, 60);
		} else if (dado < 85) {
			this.empezarAccion(SIESTA, 300);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == PASTAR && pasados % 30 == 15) {
			this.playSound(SoundEvents.GRASS_BREAK, 1.0F, 0.7F);
		} else if (accion == COLA && pasados % 4 == 0) {
			double a = this.yBodyRot * (Math.PI / 180.0);
			level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()),
				this.getX() + Math.sin(a) * 1.3, this.getY() + 1.0, this.getZ() - Math.cos(a) * 1.3, 6, 0.6, 0.3, 0.6, 0.2);
		} else if (accion == CHAPOTEO && pasados % 5 == 0) {
			level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 1.1, this.getZ(), 14, 0.8, 0.2, 0.8, 0.2);
			if (pasados % 20 == 0) {
				this.playSound(SoundEvents.GENERIC_SPLASH, 0.9F, 0.7F);
			}
		} else if (accion == SIESTA && pasados % 70 == 35) {
			this.playSound(SoundEvents.SNIFFER_IDLE, 0.4F, 0.4F);
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_BOSTEZO, 40, 500, m -> true,
			m -> { if (m.tickCount % 40 == 5) m.playSound(SoundEvents.SNIFFER_HAPPY, 1.0F, 0.5F); }));
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		// el pigmeo es más pequeño (tamaño y caja de golpes)
		double talla = this.variante() == PIGMEO ? 0.65 : 1.0;
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		// territorial: si un jugador se queda muy cerca mientras está en el agua, se enfada
		if (this.getTarget() == null && this.isInWater() && !this.isBaby() && level.getDifficulty() != Difficulty.PEACEFUL) {
			Player p = level.getNearestPlayer(this, 4.0);
			if (p != null && !p.isCreative() && !p.isSpectator()) {
				if (++this.molestia == 20) {
					this.animacionEspecial(ESP_BOSTEZO);
					this.playSound(SoundEvents.RAVAGER_ROAR, 1.0F, 0.8F);
				} else if (this.molestia > 50) {
					this.setTarget(p);
				}
			} else {
				this.molestia = Math.max(0, this.molestia - 1);
			}
		}
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.molestia = 0;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.WHEAT);
	}
}
