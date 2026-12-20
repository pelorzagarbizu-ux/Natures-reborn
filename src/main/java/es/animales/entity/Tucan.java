package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Tucán: pacífico y volador, con un pico enorme y colorido. Se domestica con bayas dulces; domesticado se te posa
 * en el hombro (agáchate y haz clic con la mano vacía; vuelve a agacharte para que se baje).
 */
public class Tucan extends AnimalBase {
	public static final int ESP_PICOTEAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.PARROT_STEP, 0.75F, 0.1F);

	public Tucan(final EntityType<? extends Tucan> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return !this.subidoAlDueno(); }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0.42, 1.38, 0); }

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.onGround() || this.subidoAlDueno() || this.isInSittingPose() ? 0.0F : 1.0F;   // volando
			default -> 0.0F;
		};
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int PICOTEAR = 1, ACICALARSE = 2, LANZAR_FRUTA = 3, ESTIRAR_ALA = 4, DORMITAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()) {
			this.empezarAccion(PICOTEAR, 90);
		} else if (dado >= 26 && dado < 48 && this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()) {
			this.empezarAccion(ACICALARSE, 110);
		} else if (dado >= 48 && dado < 68 && this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()) {
			this.empezarAccion(LANZAR_FRUTA, 60);
		} else if (dado >= 68 && dado < 84 && this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()) {
			this.empezarAccion(ESTIRAR_ALA, 70);
		} else if (dado >= 84 && dado < 98 && this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose()) {
			this.empezarAccion(DORMITAR, 240);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == LANZAR_FRUTA) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.PARROT_AMBIENT, 0.6F, 1.6F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 68 ? 1 : dado < 88 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 2 ? 0.72 : this.variante() == 3 ? 0.62 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES);
	}
}
