package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Serpiente de cascabel: se enrosca y hace sonar la cola. Sus movimientos están en tools/gen/movimientos.py. */
public class SerpienteModel extends OfidioModel {
	public SerpienteModel(final ModelPart root) {
		super(root, "serpiente", 3.5F);
	}
}
