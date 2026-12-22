package es.animales;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import org.jspecify.annotations.Nullable;

/**
 * Grabaciones de animales de verdad (créditos en CREDITOS_SONIDOS.md). Tipos: voz, grito (rugido, aullido, bramido), dano, muerte y
 * bajo (ronroneo, gruñido suave). Los animales que aún no tienen los suyos siguen con los prestados de Minecraft.
 */
public final class ModSonidos {
	private static final Map<String, SoundEvent> TODOS = new HashMap<>();
	/** Voces de criaturas de Minecraft que se usaban prestadas en las acciones. */
	private static final Set<String> VOCES = Set.of("ambient", "screech", "roar", "warning", "angry", "hurt", "death", "stunned", "idle", "happy", "swag",
			"screaming", "aggro", "growl", "breathe", "ambient_land", "aggressive_ambient", "worried_ambient");

	private ModSonidos() {}

	public static void init() {
		ListaSonidos.TODOS.forEach((animal, tipos) -> {
			for (String tipo : tipos.split(" ")) {
				String nombre = "entity." + animal + "." + tipo;
				Identifier id = AnimalesMod.id(nombre);
				TODOS.put(animal + "." + tipo, Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id)));
			}
		});
	}

	/** El sonido propio de ese animal, o null si no tiene. */
	public static @Nullable SoundEvent de(final String animal, final String tipo) {
		return TODOS.get(animal + "." + tipo);
	}

	/** Si es la voz prestada de otra criatura, qué tipo de sonido propio le toca; si no (pasos, comer, agua...), null. */
	public static @Nullable String tipoDe(final SoundEvent s, final float volumen) {
		String r = s.location().getPath();
		if (!s.location().getNamespace().equals("minecraft") || !r.startsWith("entity.") || r.startsWith("entity.generic") || r.startsWith("entity.player")) {
			return null;
		}
		String fin = r.substring(r.lastIndexOf('.') + 1);
		if (!VOCES.contains(fin)) {
			return null;
		}
		return fin.equals("death") ? "muerte" : volumen >= 0.8F ? "grito" : volumen <= 0.3F ? "bajo" : fin.equals("hurt") ? "dano" : "voz";
	}
}
