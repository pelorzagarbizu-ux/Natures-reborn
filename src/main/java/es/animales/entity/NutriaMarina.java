package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Nutria marina: vive tumbada en las olas. Guarda su piedra favorita y con ella abre las almejas en la barriga.
 */
public class NutriaMarina extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.4F, 0.08F);
	public static final int ERGUIRSE = 1, LIMPIARSE = 2, RASCARSE = 3, ABRIR_ALMEJA = 4, ACICALARSE = 5, CROQUETA = 6;
	public static final int ESP_COMER = 0;

	public NutriaMarina(final EntityType<? extends NutriaMarina> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.24);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(ItemTags.FISHES); }
	@Override public boolean enSuSitio() { return super.enSuSitio() || this.isInWater() && !this.isUnderWater(); }

	/** Boca arriba: parada en el agua o haciendo sus cosas en ella. */
	public boolean flotando() {
		return this.isInWater() && !this.onGround() && (this.accion() >= ABRIR_ALMEJA || this.getDeltaMovement().horizontalDistanceSqr() < 0.0004);
	}

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.flotando() ? 1.0F : 0.0F; }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (this.isInWater() && !this.onGround()) {
			if (dado < 45) {
				this.empezarAccion(ABRIR_ALMEJA, 136);
			} else if (dado < 80) {
				this.empezarAccion(ACICALARSE, 120);
			} else {
				this.empezarAccion(CROQUETA, 70);
			}
		} else if (this.onGround()) {
			if (dado < 40) {
				this.empezarAccion(ERGUIRSE, 110);
			} else if (dado < 75) {
				this.empezarAccion(LIMPIARSE, 110);
			} else {
				this.empezarAccion(RASCARSE, 100);
			}
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ABRIR_ALMEJA) {
			if (pasados >= 16 && pasados <= 76 && pasados % 8 == 0) {   // toc, toc, toc
				this.playSound(SoundEvents.STONE_HIT, 0.5F, 1.5F);
			} else if (pasados == 80) {
				this.playSound(SoundEvents.TURTLE_EGG_CRACK, 0.7F, 1.0F);
			} else if (pasados == 96 || pasados == 110 || pasados == 122) {
				this.playSound(SoundEvents.FOX_EAT, 0.6F, 1.4F);
			} else if (pasados == 126) {
				this.heal(3.0F);
				if (this.isTame() && this.random.nextInt(12) == 0) {   // de vez en cuando te regala la concha
					this.spawnAtLocation(level, new ItemStack(Items.NAUTILUS_SHELL));
				}
			}
		} else if (accion == CROQUETA && pasados % 10 == 0) {
			level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 0.4, this.getZ(), 10, 0.4, 0.1, 0.4, 0.1);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 95 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 0.95; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.isInWater() && !this.onGround() && this.getNavigation().isDone()) {   // el pelo la hace flotar como un corcho
			Vec3 v = this.getDeltaMovement();
			double hondo = this.getFluidHeight(FluidTags.WATER) - 0.42;
			this.setDeltaMovement(v.x * 0.9, this.isUnderWater() ? Math.min(0.12, v.y + 0.02) : Mth.clamp(hondo * 0.15, -0.05, 0.05), v.z * 0.9);
			this.setXRot(this.getXRot() * 0.8F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
