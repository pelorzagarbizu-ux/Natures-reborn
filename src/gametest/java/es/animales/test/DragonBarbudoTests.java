package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.DragonBarbudo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class DragonBarbudoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		DragonBarbudo a = h.spawn(ModEntities.DRAGON_BARBUDO, POS);
		a.fijarVariante(1);
		DragonBarbudo cria = (DragonBarbudo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		DragonBarbudo a = h.spawn(ModEntities.DRAGON_BARBUDO, POS);
		a.empezarAccion(DragonBarbudo.SALUDAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != DragonBarbudo.SALUDAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void seDomesticaConGrillos(final GameTestHelper h) {
		DragonBarbudo d = h.spawnWithNoFreeWill(ModEntities.DRAGON_BARBUDO, POS);
		h.assertTrue(d.domesticable() && d.seSubeAlDueno() && d.comidaDomesticar(new net.minecraft.world.item.ItemStack(es.animales.ModItems.GRILLO)), "con grillos, y al hombro");
		h.succeed();
	}
}
