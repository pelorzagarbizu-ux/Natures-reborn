package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * León: agresivo y cazador en manada. Los machos tienen melena. Ruge al ver a su presa y avisa a la manada;
 * cazan cebras. Los machos pasan mucho rato tumbados al sol.
 */
public class Leon extends AnimalBase {
	public static final int ESP_RUGIDO = 0;
	public static final int ESP_TUMBARSE = 1;
	/** Aspectos: 0 macho de melena dorada, 1 leona, 2 macho de melena negra (Kalahari), 3 león blanco (muy raro). */
	public static final int VARIANTE_LEONA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.7F, 0.15F);

	public Leon(final EntityType<? extends Leon> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 32.0).add(Attributes.MOVEMENT_SPEED, 0.27)
			.add(Attributes.ATTACK_DAMAGE, 7.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected boolean acecha() { return !this.macho(); }
	@Override protected double velocidadAtaque() { return 1.35; }

	public boolean macho() { return this.variante() != VARIANTE_LEONA; }

	@Override
	protected net.minecraft.network.chat.Component getTypeName() {
		return this.macho() ? super.getTypeName() : net.minecraft.network.chat.Component.translatable("entity.animales.leona");
	}

	@Override
	protected void guardarPropio(final ValueOutput out) { out.putBoolean("macho", this.macho()); }

	@Override
	protected void leerPropio(final ValueInput in) {
		boolean si = in.getBooleanOr("macho", true), no = in.getBooleanOr("macho", false);
		if (si == no) {   // la etiqueta existe (partidas y órdenes antiguas): decide el sexo
			if (!si) {
				this.fijarVariante(VARIANTE_LEONA);
			} else if (this.variante() == VARIANTE_LEONA) {
				this.fijarVariante(0);
			}
		}
	}

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Cebra.class, 40, true, false, null));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_TUMBARSE, 400, 500, m -> Util.esDeDia(m.level()), m -> {}));
	}

	/** Solo cazan jugadores de noche o si están muy cerca; de día las hembras van a por cebras. */
	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return !Util.esDeDia(level) || this.distanceTo(objetivo) < 6;
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_RUGIDO);
		this.playSound(SoundEvents.RAVAGER_ROAR, 1.6F, this.macho() ? 0.75F : 0.95F);
		for (Leon l : Util.cerca(this, Leon.class, 16)) {
			if (l.getTarget() == null && !l.isBaby() && !l.isTame()) {
				l.setTarget(objetivo);
			}
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.especial[ESP_TUMBARSE].isStarted() && this.getTarget() == null && this.level().isClientSide();
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int BOSTEZAR = 1, LAMERSE = 2, ESTIRARSE = 3, REVOLCARSE = 4, OTEAR = 5, SACUDIR_CABEZA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16) {
			this.empezarAccion(BOSTEZAR, 70);
		} else if (dado >= 16 && dado < 33) {
			this.empezarAccion(LAMERSE, 100);
		} else if (dado >= 33 && dado < 50) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 50 && dado < 66 && !this.isBaby()) {
			this.empezarAccion(REVOLCARSE, 100);
		} else if (dado >= 66 && dado < 73) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado >= 73 && dado < 86) {
			this.empezarAccion(SACUDIR_CABEZA, 50);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BOSTEZAR) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.POLAR_BEAR_WARNING, 0.4F, 0.6F);
			}
		}
		if (accion == LAMERSE) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 0.8F);
			}
		}
		if (accion == REVOLCARSE) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.POLAR_BEAR_AMBIENT, 0.3F, 1.3F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.COARSE_DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 28 ? 0 : dado < 78 ? 1 : dado < 96 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 0.92 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.MUTTON);
	}
}
