package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Gaviota;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GaviotaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Gaviota a = h.spawn(ModEntities.GAVIOTA, POS);
		a.fijarVariante(1);
		Gaviota cria = (Gaviota) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Gaviota a = h.spawn(ModEntities.GAVIOTA, POS);
		a.empezarAccion(Gaviota.CARCAJADA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Gaviota.CARCAJADA, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void robaYSuelta(final GameTestHelper h) {
		Gaviota g = h.spawnWithNoFreeWill(ModEntities.GAVIOTA, POS);
		var p = h.makeMockPlayer(net.minecraft.world.level.GameType.SURVIVAL);
		p.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.STICK));
		h.assertTrue(!g.robar(p), "un palo no le interesa");
		p.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BREAD, 3));
		h.assertTrue(g.robar(p) && p.getMainHandItem().getCount() == 2, "se lleva un pan");
		g.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F);
		h.assertTrue(g.botin().isEmpty(), "con un golpe lo suelta");
		h.succeed();
	}
}
