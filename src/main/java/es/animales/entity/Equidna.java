package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.pathfinder.PathType;
import es.animales.port.ValueInput;
import es.animales.port.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.tags.BiomeTags;
import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;

/**
 * Equidna: mamífero que pone huevos, cubierto de púas. Busca hormigas con su hocico-tubo y lengua pegajosa.
 * Si se asusta se entierra dejando solo las púas fuera.
 */
@SuppressWarnings("unused")
public class Equidna extends AnimalBase {
	public Equidna(final EntityType<? extends Equidna> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_LENGUA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_SNIFFING, SoundEvents.ARMADILLO_HURT, SoundEvents.ARMADILLO_DEATH, null, 1.8F, 0.1F);
	private int escondida;

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.15).add(Attributes.ARMOR, 4.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_LENGUA, 50, 300, m -> m.onGround(), m -> {
			if (m.tickCount % 12 == 0) m.playSound(SoundEvents.SNIFFER_SNIFFING, 0.4F, 2.0F);
		}));
	}

	@Override
	public boolean isImmobile() {
		return this.escondida > 0 || super.isImmobile();
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level() instanceof ServerLevel && this.escondida > 0) this.escondida--;
	}

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		boolean ya = this.escondida > 0;
		this.escondida = 120;
		if (!ya) {
			level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(this.blockPosition().below())),
				this.getX(), this.getY() + 0.1, this.getZ(), 15, 0.3, 0.1, 0.3, 0.05);
		}
		return super.hurt(source, ya ? damage * 0.4F : damage);
	}

	private int huevo;   // ticks que le quedan al huevo en la bolsa

	@Override
	public void spawnChildFromBreeding(final ServerLevel level, final Animal partner) {
		// pone un huevo y lo guarda en su bolsa; la cría sale al rato
		this.setAge(6000);
		partner.setAge(6000);
		this.resetLove();
		partner.resetLove();
		this.huevo = 1200;
		level.sendParticles(ParticleTypes.HEART, this.getX(), this.getY() + 0.5, this.getZ(), 5, 0.3, 0.2, 0.3, 0.0);
		this.playSound(SoundEvents.CHICKEN_EGG, 1.0F, 0.7F);
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 2 ? 1.2 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.huevo > 0 && --this.huevo == 0) {   // eclosiona
			Equidna cria = ModEntities_EQUIDNA().create(level, MobSpawnType.BREEDING);
			if (cria != null) {
				cria.setAge(-24000);
				cria.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
				level.addFreshEntity(cria);
				level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, Items.EGG), this.getX(), this.getY() + 0.3, this.getZ(), 10, 0.2, 0.1, 0.2, 0.05);
				this.playSound(SoundEvents.TURTLE_DEATH, 0.5F, 2.0F);
			}
		}
	}

	private static EntityType<Equidna> ModEntities_EQUIDNA() {
		return es.animales.ModEntities.EQUIDNA;
	}

	@Override
	protected void guardarPropio(final ValueOutput out) { out.putInt("huevo", this.huevo); }
	@Override
	protected void leerPropio(final ValueInput in) { this.huevo = in.getIntOr("huevo", 0); }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 ? (this.escondida > 0 ? 1.0F : 0.0F) : i == 2 ? (this.huevo > 0 ? 1.0F : 0.0F) : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR = 1, BUSCAR_HORMIGAS = 2, RASCARSE = 3, ALERTA = 4, TUMBARSE = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 26 && dado < 46 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(BUSCAR_HORMIGAS, 110);
		} else if (dado >= 46 && dado < 60 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado >= 60 && dado < 76 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ALERTA, 90);
		} else if (dado >= 76 && dado < 100 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(TUMBARSE, 260);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR) {
			if (pasados % 22 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.2F, 1.7F);
			}
		}
		if (accion == BUSCAR_HORMIGAS) {
			if (pasados % 10 == 6) {
				this.playSound(SoundEvents.ARMADILLO_STEP, 0.2F, 1.4F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
