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
 * Tejón de miel (ratel): el animal más valiente del mundo. No huye de nada, es inmune al veneno de las abejas
 * y asalta las colmenas para comerse la miel.
 */
@SuppressWarnings("unused")
public class TejonMiel extends AnimalBase {
	public TejonMiel(final EntityType<? extends TejonMiel> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_COLMENA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AGGRO, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.7F, 0.15F);
	private BlockPos colmena;

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ATTACK_DAMAGE, 5.0)
			.add(Attributes.ARMOR, 6.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	public boolean canBeAffected(final MobEffectInstance efecto) {
		return !efecto.is(MobEffects.POISON) && super.canBeAffected(efecto);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.getTarget() != null) return;
		if (this.colmena == null && this.tickCount % 100 == 0) {   // busca colmenas llenas
			for (BlockPos p : BlockPos.betweenClosed(this.blockPosition().offset(-8, -3, -8), this.blockPosition().offset(8, 4, 8))) {
				BlockState b = level.getBlockState(p);
				if (b.is(BlockTags.BEEHIVES) && b.getValue(BeehiveBlock.HONEY_LEVEL) >= 5) {
					this.colmena = p.immutable();
					break;
				}
			}
		}
		if (this.colmena != null) {
			BlockState b = level.getBlockState(this.colmena);
			if (!b.is(BlockTags.BEEHIVES) || b.getValue(BeehiveBlock.HONEY_LEVEL) < 5) {
				this.colmena = null;
			} else if (this.distanceToSqr(Vec3.atCenterOf(this.colmena)) > 6) {
				if (this.tickCount % 20 == 0) this.getNavigation().moveTo(this.colmena.getX() + 0.5, this.colmena.getY(), this.colmena.getZ() + 0.5, 1.1);
			} else {
				this.getNavigation().stop();
				this.getLookControl().setLookAt(Vec3.atCenterOf(this.colmena));
				this.animacionEspecial(ESP_COLMENA);
				level.setBlockAndUpdate(this.colmena, b.setValue(BeehiveBlock.HONEY_LEVEL, 0));
				this.spawnAtLocation(level, new ItemStack(Items.HONEYCOMB, 1 + this.random.nextInt(2)));
				this.playSound(SoundEvents.AXE_STRIP.value(), 1.0F, 0.8F);
				this.heal(6.0F);
				this.colmena = null;
			}
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR = 1, CAVAR = 2, GRUNIR = 3, RASCARSE = 4, ALERTA = 5, TUMBARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 26 && dado < 44 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(CAVAR, 110);
		} else if (dado >= 44 && dado < 58 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(GRUNIR, 80);
		} else if (dado >= 58 && dado < 72 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado >= 72 && dado < 90 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ALERTA, 100);
		} else if (dado >= 90 && dado < 114 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(TUMBARSE, 260);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR) {
			if (pasados % 22 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.25F, 1.4F);
			}
		}
		if (accion == CAVAR) {
			if (pasados % 9 == 6) {
				this.playSound(SoundEvents.ARMADILLO_STEP, 0.3F, 0.9F);
			}
		}
		if (accion == GRUNIR) {
			if (pasados % 16 == 6) {
				this.playSound(SoundEvents.FOX_AGGRO, 0.35F, 0.7F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.HONEYCOMB) || s.is(Items.HONEY_BOTTLE);
	}
}
