package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Quokka: siempre sonríe. Si te quedas mirándolo se acerca, se pone de pie y posa contigo.
 */
public class Quokka extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RABBIT_AMBIENT, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH, null, 0.8F, 0.05F);
	public static final int ERGUIRSE = 1, ROER = 2, LAVARSE_LA_CARA = 3, RASCARSE = 4, CABEZADITA = 5, SIESTA = 6;
	public static final int ESP_POSAR = 0;
	private int esperaFoto = 100;

	public Quokka(final EntityType<? extends Quokka> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.24);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.APPLE) || s.is(Items.SWEET_BERRIES); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new FotoGoal());
	}

	/** Para las pruebas: que pose sin esperar. */
	public void saltarEspera() { this.esperaFoto = 0; }

	public boolean haPosado() { return this.esperaFoto > 200; }

	/** Se acerca a quien lo mira quieto y posa. */
	private final class FotoGoal extends Goal {
		private @Nullable Player amigo;
		private int ticks, pose;

		FotoGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		private boolean mira(final Player p) {
			Vec3 d = Quokka.this.getEyePosition().subtract(p.getEyePosition());
			return p.isAlive() && !p.isSpectator() && !p.isSprinting() && p.getViewVector(1F).dot(d.normalize()) > 0.8;
		}

		@Override
		public boolean canUse() {
			Quokka yo = Quokka.this;
			if (yo.esperaFoto > 0 || yo.isBaby() || yo.isOrderedToSit() || yo.getRandom().nextInt(reducedTickDelay(20)) != 0) {
				return false;
			}
			this.amigo = yo.level().getNearestPlayer(yo, 8);
			return this.amigo != null && this.mira(this.amigo) && yo.hasLineOfSight(this.amigo);
		}

		@Override
		public void start() {
			this.ticks = this.pose = 0;
			Quokka.this.terminarAccion();
		}

		@Override
		public boolean canContinueToUse() { return this.amigo != null && this.amigo.isAlive() && this.ticks < 160 && this.pose < 100 && Quokka.this.hurtTime == 0; }

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			Quokka yo = Quokka.this;
			yo.getLookControl().setLookAt(this.amigo, 30F, 30F);
			if (this.pose == 0) {
				this.ticks++;
				if (yo.distanceTo(this.amigo) < 2.2) {
					yo.getNavigation().stop();
					yo.lookAt(this.amigo, 360F, 30F);
					yo.yBodyRot = yo.getYRot();
					yo.animacionEspecial(ESP_POSAR);
					yo.llamar("voz", 0.8F);
					this.pose = 1;
				} else if (this.ticks % 10 == 1) {
					yo.getNavigation().moveTo(this.amigo, 1.15);
				}
			} else if (++this.pose == 20 || this.pose == 56) {
				((ServerLevel) yo.level()).sendParticles(ParticleTypes.HEART, yo.getX(), yo.getY() + yo.getBbHeight() + 0.2, yo.getZ(), 2, 0.25, 0.1, 0.25, 0);
			}
		}

		@Override
		public void stop() {
			Quokka.this.esperaFoto = this.pose > 0 ? 1200 + Quokka.this.random.nextInt(1200) : 200;
			this.amigo = null;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(ERGUIRSE, 96);
		} else if (dado < 44) {
			this.empezarAccion(ROER, 110);
		} else if (dado < 62) {
			this.empezarAccion(LAVARSE_LA_CARA, 88);
		} else if (dado < 76) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado < 88) {
			this.empezarAccion(CABEZADITA, 90);
		} else {
			this.empezarAccion(SIESTA, 204);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 1.0; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaFoto > 0) {
			this.esperaFoto--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES) || s.is(Items.SWEET_BERRIES);
	}
}
