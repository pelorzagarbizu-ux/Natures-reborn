package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MonoNarigudo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MonoNarigudoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MonoNarigudo a = h.spawn(ModEntities.MONO_NARIGUDO, POS);
		a.fijarVariante(1);
		MonoNarigudo cria = (MonoNarigudo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MonoNarigudo a = h.spawn(ModEntities.MONO_NARIGUDO, POS);
		a.empezarAccion(MonoNarigudo.BOCINAZO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MonoNarigudo.BOCINAZO, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void seTiraAlAguaDesdeElArbol(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 4; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde || x < 4 ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		for (int y = 4; y < 8; y++) {
			h.setBlock(new BlockPos(2, y, 3), net.minecraft.world.level.block.Blocks.MANGROVE_LOG);
		}
		MonoNarigudo m = h.spawn(ModEntities.MONO_NARIGUDO, new BlockPos(3, 4, 1));
		m.impaciente();
		Corral.cerca(h, m, new BlockPos(3, 4, 1));
		boolean[] vuelo = {false, false};
		h.onEachTick(() -> {
			vuelo[0] |= m.zambullendose();
			vuelo[1] |= m.agarrado();
		});
		h.succeedWhen(() -> h.assertTrue(vuelo[0] && m.isInWater() && !m.zambullendose(), "¡al agua! ha trepado=" + vuelo[1] + " se ha tirado=" + vuelo[0] + " en " + h.relativePos(m.blockPosition()).toShortString() + " ve agua=" + m.buscarAgua()));
	}
}
