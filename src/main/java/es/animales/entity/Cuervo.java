package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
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
 * Cuervo: listo como él solo. Si te haces su amigo con gusanos, de vez en cuando te trae algo que brilla.
 */
public class Cuervo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.6F, 0.05F);
	public static final int ALISARSE = 1, GRAZNAR = 2, LADEAR_CABEZA = 3, BRINCOS = 4, SACUDIR_PLUMAS = 5, PICOTEAR = 6;
	public static final int ESP_REGALO = 0;
	private int proximoRegalo = 2400, soltarEn = -1;

	public Cuervo(final EntityType<? extends Cuervo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.FLYING_SPEED, 0.55).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return !this.subidoAlDueno(); }

	@Override
	protected float objetivoValor(final int i) {
		boolean suelto = !this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose() && !this.agarrado() && !this.isInWater();
		return i == 1 && suelto ? 1.0F : 0.0F;
	}

	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(ModItems.GUSANO) || s.is(Items.SWEET_BERRIES); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0.4, 1.38, 0); }

	/** Cosas que brillan: casi siempre calderilla. */
	public ItemStack regalo() {
		int d = this.random.nextInt(100);
		return new ItemStack(d < 34 ? Items.IRON_NUGGET : d < 62 ? Items.GOLD_NUGGET : d < 76 ? Items.GLASS_BOTTLE : d < 88 ? Items.AMETHYST_SHARD : d < 95 ? Items.LAPIS_LAZULI : d < 99 ? Items.EMERALD : Items.DIAMOND);
	}

	/** Para las pruebas: que traiga algo ya. */
	public void impaciente() { this.proximoRegalo = 0; }

	@Override
	protected void ayudarDueno(final ServerLevel level, final LivingEntity dueno) {
		if (this.soltarEn >= 0 && --this.soltarEn < 0) {
			this.spawnAtLocation(level, this.regalo());
			this.llamar("voz", 0.8F);
		}
		if (this.isBaby() || this.subidoAlDueno() || --this.proximoRegalo > 0 || !this.onGround() || this.distanceTo(dueno) > 6) {
			return;
		}
		this.proximoRegalo = 4800 + this.random.nextInt(4800);   // de cuatro a ocho minutos
		this.terminarAccion();
		this.getNavigation().stop();
		this.lookAt(dueno, 360F, 30F);
		this.animacionEspecial(ESP_REGALO);
		this.soltarEn = 14;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 36) {
			this.empezarAccion(GRAZNAR, 74);
		} else if (dado < 58) {
			this.empezarAccion(LADEAR_CABEZA, 102);
		} else if (dado < 74) {
			this.empezarAccion(BRINCOS, 72);
		} else if (dado < 86) {
			this.empezarAccion(SACUDIR_PLUMAS, 60);
		} else {
			this.empezarAccion(PICOTEAR, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == GRAZNAR && pasados == 6) {
			this.llamar("grito", 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 93 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.08; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(Items.CHICKEN) || s.is(Items.SWEET_BERRIES);
	}
}
