package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Escarabajo hércules: fortísimo. Los machos se miden metiendo el cuerno por debajo y levantando al otro por los aires.
 */
public class EscarabajoHercules extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 0.8F, 0.06F);
	public static final int ENSENAR_CUERNO = 1, LIMPIAR_ANTENA = 2, ABRIR_ELITROS = 3, COMER = 4, ESTIRAR_PATAS = 5, DORMIR = 6;
	public static final int ESP_LEVANTAR = 0, ESP_PATALEAR = 1;
	private @Nullable EscarabajoHercules rival;
	private int duelo;
	private boolean gana;

	public EscarabajoHercules(final EntityType<? extends EscarabajoHercules> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.16).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.ARMOR, 10.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.6).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new DueloGoal());
	}

	/** También a ti: el que lo molesta sale por los aires. */
	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.push(0, 0.45, 0);
		this.llamar("voz", 0.8F);
	}

	public boolean enDuelo() { return this.duelo > 0; }
	public boolean gana() { return this.gana; }

	/** Los dos se plantan cara a cara; el más grande suele ganar. */
	public void retar(final EscarabajoHercules otro) {
		this.rival = otro;
		otro.rival = this;
		this.duelo = otro.duelo = 100;
		this.gana = this.random.nextFloat() < 0.5F + (this.getScale() - otro.getScale());
		otro.gana = !this.gana;
		this.terminarAccion();
		otro.terminarAccion();
	}

	private final class DueloGoal extends Goal {
		DueloGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override public boolean canUse() { return EscarabajoHercules.this.duelo > 0 && EscarabajoHercules.this.rival != null; }
		@Override public boolean canContinueToUse() { return this.canUse() && EscarabajoHercules.this.rival.isAlive() && EscarabajoHercules.this.getTarget() == null; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			EscarabajoHercules yo = EscarabajoHercules.this;
			int t = 100 - yo.duelo;
			double d = yo.distanceTo(yo.rival), justo = yo.getBbWidth() + 0.25;
			if (yo.onGround() && t < 58) {
				yo.lookAt(yo.rival, 20F, 30F);
				yo.yBodyRot = yo.getYRot();
			}
			if (t < 44 && d > justo + 0.2) {
				yo.getMoveControl().setWantedPosition(yo.rival.getX(), yo.rival.getY(), yo.rival.getZ(), 1.2);
			} else {
				yo.getNavigation().stop();
			}
			if (t < 40 && t % 14 == 7) {   // empujones y chirridos
				yo.level().broadcastEntityEvent(yo, EVENTO_ATAQUE);
				yo.llamar("voz", 0.5F);
			}
			if (t == 44) {
				yo.animacionEspecial(yo.gana ? ESP_LEVANTAR : ESP_PATALEAR);
				yo.llamar(yo.gana ? "grito" : "voz", 0.8F);
			}
			if (!yo.gana && t >= 57 && t <= 72 && d < justo + 1.2) {   // en vilo, encima del cuerno del otro
				Vec3 f = Vec3.directionFromRotation(0, yo.rival.yBodyRot).scale(justo * 0.8);
				double alto = yo.rival.getY() + 0.55 * Math.min(1.0, (t - 56) / 5.0);
				yo.setDeltaMovement(Vec3.ZERO);
				yo.setPos(yo.rival.getX() + f.x, alto, yo.rival.getZ() + f.z);
			}
			if (!yo.gana && t == 73) {   // y afuera
				Vec3 f = Vec3.directionFromRotation(0, yo.rival.yBodyRot);
				yo.setDeltaMovement(f.x * 0.3, 0.3, f.z * 0.3);
				yo.playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 0.4F, 1.5F);
			}
			yo.duelo--;
		}

		@Override
		public void stop() {
			EscarabajoHercules.this.duelo = 0;
			EscarabajoHercules.this.rival = null;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(ENSENAR_CUERNO, 80);
		} else if (dado < 40) {
			this.empezarAccion(LIMPIAR_ANTENA, 100);
		} else if (dado < 58) {
			this.empezarAccion(ABRIR_ELITROS, 90);
		} else if (dado < 76) {
			this.empezarAccion(COMER, 110);
		} else if (dado < 88) {
			this.empezarAccion(ESTIRAR_PATAS, 110);
		} else {
			this.empezarAccion(DORMIR, 170);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ABRIR_ELITROS && pasados == 18) {
			this.playSound(SoundEvents.BEE_LOOP, 0.35F, 0.7F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 68 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.92; case 2 -> 0.85; case 3 -> 1.1; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tickCount % 200 == 0 && this.duelo <= 0 && !this.isBaby() && this.getTarget() == null && !this.isInWater() && this.random.nextInt(3) == 0) {
			for (EscarabajoHercules o : Util.cerca(this, EscarabajoHercules.class, 5)) {
				if (!o.isBaby() && !o.enDuelo() && o.getTarget() == null && !o.isInWater()) {
					this.retar(o);
					break;
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.APPLE) || s.is(Items.SUGAR);
	}
}
