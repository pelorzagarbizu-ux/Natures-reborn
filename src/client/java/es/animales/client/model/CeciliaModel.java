package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cecilia: repta como una lombriz grande. Sus movimientos están en tools/gen/movimientos.py. */
public class CeciliaModel extends OfidioModel {
	public CeciliaModel(final ModelPart root) {
		super(root, "cecilia", 2.6F);
		curva = 0.5F;
	}
}
