package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Abubilla: abre la cresta en abanico cada vez que se posa y saca gusanos del suelo con ese pico.
 */
public class Abubilla extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 1.0F, 0.03F);
	public static final int ABRIR_CRESTA = 1, SONDEAR = 2, ASEARSE = 3, SACUDIRSE = 4, TOMAR_EL_SOL = 5, CANTAR = 6;
	private int recienPosada;
	private boolean volaba;

	public Abubilla(final EntityType<? extends Abubilla> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.21).add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() || i == 2 && this.recienPosada > 0 && this.onGround() ? 1.0F : 0.0F;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(ABRIR_CRESTA, 90);
		} else if (dado < 48) {
			this.empezarAccion(SONDEAR, 86);
		} else if (dado < 64) {
			this.empezarAccion(ASEARSE, 110);
		} else if (dado < 74) {
			this.empezarAccion(SACUDIRSE, 60);
		} else if (dado < 86) {
			this.empezarAccion(TOMAR_EL_SOL, 162);
		} else {
			this.empezarAccion(CANTAR, 86);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CANTAR && pasados == 6) {
			this.llamar("grito", 0.9F);
		}
		if (accion == SONDEAR && pasados == 60 && level.getBlockState(this.blockPosition().below()).is(BlockTags.DIRT)) {
			this.playSound(SoundEvents.ROOTED_DIRT_BREAK, 0.3F, 1.6F);
			if (this.random.nextInt(4) == 0) {
				this.spawnAtLocation(level, new ItemStack(ModItems.GUSANO));   // se le cae
			} else {
				this.heal(1.0F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.recienPosada > 0) {
			this.recienPosada--;
		}
		if (this.volaba && this.onGround()) {
			this.recienPosada = 70;
		}
		this.volaba = !this.onGround();
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO);
	}
}
