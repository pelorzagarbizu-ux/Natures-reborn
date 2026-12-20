package es.animales;

import es.animales.block.MesaCurtido;
import es.animales.port.Registro;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
	public static final Block MESA_CURTIDO = Registro.bloque(AnimalesMod.id("mesa_curtido"),
		new MesaCurtido(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.5F).sound(SoundType.WOOD).ignitedByLava()));

	public static final Block PECERA = bloque("pecera", es.animales.block.Pecera::new,
		BlockBehaviour.Properties.of().mapColor(MapColor.NONE).strength(0.4F).sound(SoundType.GLASS).noOcclusion());
	public static final Block NASA = bloque("nasa", es.animales.block.Nasa::new,
		BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.8F).sound(SoundType.BAMBOO_WOOD).noOcclusion().ignitedByLava());
	public static final Block COMEDERO = bloque("comedero", es.animales.block.Comedero::new,
		BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5F).sound(SoundType.WOOD).noOcclusion().ignitedByLava());

	private ModBlocks() {}

	private static Block bloque(final String nombre, final java.util.function.Function<BlockBehaviour.Properties, Block> fabrica,
			final BlockBehaviour.Properties props) {
		return Registro.bloque(AnimalesMod.id(nombre), fabrica.apply(props));
	}

	public static void init() {}
}
