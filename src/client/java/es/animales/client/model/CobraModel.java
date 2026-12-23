package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cobra: se alza, abre la capucha y baila. Sus movimientos están en tools/gen/movimientos.py. */
public class CobraModel extends OfidioModel {
	public CobraModel(final ModelPart root) {
		super(root, "cobra", 4F);
	}
}
