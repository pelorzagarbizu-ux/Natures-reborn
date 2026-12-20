package es.animales.presa;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

/**
 * /animales presa [pequena|media|grande] — construye una presa de castor con madriguera y familia donde estás.
 * /animales presa deshacer — deja como estaba la última presa construida con el comando.
 * Solo para operadores (o con trucos activados).
 */
public final class PresaComando {
	private static PresaCastor.@Nullable Resultado ultima;

	private PresaComando() {}

	public static void registrar(final CommandDispatcher<CommandSourceStack> disp) {
		disp.register(Commands.literal("animales").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
			.then(Commands.literal("presa")
				.executes(c -> construir(c, PresaCastor.Tamano.MEDIA))
				.then(Commands.literal("pequena").executes(c -> construir(c, PresaCastor.Tamano.PEQUENA)))
				.then(Commands.literal("media").executes(c -> construir(c, PresaCastor.Tamano.MEDIA)))
				.then(Commands.literal("grande").executes(c -> construir(c, PresaCastor.Tamano.GRANDE)))
				.then(Commands.literal("deshacer").executes(PresaComando::deshacer))));
	}

	private static int construir(final CommandContext<CommandSourceStack> c, final PresaCastor.Tamano tam) {
		CommandSourceStack src = c.getSource();
		PresaCastor.Resultado r = PresaCastor.construir(src.getLevel(), BlockPos.containing(src.getPosition()), tam, false);
		if (r == null) {
			src.sendFailure(Component.translatable("animales.presa.fallo"));
			return 0;
		}
		ultima = r;
		String nombre = tam.name().toLowerCase();
		src.sendSuccess(() -> Component.translatable("animales.presa.hecha", nombre), true);
		return 1;
	}

	private static int deshacer(final CommandContext<CommandSourceStack> c) {
		if (ultima == null) {
			c.getSource().sendFailure(Component.translatable("animales.presa.nada"));
			return 0;
		}
		PresaCastor.deshacer(c.getSource().getLevel(), ultima);
		ultima = null;
		c.getSource().sendSuccess(() -> Component.translatable("animales.presa.deshecha"), true);
		return 1;
	}

	/** Para las pruebas. */
	public static void ponerUltima(final PresaCastor.@Nullable Resultado r) { ultima = r; }
}
