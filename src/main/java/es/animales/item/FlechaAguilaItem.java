package es.animales.item;

import es.animales.entity.FlechaAguila;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/** Flecha de pluma de águila: vuela más rápida, más recta y algo más lejos. */
public class FlechaAguilaItem extends ArrowItem {
	public FlechaAguilaItem(final Properties properties) {
		super(properties);
	}

	@Override
	public AbstractArrow createArrow(final Level level, final ItemStack municion, final LivingEntity tirador, final @Nullable ItemStack arma) {
		return new FlechaAguila(level, tirador, municion.copyWithCount(1), arma);
	}

	@Override
	public Projectile asProjectile(final Level level, final Position pos, final ItemStack stack, final Direction dir) {
		FlechaAguila f = new FlechaAguila(level, pos.x(), pos.y(), pos.z(), stack.copyWithCount(1), null);
		f.pickup = AbstractArrow.Pickup.ALLOWED;
		return f;
	}
}
