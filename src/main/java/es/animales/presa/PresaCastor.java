package es.animales.presa;

import es.animales.ModEntities;
import es.animales.entity.Castor;
import es.animales.entity.Ornitorrinco;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Construye una presa de castor: un muro de troncos, barro y ramas atravesando el agua y, aguas arriba, una
 * madriguera en forma de cúpula con una cámara seca dentro y la entrada bajo el agua. Mete dentro a la familia
 * de castores y les dice qué bloques tienen que cuidar. Guarda lo que había antes para poder deshacerla.
 */
public final class PresaCastor {
	public enum Tamano {
		PEQUENA(2, 9, 2), MEDIA(3, 13, 3), GRANDE(4, 17, 4);

		final int radio;
		final int largoMax;
		final int familia;

		Tamano(final int radio, final int largoMax, final int familia) {
			this.radio = radio;
			this.largoMax = largoMax;
			this.familia = familia;
		}
	}

	/** Lo que se cambió (para deshacer) y los castores que se crearon. */
	public record Resultado(Map<BlockPos, BlockState> antes, List<UUID> animales, BlockPos madriguera) {}

	private PresaCastor() {}

	/**
	 * @param natural true al generarse el mundo: solo construye si hay río y todo está cargado; false desde el
	 *                comando: si no hay agua cerca, excava un estanque.
	 */
	public static @Nullable Resultado construir(final ServerLevel level, final BlockPos origen, final Tamano tam, final boolean natural) {
		RandomSource rnd = level.getRandom();
		BlockPos agua = buscarAgua(level, origen, natural ? 8 : 12);
		Map<BlockPos, BlockState> antes = new LinkedHashMap<>();
		List<BlockPos> plan = new ArrayList<>();
		List<Integer> tipos = new ArrayList<>();
		if (agua == null) {
			if (natural) {
				return null;
			}
			agua = excavarEstanque(level, origen, tam, antes);
			if (agua == null) {
				return null;
			}
		}
		int sup = agua.getY();
		int fondo = sup;
		while (fondo > sup - 6 && level.getFluidState(new BlockPos(agua.getX(), fondo - 1, agua.getZ())).isSource()) {
			fondo--;
		}
		// el muro va atravesando el agua por su lado más estrecho
		Direction eje = anchura(level, agua, Direction.EAST) <= anchura(level, agua, Direction.SOUTH) ? Direction.EAST : Direction.SOUTH;
		int izq = tramo(level, agua, eje.getOpposite(), tam.largoMax / 2), der = tramo(level, agua, eje, tam.largoMax / 2);
		BlockPos centroMuro = agua.relative(eje.getClockWise(), tam.radio + 2);
		if (natural && !todoCargado(level, centroMuro, agua.relative(eje.getCounterClockWise(), tam.radio * 2 + 3), tam.largoMax)) {
			return null;
		}
		for (int k = -izq - 1; k <= der + 1; k++) {
			BlockPos col = centroMuro.relative(eje, k);
			boolean orilla = k < -izq || k > der;
			for (int y = fondo; y <= sup + 1; y++) {
				BlockPos p = new BlockPos(col.getX(), y, col.getZ());
				BlockState actual = level.getBlockState(p);
				if (orilla && !actual.isAir() && !(actual.getBlock() instanceof net.minecraft.world.level.block.LiquidBlock) && !actual.canBeReplaced()) {
					continue;   // en la orilla solo rellena lo que falte
				}
				int tipo;
				if (y == sup + 1) {
					tipo = rnd.nextInt(3) == 0 ? 3 : 0;          // arriba troncos y ramas
				} else if (y == fondo) {
					tipo = 2;                                     // base de barro compacto
				} else {
					tipo = rnd.nextInt(3) == 0 ? 0 : 1;           // troncos y barro
				}
				poner(level, p, tipo, eje, antes, plan, tipos);
			}
			// troncos sueltos apoyados en la cara de aguas abajo
			if (!orilla && rnd.nextInt(3) == 0) {
				BlockPos p = new BlockPos(col.getX(), sup, col.getZ()).relative(eje.getClockWise());
				if ((level.getBlockState(p).getBlock() instanceof net.minecraft.world.level.block.LiquidBlock) || level.getBlockState(p).isAir()) {
					poner(level, p, 4, eje.getClockWise(), antes, plan, tipos);
				}
			}
		}
		// madriguera aguas arriba
		BlockPos cm = agua.relative(eje.getCounterClockWise(), 1);
		BlockPos camara = new BlockPos(cm.getX(), sup, cm.getZ());
		int r = tam.radio;
		for (int dx = -r - 1; dx <= r + 1; dx++) {
			for (int dz = -r - 1; dz <= r + 1; dz++) {
				for (int dy = -1; dy <= r; dy++) {
					double d = Math.sqrt(dx * dx + dz * dz + (dy + 0.5) * (dy + 0.5) * 1.3);
					BlockPos p = camara.offset(dx, dy, dz);
					if (d < r - 0.4) {
						if (dy >= 0) {
							guardar(level, p, antes);
							level.setBlock(p, Blocks.AIR.defaultBlockState(), 3);   // cámara seca
						} else if (dx != 0 || dz != 0) {
							poner(level, p, 2, eje, antes, plan, tipos);            // suelo de barro
						}
					} else if (d < r + 0.6 && dy >= -1) {
						int tipo = dy >= r - 1 ? 3 : rnd.nextInt(3) == 0 ? 1 : 0;
						poner(level, p, tipo, rnd.nextBoolean() ? eje : eje.getClockWise(), antes, plan, tipos);
					}
				}
			}
		}
		// entrada sumergida: hueco en el suelo de la cámara que da al agua
		BlockPos entrada = camara.below();
		guardar(level, entrada, antes);
		level.setBlock(entrada, Blocks.WATER.defaultBlockState(), 3);
		// la familia
		List<UUID> animales = new ArrayList<>();
		for (int i = 0; i < tam.familia; i++) {
			Castor c = ModEntities.CASTOR.create(level, natural ? EntitySpawnReason.STRUCTURE : EntitySpawnReason.COMMAND);
			if (c == null) {
				continue;
			}
			c.snapTo(camara.getX() + 0.5 + rnd.nextDouble() - 0.5, camara.getY(), camara.getZ() + 0.5 + rnd.nextDouble() - 0.5, rnd.nextFloat() * 360, 0);
			if (i >= 2) {
				c.setBaby(true);
			}
			c.asignarPresa(camara, plan, tipos);
			c.setPersistenceRequired();
			level.addFreshEntity(c);
			animales.add(c.getUUID());
		}
		// a veces un ornitorrinco vive en el remanso
		if (rnd.nextInt(3) == 0) {
			Ornitorrinco o = ModEntities.ORNITORRINCO.create(level, EntitySpawnReason.STRUCTURE);
			if (o != null) {
				o.snapTo(agua.getX() + 0.5, sup, agua.getZ() + 0.5, 0, 0);
				level.addFreshEntity(o);
				animales.add(o.getUUID());
			}
		}
		return new Resultado(antes, animales, camara);
	}

	private static void guardar(final ServerLevel level, final BlockPos p, final Map<BlockPos, BlockState> antes) {
		antes.putIfAbsent(p.immutable(), level.getBlockState(p));
	}

	private static void poner(final ServerLevel level, final BlockPos p, final int tipo, final Direction eje,
			final Map<BlockPos, BlockState> antes, final List<BlockPos> plan, final List<Integer> tipos) {
		guardar(level, p, antes);
		BlockState b = Castor.BLOQUES[tipo];
		if (b.hasProperty(RotatedPillarBlock.AXIS)) {
			b = b.setValue(RotatedPillarBlock.AXIS, eje.getAxis());
		}
		level.setBlock(p, b, 3);
		plan.add(p.immutable());
		tipos.add(tipo);
	}

	private static @Nullable BlockPos buscarAgua(final ServerLevel level, final BlockPos origen, final int radio) {
		BlockPos mejor = null;
		double dist = Double.MAX_VALUE;
		for (BlockPos p : BlockPos.betweenClosed(origen.offset(-radio, -4, -radio), origen.offset(radio, 3, radio))) {
			if (level.getFluidState(p).isSource() && level.getBlockState(p.above()).isAir()
					&& level.getFluidState(p.below()).isSource()) {   // al menos 2 de hondo
				double d = p.distSqr(origen);
				if (d < dist) {
					dist = d;
					mejor = p.immutable();
				}
			}
		}
		return mejor;
	}

	private static int anchura(final ServerLevel level, final BlockPos agua, final Direction d) {
		return tramo(level, agua, d, 16) + tramo(level, agua, d.getOpposite(), 16);
	}

	private static int tramo(final ServerLevel level, final BlockPos agua, final Direction d, final int max) {
		int n = 0;
		while (n < max && level.getFluidState(agua.relative(d, n + 1)).isSource()) {
			n++;
		}
		return n;
	}

	private static boolean todoCargado(final ServerLevel level, final BlockPos a, final BlockPos b, final int margen) {
		int m = margen / 2 + 6;
		return level.isLoaded(a.offset(-m, 0, -m)) && level.isLoaded(a.offset(m, 0, m)) && level.isLoaded(b.offset(-m, 0, m))
			&& level.isLoaded(b.offset(m, 0, -m));
	}

	/** Sin agua cerca (desde el comando): excava un estanque redondo de dos de hondo y lo llena. */
	private static @Nullable BlockPos excavarEstanque(final ServerLevel level, final BlockPos origen, final Tamano tam,
			final Map<BlockPos, BlockState> antes) {
		BlockPos suelo = origen;
		while (suelo.getY() > level.getMinY() + 4 && level.getBlockState(suelo.below()).isAir()) {
			suelo = suelo.below();
		}
		int r = tam.radio + 4;
		for (int dx = -r; dx <= r; dx++) {
			for (int dz = -r; dz <= r; dz++) {
				double d = Math.sqrt(dx * dx + dz * dz);
				if (d > r + 0.3) {
					continue;
				}
				int hondo = d < r - 1.5 ? 3 : d < r - 0.5 ? 2 : 1;
				for (int dy = -hondo; dy < 0; dy++) {
					BlockPos p = suelo.offset(dx, dy, dz);
					guardar(level, p, antes);
					level.setBlock(p, Blocks.WATER.defaultBlockState(), 2);
				}
				BlockPos fondo = suelo.offset(dx, -hondo - 1, dz);
				guardar(level, fondo, antes);
				level.setBlock(fondo, Blocks.MUD.defaultBlockState(), 2);
				for (int dy = 0; dy <= 3; dy++) {   // despeja encima
					BlockPos p = suelo.offset(dx, dy, dz);
					if (!level.getBlockState(p).isAir()) {
						guardar(level, p, antes);
						level.setBlock(p, Blocks.AIR.defaultBlockState(), 2);
					}
				}
			}
		}
		return suelo.offset(0, -1, 0);
	}

	/** Deja todo como estaba y quita a los animales que se crearon. */
	public static void deshacer(final ServerLevel level, final Resultado r) {
		List<Map.Entry<BlockPos, BlockState>> lista = new ArrayList<>(r.antes().entrySet());
		for (int i = lista.size() - 1; i >= 0; i--) {
			level.setBlock(lista.get(i).getKey(), lista.get(i).getValue(), 3);
		}
		for (UUID id : r.animales()) {
			var e = level.getEntity(id);
			if (e != null) {
				e.discard();
			}
		}
	}
}
