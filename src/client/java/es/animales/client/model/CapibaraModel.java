package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Capibara: la calma en persona. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class CapibaraModel extends AnimadoModel {
	public CapibaraModel(final ModelPart root) {
		super(root, "capibara");
		miraArriba = 15F; miraLado = 30F;
	}
}
