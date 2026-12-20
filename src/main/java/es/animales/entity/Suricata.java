package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Suricata: pacífica y vigilante. Se yergue sobre las patas traseras a hacer de centinela y, si ve un peligro,
 * da la voz de alarma y todas salen corriendo. Se domestica con grillos; domesticada vigila por ti y hace brillar
 * a los monstruos que se acercan.
 */
public class Suricata extends AnimalBase {
	private static final EntityDataAccessor<Boolean> DATA_CENTINELA = SynchedEntityData.defineId(Suricata.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RABBIT_AMBIENT, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH, null, 1.5F, 0.0F);
	private int vigilando;

	public Suricata(final EntityType<? extends Suricata> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.3);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(ModItems.GRILLO); }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_CENTINELA, false);
	}

	public boolean centinela() { return this.entityData.get(DATA_CENTINELA); }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 2 ? 1.05 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.vigilando > 0) {
			this.vigilando--;
			this.getNavigation().stop();
			if (this.vigilando == 0) {
				this.entityData.set(DATA_CENTINELA, false);
			}
			// ¿hay peligro? un monstruo o (si es salvaje) un jugador que no va agachado
			if (this.tickCount % 10 == 0) {
				LivingEntity peligro = level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(10),
					e -> e.isAlive() && (e instanceof Enemy || !this.isTame() && e instanceof Player p && !p.isShiftKeyDown() && !p.isCreative() && !p.isSpectator()))
					.stream().min(java.util.Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
				if (peligro != null) {
					this.playSound(SoundEvents.RABBIT_JUMP, 1.2F, 1.8F);
					this.playSound(SoundEvents.PARROT_AMBIENT, 1.0F, 1.9F);
					for (Suricata s : Util.cerca(this, Suricata.class, 12)) {
						if (!s.isTame()) {
							s.setLastHurtByMob(peligro);
							s.vigilando = 0;
							s.entityData.set(DATA_CENTINELA, false);
						}
					}
					if (!this.isTame()) {
						this.setLastHurtByMob(peligro);
					}
					this.vigilando = 0;
					this.entityData.set(DATA_CENTINELA, false);
				}
			}
		} else if (this.getTarget() == null && this.getLastHurtByMob() == null && this.onGround() && this.random.nextInt(300) == 0) {
			this.vigilando = 100 + this.random.nextInt(100);
			this.entityData.set(DATA_CENTINELA, true);
		}
	}

	@Override
	protected void ayudarDueno(final ServerLevel level, final LivingEntity dueno) {
		if (this.tickCount % 100 == 0 && this.distanceTo(dueno) < 16) {
			boolean aviso = false;
			for (LivingEntity m : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(16), e -> e instanceof Enemy && e.isAlive())) {
				m.addEffect(new MobEffectInstance(MobEffects.GLOWING, 120, 0, false, false));
				aviso = true;
			}
			if (aviso) {
				this.entityData.set(DATA_CENTINELA, true);
				this.vigilando = 40;
				this.playSound(SoundEvents.PARROT_AMBIENT, 1.0F, 1.9F);
			}
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && (this.centinela() || this.isInSittingPose()) ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, CAVAR = 2, LIMPIARSE = 3, OLFATEAR = 4, RASCARSE = 5, ASOLEARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ERGUIRSE, 120);
		} else if (dado >= 22 && dado < 40 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(CAVAR, 100);
		} else if (dado >= 40 && dado < 56 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(LIMPIARSE, 100);
		} else if (dado >= 56 && dado < 78 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado >= 78 && dado < 92 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 92 && dado < 104 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ASOLEARSE, 140);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
