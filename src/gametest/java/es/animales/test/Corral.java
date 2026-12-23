package es.animales.test;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;

/** Para las pruebas con animales sueltos: si se escapa de la zona, vuelve al sitio. */
final class Corral {
	private Corral() {}

	static void cerca(final GameTestHelper h, final Mob bicho, final BlockPos casa) {
		Vec3 sitio = h.absoluteVec(Vec3.atBottomCenterOf(casa)), centro = h.absoluteVec(new Vec3(3.5, 2, 3.5));
		h.onEachTick(() -> {
			if (bicho.position().distanceToSqr(centro) > 36) {
				bicho.getNavigation().stop();
				bicho.setDeltaMovement(Vec3.ZERO);
				bicho.setPos(sitio.x, sitio.y, sitio.z);
			}
		});
	}
}
