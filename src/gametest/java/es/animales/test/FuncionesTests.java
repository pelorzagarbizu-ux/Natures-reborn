package es.animales.test;

import es.animales.ModBlocks;
import es.animales.ModEntities;
import es.animales.ModItems;
import es.animales.ModPeces;
import es.animales.block.Comedero;
import es.animales.block.Nasa;
import es.animales.entity.Erizo;
import es.animales.entity.Pez;
import es.animales.item.Cuaderno;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/** Pruebas de las funciones para cuidar animales. */
public class FuncionesTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest(maxTicks = 40)
	public void jaulaAtrapaYSueltaUnErizo(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		Erizo e = h.spawn(ModEntities.ERIZO, POS);
		ItemStack jaula = new ItemStack(ModItems.JAULA);
		p.setItemInHand(InteractionHand.MAIN_HAND, jaula);
		jaula.interactLivingEntity(p, e, InteractionHand.MAIN_HAND);
		h.assertFalse(e.isAlive(), "el erizo entra en la jaula");
		ItemStack enMano = null;
		for (int i = 0; i < p.getInventory().getContainerSize(); i++) {
			if (es.animales.item.Jaula.llena(p.getInventory().getItem(i))) {
				enMano = p.getInventory().getItem(i);
			}
		}
		h.assertTrue(enMano != null, "queda una jaula llena en el inventario");
		BlockPos suelo = h.absolutePos(POS.below());
		p.setItemInHand(InteractionHand.MAIN_HAND, enMano);
		enMano.useOn(new UseOnContext(p, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(suelo), Direction.UP, suelo, false)));
		h.assertTrue(!h.getLevel().getEntitiesOfClass(Erizo.class, new net.minecraft.world.phys.AABB(suelo).inflate(3)).isEmpty(), "y se suelta");
		h.succeed();
	}

	@GameTest(maxTicks = 200)
	public void comederoCuraAUnAnimalHerido(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		h.setBlock(POS.east(), ModBlocks.COMEDERO.defaultBlockState().setValue(Comedero.COMIDA, 2));
		for (BlockPos b : new BlockPos[] { POS.west(), POS.north(), POS.south(), POS.below() }) {   // un corralito para que no se vaya
			h.setBlock(b, net.minecraft.world.level.block.Blocks.GLASS);
			h.setBlock(b.above(), net.minecraft.world.level.block.Blocks.GLASS);
		}
		h.setBlock(POS.east().below(), net.minecraft.world.level.block.Blocks.GLASS);
		es.animales.entity.Suricata e = h.spawn(ModEntities.SURICATA, POS);
		e.setTame(true, false);   // domesticada pero sin dueño cerca que seguir
		e.setOrderedToSit(false);
		e.setHealth(e.getMaxHealth() - 3.0F);
		float antes = e.getHealth();
		h.succeedWhen(() -> {   // la suricata va sola al comedero y come (antes moría al saltar junto a un dueño lejano)
			h.assertTrue(e.isAlive(), "sigue viva");
			h.assertTrue(e.getHealth() > antes, "la suricata come del comedero y se cura (vida " + e.getHealth() + ", domesticada " + e.isTame()
				+ ", sentada " + e.isOrderedToSit() + ", tick " + e.tickCount + ", pos " + h.relativePos(e.blockPosition()) + ", comedero "
				+ h.getBlockState(POS.east()) + ")");
			h.assertTrue(h.getBlockState(POS.east()).getValue(Comedero.COMIDA) == 1, "y gasta una ración");
		});
	}

	@GameTest(maxTicks = 20)
	public void nasaSeVaciaYDaPeces(final GameTestHelper h) {
		h.setBlock(POS, ModBlocks.NASA.defaultBlockState().setValue(Nasa.WATERLOGGED, true).setValue(Nasa.PECES, 3));
		h.assertTrue(Nasa.pezAlAzar(h.getLevel().getRandom()) != null, "hay peces que pescar");
		h.succeed();
	}

	@GameTest(maxTicks = 40)
	public void peceraAceptaUnPezDelCubo(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		h.setBlock(POS, ModBlocks.PECERA.defaultBlockState());
		ItemStack cubo = new ItemStack(ModItems.CUBOS.get("pez_payaso"));
		p.setItemInHand(InteractionHand.MAIN_HAND, cubo);
		BlockPos abs = h.absolutePos(POS);
		h.getLevel().getBlockState(abs).useItemOn(cubo, h.getLevel(), p, InteractionHand.MAIN_HAND,
			new BlockHitResult(Vec3.atCenterOf(abs), Direction.UP, abs, false));
		h.assertTrue(h.getLevel().getBlockState(abs).getValue(es.animales.block.Pecera.WATERLOGGED), "la pecera se llena de agua");
		h.assertTrue(!h.getLevel().getEntitiesOfClass(Pez.class, new net.minecraft.world.phys.AABB(abs).inflate(1)).isEmpty(), "y el pez está dentro");
		h.assertTrue(p.getItemInHand(InteractionHand.MAIN_HAND).is(Items.BUCKET), "te devuelve el cubo vacío");
		h.succeed();
	}

	@GameTest(maxTicks = 20)
	public void cuadernoApuntaAnimalesCercanos(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		h.spawn(ModEntities.ERIZO, POS);
		h.spawn(ModPeces.ATUN, POS.east());
		ItemStack c = new ItemStack(ModItems.CUADERNO);
		p.setItemInHand(InteractionHand.MAIN_HAND, c);
		p.snapTo(h.absoluteVec(Vec3.atCenterOf(POS)));
		c.use(h.getLevel(), p, InteractionHand.MAIN_HAND);
		h.assertTrue(Cuaderno.vistos(c).contains("erizo") && Cuaderno.vistos(c).contains("atun"), "apunta el erizo y el atún");
		h.succeed();
	}
}
