package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Vuelo más natural: trayectos largos que siguen más o menos hacia donde mira (curvas amplias, sin zigzag) y, de vez
 * en cuando, bajar a posarse y quedarse un rato.
 */
public class VueloGoal extends Goal {
	private final AnimalBase ave;
	private int ticks;

	public VueloGoal(final AnimalBase ave) {
		this.ave = ave;
		this.setFlags(EnumSet.of(Flag.MOVE));
	}

	@Override
	public boolean canUse() {
		return !this.ave.isOrderedToSit() && !this.ave.isPassenger() && this.ave.getNavigation().isDone()
			&& this.ave.getRandom().nextInt(this.ave.onGround() ? 140 : 8) == 0;
	}

	@Override
	public void start() {
		var azar = this.ave.getRandom();
		double ang = Math.toRadians(this.ave.getYRot()) + (azar.nextDouble() - 0.5) * Math.PI * 0.8;
		double lejos = 10 + azar.nextInt(14);
		double x = this.ave.getX() - Math.sin(ang) * lejos;
		double z = this.ave.getZ() + Math.cos(ang) * lejos;
		int suelo = this.ave.level().getHeight(Heightmap.Types.MOTION_BLOCKING, BlockPos.containing(x, 0, z).getX(), BlockPos.containing(x, 0, z).getZ());
		boolean posarse = !this.ave.onGround() && azar.nextInt(3) == 0;
		double y = posarse ? suelo : suelo + 3 + azar.nextInt(6);
		this.ticks = 200;
		this.ave.getNavigation().moveTo(x, y, z, 1.0);
	}

	@Override
	public boolean canContinueToUse() {
		return --this.ticks > 0 && !this.ave.getNavigation().isDone() && !this.ave.isOrderedToSit();
	}

	@Override
	public void stop() {
		this.ave.getNavigation().stop();
	}
}
