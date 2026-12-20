package es.animales.entity;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Cebra: pacífica y gregaria. Cada una tiene un dibujo de rayas distinto. Si atacan a una, huye toda la manada,
 * y si el atacante se le acerca por detrás le suelta una coz.
 */
public class Cebra extends AnimalBase {
	public static final int ESP_COZ = 0;
	public static final int ESP_PASTAR = 1;
	// acciones propias
	public static final int REVOLCARSE = 1, ACICALAR = 2, SIESTA = 3, ENCABRITARSE = 4;
	// especies
	public static final int GREVY = 2, MONTANA = 3;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.HORSE_AMBIENT, SoundEvents.HORSE_HURT, SoundEvents.HORSE_DEATH,
		SoundEvents.HORSE_STEP, 1.25F, 0.15F);
	private int esperaCoz;

	public Cebra(final EntityType<? extends Cebra> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.26);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** 0 de las llanuras, 1 con rayas sombra, 2 de Grévy (grande, rayas finas), 3 de montaña. */
	@Override public int variantes() { return 4; }
	@Override protected double velocidadHuida() { return 1.9; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new es.animales.entity.ai.AccionQuietaGoal(this, ESP_PASTAR, 60, 250,
			m -> m.level().getBlockState(m.blockPosition().below()).is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK), m -> {}));
	}

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		boolean r = super.hurt(source, damage);
		if (r && source.getEntity() instanceof LivingEntity atacante) {
			for (Cebra c : Util.cerca(this, Cebra.class, 14)) {
				c.setLastHurtByMob(atacante);   // la manada entera sale corriendo
			}
		}
		return r;
	}

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		Cebra otra = null;
		for (Cebra c : level.getEntitiesOfClass(Cebra.class, this.getBoundingBox().inflate(3.0), c -> c != this && !c.isBaby())) {
			otra = c;
			break;
		}
		if (dado < 20) {
			this.empezarAccion(REVOLCARSE, 90);
		} else if (dado < 45 && otra != null) {   // las dos se acicalan, mirándose
			this.mirarA(otra);
			this.empezarAccion(ACICALAR, 120);
			otra.getNavigation().stop();
			otra.mirarA(this);
			otra.empezarAccion(ACICALAR, 120);
		} else if (dado < 60 && otra != null && !this.isBaby()) {
			this.mirarA(otra);
			this.empezarAccion(ENCABRITARSE, 44);
		} else if (dado < 80) {
			this.empezarAccion(SIESTA, 240);
		}
	}

	private void mirarA(final LivingEntity e) {
		float giro = (float) (Mth.atan2(e.getZ() - this.getZ(), e.getX() - this.getX()) * (180.0 / Math.PI)) - 90.0F;
		this.setYRot(giro);
		this.yBodyRot = giro;
		this.yHeadRot = giro;
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == REVOLCARSE && pasados % 6 == 0) {
			level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()),
				this.getX(), this.getY() + 0.2, this.getZ(), 10, 0.7, 0.2, 0.7, 0.15);
		} else if (accion == ACICALAR && pasados % 50 == 20) {
			this.playSound(SoundEvents.HORSE_EAT, 0.5F, 1.2F);
		} else if (accion == ENCABRITARSE && pasados == 8) {
			this.playSound(SoundEvents.HORSE_ANGRY, 0.8F, 1.3F);
		} else if (accion == SIESTA && pasados % 80 == 40) {
			this.playSound(SoundEvents.HORSE_BREATHE, 0.5F, 0.8F);
		}
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == GREVY ? 1.1 : this.variante() == MONTANA ? 0.93 : 1.0;
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaCoz > 0) {
			this.esperaCoz--;
			return;
		}
		LivingEntity a = this.getLastHurtByMob();
		if (a != null && a.isAlive() && this.distanceTo(a) < 2.2 && !this.isBaby()) {
			Vec3 detras = this.getLookAngle().scale(-1);
			Vec3 haciaEl = a.position().subtract(this.position()).normalize();
			if (detras.dot(haciaEl) > 0.3) {
				this.animacionEspecial(ESP_COZ);
				a.hurt(this.damageSources().mobAttack(this), 5.0F);
				a.push(-detras.x * 0.9, 0.3, -detras.z * 0.9);
				this.playSound(SoundEvents.HORSE_ANGRY, 1.0F, 1.2F);
				this.esperaCoz = 40;
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.HAY_BLOCK);
	}
}
