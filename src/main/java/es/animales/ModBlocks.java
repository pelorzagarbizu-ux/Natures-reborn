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

	private ModBlocks() {}

	public static void init() {}
}
