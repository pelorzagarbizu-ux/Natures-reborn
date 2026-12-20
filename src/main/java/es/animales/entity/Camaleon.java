package es.animales.entity;

import es.animales.ModEffects;
import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Camaleón: pacífico y lento. Cambia poco a poco de color hasta parecerse al bloque que pisa, mueve los ojos por
 * separado y lanza la lengua. Es verde y matiza su color según el bloque que pisa. Se domestica con grillos; si lo llevas cerca, los monstruos te ven desde más cerca.
 */
public class Camaleon extends AnimalBase {
	public static final int ESP_LENGUA = 0;
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.FROG_HURT, SoundEvents.FROG_DEATH, null, 1.4F, 0.0F);
	private int colorActual = 0xFFFFFF;

	public Camaleon(final EntityType<? extends Camaleon> type, final Level level) {
		super(type, level);
		this.ponerTinte(0xFF000000 | this.colorActual);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.12);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(ModItems.GRILLO); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_LENGUA, 12, 200, m -> true,
			m -> { if (m.tickCount % 12 == 0) m.playSound(SoundEvents.FROG_TONGUE, 0.6F, 1.6F); }));
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.15 : this.variante() == 2 ? 0.9 : this.variante() == 3 ? 0.55 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tickCount % 5 == 0) {
			// se acerca poco a poco al color del suelo
			// matiza su verde hacia el color del suelo (sin perderlo: mezcla con blanco)
			int suelo = Util.colorSuelo(level, this.blockPosition());
			int obj = (255 - (int) ((255 - ((suelo >> 16) & 255)) * 0.4)) << 16 | (255 - (int) ((255 - ((suelo >> 8) & 255)) * 0.4)) << 8
				| (255 - (int) ((255 - (suelo & 255)) * 0.4));
			int r = mezclar((this.colorActual >> 16) & 255, (obj >> 16) & 255);
			int g = mezclar((this.colorActual >> 8) & 255, (obj >> 8) & 255);
			int b = mezclar(this.colorActual & 255, obj & 255);
			this.colorActual = r << 16 | g << 8 | b;
			this.ponerTinte(0xFF000000 | this.colorActual);
		}
	}

	private static int mezclar(final int a, final int b) {
		return a + (int) Math.signum(b - a) * Math.max(1, Math.abs(b - a) / 6);
	}

	@Override
	protected void ayudarDueno(final ServerLevel level, final LivingEntity dueno) {
		if (this.tickCount % 40 == 0 && this.distanceTo(dueno) < 8) {
			dueno.addEffect(new MobEffectInstance(ModEffects.CAMUFLAJE, 100, 0, true, true));
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ENROLLAR_COLA = 1, MECERSE = 2, ACECHAR = 3, INFLARSE = 4, ESCANEAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24 && this.onGround()) {
			this.empezarAccion(ENROLLAR_COLA, 120);
		} else if (dado >= 24 && dado < 46 && this.onGround()) {
			this.empezarAccion(MECERSE, 150);
		} else if (dado >= 46 && dado < 64 && this.onGround()) {
			this.empezarAccion(ACECHAR, 100);
		} else if (dado >= 64 && dado < 80 && this.onGround()) {
			this.empezarAccion(INFLARSE, 90);
		} else if (dado >= 80 && dado < 100 && this.onGround()) {
			this.empezarAccion(ESCANEAR, 130);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 65 ? 1 : dado < 87 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO);
	}
}
