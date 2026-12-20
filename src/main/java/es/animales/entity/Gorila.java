package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

/**
 * Gorila: neutral y muy fuerte. Anda sobre los nudillos. Antes de atacar se yergue y se golpea el pecho para
 * avisar; de vez en cuando lo hace también para marcar territorio. Los golpes empujan muy lejos.
 */
public class Gorila extends AnimalBase {
	public static final int ESP_PECHO = 0;
	public static final int ESP_COMER = 1;
	// acciones propias
	public static final int ASEO = 1, NIDO = 2, SIESTA = 3, OTEAR = 4;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.6F, 0.2F);
	private int golpeando;

	public Gorila(final EntityType<? extends Gorila> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.24)
			.add(Attributes.ATTACK_DAMAGE, 9.0).add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }

	/** 0 de montaña (espalda plateada), 1 de llanura (pardo, frente rojiza), 2 de espalda negra. */
	@Override public int variantes() { return 3; }

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 30) {
			this.empezarAccion(ASEO, 160);
		} else if (dado < 50) {
			this.empezarAccion(NIDO, 140);
		} else if (dado < 65) {
			this.empezarAccion(SIESTA, 300);
		} else if (dado < 85) {
			this.empezarAccion(OTEAR, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == NIDO && pasados % 12 == 6) {
			level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.JUNGLE_LEAVES.defaultBlockState()),
				this.getX(), this.getY() + 0.2, this.getZ(), 10, 0.8, 0.1, 0.8, 0.05);
			this.playSound(SoundEvents.GRASS_BREAK, 0.9F, 0.7F);
		} else if (accion == SIESTA && pasados % 70 == 35) {
			this.playSound(SoundEvents.POLAR_BEAR_AMBIENT, 0.3F, 0.4F);
		} else if (accion == OTEAR && pasados == 20) {
			this.playSound(SoundEvents.PANDA_AGGRESSIVE_AMBIENT, 1.0F, 0.6F);
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PECHO, 40, 900, m -> true, Gorila::tamborear));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_COMER, 80, 400, m -> true, m -> {}));
	}

	private static void tamborear(final AnimalBase m) {
		if (m.tickCount % 5 == 0) {
			m.playSound(es.animales.port.S.v(SoundEvents.NOTE_BLOCK_BASEDRUM), 1.5F, 0.5F + m.getRandom().nextFloat() * 0.2F);
		}
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_PECHO);
		this.golpeando = 40;
		this.playSound(SoundEvents.RAVAGER_ROAR, 1.2F, 1.1F);
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		if (this.golpeando > 0) {
			this.golpeando--;
			this.getNavigation().stop();
			tamborear(this);
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.golpeando > 0;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.APPLE);
	}
}
