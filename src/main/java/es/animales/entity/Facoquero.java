package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Facóquero: come de rodillas, corre con la cola tiesa como una antena y reparte cuchilladas con los colmillos.
 */
public class Facoquero extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.HOGLIN_AMBIENT, SoundEvents.HOGLIN_HURT, SoundEvents.HOGLIN_DEATH, SoundEvents.HOGLIN_STEP, 0.7F, 0.1F);
	public static final int BANO_BARRO = 1, COMER_DE_RODILLAS = 2, ROZARSE = 3, OLFATEAR = 4, RASCARSE = 5, ESTIRARSE = 6;
	public static final int ESP_HOZAR = 0;

	public Facoquero(final EntityType<? extends Facoquero> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.26).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.ARMOR, 1.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.2);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		// de las fieras grandes sale corriendo; a lo demás le planta cara
		this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, AnimalBase.class, 9.0F, 1.4, 1.75, o -> o instanceof AnimalBase a
			&& a.caracter() == Caracter.AGRESIVO && !a.isBaby() && !a.isTame() && a.getBbWidth() > 0.9F && this.getTarget() != a));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_HOZAR, 50, 600, m -> m.level().getBlockState(m.blockPosition().below()).is(BlockTags.DIRT), m -> {
			if (m.tickCount % 7 == 0) {
				m.playSound(SoundEvents.ROOTED_DIRT_BREAK, 0.3F, 0.8F);
			}
		}));
	}

	public boolean corre() { return this.getDeltaMovement().horizontalDistanceSqr() > 0.002 && this.getMoveControl().getSpeedModifier() > 1.2; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.corre() ? 1.0F : 0.0F; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.setDeltaMovement(objetivo.getDeltaMovement().add(0, 0.25, 0));   // el tajo va de abajo arriba
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(BANO_BARRO, 120);
		} else if (dado < 52) {
			this.empezarAccion(COMER_DE_RODILLAS, 140);
		} else if (dado < 64) {
			this.empezarAccion(ROZARSE, 84);
		} else if (dado < 78) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado < 90) {
			this.empezarAccion(RASCARSE, 90);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == COMER_DE_RODILLAS && pasados > 18 && pasados < 124 && pasados % 20 == 0) {
			this.playSound(SoundEvents.HORSE_EAT, 0.35F, 0.9F);
		}
		if (accion == BANO_BARRO) {
			if (pasados % 20 == 10) {
				this.playSound(SoundEvents.MUD_STEP, 0.6F, 0.8F);
				BlockState suelo = level.getBlockState(this.blockPosition().below());
				if (!suelo.isAir()) {
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0, 8, 0.2, 0.05, 0.2, 0.05);
				}
			}
			if (pasados == 100 && (level.getBlockState(this.blockPosition().below()).is(BlockTags.DIRT) || level.isRainingAt(this.blockPosition()))) {
				this.heal(3.0F);   // el barro le quita los bichos
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 74 ? 1 : dado < 95 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.08; case 3 -> 0.94; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.CARROT) || s.is(Items.POTATO) || s.is(Items.BEETROOT);
	}
}
