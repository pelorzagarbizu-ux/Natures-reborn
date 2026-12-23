package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Picozapato;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PicozapatoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Picozapato a = h.spawn(ModEntities.PICOZAPATO, POS);
		a.fijarVariante(1);
		Picozapato cria = (Picozapato) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Picozapato a = h.spawn(ModEntities.PICOZAPATO, POS);
		a.empezarAccion(Picozapato.REVERENCIA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Picozapato.REVERENCIA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 900)
	public void pescaComoUnaEstatua(final GameTestHelper h) {
		for (int x = 0; x < 6; x++) {
			for (int z = 0; z < 6; z++) {
				boolean agua = x > 2 && x < 5 && z > 0 && z < 5;
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
				h.setBlock(new BlockPos(x, 2, z), agua ? net.minecraft.world.level.block.Blocks.WATER : net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Picozapato p = h.spawn(ModEntities.PICOZAPATO, new BlockPos(2, 3, 2));
		p.saltarEspera();
		h.onEachTick(p::saltarEspera);
		Corral.cerca(h, p, new BlockPos(2, 3, 2), new net.minecraft.world.phys.Vec3(2.5, 3, 2.5), 1.0);
		var pez = h.spawnWithNoFreeWill(net.minecraft.world.entity.EntityTypes.COD, new BlockPos(3, 2, 2));
		h.succeedWhen(() -> h.assertTrue(!pez.isAlive(), "el pez ha caído"));
	}
}
