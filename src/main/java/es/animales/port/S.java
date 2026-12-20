package es.animales.port;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

/** Da el sonido tanto si el juego lo guarda suelto como dentro de un Holder. */
public final class S {
	public static SoundEvent v(final SoundEvent s) { return s; }
	public static SoundEvent v(final Holder<SoundEvent> h) { return h.value(); }
}
