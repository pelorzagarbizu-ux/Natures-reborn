package es.animales.test;

import es.animales.ModEntities;
import es.animales.ModItems;
import es.animales.block.MesaCurtido;
import es.animales.entity.Suricata;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;

/** Pruebas de la segunda tanda: domesticación, curtido y armaduras. */
public class SegundaTandaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest(maxTicks = 40)
	public void suricataSeDomesticaConGrillos(final GameTestHelper h) {
		Suricata s = h.spawn(ModEntities.SURICATA, POS);
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.GRILLO, 64));
		for (int i = 0; i < 60 && !s.isTame(); i++) {
			s.mobInteract(p, InteractionHand.MAIN_HAND);
		}
		h.assertTrue(s.isTame(), "la suricata acaba domesticada con grillos");
		h.assertTrue(s.isOwnedBy(p), "y su dueño es quien le dio los grillos");
		h.succeed();
	}

	@GameTest(maxTicks = 20)
	public void suricataNoSeDomesticaConOtraCosa(final GameTestHelper h) {
		Suricata s = h.spawn(ModEntities.SURICATA, POS);
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(net.minecraft.world.item.Items.WHEAT, 64));
		for (int i = 0; i < 30; i++) {
			s.mobInteract(p, InteractionHand.MAIN_HAND);
		}
		h.assertFalse(s.isTame(), "con trigo no se domestica");
		h.succeed();
	}

	@GameTest(maxTicks = 20)
	public void mesaDeCurtidoSabeQueCurtir(final GameTestHelper h) {
		h.assertTrue(MesaCurtido.recetas().get(ModItems.PIEL_LEON) == ModItems.PIEL_CURTIDA_SABANA, "león → sabana");
		h.assertTrue(MesaCurtido.recetas().get(ModItems.PIEL_LOBO) == ModItems.PIEL_CURTIDA_POLAR, "lobo ártico → polar");
		h.assertTrue(MesaCurtido.recetas().get(ModItems.ESCAMA_COCODRILO) == ModItems.ESCAMAS_CURTIDAS, "cocodrilo → escamas");
		h.assertTrue(MesaCurtido.recetas().get(ModItems.PIEL_ELEFANTE) == ModItems.PIEL_CURTIDA_GRUESA, "elefante → gruesa");
		h.succeed();
	}

	@GameTest(maxTicks = 20)
	public void armaduraDeSabanaDaVelocidad(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		double antes = p.getAttributeValue(Attributes.MOVEMENT_SPEED);
		p.setItemSlot(EquipmentSlot.FEET, new ItemStack(ModItems.BOTAS_SABANA));
		p.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ModItems.PETO_SABANA));
		h.runAfterDelay(2, () -> {
			h.assertTrue(p.getAttributeValue(Attributes.MOVEMENT_SPEED) > antes, "con la armadura de sabana corre más");
			h.assertTrue(p.getAttributeValue(Attributes.ARMOR) >= 5, "y protege");
			h.succeed();
		});
	}
}
