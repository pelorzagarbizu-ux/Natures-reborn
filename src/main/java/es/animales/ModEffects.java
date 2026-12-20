package es.animales;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Efectos nuevos: sangrado (dagas de tiburón) y camuflaje (camaleón domesticado). */
public final class ModEffects {
	public static final DeferredRegister<MobEffect> EFECTOS = DeferredRegister.create(Registries.MOB_EFFECT, AnimalesMod.MOD_ID);
	public static final DeferredHolder<MobEffect, MobEffect> SANGRADO = EFECTOS.register("sangrado", Sangrado::new);
	public static final DeferredHolder<MobEffect, MobEffect> CAMUFLAJE = EFECTOS.register("camuflaje", () -> new Simple(MobEffectCategory.BENEFICIAL, 0x7FB238));

	private ModEffects() {}

	/** Quita medio corazón cada segundo. */
	static class Sangrado extends MobEffect {
		Sangrado() { super(MobEffectCategory.HARMFUL, 0x9A1010); }

		@Override
		public boolean applyEffectTick(final LivingEntity e, final int nivel) {
			e.hurt(e.damageSources().magic(), 1.0F);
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
