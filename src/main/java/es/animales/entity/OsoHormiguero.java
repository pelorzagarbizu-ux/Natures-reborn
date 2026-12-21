package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Oso hormiguero gigante: tranquilo, olfatea el suelo y saca su lengua larguísima para comer hormigas y termitas
 * (escarba la tierra). Si le atacas se pone de pie sobre las patas traseras y da zarpazos con sus garras enormes.
 */
public class OsoHormiguero extends AnimalBase {
	public static final int ESP_LENGUA = 0;
	public static final int ESP_ERGUIRSE = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.SNIFFER_HURT, SoundEvents.SNIFFER_DEATH,
		SoundEvents.SNIFFER_STEP, 1.3F, 0.1F);
	private int erguido;

	public OsoHormiguero(final EntityType<? extends OsoHormiguero> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 26.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 6.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_LENGUA, 60, 300, m -> true, m -> {
			if (m.tickCount % 8 == 0 && m.level() instanceof ServerLevel sl) {
				Vec3 hocico = m.position().add(m.getLookAngle().scale(1.3));
				sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, sl.getBlockState(m.blockPosition().below())),
					hocico.x, m.getY() + 0.05, hocico.z, 5, 0.15, 0.02, 0.15, 0.05);
				m.playSound(SoundEvents.SNIFFER_SNIFFING, 0.5F, 1.4F);
			}
		}));
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float amount) {
		boolean r = super.hurtServer(level, source, amount);
		if (r && this.erguido == 0) {
			this.erguido = 60;
			this.animacionEspecial(ESP_ERGUIRSE);
			this.playSound(SoundEvents.SNIFFER_HURT, 1.2F, 0.8F);
		}
		return r;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 2 ? 0.97 : this.variante() == 3 ? 0.55 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.erguido > 0) {
			this.erguido--;
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && (this.erguido > 0 || this.getTarget() != null) ? 1.0F : 0.0F;   // de pie
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ESCARBAR = 1, DORMIR = 2, OTEAR = 3, RASCARSE = 4, ESTIRARSE = 5, ESTIRAR_PATA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 21) {
			this.empezarAccion(ESCARBAR, 120);
		} else if (dado >= 21 && dado < 37) {
			this.empezarAccion(DORMIR, 300);
		} else if (dado >= 37 && dado < 56) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado >= 56 && dado < 74) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado >= 74 && dado < 89) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 89 && dado < 93) {
			this.empezarAccion(ESTIRAR_PATA, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ESCARBAR) {
			if (pasados % 12 == 6) {
				this.playSound(SoundEvents.MUD_STEP, 0.6F, 0.7F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.COARSE_DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == DORMIR) {
			if (pasados % 90 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.25F, 0.6F);
			}
		}
		if (accion == OTEAR) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.5F, 1.2F);
			}
		}
		if (accion == RASCARSE) {
			if (pasados % 30 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.3F, 1.6F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(10); return dado < 5 ? 0 : dado < 7 ? 1 : dado < 9 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
