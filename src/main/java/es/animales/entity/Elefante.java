package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Elefante: enorme y tranquilo, pero si lo molestas barrita, embiste y te lanza por los aires.
 * Cerca del agua se ducha con la trompa; las manadas se defienden juntas.
 */
public class Elefante extends AnimalBase {
	public static final int ESP_DUCHA = 0;
	public static final int ESP_BARRITO = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.CAMEL_AMBIENT, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH,
		SoundEvents.RAVAGER_STEP, 0.55F, 0.35F);

	public Elefante(final EntityType<? extends Elefante> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 80.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 10.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.9).add(Attributes.ATTACK_KNOCKBACK, 2.5)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_DUCHA, 60, 300, m -> ((Elefante) m).aguaCerca() != null, m -> {
			if (m.level() instanceof ServerLevel sl && m.tickCount % 3 == 0) {
				Vec3 c = m.position().add(0, m.getBbHeight() + 0.4, 0);
				sl.sendParticles(ParticleTypes.SPLASH, c.x, c.y, c.z, 10, 0.6, 0.2, 0.6, 0.3);
				sl.sendParticles(ParticleTypes.FALLING_WATER, c.x, c.y, c.z, 6, 0.8, 0.1, 0.8, 0.0);
			}
			if (m.tickCount % 20 == 0) {
				m.playSound(SoundEvents.FISHING_BOBBER_SPLASH, 0.8F, 0.6F);
			}
		}));
	}

	BlockPos aguaCerca() {
		BlockPos base = this.blockPosition();
		for (BlockPos p : BlockPos.betweenClosed(base.offset(-3, -1, -3), base.offset(3, 0, 3))) {
			if (this.level().getFluidState(p).isSource()) {
				return p.immutable();
			}
		}
		return null;
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_BARRITO);
		this.playSound(SoundEvents.RAVAGER_ROAR, 2.0F, 1.5F);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.push(0, 0.6, 0);   // lo lanza por los aires
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.HAY_BLOCK) || s.is(Items.MELON_SLICE);
	}
}
