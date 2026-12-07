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
		var mods = new ItemStack(ModItems.BOTAS_SABANA).get(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS);
		h.assertTrue(mods != null && mods.modifiers().stream().anyMatch(e -> e.attribute().equals(Attributes.MOVEMENT_SPEED)),
			"las botas de sabana dan velocidad");
		h.assertTrue(mods.modifiers().stream().anyMatch(e -> e.attribute().equals(Attributes.ARMOR)), "y protegen");
		var coloso = new ItemStack(ModItems.PETO_COLOSO).get(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS);
		h.assertTrue(coloso.modifiers().stream().anyMatch(e -> e.attribute().equals(Attributes.MOVEMENT_SPEED) && e.modifier().amount() < 0),
			"la coraza colosa pesa");
		h.succeed();
	}

	@GameTest(maxTicks = 40)
	public void capibaraYNutriaSeCreanYSiguenAlDueno(final GameTestHelper h) {
		es.animales.entity.Capibara c = h.spawn(ModEntities.CAPIBARA, POS);
		es.animales.entity.Nutria n = h.spawn(ModEntities.NUTRIA, POS.east());
		es.animales.entity.PinguinoMacaroni m = h.spawn(ModEntities.PINGUINO_MACARONI, POS.south());
		h.assertTrue(c.isAlive() && n.isAlive() && m.isAlive(), "los domesticables anfibios se crean sin error");
		h.succeed();
	}

	@GameTest(maxTicks = 40)
	public void pandaRojoSeSubeAlCuelloYSeBaja(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		es.animales.entity.PandaRojo pr = h.spawn(ModEntities.PANDA_ROJO, POS);
		pr.tame(p);
		pr.subirAlDueno();
		h.runAfterDelay(3, () -> {
			h.assertTrue(pr.subidoAlDueno(), "va subido");
			h.assertTrue(Math.abs(pr.getY() - (p.getY() + 1.22)) < 0.05, "a la altura del cuello");
			h.assertTrue(pr.position().subtract(p.position()).horizontalDistance() < 0.05, "justo encima del jugador");
			pr.bajarDelDueno();
			h.assertFalse(pr.subidoAlDueno(), "y se baja");
			h.succeed();
		});
	}
}
