package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Anaconda: aprieta en espiral. Sus movimientos están en tools/gen/movimientos.py. */
public class AnacondaModel extends OfidioModel {
	public AnacondaModel(final ModelPart root) {
		super(root, "anaconda", 5.25F);
	}
}
