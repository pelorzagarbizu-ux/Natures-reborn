package es.animales.test;

import es.animales.ModEntities;
import es.animales.ModItems;
import es.animales.ModPeces;
import es.animales.block.MesaCurtido;
import es.animales.entity.Avestruz;
import es.animales.entity.Pez;
import es.animales.entity.Reno;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;

/** Pruebas de la tercera tanda: los 10 animales, los 40 peces, el reno de nariz roja y montar el avestruz. */
public class TerceraTandaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest(maxTicks = 40)
	public void losDiezAnimalesSeCrean(final GameTestHelper h) {
		EntityType<?>[] tipos = { ModEntities.LINCE, ModEntities.RENO, ModEntities.HIENA, ModEntities.PAVO_REAL, ModEntities.BUHO,
			ModEntities.OSO_HORMIGUERO, ModEntities.OSO_POLAR, ModEntities.JAGUAR, ModEntities.AVESTRUZ };
		for (EntityType<?> t : tipos) {
			h.assertTrue(h.spawn(t, POS).isAlive(), "se crea " + t);
		}
		h.succeed();
	}

	@GameTest(maxTicks = 40)
	public void losCuarentaPecesSeCreanYTienenCubo(final GameTestHelper h) {
		h.assertTrue(ModPeces.TODOS.size() >= 40, "hay al menos 40 peces");
		for (var e : ModPeces.TODOS.entrySet()) {
			Pez p = h.spawn(e.getValue(), POS);
			h.assertTrue(p.especie().equals(e.getKey()), "cada pez sabe qué especie es: " + e.getKey());
			h.assertTrue(p.getBucketItemStack().is(ModItems.CUBOS.get(e.getKey())), "y va a su propio cubo: " + e.getKey());
			p.discard();
		}
		h.assertTrue(ModItems.PESCADOS.size() >= 27, "al menos 27 peces se comen");
		h.succeed();
	}

	@GameTest(maxTicks = 20)
	public void renoDeNarizRojaEsRaro(final GameTestHelper h) {
		int rojos = 0;
		for (int i = 0; i < 400; i++) {
			Reno r = h.spawn(ModEntities.RENO, POS);
			if (r.narizRoja()) {
				rojos++;
			}
			r.discard();
		}
		h.assertTrue(rojos > 0 && rojos < 30, "salen pocos renos de nariz roja (" + rojos + " de 400)");
		h.succeed();
	}

	@GameTest(maxTicks = 40)
	public void avestruzDomesticadaYConSillaSeMonta(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		Avestruz a = h.spawn(ModEntities.AVESTRUZ, POS);
		a.tame(p);
		a.setOrderedToSit(false);
		a.setItemSlot(EquipmentSlot.SADDLE, new ItemStack(Items.SADDLE));
		h.assertTrue(a.isSaddled(), "lleva la silla puesta");
		p.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
		a.mobInteract(p, InteractionHand.MAIN_HAND);
		h.assertTrue(p.getVehicle() == a, "el dueño se monta");
		h.assertTrue(a.getControllingPassenger() == p, "y la controla");
		h.succeed();
	}

	@GameTest(maxTicks = 20)
	public void pielesNuevasSeCurten(final GameTestHelper h) {
		h.assertTrue(MesaCurtido.recetas().get(ModItems.PIEL_OSO_POLAR) == ModItems.PIEL_CURTIDA_POLAR, "oso polar → polar");
		h.assertTrue(MesaCurtido.recetas().get(ModItems.PIEL_JAGUAR) == ModItems.PIEL_CURTIDA_SABANA, "jaguar → sabana");
		h.succeed();
	}
}
