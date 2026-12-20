package es.animales.port;

import com.mojang.serialization.Codec;
import java.util.Optional;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;

/** Lector de datos guardados con los mismos nombres que usa el código de 26.3. */
public final class ValueInput {
	public final CompoundTag tag;
	public ValueInput(final CompoundTag tag) { this.tag = tag; }
	public int getIntOr(final String k, final int d) { return this.tag.contains(k) ? this.tag.getInt(k) : d; }
	public boolean getBooleanOr(final String k, final boolean d) { return this.tag.contains(k) ? this.tag.getBoolean(k) : d; }
	public String getStringOr(final String k, final String d) { return this.tag.contains(k) ? this.tag.getString(k) : d; }
	public float getFloatOr(final String k, final float d) { return this.tag.contains(k) ? this.tag.getFloat(k) : d; }
	public double getDoubleOr(final String k, final double d) { return this.tag.contains(k) ? this.tag.getDouble(k) : d; }
	public long getLongOr(final String k, final long d) { return this.tag.contains(k) ? this.tag.getLong(k) : d; }
	public <T> Optional<T> read(final String k, final Codec<T> codec) { return this.tag.contains(k) ? codec.parse(NbtOps.INSTANCE, this.tag.get(k)).result() : Optional.empty(); }
}
