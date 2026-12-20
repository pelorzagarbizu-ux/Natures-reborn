package es.animales.entity;

import es.animales.ModEntities;
import es.animales.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/** La flecha de pluma de águila en vuelo: sale un 35 % más rápida, con la mitad de desvío y algo más de daño. */
public class FlechaAguila extends AbstractArrow {
	public FlechaAguila(final EntityType<? extends FlechaAguila> type, final Level level) {
		super(type, level);
	}

	public FlechaAguila(final Level level, final LivingEntity owner, final ItemStack pickup, final @Nullable ItemStack arma) {
		super(ModEntities.FLECHA_AGUILA, owner, level, pickup, arma);
		this.setBaseDamage(2.5);
	}

	public FlechaAguila(final Level level, final double x, final double y, final double z, final ItemStack pickup, final @Nullable ItemStack arma) {
		super(ModEntities.FLECHA_AGUILA, x, y, z, level, pickup, arma);
		this.setBaseDamage(2.5);
	}

	@Override
	public void shoot(final double x, final double y, final double z, final float potencia, final float desvio) {
		super.shoot(x, y, z, potencia * 1.35F, desvio * 0.5F);
	}

	@Override
	protected ItemStack getDefaultPickupItem() {
		return new ItemStack(ModItems.FLECHA_AGUILA);
	}
}
