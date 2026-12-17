package es.animales.test;

import es.animales.ModEntities;
import es.animales.ModItems;
import es.animales.block.MesaCurtido;
import es.animales.entity.Ciervo;
import es.animales.entity.Pangolin;
import es.animales.entity.Yak;
import es.animales.item.CuadernoDatos;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.gametest.framework.GameTestHelper;

/** Pruebas de la cuarta tanda: los 40 animales nacen y viven, el yak se ordeña/esquila/monta y el pangolín se hace bola. */
public class CuartaTandaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	static final EntityType<?>[] TIERRA = { ModEntities.ORANGUTAN, ModEntities.CHIMPANCE, ModEntities.LEMUR, ModEntities.OKAPI,
		ModEntities.TAPIR, ModEntities.NU, ModEntities.BUFALO, ModEntities.GACELA, ModEntities.CIERVO, ModEntities.CABRA_MONTES,
		ModEntities.YAK, ModEntities.LOBO_IBERICO, ModEntities.PUMA, ModEntities.CARACAL, ModEntities.FENEC, ModEntities.PANGOLIN,
		ModEntities.PUERCOESPIN, ModEntities.DEMONIO_TASMANIA, ModEntities.WOMBAT, ModEntities.EQUIDNA, ModEntities.TEJON_MIEL,
		ModEntities.MARMOTA, ModEntities.LIEBRE_ARTICA, ModEntities.KIWI, ModEntities.CASUARIO, ModEntities.PELICANO, ModEntities.CIGUENA,
		ModEntities.CONDOR, ModEntities.FRAILECILLO, ModEntities.COLIBRI, ModEntities.MARTIN_PESCADOR, ModEntities.CISNE,
		ModEntities.IGUANA_MARINA, ModEntities.ANACONDA, ModEntities.COBRA, ModEntities.CANGREJO };
	static final EntityType<?>[] AGUA = { ModEntities.ORCA, ModEntities.BALLENA, ModEntities.NARVAL, ModEntities.MEDUSA };

	@GameTest(maxTicks = 60)
	public void losCuarentaAnimalesSeCreanYSiguenVivos(final GameTestHelper h) {
		java.util.List<net.minecraft.world.entity.Entity> todos = new java.util.ArrayList<>();
		int k = 0;
		for (EntityType<?> t : TIERRA) { todos.add(h.spawn(t, new BlockPos(k % 7, 2, k / 7))); k++; }   // separados, para que no se pinchen entre ellos
		for (EntityType<?> t : AGUA) {   // los de mar, en su charco
			BlockPos b = new BlockPos(k % 7, 2, k / 7);
			h.setBlock(b, net.minecraft.world.level.block.Blocks.WATER);
			h.setBlock(b.above(), net.minecraft.world.level.block.Blocks.WATER);
			todos.add(h.spawn(t, b));
			k++;
		}
		h.assertTrue(todos.size() == 40, "son 40");
		// el caracal caza al colibrí: es lo suyo, pero aquí solo se comprueba que todos aguantan vivos
		for (var e : todos) if (e.getType() == ModEntities.COLIBRI && e instanceof net.minecraft.world.entity.LivingEntity l)
			l.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.RESISTANCE, 100, 4));
		h.runAfterDelay(40, () -> {
			for (var e : todos) h.assertTrue(e.isAlive() || !(e instanceof net.minecraft.world.entity.LivingEntity), "sigue vivo tras 2 segundos: " + e.getType()
				+ (e instanceof net.minecraft.world.entity.LivingEntity l && l.getLastDamageSource() != null ? " (" + l.getLastDamageSource().getMsgId() + " de " + l.getLastDamageSource().getEntity() + ")" : ""));
			h.succeed();
		});
	}

	@GameTest(maxTicks = 20)
	public void todosTienenHuevoYCuaderno(final GameTestHelper h) {
		for (String id : new String[] { "orangutan", "nu", "yak", "colibri", "ballena", "cangrejo", "demonio_tasmania", "martin_pescador" }) {
			h.assertTrue(CuadernoDatos.ORDEN.contains(id), "está en el cuaderno: " + id);
		}
		h.assertTrue(ModItems.YAK_SPAWN_EGG != null && ModItems.CANGREJO_SPAWN_EGG != null, "hay huevos");
		h.assertTrue(MesaCurtido.recetas().get(ModItems.PIEL_PUMA) == ModItems.PIEL_CURTIDA_SABANA, "puma → sabana");
		h.succeed();
	}

	@GameTest(maxTicks = 40)
	public void yakSeOrdenaYSeMonta(final GameTestHelper h) {
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		Yak y = h.spawn(ModEntities.YAK, POS);
		p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BUCKET));
		y.mobInteract(p, InteractionHand.MAIN_HAND);
		h.assertTrue(p.getInventory().contains(new ItemStack(Items.MILK_BUCKET)) || p.getMainHandItem().isEmpty(), "da leche");
		y.tame(p);
		y.setOrderedToSit(false);
		p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.CHEST));
		y.mobInteract(p, InteractionHand.MAIN_HAND);
		h.assertTrue(y.tieneCofre(), "lleva alforjas con cofre");
		y.carga().setItem(0, new ItemStack(Items.DIAMOND));
		h.assertTrue(y.carga().getItem(0).is(Items.DIAMOND), "y guarda cosas");
		y.setItemSlot(EquipmentSlot.SADDLE, new ItemStack(Items.SADDLE));
		p.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
		y.mobInteract(p, InteractionHand.MAIN_HAND);
		h.assertTrue(p.getVehicle() == y, "el dueño se monta en el yak");
		h.succeed();
	}

	@GameTest(maxTicks = 60)
	public void pangolinSeHaceBolaYAguanta(final GameTestHelper h) {
		Pangolin pg = h.spawn(ModEntities.PANGOLIN, POS);
		pg.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1.0F);
		h.assertTrue(pg.enrollado(), "se enrolla al recibir un golpe");
		h.runAfterDelay(25, () -> {
			float medio = pg.getHealth();
			pg.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 10.0F);
			h.assertTrue(pg.enrollado() && medio - pg.getHealth() <= 2.5F, "en bola casi no le hace daño (" + (medio - pg.getHealth()) + ")");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1300)
	public void equidnaGuardaElHuevoYNaceLaCria(final GameTestHelper h) {
		es.animales.entity.Equidna a = h.spawn(ModEntities.EQUIDNA, POS), b = h.spawn(ModEntities.EQUIDNA, POS.east());
		a.spawnChildFromBreeding(h.getLevel(), b);
		h.assertTrue(h.getLevel().getEntitiesOfClass(es.animales.entity.Equidna.class, new net.minecraft.world.phys.AABB(h.absolutePos(POS)).inflate(4)).size() == 2,
			"al principio solo hay huevo, no cría");
		h.succeedWhen(() -> h.assertTrue(h.getLevel().getEntitiesOfClass(es.animales.entity.Equidna.class,
			new net.minecraft.world.phys.AABB(h.absolutePos(POS)).inflate(6), e -> e.isBaby()).size() == 1, "y luego nace la cría"));
	}

	@GameTest(maxTicks = 20)
	public void ciervaNoTieneAstasPeroElCiervoSi(final GameTestHelper h) {
		Ciervo c = h.spawn(ModEntities.CIERVO, POS);
		c.fijarVariante(Ciervo.VARIANTE_HEMBRA);
		h.assertTrue(c.hembra(), "es cierva");
		c.fijarVariante(0);
		h.assertTrue(!c.hembra(), "es ciervo");
		h.succeed();
	}
}
