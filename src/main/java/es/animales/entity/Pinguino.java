package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import es.animales.AnimalesMod;

/**
 * Pingüino emperador: pacífico. En tierra anda a pasitos balanceándose; sobre hielo o nieve se tumba y se desliza
 * sobre la tripa muy rápido. En el agua es un torpedo.
 */
public class Pinguino extends AnimalBase {
	private static final AttributeModifier DESLIZ = new AttributeModifier(AnimalesMod.id("desliz"), 1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.PARROT_STEP, 0.5F, 0.1F);

	public Pinguino(final EntityType<? extends Pinguino> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.17);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	public static boolean sueloResbaladizo(final BlockState s) {
		return s.is(BlockTags.ICE) || s.is(net.minecraft.world.level.block.Blocks.SNOW_BLOCK) || s.is(net.minecraft.world.level.block.Blocks.SNOW);
	}

	public boolean deslizando() {
		return this.onGround() && this.getDeltaMovement().horizontalDistanceSqr() > 0.002
			&& (sueloResbaladizo(this.level().getBlockState(this.blockPosition().below())) || sueloResbaladizo(this.level().getBlockState(this.blockPosition())));
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 0.88 : this.variante() == 2 ? 0.68 : this.variante() == 3 ? 0.78 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		AttributeInstance v = this.getAttribute(Attributes.MOVEMENT_SPEED);
		boolean d = this.deslizando() || this.isInWater();
		if (v != null) {
			if (d && !v.hasModifier(DESLIZ.id())) {
				v.addTransientModifier(DESLIZ);
			} else if (!d && v.hasModifier(DESLIZ.id())) {
				v.removeModifier(DESLIZ.id());
			}
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.deslizando() ? 1.0F : 0.0F;
			case 2 -> this.isInWater() ? 1.0F : 0.0F;
			default -> 0.0F;
		};
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ASEARSE = 1, ESTIRAR = 2, TROMPETEAR = 3, SACUDIRSE = 4, REVERENCIA = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && !this.isInWater() && !this.deslizando()) {
			this.empezarAccion(ASEARSE, 110);
		} else if (dado >= 26 && dado < 44 && this.onGround() && !this.isInWater() && !this.deslizando()) {
			this.empezarAccion(ESTIRAR, 80);
		} else if (dado >= 44 && dado < 60 && this.onGround() && !this.isInWater() && !this.deslizando()) {
			this.empezarAccion(TROMPETEAR, 70);
		} else if (dado >= 60 && dado < 76 && this.onGround() && !this.isInWater() && !this.deslizando()) {
			this.empezarAccion(SACUDIRSE, 40);
		} else if (dado >= 76 && dado < 94 && this.onGround() && !this.isInWater() && !this.deslizando()) {
			this.empezarAccion(REVERENCIA, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == TROMPETEAR) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.PARROT_AMBIENT, 1.2F, 0.5F);
			}
		}
		if (accion == SACUDIRSE) {
			if (pasados % 8 == 6) {
				this.playSound(SoundEvents.PARROT_FLY, 0.25F, 1.5F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 35 ? 0 : dado < 55 ? 1 : dado < 80 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(ModItems.GUSANO);
	}
}
