"""Cambios a mano sobre archivos concretos (ModEntities, ModPeces, ModItems) al pasar de 26.3 Fabric a 1.21.1 NeoForge."""
import os
import re

SEL = 'Predicate<net.minecraft.core.Holder<net.minecraft.world.level.biome.Biome>>'


def _leer(destj, nombre):
    ruta = os.path.join(destj, 'es', 'animales', nombre)
    return ruta, open(ruta, encoding='utf-8').read()


def _imports(t, lineas):
    return re.sub(r'(?m)^(package [^\n]+\n)', lambda m: m.group(1) + '\n' + '\n'.join(lineas) + '\n', t, count=1)


def entidades(t):
    t = t.replace('Predicate<BiomeSelectionContext>', SEL)
    t = t.replace('BiomeModifications.addSpawn(', 'es.animales.port.Spawns.add(')
    t = re.sub(
        r'return Registry\.register\(BuiltInRegistries\.ENTITY_TYPE, key,\s*FabricEntityType\.Builder\.createMob\(factory.*?\.build\(key\)\);',
        '''final EntityType<T> tipo = Registro.entidad(key.location(), EntityType.Builder.of(factory, cat)
			.sized(ancho, alto).eyeHeight(alto * 0.8F).clientTrackingRange(10).build(name));
		Registro.ATRIBUTOS.add(ev -> ev.put(tipo, atributos.get().build()));
		Registro.COLOCACIONES.add(ev -> ev.register(tipo, colocacion, altura, reglas, RegisterSpawnPlacementsEvent.Operation.REPLACE));
		return tipo;''', t, flags=re.S)
    t = re.sub(r'Registry\.register\(BuiltInRegistries\.ENTITY_TYPE, CLAVE_FLECHA,\s*(EntityType\.Builder.*?)\.build\(CLAVE_FLECHA\)\);',
               lambda m: 'Registro.entidad(CLAVE_FLECHA.location(), ' + m.group(1).replace('.noLootTable()', '') + '.build("flecha_aguila"));', t, flags=re.S)
    return _imports(t, ['import es.animales.port.BiomeSelectors;', 'import es.animales.port.Registro;',
                        'import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;'])


def peces(t):
    t = t.replace('Predicate<BiomeSelectionContext>', SEL)
    t = t.replace('BiomeModifications.addSpawn(', 'es.animales.port.Spawns.add(')
    t = re.sub(
        r'EntityType<Pez> t = Registry\.register\(.*?\.build\(key\)\);',
        '''EntityType<Pez> t = Registro.entidad(key.location(), EntityType.Builder.of(Pez::new, MobCategory.WATER_AMBIENT)
			.sized(ancho, alto).eyeHeight(alto * 0.65F).clientTrackingRange(4).build(id));
		Registro.ATRIBUTOS.add(ev -> ev.put(t, Pez.atributos(id, largo).build()));
		Registro.COLOCACIONES.add(ev -> ev.register(t, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
			WaterAnimal::checkSurfaceWaterAnimalSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE));''', t, flags=re.S)
    return _imports(t, ['import es.animales.port.BiomeSelectors;', 'import es.animales.port.Registro;',
                        'import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;'])


CABECERA_ITEMS = '''	// ---- materiales de armadura y herramientas ----
	private static TagKey<Item> etiqueta(final String n) { return TagKey.create(Registries.ITEM, AnimalesMod.id(n)); }

	public static final net.neoforged.neoforge.registries.DeferredRegister<ArmorMaterial> MATERIALES_ARMADURA =
		net.neoforged.neoforge.registries.DeferredRegister.create(Registries.ARMOR_MATERIAL, AnimalesMod.MOD_ID);
	private static final java.util.Map<Holder<ArmorMaterial>, Integer> DURABILIDAD = new java.util.HashMap<>();

	/** Atributo extra de una pieza de armadura (velocidad, aire bajo el agua...). */
	public record Extra(Holder<Attribute> atributo, net.minecraft.resources.ResourceLocation id, double valor,
			AttributeModifier.Operation operacion, EquipmentSlotGroup ranura) {}

	public static final java.util.Map<Item, Extra> EXTRAS = new java.util.HashMap<>();

	private static java.util.Map<ArmorItem.Type, Integer> defensa(final int botas, final int pantalon, final int peto, final int casco) {
		return java.util.Map.of(ArmorItem.Type.BOOTS, botas, ArmorItem.Type.LEGGINGS, pantalon, ArmorItem.Type.CHESTPLATE, peto, ArmorItem.Type.HELMET, casco,
			ArmorItem.Type.BODY, peto);
	}

	private static Holder<ArmorMaterial> armaduraMat(final String nombre, final int durabilidad, final java.util.Map<ArmorItem.Type, Integer> def,
			final int encantamiento, final Holder<net.minecraft.sounds.SoundEvent> sonido, final float dureza, final float retroceso, final String repara) {
		Holder<ArmorMaterial> h = MATERIALES_ARMADURA.register(nombre, () -> new ArmorMaterial(def, encantamiento, sonido,
			() -> net.minecraft.world.item.crafting.Ingredient.of(etiqueta(repara)), List.of(new ArmorMaterial.Layer(AnimalesMod.id(nombre))), dureza, retroceso));
		DURABILIDAD.put(h, durabilidad);
		return h;
	}

'''

ARMADURA = '''/** Pieza de armadura con un atributo extra opcional (velocidad, aire bajo el agua...). */
	private static Item armadura(final String name, final Holder<ArmorMaterial> mat, final ArmorItem.Type tipo, final Holder<Attribute> extra, final double valor) {
		Item i = arma(name, p -> new ArmorItem(mat, tipo, p.durability(tipo.getDurability(DURABILIDAD.get(mat)))), p -> p);
		if (extra != null) {
			EXTRAS.put(i, new Extra(extra, AnimalesMod.id(name), valor, extra == Attributes.MOVEMENT_SPEED
				? AttributeModifier.Operation.ADD_MULTIPLIED_BASE : AttributeModifier.Operation.ADD_VALUE, EquipmentSlotGroup.bySlot(tipo.getSlot())));
		}
		return i;
	}

	'''

REGISTRO = '''private static int color(final String n, final int base) {
		int h = n.hashCode() * 0x9E3779B1 ^ base;
		return 0x303030 + (h & 0x9F9F9F);
	}

	private static Item registrar(final String name, final UnaryOperator<Item.Properties> props, final EntityType<? extends net.minecraft.world.entity.Mob> huevo) {
		Item.Properties p = props.apply(new Item.Properties());
		Item i = huevo != null ? new SpawnEggItem(huevo, color(name, 0x3C1), color(name, 0x7A9), p) : new Item(p);
		return Registro.objeto(AnimalesMod.id(name), i);
	}

	private static Item registrarCon(final String name, final Function<Item.Properties, Item> fabrica, final UnaryOperator<Item.Properties> props) {
		return Registro.objeto(AnimalesMod.id(name), fabrica.apply(props.apply(new Item.Properties())));
	}

	'''

FINAL = '''public static final ResourceKey<net.minecraft.world.item.CreativeModeTab> PESTANA =
		ResourceKey.create(Registries.CREATIVE_MODE_TAB, AnimalesMod.id("animales"));

	public static void init() {
		// pestaña propia en el modo creativo, con todo ordenado por tipo
		Registro.PESTANAS.put(PESTANA.location(), net.minecraft.world.item.CreativeModeTab.builder()
			.title(net.minecraft.network.chat.Component.translatable("itemGroup.animales"))
			.icon(() -> new ItemStack(CUADERNO))
			.displayItems((params, out) -> {
				MATERIALES.forEach(out::accept);
				COMIDA.forEach(out::accept);
				HERRAMIENTAS.stream().filter(i -> !CUBOS.containsValue(i)).forEach(out::accept);
				COMBATE.forEach(out::accept);
				out.accept(MESA_CURTIDO);
				out.accept(PECERA);
				out.accept(NASA);
				out.accept(COMEDERO);
				HUEVOS.forEach(out::accept);
				CUBOS.values().forEach(out::accept);
			})
			.build());
	}

	/** Los huevos generadores también en la pestaña de huevos de Minecraft. */
	public static void alConstruirPestana(final net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent e) {
		if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			HUEVOS.forEach(e::accept);
		}
	}
}
'''


def objetos(t):
    t = re.sub(r'(?m)^import net\.minecraft\.world\.item\.(ToolMaterial|component\.BlocksAttacks|equipment\.\w+);\n', '', t)
    # cabecera
    a = t.index('\t// ---- materiales de armadura y herramientas ----')
    b = t.index('\tpublic static final ArmorMaterial POLAR')
    t = t[:a] + CABECERA_ITEMS + t[b:]
    t = re.sub(r'public static final ArmorMaterial (\w+) = new ArmorMaterial\((\d+), (defensa\([^)]*\)), (\d+), SoundEvents\.(\w+), ([\d.]+F), ([\d.]+F),\s*'
               r'etiqueta\("(\w+)"\), aspecto\("(\w+)"\)\);',
               r'public static final Holder<ArmorMaterial> \1 = armaduraMat("\9", \2, \3, \4, SoundEvents.\5, \6, \7, "\8");', t)
    t = re.sub(r'ToolMaterial (\w+) = new ToolMaterial\((.*?), etiqueta\("(\w+)"\)\);',
               r'net.minecraft.world.item.Tier \1 = new net.neoforged.neoforge.common.SimpleTier(\2, () -> net.minecraft.world.item.crafting.Ingredient.of(etiqueta("\3")));', t)
    t = t.replace('ArmorType', 'ArmorItem.Type').replace('final ArmorMaterial mat, final ArmorItem.Type', 'final Holder<ArmorMaterial> mat, final ArmorItem.Type')
    t = re.sub(r'public static final Item HACHA_CASTOR = herramienta\([^;]*;',
               'public static final Item HACHA_CASTOR = herramienta("hacha_castor", p -> new net.minecraft.world.item.AxeItem(MAT_CASTOR, '
               'p.attributes(net.minecraft.world.item.AxeItem.createAttributes(MAT_CASTOR, 6.0F, -3.0F))), p -> p);', t)
    t = re.sub(r'public static final Item DAGA_TIBURON = arma\([^;]*;',
               'public static final Item DAGA_TIBURON = arma("daga_tiburon", p -> new net.minecraft.world.item.SwordItem(MAT_TIBURON, '
               'p.attributes(net.minecraft.world.item.SwordItem.createAttributes(MAT_TIBURON, 2, -1.6F))), p -> p);', t)
    t = t.replace('.enchantable(1)', '')
    t = re.sub(r'public static final Item ESCUDO_CAPARAZON = arma\(.*?SHIELD_BREAK\)\)\)\);',
               'public static final Item ESCUDO_CAPARAZON = arma("escudo_caparazon", net.minecraft.world.item.ShieldItem::new, p -> p.durability(600));', t, flags=re.S)
    t = t.replace('p.useBlockDescriptionPrefix()', 'p')
    # ayudantes
    a = t.index('\tprivate static Item registrar(')
    b = t.index('\tprivate static Item herramienta(')
    t = t[:a] + '\t' + REGISTRO + t[b:]
    a = t.index('\t/** Pieza de armadura')
    b = t.index('\tpublic static int piezasPuestas')
    t = t[:a] + '\t' + ARMADURA + t[b:]
    t = t.replace('registrar(name, p -> p, false)', 'registrar(name, p -> p, null)')
    t = t.replace('.build(), false);', '.build()), null);') if False else t
    t = re.sub(r'(registrar\(name, p -> p\.food\(.*?\.build\(\)\)), false\)', r'\1, null)', t)
    t = t.replace('registrar(animal + "_spawn_egg", p -> p.spawnEgg(type), true)',
                  'registrar(animal + "_spawn_egg", p -> p, (EntityType<? extends net.minecraft.world.entity.Mob>) type)')
    a = t.index('\tpublic static final ResourceKey<net.minecraft.world.item.CreativeModeTab> PESTANA')
    t = t[:a] + '\t' + FINAL
    return _imports(t, ['import es.animales.port.Registro;', 'import net.minecraft.world.item.ArmorItem;'])


def _metodo_uso_item(t):
    def cambia(m):
        c = m.group(0)
        c = c.replace('InteractionResult.TRY_WITH_EMPTY_HAND', 'ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION')
        c = c.replace('InteractionResult.PASS', 'ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION')
        c = re.sub(r'(?<!Item)InteractionResult\.SUCCESS', 'ItemInteractionResult.SUCCESS', c)
        c = c.replace('protected InteractionResult useItemOn(', 'protected ItemInteractionResult useItemOn(')
        return c
    t = re.sub(r'protected InteractionResult useItemOn\(.*?\n\t\}\n', cambia, t, flags=re.S)
    if 'ItemInteractionResult' in t:
        t = _imports(t, ['import net.minecraft.world.ItemInteractionResult;'])
    return t


def _forma(t):
    t = re.sub(r'updateShape\(final BlockState state, final LevelReader level, final ScheduledTickAccess ticks, final BlockPos pos,\s*'
               r'final Direction dir, final BlockPos neighbourPos, final BlockState neighbourState, final RandomSource random\)',
               'updateShape(final BlockState state, final Direction dir, final BlockState neighbourState, final LevelAccessor level, final BlockPos pos, final BlockPos neighbourPos)', t)
    t = t.replace('ticks.scheduleTick(', 'level.scheduleTick(')
    t = t.replace('super.updateShape(state, level, ticks, pos, dir, neighbourPos, neighbourState, random)', 'super.updateShape(state, dir, neighbourState, level, pos, neighbourPos)')
    return t.replace('import net.minecraft.world.level.ScheduledTickAccess;', 'import net.minecraft.world.level.LevelAccessor;')


def _uso_objeto(t):
    t = t.replace('public InteractionResult use(final Level level, final Player player, final InteractionHand hand)',
                  'public net.minecraft.world.InteractionResultHolder<ItemStack> use(final Level level, final Player player, final InteractionHand hand)')
    t = t.replace('return InteractionResult.SUCCESS;', 'return net.minecraft.world.InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());')
    return t


def aplicar(destj):
    base = os.path.join(destj, 'es', 'animales')
    for rel, f in (('block/Pecera.java', lambda t: _forma(_metodo_uso_item(t))), ('block/Nasa.java', lambda t: _forma(_metodo_uso_item(t))),
                   ('block/MesaCurtido.java', _metodo_uso_item), ('block/Comedero.java', _metodo_uso_item),
                   ('item/Silbato.java', _uso_objeto), ('item/Cuaderno.java', _uso_objeto), ('item/CanaNutria.java', _uso_objeto)):
        ruta = os.path.join(base, rel)
        t = open(ruta, encoding='utf-8').read()
        open(ruta, 'w', encoding='utf-8').write(f(t))

    for nombre, f in (('ModEntities.java', entidades), ('ModPeces.java', peces), ('ModItems.java', objetos)):
        ruta, t = _leer(destj, nombre)
        open(ruta, 'w', encoding='utf-8').write(f(t))
    mix = os.path.join(destj, 'es', 'animales', 'mixin')
    if os.path.isdir(mix):
        import shutil
        shutil.rmtree(mix)
