package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.ZorroVolador;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class ZorroVoladorTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		ZorroVolador a = h.spawn(ModEntities.ZORRO_VOLADOR, POS);
		a.fijarVariante(1);
		ZorroVolador cria = (ZorroVolador) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		ZorroVolador a = h.spawn(ModEntities.ZORRO_VOLADOR, POS);
		a.empezarAccion(ZorroVolador.CHUPAR_FRUTA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != ZorroVolador.CHUPAR_FRUTA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 900)
	public void bajaAPorFruta(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		ZorroVolador z = h.spawn(ModEntities.ZORRO_VOLADOR, new BlockPos(1, 4, 1));
		Corral.cerca(h, z, new BlockPos(3, 3, 3));
		var fruta = h.spawnItem(net.minecraft.world.item.Items.APPLE, new BlockPos(4, 2, 4));
		h.succeedWhen(() -> h.assertTrue(!fruta.isAlive(), "se la ha comido"));
	}

	@GameTest(maxTicks = 100)
	public void seCuelgaDeLasHojas(final GameTestHelper h) {
		h.assertTrue(h.spawnWithNoFreeWill(ModEntities.ZORRO_VOLADOR, POS).enHojas(), "le valen las hojas");
		h.succeed();
	}
}
