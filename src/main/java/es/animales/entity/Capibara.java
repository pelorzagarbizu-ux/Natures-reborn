package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Capibara: pacífica, tranquilísima y sociable. Le encanta el agua. Los animales pequeños (gallinas, conejos,
 * suricatas, erizos...) se le suben encima a descansar. Se domestica con sandía; domesticada lleva a tus mascotas.
 */
public class Capibara extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.PANDA_HURT, SoundEvents.PANDA_DEATH,
		SoundEvents.PANDA_STEP, 1.3F, 0.1F);
	private int conPasajero;

	public Capibara(final EntityType<? extends Capibara> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.2);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.MELON_SLICE); }

	private static boolean pequeno(final Entity e) {
		return e instanceof Chicken || e instanceof Rabbit || e instanceof Suricata || e instanceof Erizo || e instanceof Ardilla
			|| e instanceof Tucan || e instanceof Camaleon || e instanceof PandaRojo || e instanceof Mapache;
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 2 ? 1.1 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.isVehicle()) {
			if (++this.conPasajero > 1200 && this.random.nextInt(100) == 0 || this.isInWater() && this.getFirstPassenger() instanceof Chicken) {
				this.ejectPassengers();
				this.conPasajero = 0;
			}
		} else if (!this.isBaby() && this.random.nextInt(this.isTame() ? 60 : 400) == 0) {
			for (Animal a : level.getEntitiesOfClass(Animal.class, this.getBoundingBox().inflate(3), Capibara::pequeno)) {
				if (a.isPassenger() || a.isBaby() && !(a instanceof Chicken)) {
					continue;
				}
				// domesticada: lleva a las mascotas del mismo dueño; salvaje: cualquier animalito
				boolean vale = !this.isTame() || a instanceof TamableAnimal t && t.isTame() && this.getOwnerUUID() != null
					&& this.getOwnerUUID().equals(t.getOwnerUUID()) && !t.isOrderedToSit();
				if (vale && !(a instanceof AnimalBase ab && ab.subidoAlDueno())) {
					a.startRiding(this, true);
					this.conPasajero = 0;
					break;
				}
			}
		}
	}

	@Override
	protected boolean canAddPassenger(final Entity passenger) {
		return this.getPassengers().isEmpty() && pequeno(passenger);
	}

	@Override
	protected Vec3 getPassengerAttachmentPoint(final Entity passenger, final net.minecraft.world.entity.EntityDimensions dim, final float scale) {
		return new Vec3(0, dim.height() * 0.92, 0.05);
	}

	@Override
	public LivingEntity getControllingPassenger() {
		return null;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR = 1, PASTAR = 2, MOVER_OREJAS = 3, RASCARSE = 4, SACUDIRSE = 5, ESTIRARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 24 && dado < 46 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(PASTAR, 120);
		} else if (dado >= 46 && dado < 62 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(MOVER_OREJAS, 80);
		} else if (dado >= 62 && dado < 76 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 76 && dado < 88 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(SACUDIRSE, 60);
		} else if (dado >= 88 && dado < 100 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRARSE, 110);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 70 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(ModItems.GUSANO);
	}
}
