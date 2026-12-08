package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pelícano: zambulle el pico y la bolsa se hincha llena de agua y peces. */
public class PelicanoModel extends Ave4Model {
	private final ModelPart bolsa;

	public PelicanoModel(final ModelPart root) {
		super(root);
		bolsa = p("neck", "head", "beak", "pouch"); ritmo = 1.0F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float g = progreso(s.especial[2], t, 40);
		if (g >= 0) {
			float e = entrada(g);
			neck.xRot += 1.4F * e; head.xRot += 0.6F * e;
			bolsa.yScale = 1F + 1.2F * Math.max(0, g - 0.3F) / 0.7F;
		}
	}
}
