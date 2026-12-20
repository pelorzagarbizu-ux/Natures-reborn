package es.animales.mixin;

import es.animales.ModEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Camuflaje (camaleón domesticado cerca): los monstruos solo te detectan desde muy cerca. */
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Inject(method = "getVisibilityPercent", at = @At("RETURN"), cancellable = true)
	private void animales$camuflaje(final ServerLevel level, final @Nullable Entity mirando, final CallbackInfoReturnable<Double> cir) {
		if (((LivingEntity) (Object) this).hasEffect(ModEffects.CAMUFLAJE)) {
			cir.setReturnValue(cir.getReturnValue() * 0.4);
		}
	}
}
