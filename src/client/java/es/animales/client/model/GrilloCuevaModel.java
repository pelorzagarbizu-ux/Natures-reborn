package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Grillo de cueva: todo zancas y antenas. Sus movimientos están en tools/gen/movimientos.py. */
public class GrilloCuevaModel extends ArtropodoModel {
	public GrilloCuevaModel(final ModelPart root) {
		super(root, "grillo_cueva");
		zancada = 4.5F;
	}
}
