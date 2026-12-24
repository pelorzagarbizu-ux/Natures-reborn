package es.animales.test;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;

/** Para las pruebas con animales sueltos: si se escapa de la zona, vuelve al sitio. */
final class Corral {
	private Corral() {}

	static void cerca(final GameTestHelper h, final Mob bicho, final BlockPos casa) { cerca(h, bicho, casa, new Vec3(3.5, 2, 3.5), 6); }

	/** No lo deja alejarse más de "radio" bloques de "medio". */
	static void cerca(final GameTestHelper h, final Mob bicho, final BlockPos casa, final Vec3 medio, final double radio) {
		Vec3 sitio = h.absoluteVec(Vec3.atBottomCenterOf(casa)), centro = h.absoluteVec(medio);
		h.onEachTick(() -> {
			if (bicho.position().distanceToSqr(centro) > radio * radio || radio >= 6 && bicho.getY() < sitio.y - 0.7) {   // lejos, o caído fuera de la plataforma
				bicho.getNavigation().stop();
				bicho.setDeltaMovement(Vec3.ZERO);
				bicho.setPos(sitio.x, sitio.y, sitio.z);
			}
		});
	}
}
