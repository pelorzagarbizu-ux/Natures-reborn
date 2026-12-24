package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import es.animales.entity.Util;
import java.util.EnumSet;
import java.util.function.IntSupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Se agarra a un tronco, sube un trecho, se queda un rato mirando y baja.
 * Los saltadores (tarsio), de noche, pasan de un tronco a otro por el aire.
 */
public class TroncoGoal extends Goal {
	private static final int RADIO = 7, VUELO = 10;

	/** Un sitio donde agarrarse: el hueco pegado a la corteza y hacia dónde queda el tronco. */
	private record Agarre(BlockPos hueco, Direction tronco) {}

	private enum Fase { ANDAR, SUBIR, QUIETO, SALTO, BAJAR }

	private final AnimalBase bicho;
	private final int alto, unaDeCada, saltos;
	private final @Nullable IntSupplier ganas;
	private int alcance, vuelo = VUELO;   // alcance > 0: planea hasta troncos lejanos, perdiendo altura
	private Fase fase = Fase.ANDAR;
	private @Nullable Agarre sitio;
	private Vec3 desde = Vec3.ZERO;
	private int ticks, espera, subido, quedan;

	/** saltos: cuántas veces cambia de tronco como mucho (0: no salta). */
	public TroncoGoal(final AnimalBase bicho, final int alto, final int unaDeCada, final int saltos) { this(bicho, alto, unaDeCada, saltos, null); }

	/** ganas: sustituye a unaDeCada en cada momento (0: ninguna) y permite saltar también de día. */
	public TroncoGoal(final AnimalBase bicho, final int alto, final int saltos, final IntSupplier ganas) { this(bicho, alto, 1, saltos, ganas); }

	private TroncoGoal(final AnimalBase bicho, final int alto, final int unaDeCada, final int saltos, final @Nullable IntSupplier ganas) {
		this.bicho = bicho;
		this.alto = alto;
		this.unaDeCada = unaDeCada;
		this.saltos = saltos;
		this.ganas = ganas;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
	}

	/** En vez de saltar, planea hasta troncos que estén a esa distancia o menos. */
	public TroncoGoal planeando(final int bloques) {
		this.alcance = bloques;
		return this;
	}

	private boolean deNoche() { return this.ganas != null || !Util.esDeDia(this.bicho.level()); }

	@Override
	public boolean canUse() {
		int una = this.ganas != null ? this.ganas.getAsInt() : this.saltos > 0 && !this.deNoche() ? this.unaDeCada * 6 : this.unaDeCada;
		if (una <= 0 || this.bicho.getTarget() != null || this.bicho.isOrderedToSit() || this.bicho.isPassenger() || this.bicho.isInWater() || !this.bicho.onGround()
				|| this.bicho.accion() != 0 || this.bicho.getRandom().nextInt(reducedTickDelay(una)) != 0) {
			return false;
		}
		this.sitio = this.buscar(this.bicho.blockPosition(), RADIO, 1, true);
		return this.sitio != null;
	}

	/** Prueba huecos al azar con corteza al lado. */
	private @Nullable Agarre buscar(final BlockPos centro, final int radio, final int dy, final boolean enSuelo) {
		Level nivel = this.bicho.level();
		var azar = this.bicho.getRandom();
		for (int k = 0; k < 60; k++) {
			BlockPos p = centro.offset(azar.nextInt(2 * radio + 1) - radio, azar.nextInt(2 * dy + 1) - dy, azar.nextInt(2 * radio + 1) - radio);
			Direction d = Direction.Plane.HORIZONTAL.getRandomDirection(azar);
			Agarre a = new Agarre(p, d);
			if (this.sirve(a) && (!enSuelo || nivel.getBlockState(p.below()).isFaceSturdy(nivel, p.below(), Direction.UP) && this.sirve(new Agarre(p.above(), d)))) {
				return a;
			}
		}
		return null;
	}

	private boolean sirve(final Agarre a) {
		Level nivel = this.bicho.level();
		return nivel.getBlockState(a.hueco).isAir() && nivel.getBlockState(a.hueco.relative(a.tronco)).is(BlockTags.LOGS);
	}

	/** El punto exacto: pegado a la corteza. */
	private Vec3 punto(final Agarre a) {
		double k = 0.5 - this.bicho.getBbWidth() / 2 - 0.01;
		return new Vec3(a.hueco.getX() + 0.5 + a.tronco.getStepX() * k, a.hueco.getY(), a.hueco.getZ() + 0.5 + a.tronco.getStepZ() * k);
	}

	@Override
	public void start() {
		this.fase = Fase.ANDAR;
		this.ticks = 0;
		this.subido = 0;
		this.quedan = this.saltos > 0 && this.deNoche() ? 1 + this.bicho.getRandom().nextInt(this.saltos) : 0;
		Vec3 p = this.punto(this.sitio);
		this.bicho.getNavigation().moveTo(p.x, p.y, p.z, 1.1);
	}

	@Override public boolean requiresUpdateEveryTick() { return true; }

	@Override
	public boolean canContinueToUse() {
		return this.sitio != null && this.bicho.hurtTime == 0 && this.bicho.getTarget() == null && !this.bicho.isOrderedToSit() && !this.bicho.subidoAlDueno()
			&& (this.fase != Fase.ANDAR || this.ticks < 140);
	}

	private void mirar(final Direction d) {
		float g = d.toYRot();
		this.bicho.setYRot(g);
		this.bicho.yBodyRot = g;
		if (this.fase != Fase.QUIETO) {
			this.bicho.yHeadRot = g;
		}
	}

	private void agarrar(final boolean si, final boolean salto) {
		this.bicho.trepar(si, salto);
		this.bicho.setNoGravity(si || salto);
	}

	private void poner(final Vec3 p) {
		this.bicho.setDeltaMovement(Vec3.ZERO);
		this.bicho.setPos(p.x, p.y, p.z);
		this.bicho.resetFallDistance();
	}

	@Override
	public void tick() {
		this.ticks++;
		if (this.sitio == null) {
			return;   // acaba de soltarse; el objetivo se cierra en el siguiente repaso
		}
		Vec3 p = this.punto(this.sitio);
		switch (this.fase) {
			case ANDAR -> {
				double d = this.bicho.position().distanceToSqr(p);
				if (d < 0.6) {
					this.bicho.getNavigation().stop();
					this.agarrar(true, false);
					this.pasar(Fase.SUBIR);
				} else if (this.bicho.getNavigation().isDone()) {
					if (d > 4) {
						this.sitio = null;   // no se llega
					} else {
						this.bicho.getMoveControl().setWantedPosition(p.x, p.y, p.z, 1.0);
					}
				}
			}
			case SUBIR -> {
				this.mirar(this.sitio.tronco);
				double y = Math.min(p.y, this.bicho.getY() + 0.09);
				this.poner(new Vec3(p.x, y, p.z));
				if (this.ticks % 6 == 0) {
					this.bicho.playSound(net.minecraft.sounds.SoundEvents.WOOD_STEP, 0.15F, 1.5F);
				}
				if (y >= p.y) {
					Agarre mas = new Agarre(this.sitio.hueco.above(), this.sitio.tronco);
					if (this.subido < this.alto && this.sirve(mas)) {
						this.sitio = mas;
						this.subido++;
					} else {
						this.pasar(Fase.QUIETO);
						this.espera = this.quedan > 0 ? 40 + this.bicho.getRandom().nextInt(60) : 100 + this.bicho.getRandom().nextInt(160);
					}
				}
			}
			case QUIETO -> {
				this.mirar(this.sitio.tronco);
				this.poner(p);
				this.bicho.enTronco((net.minecraft.server.level.ServerLevel) this.bicho.level(), this.ticks);
				if (!this.sirve(this.sitio)) {
					this.sitio = null;   // han talado el árbol
				} else if (this.ticks > this.espera) {
					Agarre otro = this.quedan > 0 ? this.otroTronco() : null;
					if (otro != null) {
						this.quedan--;
						this.desde = this.bicho.position();
						this.sitio = otro;
						this.vuelo = this.alcance > 0 ? Math.max(VUELO, (int) (this.desde.distanceTo(this.punto(otro)) * 2.4)) : VUELO;
						this.agarrar(false, true);
						this.bicho.playSound(net.minecraft.sounds.SoundEvents.AZALEA_LEAVES_STEP, 0.4F, 1.4F);
						this.pasar(Fase.SALTO);
					} else {
						this.pasar(Fase.BAJAR);
					}
				}
			}
			case SALTO -> {
				double k = Math.min(1.0, this.ticks / (double) this.vuelo);
				Vec3 v = p.subtract(this.desde);
				this.poner(this.desde.add(v.scale(k)).add(0, Math.sin(Math.PI * k) * (this.alcance > 0 ? 0.3 : 0.8), 0));
				float g = (float) (Math.atan2(v.z, v.x) * 180 / Math.PI) - 90F;
				this.bicho.setYRot(g);
				this.bicho.yBodyRot = g;
				this.bicho.yHeadRot = g;
				if (k >= 1.0) {
					this.agarrar(true, false);
					this.bicho.playSound(net.minecraft.sounds.SoundEvents.WOOD_STEP, 0.3F, 1.6F);
					this.pasar(Fase.QUIETO);
					this.espera = 30 + this.bicho.getRandom().nextInt(70);
				}
			}
			case BAJAR -> {
				this.mirar(this.sitio.tronco);
				Vec3 abajo = this.bicho.position().add(0, -0.08, 0);
				if (this.bicho.level().getBlockState(BlockPos.containing(abajo)).isAir() && this.ticks < 200) {
					this.poner(new Vec3(p.x, abajo.y, p.z));
				} else {
					this.sitio = null;
				}
			}
		}
	}

	private void pasar(final Fase f) {
		this.fase = f;
		this.bicho.bajar(f == Fase.BAJAR);
		this.ticks = 0;
	}

	/** Un tronco lejano, igual de alto o más bajo, por la cara que da hacia aquí. */
	private @Nullable Agarre lejos() {
		BlockPos aqui = this.bicho.blockPosition();
		var azar = this.bicho.getRandom();
		for (int k = 0; k < 600; k++) {
			BlockPos p = aqui.offset(azar.nextInt(2 * this.alcance + 1) - this.alcance, -azar.nextInt(4), azar.nextInt(2 * this.alcance + 1) - this.alcance);
			if (this.bicho.level().getBlockState(p).is(BlockTags.LOGS)) {
				Direction cara = Direction.getApproximateNearest(aqui.getX() - p.getX(), 0, aqui.getZ() - p.getZ());
				Agarre a = new Agarre(p.relative(cara), cara.getOpposite());
				if (cara.getAxis().isHorizontal() && this.sirve(a)) {
					return a;
				}
			}
		}
		return null;
	}

	/** Otro tronco a tiro, con el aire libre por medio. */
	private @Nullable Agarre otroTronco() {
		Agarre a = this.alcance > 0 ? this.lejos() : this.buscar(this.bicho.blockPosition(), 5, 2, false);
		if (a == null || a.hueco.distSqr(this.sitio.hueco) < 4 || a.hueco.relative(a.tronco).atY(0).equals(this.sitio.hueco.relative(this.sitio.tronco).atY(0))) {
			return null;
		}
		Vec3 ojo = this.bicho.position().add(0, 0.5, 0), fin = this.punto(a).add(0, 0.5, 0);
		return this.bicho.level().clip(new ClipContext(ojo, fin, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.bicho)).getType() == HitResult.Type.MISS ? a : null;
	}

	@Override
	public void stop() {
		this.agarrar(false, false);
		this.bicho.getNavigation().stop();
		this.sitio = null;
	}
}
