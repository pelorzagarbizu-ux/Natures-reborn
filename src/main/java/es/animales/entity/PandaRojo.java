package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Panda rojo: pacífico, tímido y adorable. Mordisquea bambú y se levanta sobre las patas traseras con los brazos en
 * alto cuando se asusta. Se domestica con bambú; domesticado se te sube a los hombros y se enrosca alrededor de tu
 * cuello (agáchate y haz clic con la mano vacía; vuelve a agacharte para que se baje).
 */
public class PandaRojo extends AnimalBase {
	public static final int ESP_SUSTO = 0;
	public static final int ESP_COMER = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PANDA_AMBIENT, SoundEvents.PANDA_HURT, SoundEvents.PANDA_DEATH,
		SoundEvents.PANDA_STEP, 1.6F, 0.05F);

	public PandaRojo(final EntityType<? extends PandaRojo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.24);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.BAMBOO); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0, 1.22, 0); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_COMER, 80, 300, m -> true,
			m -> { if (m.tickCount % 15 == 0) m.playSound(SoundEvents.PANDA_EAT, 0.5F, 1.6F); }));
	}

	@Override
	public boolean hurtServer(final net.minecraft.server.level.ServerLevel level, final net.minecraft.world.damagesource.DamageSource source, final float damage) {
		boolean r = super.hurt(source, damage);
		if (r) {
			this.animacionEspecial(ESP_SUSTO);
		}
		return r;
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.subidoAlDueno() ? 1.0F : 0.0F;   // enroscado en el cuello
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, LIMPIARSE = 2, OLFATEAR = 3, RASCARSE = 4, SACUDIR_COLA = 5, ESTIRARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ERGUIRSE, 110);
		} else if (dado >= 20 && dado < 38 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(LIMPIARSE, 100);
		} else if (dado >= 38 && dado < 60 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado >= 60 && dado < 74 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 74 && dado < 90 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(SACUDIR_COLA, 90);
		} else if (dado >= 90 && dado < 102 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRARSE, 110);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 42 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.08 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BAMBOO) || s.is(Items.SWEET_BERRIES) || s.is(Items.APPLE);
	}
}
