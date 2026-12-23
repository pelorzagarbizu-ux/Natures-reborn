package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Bisonte: barre la nieve con la cabeza, se revuelca y topa. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class BisonteModel extends AnimadoModel {
	public BisonteModel(final ModelPart root) {
		super(root, "bisonte");
		cria = 1.35F; miraArriba = 15F; miraLado = 30F;
	}
}
