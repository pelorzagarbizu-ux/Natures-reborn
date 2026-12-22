package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Lince: escucha con los pinceles y salta sobre la nieve. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class LinceModel extends AnimadoModel {
	public LinceModel(final ModelPart root) {
		super(root, "lince");
		miraLado = 50F;
	}
}
