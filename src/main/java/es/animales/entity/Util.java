package es.animales.entity;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.GameRules;

/** Ayudas pequeñas que comparten varios animales. */
public final class Util {
	private Util() {}

	public static boolean griefing(final ServerLevel level) {
		return level.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING);
	}

	public static <T extends Entity> List<T> cerca(final Entity e, final Class<T> clase, final double radio) {
		return e.level().getEntitiesOfClass(clase, e.getBoundingBox().inflate(radio), x -> x != e && x.isAlive());
	}

	public static boolean esDeDia(final Level level) {
		return level.getSkyDarken() < 4;
	}

	/** Color (RGB) del bloque sobre el que está: el del suelo o, si es aire, el de debajo. */
	public static int colorSuelo(final Level level, final BlockPos pos) {
		BlockPos b = pos.below();
		BlockState s = level.getBlockState(b);
		if (s.isAir()) {
			b = b.below();
			s = level.getBlockState(b);
		}
		int c = s.getMapColor(level, b).col;
		return c == 0 ? 0x7FB238 : c;
	}
}
