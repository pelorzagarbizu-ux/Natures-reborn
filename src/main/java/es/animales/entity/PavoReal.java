package es.animales.entity;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Pavo real: pacífico y domesticable con semillas. El macho despliega su cola en abanico y la hace vibrar cuando
 * hay una hembra o un jugador cerca, y suelta su grito agudo. La pava (hembra) es parda y sin abanico.
 */
public class PavoReal extends AnimalBase {
	public static final int VARIANTE_HEMBRA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		null, 0.6F, 0.1F);
	private int abanico;

	public PavoReal(final EntityType<? extends PavoReal> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.24);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.WHEAT_SEEDS) || s.is(Items.MELON_SEEDS); }

	public boolean hembra() { return this.variante() == VARIANTE_HEMBRA; }

	@Override
	protected Component getTypeName() {
		return this.hembra() ? Component.translatable("entity.animales.pava_real") : super.getTypeName();
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 0.88 : this.variante() == 3 ? 1.1 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.abanico > 0) {
			this.abanico--;
			if (this.abanico % 20 == 0) {
				this.playSound(SoundEvents.ELYTRA_FLYING, 0.25F, 2.0F);   // vibración de las plumas
			}
		} else if (!this.hembra() && !this.isBaby() && this.onGround() && this.random.nextInt(400) == 0) {
			boolean publico = !Util.cerca(this, Player.class, 8).isEmpty()
				|| Util.cerca(this, PavoReal.class, 10).stream().anyMatch(PavoReal::hembra);
			if (publico) {
				this.abanico = 160;
				this.playSound(SoundEvents.PARROT_AMBIENT, 1.5F, 0.5F);
			}
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.abanico > 0;
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.abanico > 0 ? 1.0F : 0.0F;   // abanico abierto
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int PICOTEAR = 1, ACICALARSE = 2, ESTIRAR_ALA = 3, SACUDIRSE = 4, GRITAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 30 && this.onGround() && this.abanico == 0) {
			this.empezarAccion(PICOTEAR, 100);
		} else if (dado >= 30 && dado < 54 && this.onGround() && this.abanico == 0) {
			this.empezarAccion(ACICALARSE, 110);
		} else if (dado >= 54 && dado < 72 && this.onGround() && this.abanico == 0) {
			this.empezarAccion(ESTIRAR_ALA, 70);
		} else if (dado >= 72 && dado < 88 && this.onGround() && this.abanico == 0) {
			this.empezarAccion(SACUDIRSE, 40);
		} else if (dado >= 88 && dado < 102 && this.onGround() && this.abanico == 0) {
			this.empezarAccion(GRITAR, 60);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == PICOTEAR) {
			if (pasados % 8 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == SACUDIRSE) {
			if (pasados % 8 == 6) {
				this.playSound(SoundEvents.PARROT_FLY, 0.2F, 1.8F);
			}
		}
		if (accion == GRITAR) {
			if (pasados % 12 == 6) {
				this.playSound(SoundEvents.PARROT_AMBIENT, 1.2F, 0.55F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 72 ? 1 : dado < 85 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT_SEEDS) || s.is(Items.MELON_SEEDS) || s.is(Items.PUMPKIN_SEEDS);
	}
}
