package es.animales.entity;

import es.animales.ModItems;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractSchoolingFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Pez sencillo de la vida real (40 especies). Todos comparten esta clase: nadan en bancos (los grandes van solos),
 * se pueden coger con un cubo de agua y coletean fuera del agua. Algunos tienen algo propio:
 * la piraña muerde a lo que esté herido en el agua y el pez león pica (veneno) si lo tocas.
 */
public class Pez extends AbstractSchoolingFish {
	/** Tipo de entidad -> nombre del pez ("atun", "pez_payaso"...). Lo rellena ModEntities. */
	public static final Map<EntityType<?>, String> ESPECIE = new HashMap<>();
	/** Peces grandes que no van en banco. */
	public static final Set<String> SOLITARIOS = Set.of("pez_espada", "mero", "siluro", "esturion", "rape", "pez_napoleon",
		"lampuga", "atun", "pez_luna", "lucio", "anguila", "lenguado", "rodaballo", "betta", "pez_leon");

	public Pez(final EntityType<? extends Pez> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder atributos(final String id, final int largo) {
		double vida = largo <= 5 ? 3.0 : largo <= 10 ? 6.0 : 12.0;
		AttributeSupplier.Builder b = Mob.createMobAttributes().add(Attributes.MAX_HEALTH, vida);
		if (id.equals("pirana") || id.equals("barracuda")) {
			b.add(Attributes.ATTACK_DAMAGE, id.equals("pirana") ? 2.0 : 3.0);
		}
		return b;
	}

	public String especie() {
		return ESPECIE.getOrDefault(this.getType(), "atun");
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		String e = ESPECIE.get(this.getType());
		if ("pirana".equals(e)) {
			this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.6, true));
			this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false,
				(t, level) -> t.isInWater() && !(t instanceof Pez) && t.getHealth() < t.getMaxHealth() * 0.5F
					&& !(t instanceof Player p && (p.isCreative() || p.isSpectator()))));
		}
	}

	@Override
	public int getMaxSchoolSize() {
		return SOLITARIOS.contains(this.especie()) ? 1 : this.especie().equals("pirana") ? 6 : 10;
	}

	@Override
	public ItemStack getBucketItemStack() {
		return new ItemStack(ModItems.CUBOS.get(this.especie()));
	}

	@Override
	public void playerTouch(final Player player) {
		if ("pez_leon".equals(this.especie()) && player instanceof ServerPlayer sp && !player.isCreative()
				&& player.hurtServer(sp.level(), this.damageSources().mobAttack(this), 1.0F)) {
			player.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0), this);
		}
	}

	@Override
	public boolean doHurtTarget(final ServerLevel level, final net.minecraft.world.entity.Entity target) {
		boolean r = super.doHurtTarget(level, target);
		if (r) {
			this.playSound(SoundEvents.FOX_BITE, 0.6F, 1.6F);
		}
		return r;
	}

	@Override protected SoundEvent getAmbientSound() { return SoundEvents.COD_AMBIENT; }
	@Override protected SoundEvent getDeathSound() { return SoundEvents.COD_DEATH; }
	@Override protected SoundEvent getHurtSound(final DamageSource source) { return SoundEvents.COD_HURT; }
	@Override protected SoundEvent getFlopSound() { return SoundEvents.COD_FLOP; }
}
