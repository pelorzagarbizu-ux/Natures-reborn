package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Erizo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;

public class ErizoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	private static Erizo erizo(final GameTestHelper h) {
		return h.spawn(ModEntities.ERIZO, POS);
	}

	@GameTest
	public void erizoAparece(final GameTestHelper h) {
		Erizo e = erizo(h);
		h.assertValueEqual(8.0, e.getAttributeValue(Attributes.MAX_HEALTH), "vida máxima del erizo");
		h.assertFalse(e.isTame(), "un erizo nuevo no debe estar domesticado");
		h.succeed();
	}

	@GameTest
	public void bayasDomestican(final GameTestHelper h) {
		Erizo e = erizo(h);
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.SWEET_BERRIES, 64));
		for (int i = 0; i < 40 && !e.isTame(); i++) {
			e.mobInteract(p, InteractionHand.MAIN_HAND);
		}
		h.assertTrue(e.isTame(), "con bayas dulces acaba domesticado");
		h.assertTrue(e.isOwnedBy(p), "el dueño es quien le dio las bayas");
		h.assertTrue(p.getMainHandItem().getCount() < 64, "gasta bayas");
		h.succeed();
	}

	@GameTest
	public void otraComidaNoDomestica(final GameTestHelper h) {
		Erizo e = erizo(h);
		Player p = h.makeMockPlayer(GameType.SURVIVAL);
		p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.WHEAT, 64));
		for (int i = 0; i < 40; i++) {
			e.mobInteract(p, InteractionHand.MAIN_HAND);
		}
		h.assertFalse(e.isTame(), "el trigo no lo domestica");
		h.succeed();
	}

	@GameTest
	public void golpeadoPincha(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Erizo e = erizo(h);
		Pig z = h.spawn(EntityTypes.PIG, POS.east());
		float antes = z.getHealth();
		e.hurtServer(level, level.damageSources().mobAttack(z), 1.0F);
		h.assertTrue(e.estaHechoBola(), "se hace bola al recibir un golpe");
		h.assertValueEqual(antes - Erizo.DANO_PINCHAZO, z.getHealth(), "el atacante se pincha");
		h.succeed();
	}

	@GameTest(maxTicks = 120)
	public void bolaSeDeshace(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Erizo e = erizo(h);
		Pig z = h.spawn(EntityTypes.PIG, POS.east());
		e.hurtServer(level, level.damageSources().mobAttack(z), 1.0F);
		h.runAfterDelay(Erizo.TICKS_BOLA + 5, () -> {
			h.assertFalse(e.estaHechoBola(), "a los 3 segundos vuelve a desenrollarse");
			h.succeed();
		});
	}

	@GameTest
	public void duenoNoSePincha(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Erizo e = erizo(h);
		Player p = h.makeMockServerPlayerInLevel();
		e.tame(p);
		float antes = p.getHealth();
		e.hurtServer(level, level.damageSources().playerAttack(p), 1.0F);
		h.assertValueEqual(antes, p.getHealth(), "el dueño no se pincha");
		h.succeed();
	}

	@GameTest
	public void sentadoPersiste(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Erizo e = erizo(h);
		Player p = h.makeMockServerPlayerInLevel();
		e.tame(p);
		e.setOrderedToSit(true);
		TagValueOutput out = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, level.registryAccess());
		e.saveWithoutId(out);
		CompoundTag tag = out.buildResult();
		Erizo copia = ModEntities.ERIZO.create(level, EntitySpawnReason.LOAD);
		copia.load(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), tag));
		h.assertTrue(copia.isTame(), "sigue domesticado al cargar");
		h.assertTrue(copia.isOwnedBy(p), "conserva el dueño al cargar");
		h.assertTrue(copia.isOrderedToSit(), "sigue sentado al cargar");
		h.succeed();
	}

	@GameTest
	public void criasDeDomesticados(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Player p = h.makeMockServerPlayerInLevel();
		Erizo a = erizo(h);
		Erizo b = erizo(h);
		Erizo salvaje = erizo(h);
		a.tame(p);
		b.tame(p);
		a.setInLove(null);
		b.setInLove(null);
		salvaje.setInLove(null);
		h.assertTrue(a.canMate(b), "dos domesticados pueden criar");
		h.assertFalse(a.canMate(salvaje), "uno salvaje no cría");
		Erizo cria = a.getBreedOffspring(level, b);
		h.assertTrue(cria != null && cria.isTame() && cria.isOwnedBy(p), "la cría nace domesticada y con el mismo dueño");
		h.succeed();
	}

	@GameTest
	public void varianteSeGuardaYSeHereda(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Erizo e = erizo(h);
		e.fijarVariante(2);
		TagValueOutput out = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, level.registryAccess());
		e.saveWithoutId(out);
		Erizo copia = ModEntities.ERIZO.create(level, EntitySpawnReason.LOAD);
		copia.load(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), out.buildResult()));
		h.assertValueEqual(2, copia.variante(), "conserva la variante al cargar");
		Erizo cria = e.getBreedOffspring(level, copia);
		h.assertValueEqual(2, cria.variante(), "la cría hereda la variante de sus padres");
		h.succeed();
	}

	@GameTest(maxTicks = 60)
	public void accionesTerminanSolas(final GameTestHelper h) {
		Erizo e = erizo(h);
		e.empezar(Erizo.Accion.OLFATEAR, 10);
		h.assertTrue(e.isImmobile(), "se queda quieto mientras olfatea");
		h.runAfterDelay(30, () -> {
			h.assertTrue(e.accion() != Erizo.Accion.OLFATEAR, "deja de olfatear");
			h.succeed();
		});
	}

	@GameTest
	public void unGolpeLeDespierta(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Erizo e = erizo(h);
		Pig z = h.spawn(EntityTypes.PIG, POS.east());
		e.empezar(Erizo.Accion.DORMIR, 600);
		e.hurtServer(level, level.damageSources().mobAttack(z), 1.0F);
		h.assertTrue(e.accion() == Erizo.Accion.NINGUNA, "se despierta");
		h.assertTrue(e.estaHechoBola(), "y se hace bola");
		h.succeed();
	}
}
