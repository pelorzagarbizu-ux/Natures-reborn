package es.animales;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/** Efectos nuevos: sangrado (dagas de tiburón) y camuflaje (camaleón domesticado). */
public final class ModEffects {
	public static final Holder<MobEffect> SANGRADO = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, AnimalesMod.id("sangrado"), new Sangrado());
	public static final Holder<MobEffect> CAMUFLAJE = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, AnimalesMod.id("camuflaje"),
		new Simple(MobEffectCategory.BENEFICIAL, 0x7FB238));

	private ModEffects() {}

	public static void init() {}

	/** Quita medio corazón cada segundo. */
	static class Sangrado extends MobEffect {
		Sangrado() { super(MobEffectCategory.HARMFUL, 0x9A1010); }

		@Override
		public boolean applyEffectTick(final ServerLevel level, final LivingEntity e, final int nivel) {
			e.hurtServer(level, e.damageSources().magic(), 1.0F);
			return true;
		}

		@Override
		public boolean shouldApplyEffectTickThisTick(final int duracion, final int nivel) {
			return duracion % Math.max(5, 20 - nivel * 5) == 0;
		}
	}

	static class Simple extends MobEffect {
		Simple(final MobEffectCategory c, final int color) { super(c, color); }
	}
}
