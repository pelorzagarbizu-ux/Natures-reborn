package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Beluga: canta, dice que sí y que no con la cabeza, y sopla anillos de burbujas. Si pasas por delante de uno, respiras.
 */
public class Beluga extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 1.1F, 0.1F);
	public static final int PLANEAR = 1, CANTAR = 2, SI_Y_NO = 3, ESTIRARSE = 4, BALANCEO = 5, ANILLO = 6;
	public static final int ESP_SALTO = 0;

	public Beluga(final EntityType<? extends Beluga> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 32.0).add(Attributes.MOVEMENT_SPEED, 0.95);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	/** Un aro que se abre delante del morro; da aire a quien bucee por ahí. */
	public void soplarAnillo(final ServerLevel level) {
		Vec3 d = Vec3.directionFromRotation(this.getXRot(), this.yBodyRot), lado = Vec3.directionFromRotation(0, this.yBodyRot + 90F), arriba = lado.cross(d).normalize();
		Vec3 boca = this.position().add(0, this.getBbHeight() * 0.5, 0).add(d.scale(this.getBbWidth() * 0.9 + 0.4));
		for (int k = 0; k < 28; k++) {
			double a = Math.PI * 2 * k / 28;
			Vec3 r = lado.scale(Math.cos(a)).add(arriba.scale(Math.sin(a))), p = boca.add(r.scale(0.45)), v = r.scale(0.35).add(d.scale(0.9));
			level.sendParticles(ParticleTypes.BUBBLE, p.x, p.y, p.z, 0, v.x, v.y, v.z, 0.35);
		}
		this.playSound(SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, 0.7F, 1.4F);
		for (Player p : Util.cerca(this, Player.class, 5)) {
			if (p.isUnderWater()) {
				p.setAirSupply(Math.min(p.getMaxAirSupply(), p.getAirSupply() + 120));
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(PLANEAR, 150);
		} else if (dado < 40) {
			this.empezarAccion(CANTAR, 110);
		} else if (dado < 56) {
			this.empezarAccion(SI_Y_NO, 100);
		} else if (dado < 66) {
			this.empezarAccion(ESTIRARSE, 110);
		} else if (dado < 78) {
			this.empezarAccion(BALANCEO, 140);
		} else {
			this.empezarAccion(ANILLO, 60);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ANILLO && pasados == 16) {
			this.soplarAnillo(level);
		}
		if (accion == CANTAR && pasados == 14) {
			this.llamar("grito", 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 54 ? 0 : dado < 78 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.8; case 2 -> 1.05; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
