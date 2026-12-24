package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Tiburón ballena: el pez más grande del mundo no hace daño a nadie. Pasea con la boca abierta y con séquito.
 */
public class TiburonBallena extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.3F, 0.0F);
	public static final int PLANEAR = 1, BOCANADA = 2, VUELTA_ENTERA = 3, COMER_DE_PIE = 4, MECERSE = 5, SACUDIRSE = 6;
	private int filtra, espera = 300;

	public TiburonBallena(final EntityType<? extends TiburonBallena> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 110.0).add(Attributes.MOVEMENT_SPEED, 0.6).add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected double velocidadHuida() { return 1.3; }

	public boolean filtrando() { return this.filtra > 0; }

	/** Boca abierta y a pasear: todo lo pequeño para dentro. */
	public void filtrar(final int ticks) { this.filtra = ticks; }

	@Override
	protected float objetivoValor(final int i) { return i == 2 && this.filtrando() ? 1.0F : 0.0F; }

	/** Los peces pequeños nadan a su sombra; devuelve cuántos van con él. */
	public int sequito(final ServerLevel level) {
		int n = 0;
		for (AbstractFish pez : level.getEntitiesOfClass(AbstractFish.class, this.getBoundingBox().inflate(9))) {
			if (n >= 8) {
				break;
			}
			n++;
			Vec3 sitio = this.position().add(this.getLookAngle().scale(1.5 - n % 4)).add(n % 2 == 0 ? 1.6 : -1.6, -0.6, 0);
			if (pez.distanceToSqr(sitio) > 6) {
				pez.getNavigation().moveTo(sitio.x, sitio.y, sitio.z, 1.4);
			}
		}
		return n;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(PLANEAR, 170);
		} else if (dado < 42) {
			this.empezarAccion(BOCANADA, 110);
		} else if (dado < 54) {
			this.empezarAccion(VUELTA_ENTERA, 160);
		} else if (dado < 70) {
			this.empezarAccion(COMER_DE_PIE, 160);
		} else if (dado < 86) {
			this.empezarAccion(MECERSE, 140);
		} else {
			this.empezarAccion(SACUDIRSE, 64);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BOCANADA && pasados > 10 && pasados < 60 && pasados % 6 == 0) {
			Vec3 boca = this.position().add(this.getLookAngle().scale(3.2));
			level.sendParticles(ParticleTypes.BUBBLE, boca.x, boca.y + 0.6, boca.z, 8, 0.6, 0.3, 0.6, 0.02);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 74 ? 1 : dado < 96 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.filtra > 0) {
			this.filtra--;
		} else if (--this.espera <= 0) {
			this.espera = 500 + this.random.nextInt(900);
			this.filtrar(200 + this.random.nextInt(200));
		}
		if (this.tickCount % 20 == 0 && this.isInWater()) {
			this.sequito(level);
			// si nadas a su lado, su estela te lleva
			for (Player p : level.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(4), Player::isInWater)) {
				p.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 50, 0, true, false, true), this);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return false;
	}
}
