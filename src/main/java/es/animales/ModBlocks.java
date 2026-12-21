package es.animales;

import es.animales.block.MesaCurtido;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
	public static final ResourceKey<Block> CLAVE_MESA = ResourceKey.create(Registries.BLOCK, AnimalesMod.id("mesa_curtido"));
	public static final Block MESA_CURTIDO = Registry.register(BuiltInRegistries.BLOCK, CLAVE_MESA,
		new MesaCurtido(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.5F).sound(SoundType.WOOD).ignitedByLava().setId(CLAVE_MESA)));

	public static final Block PECERA = bloque("pecera", es.animales.block.Pecera::new,
		BlockBehaviour.Properties.of().mapColor(MapColor.NONE).strength(0.4F).sound(SoundType.GLASS).noOcclusion());
	public static final Block NASA = bloque("nasa", es.animales.block.Nasa::new,
		BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.8F).sound(SoundType.BAMBOO_WOOD).noOcclusion().ignitedByLava());
	public static final Block COMEDERO = bloque("comedero", es.animales.block.Comedero::new,
		BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5F).sound(SoundType.WOOD).noOcclusion().ignitedByLava());

	public static final Block FAROL_ESPELEOLOGO = bloque("farol_espeleologo", Block::new,
		BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(2.0F).sound(SoundType.LANTERN).lightLevel(s -> 12).requiresCorrectToolForDrops());

	private ModBlocks() {}

	private static Block bloque(final String nombre, final java.util.function.Function<BlockBehaviour.Properties, Block> fabrica,
			final BlockBehaviour.Properties props) {
		ResourceKey<Block> clave = ResourceKey.create(Registries.BLOCK, AnimalesMod.id(nombre));
		return Registry.register(BuiltInRegistries.BLOCK, clave, fabrica.apply(props.setId(clave)));
	}

	public static void init() {}
}
