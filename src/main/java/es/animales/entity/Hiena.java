package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Hiena manchada: vive en clanes. Remata a los animales heridos (menos de media vida) y se come la carne que
 * encuentra tirada en el suelo. Cuando el clan caza o se defiende, se 'ríe'. Si atacas a una, viene todo el clan.
 */
public class Hiena extends AnimalBase {
	public static final int ESP_REIR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AGGRO, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH,
		null, 0.9F, 0.15F);
	private int risa;

	public Hiena(final EntityType<? extends Hiena> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Animal.class, 20, true, false,
			(t, level) -> !(t instanceof Hiena) && !(t instanceof Leon) && !(t instanceof Elefante) && !(t instanceof Rinoceronte)
				&& t.getHealth() < t.getMaxHealth() * 0.5F && t.getBbWidth() < 1.6F));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.reir();
	}

	private void reir() {
		if (this.risa <= 0) {
			this.risa = 80;
			this.animacionEspecial(ESP_REIR);
			this.playSound(SoundEvents.WITCH_CELEBRATE, 1.2F, 1.5F + this.random.nextFloat() * 0.2F);
		}
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 0.88 : this.variante() == 2 ? 1.05 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.risa > 0) {
			this.risa--;
		}
		if (this.getTarget() != null && this.random.nextInt(120) == 0) {
			this.reir();
		}
		// carroñera: se come la carne del suelo
		if (this.tickCount % 20 == 0 && this.getHealth() < this.getMaxHealth()) {
			for (ItemEntity it : Util.cerca(this, ItemEntity.class, 1.5)) {
				if (this.isFood(it.getItem())) {
					it.getItem().shrink(1);
					this.heal(4.0F);
					this.playSound(SoundEvents.FOX_EAT, 0.8F, 0.9F);
					break;
				}
			}
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR = 1, VIGILAR = 2, TUMBARSE = 3, REVOLCARSE = 4, RISA = 5, ESTIRARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 19) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 19 && dado < 35) {
			this.empezarAccion(VIGILAR, 110);
		} else if (dado >= 35 && dado < 54) {
			this.empezarAccion(TUMBARSE, 260);
		} else if (dado >= 54 && dado < 64) {
			this.empezarAccion(REVOLCARSE, 110);
		} else if (dado >= 64 && dado < 79) {
			this.empezarAccion(RISA, 70);
		} else if (dado >= 79 && dado < 94) {
			this.empezarAccion(ESTIRARSE, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR) {
			if (pasados % 22 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.35F, 1.6F);
			}
			if (pasados % 8 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.COARSE_DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 140 == 6) {
				this.playSound(SoundEvents.FOX_AMBIENT, 0.15F, 0.5F);
			}
		}
		if (accion == REVOLCARSE) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.GENERIC_SPLASH, 0.3F, 0.7F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.COARSE_DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == RISA) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.FOX_SCREECH, 0.5F, 1.4F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 70 ? 1 : dado < 93 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.ROTTEN_FLESH) || s.is(Items.BEEF) || s.is(Items.MUTTON) || s.is(Items.BONE);
	}
}
