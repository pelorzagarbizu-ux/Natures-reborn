package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * León: agresivo y cazador en manada. Los machos tienen melena. Ruge al ver a su presa y avisa a la manada;
 * cazan cebras. Los machos pasan mucho rato tumbados al sol.
 */
public class Leon extends AnimalBase {
	public static final int ESP_RUGIDO = 0;
	public static final int ESP_TUMBARSE = 1;
	private static final EntityDataAccessor<Boolean> DATA_MACHO = SynchedEntityData.defineId(Leon.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.7F, 0.15F);

	public Leon(final EntityType<? extends Leon> type, final Level level) {
		super(type, level);
		if (!level.isClientSide()) {
			this.entityData.set(DATA_MACHO, this.random.nextInt(3) == 0);
		}
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 32.0).add(Attributes.MOVEMENT_SPEED, 0.27)
			.add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected boolean acecha() { return !this.macho(); }
	@Override protected double velocidadAtaque() { return 1.35; }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_MACHO, false);
	}

	public boolean macho() { return this.entityData.get(DATA_MACHO); }

	@Override
	protected net.minecraft.network.chat.Component getTypeName() {
		return this.macho() ? super.getTypeName() : net.minecraft.network.chat.Component.translatable("entity.animales.leona");
	}

	@Override
	protected void guardarPropio(final ValueOutput out) { out.putBoolean("macho", this.macho()); }

	@Override
	protected void leerPropio(final ValueInput in) { this.entityData.set(DATA_MACHO, in.getBooleanOr("macho", this.macho())); }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Cebra.class, 40, true, false, null));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_TUMBARSE, 400, 500, m -> Util.esDeDia(m.level()), m -> {}));
	}

	/** Solo cazan jugadores de noche o si están muy cerca; de día las hembras van a por cebras. */
	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return !Util.esDeDia(level) || this.distanceTo(objetivo) < 6;
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_RUGIDO);
		this.playSound(SoundEvents.RAVAGER_ROAR, 1.6F, this.macho() ? 0.75F : 0.95F);
		for (Leon l : Util.cerca(this, Leon.class, 16)) {
			if (l.getTarget() == null && !l.isBaby() && !l.isTame()) {
				l.setTarget(objetivo);
			}
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.especial[ESP_TUMBARSE].isStarted() && this.getTarget() == null && this.level().isClientSide();
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.MUTTON);
	}
}
