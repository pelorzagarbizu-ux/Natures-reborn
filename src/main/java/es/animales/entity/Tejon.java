package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Tejón: pequeño pero con muy mal genio. Escarba buscando comida; si te pegas a él, bufa y luego muerde. */
public class Tejon extends AnimalBase {
	public static final int ESP_ESCARBAR = 0;
	public static final int ESP_BUFAR = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_SNIFF, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH,
		null, 0.7F, 0.0F);
	private int cerca;

	public Tejon(final EntityType<? extends Tejon> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.24)
			.add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.ATTACK_SPEED, 2.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ESCARBAR, 50, 300,
			m -> m.level().getBlockState(m.blockPosition().below()).is(BlockTags.DIRT), m -> {
				if (m.level() instanceof ServerLevel sl && m.tickCount % 4 == 0) {
					BlockPos b = m.blockPosition().below();
					double a = Math.toRadians(m.getYRot());
					sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, sl.getBlockState(b)),
						m.getX() - Math.sin(a) * 0.5, m.getY() + 0.1, m.getZ() + Math.cos(a) * 0.5, 3, 0.1, 0.1, 0.1, 0.1);
				}
			}));
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 2 ? 0.9 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.getTarget() != null || this.isBaby() || level.getDifficulty() == Difficulty.PEACEFUL) {
			this.cerca = 0;
			return;
		}
		Player p = level.getNearestPlayer(this, 2.5);
		if (p != null && !p.isCreative() && !p.isSpectator() && !p.isShiftKeyDown()) {
			this.cerca++;
			if (this.cerca == 10) {
				this.animacionEspecial(ESP_BUFAR);
				this.playSound(SoundEvents.FOX_AGGRO, 1.0F, 0.6F);
				this.getLookControl().setLookAt(p);
			} else if (this.cerca > 50) {
				this.setTarget(p);
			}
		} else {
			this.cerca = Math.max(0, this.cerca - 2);
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, OLFATEAR = 2, RASCARSE = 3, ESTIRARSE = 4, SACUDIRSE = 5, MIRAR = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ERGUIRSE, 110);
		} else if (dado >= 16 && dado < 40 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 40 && dado < 54 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 54 && dado < 66 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRARSE, 110);
		} else if (dado >= 66 && dado < 80 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(SACUDIRSE, 60);
		} else if (dado >= 80 && dado < 100 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(MIRAR, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SWEET_BERRIES) || s.is(Items.BEETROOT);
	}
}
