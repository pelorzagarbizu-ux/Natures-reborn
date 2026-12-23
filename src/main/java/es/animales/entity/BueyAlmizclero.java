package es.animales.entity;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Buey almizclero: si asoma un cazador, los adultos cierran un círculo con las crías dentro y los cuernos hacia fuera.
 * Quien se acerque demasiado se lleva una embestida.
 */
public class BueyAlmizclero extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RAVAGER_AMBIENT, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH, null, 0.6F, 0.15F);
	public static final int ESCARBAR_NIEVE = 1, RUMIAR = 2, DESCANSAR = 3, RESOPLAR = 4, SACUDIRSE = 5, TUMBARSE = 6;
	private boolean enGuardia;

	public BueyAlmizclero(final EntityType<? extends BueyAlmizclero> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 46.0).add(Attributes.MOVEMENT_SPEED, 0.21).add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.ARMOR, 3.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.6; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new CirculoGoal());
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		Vec3 d = objetivo.position().subtract(this.position()).multiply(1, 0, 1).normalize();
		objetivo.push(d.x * 0.9, 0.35, d.z * 0.9);
	}

	public boolean enGuardia() { return this.enGuardia; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.enGuardia ? 1.0F : 0.0F; }

	/** Un cazador que da miedo a la manada: lobos, fieras del mod o quien haya pegado a uno de ellos. */
	private @Nullable LivingEntity amenaza() {
		LivingEntity peor = null;
		for (LivingEntity e : Util.cerca(this, LivingEntity.class, 14)) {
			boolean mala = e instanceof AnimalBase a && a.caracter() == Caracter.AGRESIVO && !a.isTame() && !a.isBaby() && a.getBbWidth() > 0.6F
				|| e instanceof net.minecraft.world.entity.animal.wolf.Wolf w && !w.isTame()
				|| e == this.getTarget() || e == this.getLastHurtByMob();
			if (mala && !(e instanceof BueyAlmizclero) && (peor == null || this.distanceToSqr(e) < this.distanceToSqr(peor))) {
				peor = e;
			}
		}
		return peor;
	}

	/** Cada adulto tiene su sitio en el corro y mira hacia fuera; las crías se meten en el centro. */
	private final class CirculoGoal extends Goal {
		private @Nullable LivingEntity malo;
		private Vec3 centro = Vec3.ZERO, sitio = Vec3.ZERO;
		private int ticks;

		CirculoGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		private List<BueyAlmizclero> manada() {
			List<BueyAlmizclero> m = new java.util.ArrayList<>(Util.cerca(BueyAlmizclero.this, BueyAlmizclero.class, 14));
			m.add(BueyAlmizclero.this);
			m.sort(Comparator.comparingInt(Entity::getId));
			return m;
		}

		@Override
		public boolean canUse() {
			if (BueyAlmizclero.this.isTame() || BueyAlmizclero.this.random.nextInt(reducedTickDelay(10)) != 0) {
				return false;
			}
			this.malo = BueyAlmizclero.this.amenaza();
			return this.malo != null && this.lejos() && this.manada().size() >= 3;
		}

		/** Si lo tiene encima, deja el corro un momento y embiste. */
		private boolean lejos() {
			return BueyAlmizclero.this.isBaby() || BueyAlmizclero.this.distanceTo(this.malo) > 4.5F;
		}

		@Override
		public void start() {
			this.ticks = 0;
			this.colocar();
			BueyAlmizclero.this.llamar("grito", 1.0F);
		}

		private void colocar() {
			List<BueyAlmizclero> m = this.manada();
			// el centro lo pone el que ya estuviera en guardia; si no, la media de la manada
			Vec3 suma = Vec3.ZERO;
			for (BueyAlmizclero b : m) {
				suma = suma.add(b.position());
			}
			this.centro = suma.scale(1.0 / m.size());
			m.removeIf(BueyAlmizclero::isBaby);
			if (BueyAlmizclero.this.isBaby() || m.isEmpty()) {
				this.sitio = this.centro;
				return;
			}
			double a = Math.PI * 2 * m.indexOf(BueyAlmizclero.this) / m.size(), r = Math.max(1.8, m.size() * 0.42);
			this.sitio = this.centro.add(Math.cos(a) * r, 0, Math.sin(a) * r);
		}

		@Override
		public boolean canContinueToUse() {
			return this.malo != null && this.malo.isAlive() && this.lejos() && BueyAlmizclero.this.distanceTo(this.malo) < 18;
		}

		@Override
		public void tick() {
			BueyAlmizclero yo = BueyAlmizclero.this;
			if (++this.ticks == 30) {
				this.colocar();   // cuando ya han llegado casi todos, se aprietan
			}
			double d = yo.position().multiply(1, 0, 1).distanceToSqr(this.sitio.multiply(1, 0, 1));
			if (d > 1.2 && !yo.enGuardia) {
				if (this.ticks % 5 == 1) {
					yo.getNavigation().moveTo(this.sitio.x, yo.getY(), this.sitio.z, 1.5);
				}
				if (this.ticks > 80 && yo.getNavigation().isDone()) {
					yo.enGuardia = !yo.isBaby();   // no cabe mejor: se planta donde está
				}
				return;
			}
			yo.getNavigation().stop();
			yo.enGuardia = !yo.isBaby();
			Vec3 fuera = yo.position().subtract(this.centro).multiply(1, 0, 1);
			if (yo.isBaby() || fuera.lengthSqr() < 0.01) {
				yo.getLookControl().setLookAt(this.malo);
			} else {
				Vec3 mira = yo.getEyePosition().add(fuera.normalize().scale(6));
				yo.getLookControl().setLookAt(mira.x, mira.y - 0.4, mira.z);
				yo.setYRot(Mth.approachDegrees(yo.getYRot(), (float) (Mth.atan2(fuera.z, fuera.x) * Mth.RAD_TO_DEG) - 90F, 12F));
				yo.yBodyRot = yo.getYRot();
			}
			if (!yo.isBaby() && yo.distanceTo(this.malo) < 6) {
				yo.setTarget(this.malo);
			}
		}

		@Override
		public void stop() {
			BueyAlmizclero.this.enGuardia = false;
			if (this.malo != null && !BueyAlmizclero.this.isBaby() && this.malo.isAlive() && BueyAlmizclero.this.distanceTo(this.malo) <= 4.5F) {
				BueyAlmizclero.this.setTarget(this.malo);
			}
			this.malo = null;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(ESCARBAR_NIEVE, 114);
		} else if (dado < 44) {
			this.empezarAccion(RUMIAR, 200);
		} else if (dado < 60) {
			this.empezarAccion(DESCANSAR, 160);
		} else if (dado < 74) {
			this.empezarAccion(RESOPLAR, 60);
		} else if (dado < 88) {
			this.empezarAccion(SACUDIRSE, 56);
		} else {
			this.empezarAccion(TUMBARSE, 200);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ESCARBAR_NIEVE && pasados < 66 && pasados % 18 == 9) {
			this.playSound(SoundEvents.SNOW_BREAK, 0.4F, 0.8F);
			BlockState suelo = level.getBlockState(this.blockPosition().below());
			if (!suelo.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 1.2, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 1.2, 8, 0.2, 0.05, 0.2, 0.05);
			}
		}
		if (accion == RESOPLAR && (pasados == 4 || pasados == 40)) {
			this.llamar("bajo", 0.6F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.06; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.SWEET_BERRIES);
	}
}
