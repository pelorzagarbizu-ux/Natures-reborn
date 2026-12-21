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
import net.minecraft.world.entity.EntitySpawnReason;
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
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.AbstractSchoolingFish;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.tags.BiomeTags;
import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;

/**
 * Ciervo rojo: en otoño los machos braman y se enfrentan a cornadas. Las hembras no tienen astas.
 * Asustadizo, pero un macho acorralado embiste.
 */
@SuppressWarnings("unused")
public class Ciervo extends AnimalBase {
	public Ciervo(final EntityType<? extends Ciervo> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_PASTAR = 0, ESP_BRAMAR = 1, ESP_PELEA = 2;
	public static final int VARIANTE_HEMBRA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, SoundEvents.GOAT_STEP, 0.7F, 0.1F);

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 24.0).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.ATTACK_DAMAGE, 5.0)
			.add(Attributes.ATTACK_KNOCKBACK, 1.2);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	public boolean hembra() { return this.variante() == VARIANTE_HEMBRA; }

	@Override
	protected Component getTypeName() {
		return this.hembra() ? Component.translatable("entity.animales.ciervo_hembra") : super.getTypeName();
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PASTAR, 60, 300, m -> true, m -> {}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.hembra() ? 0.9 : this.variante() == 3 ? 0.88 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		// dos machos cerca: a veces chocan las astas
		if (!this.hembra() && !this.isBaby() && this.tickCount % 200 == 0 && this.random.nextInt(4) == 0) {
			for (Ciervo o : Util.cerca(this, Ciervo.class, 4)) {
				if (o != this && !o.hembra() && !o.isBaby()) {
					this.getLookControl().setLookAt(o); o.getLookControl().setLookAt(this);
					this.animacionEspecial(ESP_PELEA); o.animacionEspecial(ESP_PELEA);
					this.playSound(SoundEvents.SHIELD_BLOCK.value(), 1.0F, 0.6F);
					Vec3 d = o.position().subtract(this.position()).normalize().scale(0.3);
					o.push(d.x, 0.1, d.z);
					break;
				}
			}
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int BERREAR = 1, FROTAR = 2, TUMBARSE = 3, SACUDIRSE = 4, ALZAR_CABEZA = 5, ESTIRAR_PATA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 15 && !this.hembra() && !this.isBaby()) {
			this.empezarAccion(BERREAR, 80);
		} else if (dado >= 15 && dado < 30 && !this.hembra() && !this.isBaby()) {
			this.empezarAccion(FROTAR, 100);
		} else if (dado >= 30 && dado < 50) {
			this.empezarAccion(TUMBARSE, 240);
		} else if (dado >= 50 && dado < 63) {
			this.empezarAccion(SACUDIRSE, 36);
		} else if (dado >= 63 && dado < 80) {
			this.empezarAccion(ALZAR_CABEZA, 100);
		} else if (dado >= 80 && dado < 84) {
			this.empezarAccion(ESTIRAR_PATA, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BERREAR) {
			if (pasados % 34 == 6) {
				this.playSound(SoundEvents.RAVAGER_AMBIENT, 1.2F, 1.5F);
			}
		}
		if (accion == FROTAR) {
			if (pasados % 18 == 6) {
				this.playSound(SoundEvents.AXE_STRIP.value(), 0.6F, 1.2F);
			}
			if (pasados % 7 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.OAK_LOG.defaultBlockState()), this.getX(), this.getY() + 1.6, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 50 == 6) {
				this.playSound(SoundEvents.HORSE_EAT, 0.3F, 1F);
			}
		}
		if (accion == SACUDIRSE) {
			if (pasados % 6 == 5) {
				this.playSound(SoundEvents.WOOL_STEP, 0.7F, 0.8F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(10); return dado < 3 ? 0 : dado < 7 ? 1 : dado < 8 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.APPLE);
	}
}
