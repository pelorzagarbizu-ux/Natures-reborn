package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Alce: neutral y enorme. Brama levantando la cabeza; si le atacas, carga con las astas por delante. */
public class Alce extends AnimalBase {
	public static final int ESP_BRAMAR = 0;
	// acciones propias
	public static final int CHAPUZON = 1, FROTAR = 2, TUMBARSE = 3, SACUDIRSE = 4;
	// especies
	public static final int ALASKA = 1, BLANCO = 3;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.CAMEL_AMBIENT, SoundEvents.CAMEL_HURT, SoundEvents.CAMEL_DEATH,
		SoundEvents.CAMEL_STEP, 0.6F, 0.2F);

	public Alce(final EntityType<? extends Alce> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.24)
			.add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.ATTACK_KNOCKBACK, 2.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.5; }

	/** 0 americano, 1 de Alaska (gigante), 2 europeo (astas de ramas), 3 blanco (muy raro). */
	@Override public int variantes() { return 4; }

	@Override
	protected int elegirVariante() {
		int dado = this.random.nextInt(20);
		return dado == 0 ? BLANCO : dado < 5 ? ALASKA : dado < 11 ? 2 : 0;
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == ALASKA ? 1.12 : 1.0;
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		BlockPos tronco = this.troncoCerca();
		if (this.isInWater() && dado < 75) {
			this.empezarAccion(dado < 55 ? CHAPUZON : SACUDIRSE, dado < 55 ? 140 : 40);
		} else if (tronco != null && dado < 40 && !this.isBaby()) {
			float giro = (float) (Mth.atan2(tronco.getZ() + 0.5 - this.getZ(), tronco.getX() + 0.5 - this.getX()) * (180.0 / Math.PI)) - 90.0F;
			this.setYRot(giro);
			this.yBodyRot = giro;
			this.yHeadRot = giro;
			this.empezarAccion(FROTAR, 100);
		} else if (dado < 60) {
			this.empezarAccion(TUMBARSE, 300);
		} else if (dado < 80) {
			this.empezarAccion(SACUDIRSE, 40);
		}
	}

	private BlockPos troncoCerca() {
		BlockPos b = this.blockPosition();
		for (BlockPos p : BlockPos.betweenClosed(b.offset(-2, 1, -2), b.offset(2, 1, 2))) {
			if (this.level().getBlockState(p).is(BlockTags.LOGS)) {
				return p.immutable();
			}
		}
		return null;
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CHAPUZON && pasados % 10 == 0) {
			double a = this.yBodyRot * (Math.PI / 180.0);
			level.sendParticles(ParticleTypes.SPLASH, this.getX() - Math.sin(a) * 1.6, this.getY() + 0.9,
				this.getZ() + Math.cos(a) * 1.6, 12, 0.3, 0.1, 0.3, 0.1);
			if (pasados % 40 == 10) {
				this.playSound(SoundEvents.GENERIC_SPLASH, 0.6F, 0.8F);
			}
		} else if (accion == FROTAR && pasados % 10 == 5) {
			this.playSound(SoundEvents.WOOD_HIT, 0.9F, 0.7F);
		} else if (accion == SACUDIRSE && pasados % 5 == 0) {
			level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 2.0, this.getZ(), 16, 0.7, 0.4, 0.7, 0.1);
		} else if (accion == TUMBARSE && pasados % 90 == 45) {
			this.playSound(SoundEvents.CAMEL_AMBIENT, 0.4F, 0.5F);
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_BRAMAR, 50, 900, m -> !m.isBaby(),
			m -> { if (m.tickCount % 50 == 10) m.playSound(SoundEvents.CAMEL_AMBIENT, 2.0F, 0.4F); }));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.playSound(SoundEvents.CAMEL_AMBIENT, 1.5F, 0.35F);
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.APPLE);
	}
}
