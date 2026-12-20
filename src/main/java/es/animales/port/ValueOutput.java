package es.animales.port;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;

/** Escritor de datos guardados con los mismos nombres que usa el código de 26.3. */
public final class ValueOutput {
	public final CompoundTag tag;
	public ValueOutput(final CompoundTag tag) { this.tag = tag; }
	public void putInt(final String k, final int v) { this.tag.putInt(k, v); }
	public void putBoolean(final String k, final boolean v) { this.tag.putBoolean(k, v); }
	public void putString(final String k, final String v) { this.tag.putString(k, v); }
	public void putFloat(final String k, final float v) { this.tag.putFloat(k, v); }
	public void putDouble(final String k, final double v) { this.tag.putDouble(k, v); }
	public void putLong(final String k, final long v) { this.tag.putLong(k, v); }
	public <T> void store(final String k, final Codec<T> codec, final T v) { codec.encodeStart(NbtOps.INSTANCE, v).result().ifPresent(n -> this.tag.put(k, n)); }
}
